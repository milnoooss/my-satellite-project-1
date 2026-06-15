package org.apache.cordova.file;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.appcompat.app.AppCompatActivity;
import androidx.webkit.WebViewAssetLoader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaPluginPathHandler;
import org.apache.cordova.CordovaResourceApi;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PermissionHelper;
import org.apache.cordova.PluginResult;
import org.apache.cordova.file.Filesystem;
import org.apache.cordova.file.PendingRequests;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes6.dex */
public class FileUtils extends CordovaPlugin {
    public static final int ACTION_GET_DIRECTORY = 2;
    public static final int ACTION_GET_FILE = 0;
    public static final int ACTION_READ_ENTRIES = 3;
    public static final int ACTION_WRITE = 1;
    private static final String LOG_TAG = "FileUtils";
    public static final int READ = 4;
    public static final int WRITE = 3;
    private static FileUtils filePlugin;
    private boolean configured = false;
    private ArrayList filesystems;
    private PendingRequests pendingRequests;
    public static int NOT_FOUND_ERR = 1;
    public static int SECURITY_ERR = 2;
    public static int ABORT_ERR = 3;
    public static int NOT_READABLE_ERR = 4;
    public static int ENCODING_ERR = 5;
    public static int NO_MODIFICATION_ALLOWED_ERR = 6;
    public static int INVALID_STATE_ERR = 7;
    public static int SYNTAX_ERR = 8;
    public static int INVALID_MODIFICATION_ERR = 9;
    public static int QUOTA_EXCEEDED_ERR = 10;
    public static int TYPE_MISMATCH_ERR = 11;
    public static int PATH_EXISTS_ERR = 12;
    public static int UNKNOWN_ERR = 1000;

    private interface FileOp {
        void run(JSONArray jSONArray) throws Exception;
    }

    static /* bridge */ /* synthetic */ JSONObject -$$Nest$mgetFile(FileUtils fileUtils, String str, String str2, JSONObject jSONObject, boolean z) {
        return fileUtils.getFile(str, str2, jSONObject, z);
    }

    static /* bridge */ /* synthetic */ JSONObject -$$Nest$mgetFileMetadata(FileUtils fileUtils, String str) {
        return fileUtils.getFileMetadata(str);
    }

    static /* bridge */ /* synthetic */ JSONObject -$$Nest$mgetParent(FileUtils fileUtils, String str) {
        return fileUtils.getParent(str);
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mgetReadPermission(FileUtils fileUtils, String str, int i, CallbackContext callbackContext) {
        fileUtils.getReadPermission(str, i, callbackContext);
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mgetWritePermission(FileUtils fileUtils, String str, int i, CallbackContext callbackContext) {
        fileUtils.getWritePermission(str, i, callbackContext);
    }

    static /* bridge */ /* synthetic */ boolean -$$Nest$mneedPermission(FileUtils fileUtils, String str, int i) {
        return fileUtils.needPermission(str, i);
    }

    static /* bridge */ /* synthetic */ JSONArray -$$Nest$mreadEntries(FileUtils fileUtils, String str) {
        return fileUtils.readEntries(str);
    }

    static /* bridge */ /* synthetic */ boolean -$$Nest$mremove(FileUtils fileUtils, String str) {
        return fileUtils.remove(str);
    }

    static /* bridge */ /* synthetic */ boolean -$$Nest$mremoveRecursively(FileUtils fileUtils, String str) {
        return fileUtils.removeRecursively(str);
    }

    static /* bridge */ /* synthetic */ JSONArray -$$Nest$mrequestAllFileSystems(FileUtils fileUtils) {
        return fileUtils.requestAllFileSystems();
    }

    static /* bridge */ /* synthetic */ JSONObject -$$Nest$mrequestAllPaths(FileUtils fileUtils) {
        return fileUtils.requestAllPaths();
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mrequestFileSystem(FileUtils fileUtils, int i, long j, CallbackContext callbackContext) {
        fileUtils.requestFileSystem(i, j, callbackContext);
    }

    static /* bridge */ /* synthetic */ JSONObject -$$Nest$mresolveLocalFileSystemURI(FileUtils fileUtils, String str) {
        return fileUtils.resolveLocalFileSystemURI(str);
    }

    static /* bridge */ /* synthetic */ JSONObject -$$Nest$mtransferTo(FileUtils fileUtils, String str, String str2, String str3, boolean z) {
        return fileUtils.transferTo(str, str2, str3, z);
    }

    static /* bridge */ /* synthetic */ long -$$Nest$mtruncateFile(FileUtils fileUtils, String str, long j) {
        return fileUtils.truncateFile(str, j);
    }

    public void registerFilesystem(Filesystem fs) {
        if (fs != null && filesystemForName(fs.name) == null) {
            this.filesystems.add(fs);
        }
    }

    private Filesystem filesystemForName(String name) {
        Iterator it = this.filesystems.iterator();
        while (it.hasNext()) {
            Filesystem fs = (Filesystem) it.next();
            if (fs != null && fs.name != null && fs.name.equals(name)) {
                return fs;
            }
        }
        return null;
    }

    protected String[] getExtraFileSystemsPreference(Activity activity) {
        String fileSystemsStr = this.preferences.getString("androidextrafilesystems", "files,files-external,documents,sdcard,cache,cache-external,assets,root");
        return fileSystemsStr.split(",");
    }

    protected void registerExtraFileSystems(String[] filesystems, HashMap hashMap) {
        HashSet<String> installedFileSystems = new HashSet<>();
        for (String fsName : filesystems) {
            if (!installedFileSystems.contains(fsName)) {
                String fsRoot = (String) hashMap.get(fsName);
                if (fsRoot == null) {
                    LOG.d("FileUtils", "Unrecognized extra filesystem identifier: " + fsName);
                } else {
                    File newRoot = new File(fsRoot);
                    if (!newRoot.mkdirs() && !newRoot.isDirectory()) {
                        LOG.d("FileUtils", "Unable to create root dir for filesystem \"" + fsName + "\", skipping");
                    } else {
                        registerFilesystem(new LocalFilesystem(fsName, this.webView.getContext(), this.webView.getResourceApi(), newRoot, this.preferences));
                        installedFileSystems.add(fsName);
                    }
                }
            }
        }
    }

    protected HashMap getAvailableFileSystems(Activity activity) {
        Context context = activity.getApplicationContext();
        HashMap<String, String> availableFileSystems = new HashMap<>();
        availableFileSystems.put("files", context.getFilesDir().getAbsolutePath());
        availableFileSystems.put("documents", new File(context.getFilesDir(), "Documents").getAbsolutePath());
        availableFileSystems.put("cache", context.getCacheDir().getAbsolutePath());
        availableFileSystems.put("root", "/");
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                availableFileSystems.put("files-external", context.getExternalFilesDir((String) null).getAbsolutePath());
                availableFileSystems.put("sdcard", Environment.getExternalStorageDirectory().getAbsolutePath());
                availableFileSystems.put("cache-external", context.getExternalCacheDir().getAbsolutePath());
            } catch (NullPointerException e) {
                LOG.d("FileUtils", "External storage unavailable, check to see if USB Mass Storage Mode is on");
            }
        }
        return availableFileSystems;
    }

    public void initialize(CordovaInterface cordova, CordovaWebView webView) {
        super.initialize(cordova, webView);
        this.filesystems = new ArrayList();
        this.pendingRequests = new PendingRequests();
        String persistentRoot = null;
        AppCompatActivity activity = cordova.getActivity();
        String packageName = activity.getPackageName();
        String location = this.preferences.getString("androidpersistentfilelocation", "internal");
        String tempRoot = activity.getCacheDir().getAbsolutePath();
        if ("internal".equalsIgnoreCase(location)) {
            persistentRoot = activity.getFilesDir().getAbsolutePath() + "/files/";
            this.configured = true;
        } else if ("compatibility".equalsIgnoreCase(location)) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                persistentRoot = Environment.getExternalStorageDirectory().getAbsolutePath();
                tempRoot = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + packageName + "/cache/";
            } else {
                persistentRoot = "/data/data/" + packageName;
            }
            this.configured = true;
        }
        if (this.configured) {
            File tmpRootFile = new File(tempRoot);
            File persistentRootFile = new File(persistentRoot);
            tmpRootFile.mkdirs();
            persistentRootFile.mkdirs();
            registerFilesystem(new LocalFilesystem("temporary", webView.getContext(), webView.getResourceApi(), tmpRootFile, this.preferences));
            registerFilesystem(new LocalFilesystem("persistent", webView.getContext(), webView.getResourceApi(), persistentRootFile, this.preferences));
            registerFilesystem(new ContentFilesystem(webView.getContext(), webView.getResourceApi(), this.preferences));
            registerFilesystem(new AssetFilesystem(webView.getContext().getAssets(), webView.getResourceApi(), this.preferences));
            registerExtraFileSystems(getExtraFileSystemsPreference(activity), getAvailableFileSystems(activity));
            if (filePlugin == null) {
                filePlugin = this;
                return;
            }
            return;
        }
        LOG.e("FileUtils", "File plugin configuration error: Please set AndroidPersistentFileLocation in config.xml to one of \"internal\" (for new applications) or \"compatibility\" (for compatibility with previous versions)");
        activity.finish();
    }

    public static FileUtils getFilePlugin() {
        return filePlugin;
    }

    private Filesystem filesystemForURL(LocalFilesystemURL localURL) {
        if (localURL == null) {
            return null;
        }
        return filesystemForName(localURL.fsName);
    }

    public Uri remapUri(Uri uri) {
        if (!"cdvfile".equals(uri.getScheme())) {
            return null;
        }
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(uri);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                return null;
            }
            String path = fs.filesystemPathForURL(inputURL);
            if (path != null) {
                return Uri.parse("file://" + fs.filesystemPathForURL(inputURL));
            }
            return null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public boolean execute(String action, String rawArgs, CallbackContext callbackContext) {
        if (!this.configured) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, "File plugin is not configured. Please see the README.md file for details on how to update config.xml"));
            return true;
        }
        if (action.equals("testSaveLocationExists")) {
            threadhelper(new 1(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("getFreeDiskSpace")) {
            threadhelper(new 2(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("testFileExists")) {
            threadhelper(new 3(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("testDirectoryExists")) {
            threadhelper(new 4(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("readAsText")) {
            threadhelper(new 5(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("readAsDataURL")) {
            threadhelper(new 6(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("readAsArrayBuffer")) {
            threadhelper(new 7(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("readAsBinaryString")) {
            threadhelper(new 8(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("write")) {
            threadhelper(new 9(rawArgs, callbackContext), rawArgs, callbackContext);
        } else if (action.equals("truncate")) {
            threadhelper(new 10(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("requestAllFileSystems")) {
            threadhelper(new 11(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("requestAllPaths")) {
            this.cordova.getThreadPool().execute(new 12(callbackContext));
        } else if (action.equals("requestFileSystem")) {
            threadhelper(new 13(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("resolveLocalFileSystemURI")) {
            threadhelper(new 14(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("getFileMetadata")) {
            threadhelper(new 15(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("getParent")) {
            threadhelper(new 16(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("getDirectory")) {
            threadhelper(new 17(rawArgs, callbackContext), rawArgs, callbackContext);
        } else if (action.equals("getFile")) {
            threadhelper(new 18(callbackContext, rawArgs), rawArgs, callbackContext);
        } else if (action.equals("remove")) {
            threadhelper(new 19(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("removeRecursively")) {
            threadhelper(new 20(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("moveTo")) {
            threadhelper(new 21(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("copyTo")) {
            threadhelper(new 22(callbackContext), rawArgs, callbackContext);
        } else if (action.equals("readEntries")) {
            threadhelper(new 23(rawArgs, callbackContext), rawArgs, callbackContext);
        } else if (action.equals("_getLocalFilesystemPath")) {
            threadhelper(new 24(callbackContext), rawArgs, callbackContext);
        } else {
            return false;
        }
        return true;
    }

    class 1 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        1(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) {
            boolean b = DirectoryManager.testSaveLocationExists();
            this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, b));
        }
    }

    class 2 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        2(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) {
            long l = DirectoryManager.getFreeExternalStorageSpace();
            this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, l));
        }
    }

    class 3 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        3(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException {
            String fname = args.getString(0);
            boolean b = DirectoryManager.testFileExists(fname);
            this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, b));
        }
    }

    class 4 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        4(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException {
            String fname = args.getString(0);
            boolean b = DirectoryManager.testFileExists(fname);
            this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, b));
        }
    }

    class 5 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        5(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, MalformedURLException {
            String encoding = args.getString(1);
            int start = args.getInt(2);
            int end = args.getInt(3);
            String fname = args.getString(0);
            FileUtils.this.readFileAs(fname, start, end, this.val$callbackContext, encoding, 1);
        }
    }

    class 6 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        6(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, MalformedURLException {
            int start = args.getInt(1);
            int end = args.getInt(2);
            String fname = args.getString(0);
            FileUtils.this.readFileAs(fname, start, end, this.val$callbackContext, null, -1);
        }
    }

    class 7 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        7(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, MalformedURLException {
            int start = args.getInt(1);
            int end = args.getInt(2);
            String fname = args.getString(0);
            FileUtils.this.readFileAs(fname, start, end, this.val$callbackContext, null, 6);
        }
    }

    class 8 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        8(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, MalformedURLException {
            int start = args.getInt(1);
            int end = args.getInt(2);
            String fname = args.getString(0);
            FileUtils.this.readFileAs(fname, start, end, this.val$callbackContext, null, 7);
        }
    }

    class 9 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ String val$rawArgs;

        9(String str, CallbackContext callbackContext) {
            this.val$rawArgs = str;
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, FileNotFoundException, IOException, NoModificationAllowedException {
            String fname = args.getString(0);
            String nativeURL = FileUtils.-$$Nest$mresolveLocalFileSystemURI(FileUtils.this, fname).getString("nativeURL");
            String data = args.getString(1);
            int offset = args.getInt(2);
            Boolean isBinary = Boolean.valueOf(args.getBoolean(3));
            if (FileUtils.-$$Nest$mneedPermission(FileUtils.this, nativeURL, 3)) {
                FileUtils.-$$Nest$mgetWritePermission(FileUtils.this, this.val$rawArgs, 1, this.val$callbackContext);
            } else {
                long fileSize = FileUtils.this.write(fname, data, offset, isBinary.booleanValue());
                this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, fileSize));
            }
        }
    }

    class 10 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        10(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, FileNotFoundException, IOException, NoModificationAllowedException {
            String fname = args.getString(0);
            int offset = args.getInt(1);
            long fileSize = FileUtils.-$$Nest$mtruncateFile(FileUtils.this, fname, offset);
            this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, fileSize));
        }
    }

    class 11 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        11(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws IOException, JSONException {
            this.val$callbackContext.success(FileUtils.-$$Nest$mrequestAllFileSystems(FileUtils.this));
        }
    }

    class 12 implements Runnable {
        final /* synthetic */ CallbackContext val$callbackContext;

        12(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run() {
            try {
                this.val$callbackContext.success(FileUtils.-$$Nest$mrequestAllPaths(FileUtils.this));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    class 13 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        13(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException {
            int fstype = args.getInt(0);
            long requiredSize = args.optLong(1);
            FileUtils.-$$Nest$mrequestFileSystem(FileUtils.this, fstype, requiredSize, this.val$callbackContext);
        }
    }

    class 14 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        14(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws IOException, JSONException {
            String fname = args.getString(0);
            JSONObject obj = FileUtils.-$$Nest$mresolveLocalFileSystemURI(FileUtils.this, fname);
            this.val$callbackContext.success(obj);
        }
    }

    class 15 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        15(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws FileNotFoundException, JSONException, MalformedURLException {
            String fname = args.getString(0);
            JSONObject obj = FileUtils.-$$Nest$mgetFileMetadata(FileUtils.this, fname);
            this.val$callbackContext.success(obj);
        }
    }

    class 16 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        16(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, IOException {
            String fname = args.getString(0);
            JSONObject obj = FileUtils.-$$Nest$mgetParent(FileUtils.this, fname);
            this.val$callbackContext.success(obj);
        }
    }

    class 17 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ String val$rawArgs;

        17(String str, CallbackContext callbackContext) {
            this.val$rawArgs = str;
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws FileExistsException, IOException, TypeMismatchException, EncodingException, JSONException {
            String dirname = args.getString(0);
            String path = args.getString(1);
            String nativeURL = FileUtils.-$$Nest$mresolveLocalFileSystemURI(FileUtils.this, dirname).getString("nativeURL");
            boolean containsCreate = args.isNull(2) ? false : args.getJSONObject(2).optBoolean("create", false);
            if (containsCreate && FileUtils.-$$Nest$mneedPermission(FileUtils.this, nativeURL, 3)) {
                FileUtils.-$$Nest$mgetWritePermission(FileUtils.this, this.val$rawArgs, 2, this.val$callbackContext);
            } else if (containsCreate || !FileUtils.-$$Nest$mneedPermission(FileUtils.this, nativeURL, 4)) {
                JSONObject obj = FileUtils.-$$Nest$mgetFile(FileUtils.this, dirname, path, args.optJSONObject(2), true);
                this.val$callbackContext.success(obj);
            } else {
                FileUtils.-$$Nest$mgetReadPermission(FileUtils.this, this.val$rawArgs, 2, this.val$callbackContext);
            }
        }
    }

    class 18 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ String val$rawArgs;

        18(CallbackContext callbackContext, String str) {
            this.val$callbackContext = callbackContext;
            this.val$rawArgs = str;
        }

        public void run(JSONArray args) throws FileExistsException, IOException, TypeMismatchException, EncodingException, JSONException {
            String dirname = args.getString(0);
            String path = args.getString(1);
            if (dirname.contains("__cdvfile_")) {
                JSONObject obj = FileUtils.-$$Nest$mgetFile(FileUtils.this, dirname, path, args.optJSONObject(2), false);
                this.val$callbackContext.success(obj);
                return;
            }
            String nativeURL = FileUtils.-$$Nest$mresolveLocalFileSystemURI(FileUtils.this, dirname).getString("nativeURL");
            boolean containsCreate = args.isNull(2) ? false : args.getJSONObject(2).optBoolean("create", false);
            if (containsCreate && FileUtils.-$$Nest$mneedPermission(FileUtils.this, nativeURL, 3)) {
                FileUtils.-$$Nest$mgetWritePermission(FileUtils.this, this.val$rawArgs, 0, this.val$callbackContext);
            } else if (containsCreate || !FileUtils.-$$Nest$mneedPermission(FileUtils.this, nativeURL, 4)) {
                JSONObject obj2 = FileUtils.-$$Nest$mgetFile(FileUtils.this, dirname, path, args.optJSONObject(2), false);
                this.val$callbackContext.success(obj2);
            } else {
                FileUtils.-$$Nest$mgetReadPermission(FileUtils.this, this.val$rawArgs, 0, this.val$callbackContext);
            }
        }
    }

    class 19 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        19(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, NoModificationAllowedException, InvalidModificationException, MalformedURLException {
            String fname = args.getString(0);
            boolean success = FileUtils.-$$Nest$mremove(FileUtils.this, fname);
            if (success) {
                this.val$callbackContext.success();
            } else {
                this.val$callbackContext.error(FileUtils.NO_MODIFICATION_ALLOWED_ERR);
            }
        }
    }

    class 20 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        20(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, FileExistsException, MalformedURLException, NoModificationAllowedException {
            String fname = args.getString(0);
            boolean success = FileUtils.-$$Nest$mremoveRecursively(FileUtils.this, fname);
            if (success) {
                this.val$callbackContext.success();
            } else {
                this.val$callbackContext.error(FileUtils.NO_MODIFICATION_ALLOWED_ERR);
            }
        }
    }

    class 21 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        21(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, NoModificationAllowedException, IOException, InvalidModificationException, EncodingException, FileExistsException {
            String fname = args.getString(0);
            String newParent = args.getString(1);
            String newName = args.getString(2);
            JSONObject entry = FileUtils.-$$Nest$mtransferTo(FileUtils.this, fname, newParent, newName, true);
            this.val$callbackContext.success(entry);
        }
    }

    class 22 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        22(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws JSONException, NoModificationAllowedException, IOException, InvalidModificationException, EncodingException, FileExistsException {
            String fname = args.getString(0);
            String newParent = args.getString(1);
            String newName = args.getString(2);
            JSONObject entry = FileUtils.-$$Nest$mtransferTo(FileUtils.this, fname, newParent, newName, false);
            this.val$callbackContext.success(entry);
        }
    }

    class 23 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ String val$rawArgs;

        23(String str, CallbackContext callbackContext) {
            this.val$rawArgs = str;
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws FileNotFoundException, JSONException, MalformedURLException, IOException {
            String directory = args.getString(0);
            String nativeURL = FileUtils.-$$Nest$mresolveLocalFileSystemURI(FileUtils.this, directory).getString("nativeURL");
            if (FileUtils.-$$Nest$mneedPermission(FileUtils.this, nativeURL, 4)) {
                FileUtils.-$$Nest$mgetReadPermission(FileUtils.this, this.val$rawArgs, 3, this.val$callbackContext);
            } else {
                JSONArray entries = FileUtils.-$$Nest$mreadEntries(FileUtils.this, directory);
                this.val$callbackContext.success(entries);
            }
        }
    }

    class 24 implements FileOp {
        final /* synthetic */ CallbackContext val$callbackContext;

        24(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run(JSONArray args) throws FileNotFoundException, JSONException, MalformedURLException {
            String localURLstr = args.getString(0);
            String fname = FileUtils.this.filesystemPathForURL(localURLstr);
            this.val$callbackContext.success(fname);
        }
    }

    private void getReadPermission(String rawArgs, int action, CallbackContext callbackContext) {
        int requestCode = this.pendingRequests.createRequest(rawArgs, action, callbackContext);
        if (Build.VERSION.SDK_INT >= 33) {
            PermissionHelper.requestPermissions(this, requestCode, new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"});
        } else {
            PermissionHelper.requestPermission(this, requestCode, "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    private void getWritePermission(String rawArgs, int action, CallbackContext callbackContext) {
        if (Build.VERSION.SDK_INT < 33) {
            int requestCode = this.pendingRequests.createRequest(rawArgs, action, callbackContext);
            PermissionHelper.requestPermission(this, requestCode, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    private boolean hasReadPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            return PermissionHelper.hasPermission(this, "android.permission.READ_MEDIA_IMAGES") && PermissionHelper.hasPermission(this, "android.permission.READ_MEDIA_VIDEO") && PermissionHelper.hasPermission(this, "android.permission.READ_MEDIA_AUDIO");
        }
        return PermissionHelper.hasPermission(this, "android.permission.READ_EXTERNAL_STORAGE");
    }

    private boolean hasWritePermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            return true;
        }
        return PermissionHelper.hasPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    private boolean needPermission(String nativeURL, int permissionType) throws JSONException {
        JSONObject j = requestAllPaths();
        ArrayList<String> allowedStorageDirectories = new ArrayList<>();
        allowedStorageDirectories.add(j.getString("applicationDirectory"));
        allowedStorageDirectories.add(j.getString("applicationStorageDirectory"));
        if (j.has("externalApplicationStorageDirectory")) {
            allowedStorageDirectories.add(j.getString("externalApplicationStorageDirectory"));
        }
        if (permissionType == 4 && hasReadPermission()) {
            return false;
        }
        if (permissionType == 3 && hasWritePermission()) {
            return false;
        }
        Iterator it = allowedStorageDirectories.iterator();
        while (it.hasNext()) {
            String directory = (String) it.next();
            if (nativeURL.startsWith(directory)) {
                return false;
            }
        }
        return true;
    }

    public LocalFilesystemURL resolveNativeUri(Uri nativeUri) {
        LocalFilesystemURL localURL = null;
        Iterator it = this.filesystems.iterator();
        while (it.hasNext()) {
            Filesystem fs = (Filesystem) it.next();
            LocalFilesystemURL url = fs.toLocalUri(nativeUri);
            if (url != null && (localURL == null || url.uri.toString().length() < localURL.toString().length())) {
                localURL = url;
            }
        }
        return localURL;
    }

    public String filesystemPathForURL(String localURLstr) throws MalformedURLException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(localURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.filesystemPathForURL(inputURL);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    public LocalFilesystemURL filesystemURLforLocalPath(String localPath) {
        LocalFilesystemURL localURL = null;
        int shortestFullPath = 0;
        Iterator it = this.filesystems.iterator();
        while (it.hasNext()) {
            Filesystem fs = (Filesystem) it.next();
            LocalFilesystemURL url = fs.URLforFilesystemPath(localPath);
            if (url != null && (localURL == null || url.path.length() < shortestFullPath)) {
                localURL = url;
                shortestFullPath = url.path.length();
            }
        }
        return localURL;
    }

    class 25 implements Runnable {
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ FileOp val$f;
        final /* synthetic */ String val$rawArgs;

        25(String str, FileOp fileOp, CallbackContext callbackContext) {
            this.val$rawArgs = str;
            this.val$f = fileOp;
            this.val$callbackContext = callbackContext;
        }

        public void run() {
            try {
                JSONArray args = new JSONArray(this.val$rawArgs);
                this.val$f.run(args);
            } catch (Exception e) {
                if (e instanceof EncodingException) {
                    this.val$callbackContext.error(FileUtils.ENCODING_ERR);
                    return;
                }
                if (e instanceof FileNotFoundException) {
                    this.val$callbackContext.error(FileUtils.NOT_FOUND_ERR);
                    return;
                }
                if (e instanceof FileExistsException) {
                    this.val$callbackContext.error(FileUtils.PATH_EXISTS_ERR);
                    return;
                }
                if (e instanceof NoModificationAllowedException) {
                    this.val$callbackContext.error(FileUtils.NO_MODIFICATION_ALLOWED_ERR);
                    return;
                }
                if (e instanceof InvalidModificationException) {
                    this.val$callbackContext.error(FileUtils.INVALID_MODIFICATION_ERR);
                    return;
                }
                if (e instanceof MalformedURLException) {
                    this.val$callbackContext.error(FileUtils.ENCODING_ERR);
                    return;
                }
                if (e instanceof IOException) {
                    this.val$callbackContext.error(FileUtils.INVALID_MODIFICATION_ERR);
                    return;
                }
                if (e instanceof TypeMismatchException) {
                    this.val$callbackContext.error(FileUtils.TYPE_MISMATCH_ERR);
                    return;
                }
                if (e instanceof JSONException) {
                    this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.JSON_EXCEPTION));
                } else if (e instanceof SecurityException) {
                    this.val$callbackContext.error(FileUtils.SECURITY_ERR);
                } else {
                    e.printStackTrace();
                    this.val$callbackContext.error(FileUtils.UNKNOWN_ERR);
                }
            }
        }
    }

    private void threadhelper(FileOp f, String rawArgs, CallbackContext callbackContext) {
        this.cordova.getThreadPool().execute(new 25(rawArgs, f, callbackContext));
    }

    private JSONObject resolveLocalFileSystemURI(String uriString) throws IOException, JSONException {
        if (uriString == null) {
            throw new MalformedURLException("Unrecognized filesystem URL");
        }
        Uri uri = Uri.parse(uriString);
        boolean isNativeUri = false;
        LocalFilesystemURL inputURL = LocalFilesystemURL.parse(uri);
        if (inputURL == null) {
            inputURL = resolveNativeUri(uri);
            isNativeUri = true;
        }
        try {
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            if (fs.exists(inputURL)) {
                if (!isNativeUri) {
                    inputURL = fs.toLocalUri(fs.toNativeUri(inputURL));
                }
                return fs.getEntryForLocalURL(inputURL);
            }
            throw new FileNotFoundException();
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private JSONArray readEntries(String baseURLstr) throws FileNotFoundException, JSONException, MalformedURLException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(baseURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.readEntriesAtLocalURL(inputURL);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private JSONObject transferTo(String srcURLstr, String destURLstr, String newName, boolean move) throws JSONException, NoModificationAllowedException, IOException, InvalidModificationException, EncodingException, FileExistsException {
        if (srcURLstr == null || destURLstr == null) {
            throw new FileNotFoundException();
        }
        LocalFilesystemURL srcURL = LocalFilesystemURL.parse(srcURLstr);
        LocalFilesystemURL destURL = LocalFilesystemURL.parse(destURLstr);
        Filesystem srcFs = filesystemForURL(srcURL);
        Filesystem destFs = filesystemForURL(destURL);
        if (newName != null && newName.contains(":")) {
            throw new EncodingException("Bad file name");
        }
        return destFs.copyFileToURL(destURL, newName, srcFs, srcURL, move);
    }

    private boolean removeRecursively(String baseURLstr) throws FileExistsException, NoModificationAllowedException, MalformedURLException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(baseURLstr);
            if ("".equals(inputURL.path) || "/".equals(inputURL.path)) {
                throw new NoModificationAllowedException("You can't delete the root directory");
            }
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.recursiveRemoveFileAtLocalURL(inputURL);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private boolean remove(String baseURLstr) throws NoModificationAllowedException, InvalidModificationException, MalformedURLException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(baseURLstr);
            if ("".equals(inputURL.path) || "/".equals(inputURL.path)) {
                throw new NoModificationAllowedException("You can't delete the root directory");
            }
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.removeFileAtLocalURL(inputURL);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private JSONObject getFile(String baseURLstr, String path, JSONObject options, boolean directory) throws FileExistsException, IOException, TypeMismatchException, EncodingException, JSONException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(baseURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.getFileForLocalURL(inputURL, path, options, directory);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private JSONObject getParent(String baseURLstr) throws JSONException, IOException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(baseURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.getParentForLocalURL(inputURL);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private JSONObject getFileMetadata(String baseURLstr) throws FileNotFoundException, JSONException, MalformedURLException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(baseURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.getFileMetadataForLocalURL(inputURL);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private void requestFileSystem(int type, long requiredSize, CallbackContext callbackContext) throws JSONException {
        Filesystem rootFs = null;
        try {
            rootFs = (Filesystem) this.filesystems.get(type);
        } catch (ArrayIndexOutOfBoundsException e) {
        }
        if (rootFs == null) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, NOT_FOUND_ERR));
            return;
        }
        long availableSize = 0;
        if (requiredSize > 0) {
            availableSize = rootFs.getFreeSpaceInBytes();
        }
        if (availableSize < requiredSize) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, QUOTA_EXCEEDED_ERR));
            return;
        }
        JSONObject fs = new JSONObject();
        fs.put("name", rootFs.name);
        fs.put("root", rootFs.getRootEntry());
        callbackContext.success(fs);
    }

    private JSONArray requestAllFileSystems() throws IOException, JSONException {
        JSONArray ret = new JSONArray();
        Iterator it = this.filesystems.iterator();
        while (it.hasNext()) {
            Filesystem fs = (Filesystem) it.next();
            ret.put(fs.getRootEntry());
        }
        return ret;
    }

    private static String toDirUrl(File f) {
        return Uri.fromFile(f).toString() + '/';
    }

    private JSONObject requestAllPaths() throws JSONException {
        AppCompatActivity activity = this.cordova.getActivity();
        JSONObject ret = new JSONObject();
        ret.put("applicationDirectory", "file:///android_asset/");
        ret.put("applicationStorageDirectory", toDirUrl(activity.getFilesDir().getParentFile()));
        ret.put("dataDirectory", toDirUrl(activity.getFilesDir()));
        ret.put("cacheDirectory", toDirUrl(activity.getCacheDir()));
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                ret.put("externalApplicationStorageDirectory", toDirUrl(activity.getExternalFilesDir((String) null).getParentFile()));
                ret.put("externalDataDirectory", toDirUrl(activity.getExternalFilesDir((String) null)));
                ret.put("externalCacheDirectory", toDirUrl(activity.getExternalCacheDir()));
                ret.put("externalRootDirectory", toDirUrl(Environment.getExternalStorageDirectory()));
            } catch (NullPointerException e) {
                LOG.d("FileUtils", "Unable to access these paths, most liklely due to USB storage");
            }
        }
        return ret;
    }

    public JSONObject getEntryForFile(File file) throws JSONException {
        Iterator it = this.filesystems.iterator();
        while (it.hasNext()) {
            Filesystem fs = (Filesystem) it.next();
            JSONObject entry = fs.makeEntryForFile(file);
            if (entry != null) {
                return entry;
            }
        }
        return null;
    }

    @Deprecated
    public static JSONObject getEntry(File file) throws JSONException {
        if (getFilePlugin() != null) {
            return getFilePlugin().getEntryForFile(file);
        }
        return null;
    }

    public void readFileAs(String srcURLstr, int start, int end, CallbackContext callbackContext, String encoding, int resultType) throws MalformedURLException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(srcURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            fs.readFileAtURL(inputURL, start, end, new 26(resultType, encoding, callbackContext));
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        } catch (FileNotFoundException e2) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, NOT_FOUND_ERR));
        } catch (IOException e3) {
            LOG.d("FileUtils", e3.getLocalizedMessage());
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, NOT_READABLE_ERR));
        }
    }

    class 26 implements Filesystem.ReadFileCallback {
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ String val$encoding;
        final /* synthetic */ int val$resultType;

        26(int i, String str, CallbackContext callbackContext) {
            this.val$resultType = i;
            this.val$encoding = str;
            this.val$callbackContext = callbackContext;
        }

        public void handleData(InputStream inputStream, String contentType) {
            PluginResult result;
            try {
                ByteArrayOutputStream os = new ByteArrayOutputStream();
                byte[] buffer = new byte[8192];
                while (true) {
                    int bytesRead = inputStream.read(buffer, 0, 8192);
                    if (bytesRead <= 0) {
                        break;
                    } else {
                        os.write(buffer, 0, bytesRead);
                    }
                }
                switch (this.val$resultType) {
                    case 1:
                        result = new PluginResult(PluginResult.Status.OK, os.toString(this.val$encoding));
                        break;
                    case 6:
                        result = new PluginResult(PluginResult.Status.OK, os.toByteArray());
                        break;
                    case 7:
                        result = new PluginResult(PluginResult.Status.OK, os.toByteArray(), true);
                        break;
                    default:
                        byte[] base64 = Base64.encode(os.toByteArray(), 2);
                        String s = "data:" + contentType + ";base64," + new String(base64, "US-ASCII");
                        result = new PluginResult(PluginResult.Status.OK, s);
                        break;
                }
                this.val$callbackContext.sendPluginResult(result);
            } catch (IOException e) {
                LOG.d("FileUtils", e.getLocalizedMessage());
                this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, FileUtils.NOT_READABLE_ERR));
            }
        }
    }

    public long write(String srcURLstr, String data, int offset, boolean isBinary) throws FileNotFoundException, IOException, NoModificationAllowedException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(srcURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.writeToFileAtURL(inputURL, data, offset, isBinary);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    private long truncateFile(String srcURLstr, long size) throws FileNotFoundException, IOException, NoModificationAllowedException {
        try {
            LocalFilesystemURL inputURL = LocalFilesystemURL.parse(srcURLstr);
            Filesystem fs = filesystemForURL(inputURL);
            if (fs == null) {
                throw new MalformedURLException("No installed handlers for this URL");
            }
            return fs.truncateFileAtURL(inputURL, size);
        } catch (IllegalArgumentException e) {
            MalformedURLException mue = new MalformedURLException("Unrecognized filesystem URL");
            mue.initCause(e);
            throw mue;
        }
    }

    public void onRequestPermissionResult(int requestCode, String[] permissions, int[] grantResults) throws JSONException {
        PendingRequests.Request req = this.pendingRequests.getAndRemove(requestCode);
        if (req != null) {
            for (int r : grantResults) {
                if (r == -1) {
                    req.getCallbackContext().sendPluginResult(new PluginResult(PluginResult.Status.ERROR, SECURITY_ERR));
                    return;
                }
            }
            switch (req.getAction()) {
                case 0:
                    threadhelper(new 27(req), req.getRawArgs(), req.getCallbackContext());
                    break;
                case 1:
                    threadhelper(new 29(req), req.getRawArgs(), req.getCallbackContext());
                    break;
                case 2:
                    threadhelper(new 28(req), req.getRawArgs(), req.getCallbackContext());
                    break;
                case 3:
                    threadhelper(new 30(req), req.getRawArgs(), req.getCallbackContext());
                    break;
            }
            return;
        }
        LOG.d("FileUtils", "Received permission callback for unknown request code");
    }

    class 27 implements FileOp {
        final /* synthetic */ PendingRequests.Request val$req;

        27(PendingRequests.Request request) {
            this.val$req = request;
        }

        public void run(JSONArray args) throws FileExistsException, IOException, TypeMismatchException, EncodingException, JSONException {
            String dirname = args.getString(0);
            String path = args.getString(1);
            JSONObject obj = FileUtils.-$$Nest$mgetFile(FileUtils.this, dirname, path, args.optJSONObject(2), false);
            this.val$req.getCallbackContext().success(obj);
        }
    }

    class 28 implements FileOp {
        final /* synthetic */ PendingRequests.Request val$req;

        28(PendingRequests.Request request) {
            this.val$req = request;
        }

        public void run(JSONArray args) throws FileExistsException, IOException, TypeMismatchException, EncodingException, JSONException {
            String dirname = args.getString(0);
            String path = args.getString(1);
            JSONObject obj = FileUtils.-$$Nest$mgetFile(FileUtils.this, dirname, path, args.optJSONObject(2), true);
            this.val$req.getCallbackContext().success(obj);
        }
    }

    class 29 implements FileOp {
        final /* synthetic */ PendingRequests.Request val$req;

        29(PendingRequests.Request request) {
            this.val$req = request;
        }

        public void run(JSONArray args) throws JSONException, FileNotFoundException, IOException, NoModificationAllowedException {
            String fname = args.getString(0);
            String data = args.getString(1);
            int offset = args.getInt(2);
            Boolean isBinary = Boolean.valueOf(args.getBoolean(3));
            long fileSize = FileUtils.this.write(fname, data, offset, isBinary.booleanValue());
            this.val$req.getCallbackContext().sendPluginResult(new PluginResult(PluginResult.Status.OK, fileSize));
        }
    }

    class 30 implements FileOp {
        final /* synthetic */ PendingRequests.Request val$req;

        30(PendingRequests.Request request) {
            this.val$req = request;
        }

        public void run(JSONArray args) throws FileNotFoundException, JSONException, MalformedURLException {
            String fname = args.getString(0);
            JSONArray entries = FileUtils.-$$Nest$mreadEntries(FileUtils.this, fname);
            this.val$req.getCallbackContext().success(entries);
        }
    }

    private String getMimeType(Uri uri) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase();
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    public CordovaPluginPathHandler getPathHandler() {
        CordovaResourceApi resourceApi = this.webView.getResourceApi();
        WebViewAssetLoader.PathHandler pathHandler = new FileUtils$$ExternalSyntheticLambda0(this, resourceApi);
        return new CordovaPluginPathHandler(pathHandler);
    }

    /* synthetic */ WebResourceResponse lambda$getPathHandler$0$org-apache-cordova-file-FileUtils(CordovaResourceApi resourceApi, String path) {
        String path2;
        String fileTarget;
        InputStream io;
        String mimeType;
        String path3 = path;
        String targetFileSystem = null;
        if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("persistent"))) {
            targetFileSystem = "persistent";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("temporary"))) {
            targetFileSystem = "temporary";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("files"))) {
            targetFileSystem = "files";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("documents"))) {
            targetFileSystem = "documents";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("cache"))) {
            targetFileSystem = "cache";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("root"))) {
            targetFileSystem = "root";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("files-external"))) {
            targetFileSystem = "files-external";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("sdcard"))) {
            targetFileSystem = "sdcard";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("cache-external"))) {
            targetFileSystem = "cache-external";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("assets"))) {
            targetFileSystem = "assets";
        } else if (path3.startsWith(LocalFilesystemURL.fsNameToCdvKeyword("content"))) {
            targetFileSystem = "content";
        }
        boolean isAssetsFS = "assets".equals(targetFileSystem);
        if (targetFileSystem != null) {
            Iterator it = this.filesystems.iterator();
            while (it.hasNext()) {
                Filesystem fileSystem = (Filesystem) it.next();
                if (fileSystem.name.equals(targetFileSystem)) {
                    if (!"content".equals(targetFileSystem)) {
                        path2 = path3;
                    } else {
                        String[] pathParts = path3.split("/");
                        String path4 = "";
                        for (String part : pathParts) {
                            if ("".equals(path4)) {
                                path4 = Uri.encode(part);
                            } else {
                                path4 = path4 + "/" + Uri.encode(part);
                            }
                        }
                        path2 = path4;
                    }
                    String fileSystemNativeUri = fileSystem.rootUri.toString().replace("file://", "");
                    String fileTarget2 = path2.replace(LocalFilesystemURL.fsNameToCdvKeyword(targetFileSystem) + "/", fileSystemNativeUri);
                    if (!isAssetsFS) {
                        fileTarget = fileTarget2;
                    } else {
                        fileTarget = fileTarget2.replace("/android_asset/", "");
                    }
                    Uri fileUri = Uri.parse(fileTarget);
                    if (isAssetsFS) {
                        try {
                            io = this.webView.getContext().getAssets().open(fileTarget);
                            mimeType = getMimeType(fileUri);
                        } catch (IOException e) {
                            e = e;
                            Log.e("FileUtils", e.getMessage());
                            path3 = path2;
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            Log.e("FileUtils", e.getMessage());
                            path3 = path2;
                        }
                    } else {
                        if (fileUri.getScheme() == null) {
                            fileUri = Uri.parse(fileSystem.rootUri.getScheme() + "://" + fileUri.getPath());
                        }
                        try {
                            CordovaResourceApi.OpenForReadResult resource = resourceApi.openForRead(fileUri);
                            io = resource.inputStream;
                            String mimeType2 = resource.mimeType;
                            mimeType = mimeType2;
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            Log.e("FileUtils", e.getMessage());
                            path3 = path2;
                        } catch (IOException e4) {
                            e = e4;
                            Log.e("FileUtils", e.getMessage());
                            path3 = path2;
                        }
                    }
                    return new WebResourceResponse(mimeType, (String) null, io);
                }
            }
            return null;
        }
        return null;
    }
}

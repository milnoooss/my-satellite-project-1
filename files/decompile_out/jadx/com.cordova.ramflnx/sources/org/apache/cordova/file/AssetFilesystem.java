package org.apache.cordova.file;

import android.content.res.AssetManager;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaResourceApi;
import org.apache.cordova.LOG;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes6.dex */
public class AssetFilesystem extends Filesystem {
    private static final String LOG_TAG = "AssetFilesystem";
    private static Map lengthCache;
    private static Map listCache;
    private static boolean listCacheFromFile;
    private static Object listCacheLock = new Object();
    private final AssetManager assetManager;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0060 A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:11:0x002a, B:12:0x005c, B:14:0x0060, B:19:0x002f, B:20:0x0035, B:26:0x0071, B:23:0x007f, B:29:0x0076, B:41:0x003e, B:44:0x0043, B:34:0x0050, B:37:0x0055, B:45:0x0080, B:8:0x0008, B:31:0x004b), top: B:3:0x0003, inners: #1, #2, #3, #4, #5, #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void lazyInitCaches() {
        /*
            r6 = this;
            java.lang.Object r0 = org.apache.cordova.file.AssetFilesystem.listCacheLock
            monitor-enter(r0)
            java.util.Map r1 = org.apache.cordova.file.AssetFilesystem.listCache     // Catch: java.lang.Throwable -> L82
            if (r1 != 0) goto L80
            r1 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            android.content.res.AssetManager r3 = r6.assetManager     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            java.lang.String r4 = "cdvasset.manifest"
            java.io.InputStream r3 = r3.open(r4)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            r1 = r2
            java.lang.Object r2 = r1.readObject()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            org.apache.cordova.file.AssetFilesystem.listCache = r2     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            java.lang.Object r2 = r1.readObject()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            org.apache.cordova.file.AssetFilesystem.lengthCache = r2     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            r2 = 1
            org.apache.cordova.file.AssetFilesystem.listCacheFromFile = r2     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.lang.ClassNotFoundException -> L4a
            r1.close()     // Catch: java.io.IOException -> L2e java.lang.Throwable -> L82
        L2d:
            goto L5c
        L2e:
            r2 = move-exception
            java.lang.String r3 = "AssetFilesystem"
            java.lang.String r4 = r2.getLocalizedMessage()     // Catch: java.lang.Throwable -> L82
        L35:
            org.apache.cordova.LOG.d(r3, r4)     // Catch: java.lang.Throwable -> L82
            goto L2d
        L39:
            r2 = move-exception
            goto L6f
        L3b:
            r2 = move-exception
            if (r1 == 0) goto L5c
            r1.close()     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L82
            goto L2d
        L42:
            r2 = move-exception
            java.lang.String r3 = "AssetFilesystem"
            java.lang.String r4 = r2.getLocalizedMessage()     // Catch: java.lang.Throwable -> L82
            goto L35
        L4a:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L5c
            r1.close()     // Catch: java.io.IOException -> L54 java.lang.Throwable -> L82
            goto L2d
        L54:
            r2 = move-exception
            java.lang.String r3 = "AssetFilesystem"
            java.lang.String r4 = r2.getLocalizedMessage()     // Catch: java.lang.Throwable -> L82
            goto L35
        L5c:
            java.util.Map r2 = org.apache.cordova.file.AssetFilesystem.listCache     // Catch: java.lang.Throwable -> L82
            if (r2 != 0) goto L80
            java.lang.String r2 = "AssetFilesystem"
            java.lang.String r3 = "Asset manifest not found. Recursive copies and directory listing will be slow."
            org.apache.cordova.LOG.w(r2, r3)     // Catch: java.lang.Throwable -> L82
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L82
            r2.<init>()     // Catch: java.lang.Throwable -> L82
            org.apache.cordova.file.AssetFilesystem.listCache = r2     // Catch: java.lang.Throwable -> L82
            goto L80
        L6f:
            if (r1 == 0) goto L7f
            r1.close()     // Catch: java.io.IOException -> L75 java.lang.Throwable -> L82
            goto L7f
        L75:
            r3 = move-exception
            java.lang.String r4 = "AssetFilesystem"
            java.lang.String r5 = r3.getLocalizedMessage()     // Catch: java.lang.Throwable -> L82
            org.apache.cordova.LOG.d(r4, r5)     // Catch: java.lang.Throwable -> L82
        L7f:
            throw r2     // Catch: java.lang.Throwable -> L82
        L80:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L82
            return
        L82:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L82
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.file.AssetFilesystem.lazyInitCaches():void");
    }

    private String[] listAssets(String assetPath) throws IOException {
        if (assetPath.startsWith("/")) {
            assetPath = assetPath.substring(1);
        }
        if (assetPath.endsWith("/")) {
            assetPath = assetPath.substring(0, assetPath.length() - 1);
        }
        lazyInitCaches();
        String[] ret = (String[]) listCache.get(assetPath);
        if (ret == null) {
            if (listCacheFromFile) {
                return new String[0];
            }
            String[] ret2 = this.assetManager.list(assetPath);
            listCache.put(assetPath, ret2);
            return ret2;
        }
        return ret;
    }

    private long getAssetSize(String assetPath) throws FileNotFoundException {
        if (assetPath.startsWith("/")) {
            assetPath = assetPath.substring(1);
        }
        lazyInitCaches();
        if (lengthCache != null) {
            Long ret = (Long) lengthCache.get(assetPath);
            if (ret == null) {
                throw new FileNotFoundException("Asset not found: " + assetPath);
            }
            return ret.longValue();
        }
        CordovaResourceApi.OpenForReadResult offr = null;
        try {
            try {
                offr = this.resourceApi.openForRead(nativeUriForFullPath(assetPath));
                long length = offr.length;
                if (length < 0) {
                    length = offr.inputStream.available();
                }
                return length;
            } catch (IOException e) {
                FileNotFoundException fnfe = new FileNotFoundException("File not found: " + assetPath);
                fnfe.initCause(e);
                throw fnfe;
            }
        } finally {
            if (offr != null) {
                try {
                    offr.inputStream.close();
                } catch (IOException e2) {
                    LOG.d("AssetFilesystem", e2.getLocalizedMessage());
                }
            }
        }
    }

    public AssetFilesystem(AssetManager assetManager, CordovaResourceApi resourceApi, CordovaPreferences preferences) {
        super(Uri.parse("file:///android_asset/"), "assets", resourceApi, preferences);
        this.assetManager = assetManager;
    }

    public Uri toNativeUri(LocalFilesystemURL inputURL) {
        return nativeUriForFullPath(inputURL.path);
    }

    public LocalFilesystemURL toLocalUri(Uri inputURL) {
        if (!"file".equals(inputURL.getScheme())) {
            return null;
        }
        File f = new File(inputURL.getPath());
        Uri resolvedUri = Uri.fromFile(f);
        String rootUriNoTrailingSlash = this.rootUri.getEncodedPath();
        String rootUriNoTrailingSlash2 = rootUriNoTrailingSlash.substring(0, rootUriNoTrailingSlash.length() - 1);
        if (!resolvedUri.getEncodedPath().startsWith(rootUriNoTrailingSlash2)) {
            return null;
        }
        String subPath = resolvedUri.getEncodedPath().substring(rootUriNoTrailingSlash2.length());
        if (!subPath.isEmpty()) {
            subPath = subPath.substring(1);
        }
        Uri.Builder b = createLocalUriBuilder();
        if (!subPath.isEmpty()) {
            b.appendEncodedPath(subPath);
        }
        if (isDirectory(subPath) || inputURL.getPath().endsWith("/")) {
            b.appendEncodedPath("");
        }
        return LocalFilesystemURL.parse(b.build());
    }

    private boolean isDirectory(String assetPath) {
        try {
            return listAssets(assetPath).length != 0;
        } catch (IOException e) {
            return false;
        }
    }

    public LocalFilesystemURL[] listChildren(LocalFilesystemURL inputURL) throws FileNotFoundException {
        String pathNoSlashes = inputURL.path.substring(1);
        if (pathNoSlashes.endsWith("/")) {
            pathNoSlashes = pathNoSlashes.substring(0, pathNoSlashes.length() - 1);
        }
        try {
            String[] files = listAssets(pathNoSlashes);
            LocalFilesystemURL[] entries = new LocalFilesystemURL[files.length];
            for (int i = 0; i < files.length; i++) {
                entries[i] = localUrlforFullPath(new File(inputURL.path, files[i]).getPath());
            }
            return entries;
        } catch (IOException e) {
            FileNotFoundException fnfe = new FileNotFoundException();
            fnfe.initCause(e);
            throw fnfe;
        }
    }

    public JSONObject getFileForLocalURL(LocalFilesystemURL inputURL, String path, JSONObject options, boolean directory) throws FileExistsException, IOException, TypeMismatchException, EncodingException, JSONException {
        LocalFilesystemURL requestedURL;
        if (options != null && options.optBoolean("create")) {
            throw new UnsupportedOperationException("Assets are read-only");
        }
        if (directory && !path.endsWith("/")) {
            path = path + "/";
        }
        if (!path.startsWith("/")) {
            requestedURL = localUrlforFullPath(normalizePath(inputURL.path + "/" + path));
        } else {
            requestedURL = localUrlforFullPath(normalizePath(path));
        }
        getFileMetadataForLocalURL(requestedURL);
        boolean isDir = isDirectory(requestedURL.path);
        if (directory && !isDir) {
            throw new TypeMismatchException("path doesn't exist or is file");
        }
        if (!directory && isDir) {
            throw new TypeMismatchException("path doesn't exist or is directory");
        }
        return makeEntryForURL(requestedURL);
    }

    public JSONObject getFileMetadataForLocalURL(LocalFilesystemURL inputURL) throws FileNotFoundException {
        JSONObject metadata = new JSONObject();
        long size = inputURL.isDirectory ? 0L : getAssetSize(inputURL.path);
        try {
            metadata.put("size", size);
            metadata.put("type", inputURL.isDirectory ? "text/directory" : this.resourceApi.getMimeType(toNativeUri(inputURL)));
            metadata.put("name", new File(inputURL.path).getName());
            metadata.put("fullPath", inputURL.path);
            metadata.put("lastModifiedDate", 0);
            return metadata;
        } catch (JSONException e) {
            return null;
        }
    }

    public boolean canRemoveFileAtLocalURL(LocalFilesystemURL inputURL) {
        return false;
    }

    long writeToFileAtURL(LocalFilesystemURL inputURL, String data, int offset, boolean isBinary) throws NoModificationAllowedException, IOException {
        throw new NoModificationAllowedException("Assets are read-only");
    }

    long truncateFileAtURL(LocalFilesystemURL inputURL, long size) throws IOException, NoModificationAllowedException {
        throw new NoModificationAllowedException("Assets are read-only");
    }

    String filesystemPathForURL(LocalFilesystemURL url) {
        return new File(this.rootUri.getPath(), url.path).toString();
    }

    LocalFilesystemURL URLforFilesystemPath(String path) {
        return null;
    }

    boolean removeFileAtLocalURL(LocalFilesystemURL inputURL) throws InvalidModificationException, NoModificationAllowedException {
        throw new NoModificationAllowedException("Assets are read-only");
    }

    boolean recursiveRemoveFileAtLocalURL(LocalFilesystemURL inputURL) throws NoModificationAllowedException {
        throw new NoModificationAllowedException("Assets are read-only");
    }
}

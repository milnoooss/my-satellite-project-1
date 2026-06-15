package org.apache.cordova.file;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaResourceApi;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes6.dex */
public class ContentFilesystem extends Filesystem {
    private final Context context;

    public ContentFilesystem(Context context, CordovaResourceApi resourceApi, CordovaPreferences preferences) {
        super(Uri.parse("content://"), "content", resourceApi, preferences);
        this.context = context;
    }

    public Uri toNativeUri(LocalFilesystemURL inputURL) {
        String encodedPath = inputURL.uri.getEncodedPath();
        String authorityAndPath = encodedPath.substring(encodedPath.indexOf(this.name) + 1 + this.name.length() + 2);
        if (authorityAndPath.length() < 2) {
            return null;
        }
        String ret = "content://" + authorityAndPath;
        String query = inputURL.uri.getEncodedQuery();
        if (query != null) {
            ret = ret + '?' + query;
        }
        String frag = inputURL.uri.getEncodedFragment();
        if (frag != null) {
            ret = ret + '#' + frag;
        }
        return Uri.parse(ret);
    }

    public LocalFilesystemURL toLocalUri(Uri inputURL) {
        if (!"content".equals(inputURL.getScheme())) {
            return null;
        }
        String subPath = inputURL.getEncodedPath();
        if (subPath.length() > 0) {
            subPath = subPath.substring(1);
        }
        Uri.Builder b = createLocalUriBuilder().appendPath(inputURL.getAuthority());
        if (subPath.length() > 0) {
            b.appendEncodedPath(subPath);
        }
        Uri localUri = b.encodedQuery(inputURL.getEncodedQuery()).encodedFragment(inputURL.getEncodedFragment()).build();
        return LocalFilesystemURL.parse(localUri);
    }

    public JSONObject getFileForLocalURL(LocalFilesystemURL inputURL, String fileName, JSONObject options, boolean directory) throws IOException, TypeMismatchException, JSONException {
        throw new UnsupportedOperationException("getFile() not supported for content:. Use resolveLocalFileSystemURL instead.");
    }

    public boolean removeFileAtLocalURL(LocalFilesystemURL inputURL) throws NoModificationAllowedException {
        Uri contentUri = toNativeUri(inputURL);
        try {
            this.context.getContentResolver().delete(contentUri, (String) null, (String[]) null);
            return true;
        } catch (UnsupportedOperationException e) {
            NoModificationAllowedException nmae = new NoModificationAllowedException("Deleting not supported for content uri: " + contentUri);
            nmae.initCause(e);
            throw nmae;
        }
    }

    public boolean recursiveRemoveFileAtLocalURL(LocalFilesystemURL inputURL) throws NoModificationAllowedException {
        throw new NoModificationAllowedException("Cannot remove content url");
    }

    public LocalFilesystemURL[] listChildren(LocalFilesystemURL inputURL) throws FileNotFoundException {
        throw new UnsupportedOperationException("readEntriesAtLocalURL() not supported for content:. Use resolveLocalFileSystemURL instead.");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0031 A[Catch: all -> 0x0066, IOException -> 0x0068, TRY_LEAVE, TryCatch #1 {IOException -> 0x0068, blocks: (B:17:0x0014, B:19:0x001a, B:21:0x0020, B:22:0x0025, B:24:0x002b, B:4:0x0031), top: B:16:0x0014, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject getFileMetadataForLocalURL(org.apache.cordova.file.LocalFilesystemURL r12) throws java.io.FileNotFoundException {
        /*
            r11 = this;
            r0 = -1
            r2 = 0
            android.net.Uri r4 = r11.toNativeUri(r12)
            org.apache.cordova.CordovaResourceApi r5 = r11.resourceApi
            java.lang.String r5 = r5.getMimeType(r4)
            android.database.Cursor r6 = r11.openCursorForURL(r4)
            if (r6 == 0) goto L31
            boolean r7 = r6.moveToFirst()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            if (r7 == 0) goto L31
            java.lang.Long r7 = r11.resourceSizeForCursor(r6)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            if (r7 == 0) goto L25
            long r8 = r7.longValue()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            r0 = r8
        L25:
            java.lang.Long r8 = r11.lastModifiedDateForCursor(r6)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            if (r8 == 0) goto L30
            long r9 = r8.longValue()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            r2 = r9
        L30:
            goto L3a
        L31:
            org.apache.cordova.CordovaResourceApi r7 = r11.resourceApi     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            org.apache.cordova.CordovaResourceApi$OpenForReadResult r7 = r7.openForRead(r4)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            long r8 = r7.length     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            r0 = r8
        L3a:
            if (r6 == 0) goto L3f
            r6.close()
        L3f:
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r8 = "size"
            r7.put(r8, r0)     // Catch: org.json.JSONException -> L63
            java.lang.String r8 = "type"
            r7.put(r8, r5)     // Catch: org.json.JSONException -> L63
            java.lang.String r8 = "name"
            java.lang.String r9 = r11.name     // Catch: org.json.JSONException -> L63
            r7.put(r8, r9)     // Catch: org.json.JSONException -> L63
            java.lang.String r8 = "fullPath"
            java.lang.String r9 = r12.path     // Catch: org.json.JSONException -> L63
            r7.put(r8, r9)     // Catch: org.json.JSONException -> L63
            java.lang.String r8 = "lastModifiedDate"
            r7.put(r8, r2)     // Catch: org.json.JSONException -> L63
            return r7
        L63:
            r8 = move-exception
            r9 = 0
            return r9
        L66:
            r7 = move-exception
            goto L73
        L68:
            r7 = move-exception
            java.io.FileNotFoundException r8 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L66
            r8.<init>()     // Catch: java.lang.Throwable -> L66
            r8.initCause(r7)     // Catch: java.lang.Throwable -> L66
            throw r8     // Catch: java.lang.Throwable -> L66
        L73:
            if (r6 == 0) goto L78
            r6.close()
        L78:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.file.ContentFilesystem.getFileMetadataForLocalURL(org.apache.cordova.file.LocalFilesystemURL):org.json.JSONObject");
    }

    public long writeToFileAtURL(LocalFilesystemURL inputURL, String data, int offset, boolean isBinary) throws NoModificationAllowedException {
        throw new NoModificationAllowedException("Couldn't write to file given its content URI");
    }

    public long truncateFileAtURL(LocalFilesystemURL inputURL, long size) throws NoModificationAllowedException {
        throw new NoModificationAllowedException("Couldn't truncate file given its content URI");
    }

    protected Cursor openCursorForURL(Uri nativeUri) {
        ContentResolver contentResolver = this.context.getContentResolver();
        try {
            return contentResolver.query(nativeUri, (String[]) null, (String) null, (String[]) null, (String) null);
        } catch (UnsupportedOperationException e) {
            return null;
        }
    }

    private Long resourceSizeForCursor(Cursor cursor) {
        String sizeStr;
        int columnIndex = cursor.getColumnIndex("_size");
        if (columnIndex != -1 && (sizeStr = cursor.getString(columnIndex)) != null) {
            return Long.valueOf(Long.parseLong(sizeStr));
        }
        return null;
    }

    protected Long lastModifiedDateForCursor(Cursor cursor) {
        String dateStr;
        int columnIndex = cursor.getColumnIndex("date_modified");
        if (columnIndex == -1) {
            columnIndex = cursor.getColumnIndex("last_modified");
        }
        if (columnIndex != -1 && (dateStr = cursor.getString(columnIndex)) != null) {
            return Long.valueOf(Long.parseLong(dateStr));
        }
        return null;
    }

    public String filesystemPathForURL(LocalFilesystemURL url) {
        File f = this.resourceApi.mapUriToFile(toNativeUri(url));
        if (f == null) {
            return null;
        }
        return f.getAbsolutePath();
    }

    public LocalFilesystemURL URLforFilesystemPath(String path) {
        return null;
    }

    public boolean canRemoveFileAtLocalURL(LocalFilesystemURL inputURL) {
        return true;
    }
}

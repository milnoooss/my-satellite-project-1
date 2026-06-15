package org.apache.cordova.file;

import android.net.Uri;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes6.dex */
public class LocalFilesystemURL {
    public static final String CDVFILE_KEYWORD = "__cdvfile_";
    public static final String FILESYSTEM_PROTOCOL = "cdvfile";
    public final String fsName;
    public final boolean isDirectory;
    public final String path;
    public final Uri uri;

    private LocalFilesystemURL(Uri uri, String fsName, String fsPath, boolean isDirectory) {
        this.uri = uri;
        this.fsName = fsName;
        this.path = fsPath;
        this.isDirectory = isDirectory;
    }

    public static LocalFilesystemURL parse(Uri uri) {
        int firstSlashIdx;
        if (!uri.toString().contains("__cdvfile_")) {
            return null;
        }
        String path = uri.getPath();
        if (path.length() < 1 || (firstSlashIdx = path.indexOf(47, 1)) < 0) {
            return null;
        }
        String fsName = path.substring(1, firstSlashIdx).substring("__cdvfile_".length());
        String fsName2 = fsName.substring(0, fsName.length() - 2);
        String path2 = path.substring(firstSlashIdx);
        boolean isDirectory = path2.charAt(path2.length() - 1) == '/';
        return new LocalFilesystemURL(uri, fsName2, path2, isDirectory);
    }

    public static LocalFilesystemURL parse(String uri) {
        return parse(Uri.parse(uri));
    }

    public static String fsNameToCdvKeyword(String fsName) {
        return "__cdvfile_" + fsName + "__";
    }

    public String toString() {
        return this.uri.toString();
    }
}

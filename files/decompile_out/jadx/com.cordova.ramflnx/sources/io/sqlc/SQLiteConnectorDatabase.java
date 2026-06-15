package io.sqlc;

import android.util.Log;
import io.liteglue.SQLiteConnection;
import io.liteglue.SQLiteConnector;
import java.io.File;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
class SQLiteConnectorDatabase extends SQLiteAndroidDatabase {
    static SQLiteConnector connector = new SQLiteConnector();
    SQLiteConnection mydb;

    SQLiteConnectorDatabase() {
    }

    void open(File dbFile) throws Exception {
        this.mydb = connector.newSQLiteConnection(dbFile.getAbsolutePath(), 6);
    }

    void closeDatabaseNow() {
        try {
            if (this.mydb != null) {
                this.mydb.dispose();
            }
        } catch (Exception e) {
            Log.e(SQLitePlugin.class.getSimpleName(), "couldn't close database, ignoring", e);
        }
    }

    void bugWorkaround() {
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ff A[Catch: JSONException -> 0x011f, TRY_LEAVE, TryCatch #4 {JSONException -> 0x011f, blocks: (B:28:0x00ed, B:24:0x00ff), top: B:27:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void executeSqlBatch(java.lang.String[] r27, org.json.JSONArray[] r28, org.apache.cordova.CallbackContext r29) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sqlc.SQLiteConnectorDatabase.executeSqlBatch(java.lang.String[], org.json.JSONArray[], org.apache.cordova.CallbackContext):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b8, code lost:
    
        r6.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONObject executeSQLiteStatement(java.lang.String r12, org.json.JSONArray r13, org.apache.cordova.CallbackContext r14) throws org.json.JSONException, java.sql.SQLException {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sqlc.SQLiteConnectorDatabase.executeSQLiteStatement(java.lang.String, org.json.JSONArray, org.apache.cordova.CallbackContext):org.json.JSONObject");
    }
}

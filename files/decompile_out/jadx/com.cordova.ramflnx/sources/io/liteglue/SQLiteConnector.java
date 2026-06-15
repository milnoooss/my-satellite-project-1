package io.liteglue;

import java.sql.SQLException;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class SQLiteConnector implements SQLiteConnectionFactory {
    static boolean isLibLoaded = false;

    public SQLiteConnector() {
        if (!isLibLoaded) {
            System.loadLibrary("sqlc-ndk-native-driver");
            if (SQLiteNDKNativeDriver.sqlc_api_version_check(4) != 0) {
                throw new RuntimeException("native library version mismatch");
            }
            isLibLoaded = true;
        }
    }

    public SQLiteConnection newSQLiteConnection(String str, int i) throws SQLException {
        return new SQLiteGlueConnection(str, i);
    }
}

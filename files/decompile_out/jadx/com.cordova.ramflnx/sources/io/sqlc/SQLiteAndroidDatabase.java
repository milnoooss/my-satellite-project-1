package io.sqlc;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.cordova.CallbackContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
class SQLiteAndroidDatabase {
    File dbFile;
    boolean isTransactionActive = false;
    SQLiteDatabase mydb;
    private static final Pattern FIRST_WORD = Pattern.compile("^[\\s;]*([^\\s;]+)", 2);
    private static final Pattern WHERE_CLAUSE = Pattern.compile("\\s+WHERE\\s+(.+)$", 2);
    private static final Pattern UPDATE_TABLE_NAME = Pattern.compile("^\\s*UPDATE\\s+(\\S+)", 2);
    private static final Pattern DELETE_TABLE_NAME = Pattern.compile("^\\s*DELETE\\s+FROM\\s+(\\S+)", 2);
    private static final boolean isPostHoneycomb = true;

    enum QueryType {
        update,
        insert,
        delete,
        select,
        begin,
        commit,
        rollback,
        other
    }

    SQLiteAndroidDatabase() {
    }

    void open(File dbfile) throws Exception {
        if (!isPostHoneycomb) {
            Log.v("SQLiteAndroidDatabase.open", "INTERNAL PLUGIN ERROR: deprecated android.os.Build.VERSION not supported: " + Build.VERSION.SDK_INT);
            throw new RuntimeException("INTERNAL PLUGIN ERROR: deprecated android.os.Build.VERSION not supported: " + Build.VERSION.SDK_INT);
        }
        this.dbFile = dbfile;
        this.mydb = SQLiteDatabase.openOrCreateDatabase(dbfile, (SQLiteDatabase.CursorFactory) null);
    }

    void closeDatabaseNow() {
        if (this.mydb != null) {
            if (this.isTransactionActive) {
                try {
                    this.mydb.endTransaction();
                } catch (Exception ex) {
                    Log.v("closeDatabaseNow", "INTERNAL PLUGIN ERROR IGNORED: Not able to end active transaction before closing database: " + ex.getMessage());
                    ex.printStackTrace();
                }
                this.isTransactionActive = false;
            }
            this.mydb.close();
            this.mydb = null;
        }
    }

    void bugWorkaround() throws Exception {
        closeDatabaseNow();
        open(this.dbFile);
    }

    void executeSqlBatch(String[] queryarr, JSONArray[] jsonparamsArr, CallbackContext cbc) {
        if (this.mydb == null) {
            cbc.error("INTERNAL PLUGIN ERROR: database not open");
            return;
        }
        int len = queryarr.length;
        JSONArray batchResults = new JSONArray();
        for (int i = 0; i < len; i++) {
            executeSqlBatchStatement(queryarr[i], jsonparamsArr[i], batchResults);
        }
        cbc.success(batchResults);
    }

    /* JADX WARN: Not initialized variable reg: 26, insn: 0x023f: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r26 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('code' int)]), block:B:145:0x0239 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0323 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0414 A[Catch: JSONException -> 0x0436, TRY_LEAVE, TryCatch #10 {JSONException -> 0x0436, blocks: (B:61:0x040b, B:54:0x0414), top: B:52:0x03fa }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e7  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void executeSqlBatchStatement(java.lang.String r28, org.json.JSONArray r29, org.json.JSONArray r30) {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sqlc.SQLiteAndroidDatabase.executeSqlBatchStatement(java.lang.String, org.json.JSONArray, org.json.JSONArray):void");
    }

    private final int countRowsAffectedCompat(QueryType queryType, String query, JSONArray json_params, SQLiteDatabase mydb) throws JSONException {
        Matcher whereMatcher = WHERE_CLAUSE.matcher(query);
        String where = "";
        for (int pos = 0; whereMatcher.find(pos); pos = whereMatcher.start(1)) {
            where = " WHERE " + whereMatcher.group(1);
        }
        int numQuestionMarks = 0;
        for (int j = 0; j < where.length(); j++) {
            if (where.charAt(j) == '?') {
                numQuestionMarks++;
            }
        }
        JSONArray subParams = null;
        if (json_params != null) {
            subParams = new JSONArray();
            int startPos = json_params.length() - numQuestionMarks;
            for (int j2 = startPos; j2 < json_params.length(); j2++) {
                subParams.put(j2 - startPos, json_params.get(j2));
            }
        }
        if (queryType == QueryType.update) {
            Matcher tableMatcher = UPDATE_TABLE_NAME.matcher(query);
            if (tableMatcher.find()) {
                String table = tableMatcher.group(1);
                try {
                    SQLiteStatement statement = mydb.compileStatement("SELECT count(*) FROM " + table + where);
                    if (subParams != null) {
                        bindArgsToStatement(statement, subParams);
                    }
                    return (int) statement.simpleQueryForLong();
                } catch (Exception e) {
                    Log.e(SQLiteAndroidDatabase.class.getSimpleName(), "uncaught", e);
                    return 0;
                }
            }
            return 0;
        }
        Matcher tableMatcher2 = DELETE_TABLE_NAME.matcher(query);
        if (tableMatcher2.find()) {
            String table2 = tableMatcher2.group(1);
            try {
                SQLiteStatement statement2 = mydb.compileStatement("SELECT count(*) FROM " + table2 + where);
                bindArgsToStatement(statement2, subParams);
                return (int) statement2.simpleQueryForLong();
            } catch (Exception e2) {
                Log.e(SQLiteAndroidDatabase.class.getSimpleName(), "uncaught", e2);
                return 0;
            }
        }
        return 0;
    }

    private void bindArgsToStatement(SQLiteStatement myStatement, JSONArray sqlArgs) throws JSONException {
        for (int i = 0; i < sqlArgs.length(); i++) {
            if ((sqlArgs.get(i) instanceof Float) || (sqlArgs.get(i) instanceof Double)) {
                myStatement.bindDouble(i + 1, sqlArgs.getDouble(i));
            } else if (sqlArgs.get(i) instanceof Number) {
                myStatement.bindLong(i + 1, sqlArgs.getLong(i));
            } else if (sqlArgs.isNull(i)) {
                myStatement.bindNull(i + 1);
            } else {
                myStatement.bindString(i + 1, sqlArgs.getString(i));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bf, code lost:
    
        r0.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONObject executeSqlStatementQuery(android.database.sqlite.SQLiteDatabase r13, java.lang.String r14, org.json.JSONArray r15) throws java.lang.Exception {
        /*
            r12 = this;
            java.lang.String r0 = "INTERNAL PLUGIN ERROR: deprecated android.os.Build.VERSION not supported: "
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r2 = 0
            r3 = 0
            int r4 = r15.length()     // Catch: java.lang.Exception -> Lc8
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Exception -> Lc8
            r3 = r4
            r4 = 0
        L11:
            int r5 = r15.length()     // Catch: java.lang.Exception -> Lc8
            if (r4 >= r5) goto L2b
            boolean r5 = r15.isNull(r4)     // Catch: java.lang.Exception -> Lc8
            if (r5 == 0) goto L22
            java.lang.String r5 = ""
            r3[r4] = r5     // Catch: java.lang.Exception -> Lc8
            goto L28
        L22:
            java.lang.String r5 = r15.getString(r4)     // Catch: java.lang.Exception -> Lc8
            r3[r4] = r5     // Catch: java.lang.Exception -> Lc8
        L28:
            int r4 = r4 + 1
            goto L11
        L2b:
            android.database.Cursor r4 = r13.rawQuery(r14, r3)     // Catch: java.lang.Exception -> Lc8
            r2 = r4
            if (r2 == 0) goto Lc2
            boolean r3 = r2.moveToFirst()
            if (r3 == 0) goto Lc2
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            java.lang.String r4 = ""
            int r5 = r2.getColumnCount()
        L44:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            r7 = 0
        L4a:
            if (r7 >= r5) goto Laa
            java.lang.String r8 = r2.getColumnName(r7)     // Catch: org.json.JSONException -> Lae
            r4 = r8
            boolean r8 = io.sqlc.SQLiteAndroidDatabase.isPostHoneycomb     // Catch: org.json.JSONException -> Lae
            java.lang.String r9 = "SQLiteAndroidDatabase.executeSqlStatementQuery"
            if (r8 == 0) goto L7b
            r12.bindPostHoneycomb(r6, r4, r2, r7)     // Catch: java.lang.Exception -> L5e org.json.JSONException -> Lae
            int r7 = r7 + 1
            goto L4a
        L5e:
            r8 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> Lae
            r10.<init>()     // Catch: org.json.JSONException -> Lae
            java.lang.String r11 = "INTERNAL PLUGIN ERROR: could not bindPostHoneycomb: "
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: org.json.JSONException -> Lae
            java.lang.String r11 = r8.getMessage()     // Catch: org.json.JSONException -> Lae
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: org.json.JSONException -> Lae
            java.lang.String r10 = r10.toString()     // Catch: org.json.JSONException -> Lae
            android.util.Log.v(r9, r10)     // Catch: org.json.JSONException -> Lae
            throw r8     // Catch: org.json.JSONException -> Lae
        L7b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> Lae
            r8.<init>()     // Catch: org.json.JSONException -> Lae
            java.lang.StringBuilder r8 = r8.append(r0)     // Catch: org.json.JSONException -> Lae
            int r10 = android.os.Build.VERSION.SDK_INT     // Catch: org.json.JSONException -> Lae
            java.lang.StringBuilder r8 = r8.append(r10)     // Catch: org.json.JSONException -> Lae
            java.lang.String r8 = r8.toString()     // Catch: org.json.JSONException -> Lae
            android.util.Log.v(r9, r8)     // Catch: org.json.JSONException -> Lae
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: org.json.JSONException -> Lae
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> Lae
            r9.<init>()     // Catch: org.json.JSONException -> Lae
            java.lang.StringBuilder r9 = r9.append(r0)     // Catch: org.json.JSONException -> Lae
            int r10 = android.os.Build.VERSION.SDK_INT     // Catch: org.json.JSONException -> Lae
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: org.json.JSONException -> Lae
            java.lang.String r9 = r9.toString()     // Catch: org.json.JSONException -> Lae
            r8.<init>(r9)     // Catch: org.json.JSONException -> Lae
            throw r8     // Catch: org.json.JSONException -> Lae
        Laa:
            r3.put(r6)     // Catch: org.json.JSONException -> Lae
            goto Lb2
        Lae:
            r7 = move-exception
            r7.printStackTrace()
        Lb2:
            boolean r6 = r2.moveToNext()
            if (r6 != 0) goto L44
            java.lang.String r0 = "rows"
            r1.put(r0, r3)     // Catch: org.json.JSONException -> Lbe
            goto Lc2
        Lbe:
            r0 = move-exception
            r0.printStackTrace()
        Lc2:
            if (r2 == 0) goto Lc7
            r2.close()
        Lc7:
            return r1
        Lc8:
            r0 = move-exception
            r0.printStackTrace()
            java.lang.String r3 = r0.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "SQLiteAndroidDatabase.executeSql[Batch](): Error="
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r3)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "executeSqlBatch"
            android.util.Log.v(r5, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sqlc.SQLiteAndroidDatabase.executeSqlStatementQuery(android.database.sqlite.SQLiteDatabase, java.lang.String, org.json.JSONArray):org.json.JSONObject");
    }

    private void bindPostHoneycomb(JSONObject row, String key, Cursor cur, int i) throws JSONException {
        int curType = cur.getType(i);
        switch (curType) {
            case 0:
                row.put(key, JSONObject.NULL);
                break;
            case 1:
                row.put(key, cur.getLong(i));
                break;
            case 2:
                row.put(key, cur.getDouble(i));
                break;
            default:
                row.put(key, cur.getString(i));
                break;
        }
    }

    static QueryType getQueryType(String query) {
        Matcher matcher = FIRST_WORD.matcher(query);
        if (matcher.find()) {
            try {
                String first = matcher.group(1);
                if (first.length() == 0) {
                    throw new RuntimeException("query not found");
                }
                return QueryType.valueOf(first.toLowerCase(Locale.ENGLISH));
            } catch (IllegalArgumentException e) {
                return QueryType.other;
            }
        }
        throw new RuntimeException("query not found");
    }
}

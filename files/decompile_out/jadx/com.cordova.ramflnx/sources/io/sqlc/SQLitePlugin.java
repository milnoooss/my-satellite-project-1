package io.sqlc;

import android.util.Log;
import java.io.File;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class SQLitePlugin extends CordovaPlugin {
    private Map dbrmap = new ConcurrentHashMap();

    private enum Action {
        echoStringValue,
        open,
        close,
        delete,
        executeSqlBatch,
        backgroundExecuteSqlBatch
    }

    static /* bridge */ /* synthetic */ Map -$$Nest$fgetdbrmap(SQLitePlugin sQLitePlugin) {
        return sQLitePlugin.dbrmap;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mcloseDatabaseNow(SQLitePlugin sQLitePlugin, String str) {
        sQLitePlugin.closeDatabaseNow(str);
    }

    static /* bridge */ /* synthetic */ boolean -$$Nest$mdeleteDatabaseNow(SQLitePlugin sQLitePlugin, String str) {
        return sQLitePlugin.deleteDatabaseNow(str);
    }

    static /* bridge */ /* synthetic */ SQLiteAndroidDatabase -$$Nest$mopenDatabase(SQLitePlugin sQLitePlugin, String str, CallbackContext callbackContext, boolean z) {
        return sQLitePlugin.openDatabase(str, callbackContext, z);
    }

    public boolean execute(String actionAsString, JSONArray args, CallbackContext cbc) {
        try {
            Action action = Action.valueOf(actionAsString);
            try {
                return executeAndPossiblyThrow(action, args, cbc);
            } catch (JSONException e) {
                Log.e(SQLitePlugin.class.getSimpleName(), "unexpected error", e);
                return false;
            }
        } catch (IllegalArgumentException e2) {
            Log.e(SQLitePlugin.class.getSimpleName(), "unexpected error", e2);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean executeAndPossiblyThrow(Action action, JSONArray args, CallbackContext cbc) throws JSONException {
        switch (action) {
            case echoStringValue:
                String echo_value = args.getJSONObject(0).getString("value");
                cbc.success(echo_value);
                return true;
            case open:
                JSONObject o = args.getJSONObject(0);
                String dbname = o.getString("name");
                startDatabase(dbname, o, cbc);
                return true;
            case close:
                String dbname2 = args.getJSONObject(0).getString("path");
                closeDatabase(dbname2, cbc);
                return true;
            case delete:
                String dbname3 = args.getJSONObject(0).getString("path");
                deleteDatabase(dbname3, cbc);
                return true;
            case executeSqlBatch:
            case backgroundExecuteSqlBatch:
                JSONObject allargs = args.getJSONObject(0);
                JSONObject dbargs = allargs.getJSONObject("dbargs");
                String dbname4 = dbargs.getString("dbname");
                JSONArray txargs = allargs.getJSONArray("executes");
                if (txargs.isNull(0)) {
                    cbc.error("INTERNAL PLUGIN ERROR: missing executes list");
                } else {
                    int len = txargs.length();
                    String[] queries = new String[len];
                    JSONArray[] jsonparams = new JSONArray[len];
                    for (int i = 0; i < len; i++) {
                        JSONObject a = txargs.getJSONObject(i);
                        queries[i] = a.getString("sql");
                        jsonparams[i] = a.getJSONArray("params");
                    }
                    DBQuery q = new DBQuery(queries, jsonparams, cbc);
                    DBRunner r = (DBRunner) this.dbrmap.get(dbname4);
                    if (r != null) {
                        try {
                            r.q.put(q);
                        } catch (Exception e) {
                            Log.e(SQLitePlugin.class.getSimpleName(), "couldn't add to queue", e);
                            cbc.error("INTERNAL PLUGIN ERROR: couldn't add to queue");
                        }
                    } else {
                        cbc.error("INTERNAL PLUGIN ERROR: database not open");
                    }
                }
                return true;
            default:
                return true;
        }
    }

    public void onDestroy() {
        while (!this.dbrmap.isEmpty()) {
            String dbname = (String) this.dbrmap.keySet().iterator().next();
            closeDatabaseNow(dbname);
            DBRunner r = (DBRunner) this.dbrmap.get(dbname);
            try {
                r.q.put(new DBQuery());
            } catch (Exception e) {
                Log.e(SQLitePlugin.class.getSimpleName(), "INTERNAL PLUGIN CLEANUP ERROR: could not stop db thread due to exception", e);
            }
            this.dbrmap.remove(dbname);
        }
    }

    private void startDatabase(String dbname, JSONObject options, CallbackContext cbc) {
        if (((DBRunner) this.dbrmap.get(dbname)) != null) {
            cbc.error("INTERNAL ERROR: database already open for db name: " + dbname);
            return;
        }
        DBRunner r = new DBRunner(dbname, options, cbc);
        this.dbrmap.put(dbname, r);
        this.cordova.getThreadPool().execute(r);
    }

    private SQLiteAndroidDatabase openDatabase(String dbname, CallbackContext cbc, boolean old_impl) throws Exception {
        try {
            File dbfile = this.cordova.getActivity().getDatabasePath(dbname);
            if (!dbfile.exists()) {
                dbfile.getParentFile().mkdirs();
            }
            Log.v("info", "Open sqlite db: " + dbfile.getAbsolutePath());
            SQLiteAndroidDatabase mydb = old_impl ? new SQLiteAndroidDatabase() : new SQLiteConnectorDatabase();
            mydb.open(dbfile);
            if (cbc != null) {
                cbc.success();
            }
            return mydb;
        } catch (Exception e) {
            if (cbc != null) {
                cbc.error("can't open database " + e);
            }
            throw e;
        }
    }

    private void closeDatabase(String dbname, CallbackContext cbc) {
        DBRunner r = (DBRunner) this.dbrmap.get(dbname);
        if (r != null) {
            try {
                r.q.put(new DBQuery(false, cbc));
                return;
            } catch (Exception e) {
                if (cbc != null) {
                    cbc.error("couldn't close database" + e);
                }
                Log.e(SQLitePlugin.class.getSimpleName(), "couldn't close database", e);
                return;
            }
        }
        if (cbc != null) {
            cbc.success();
        }
    }

    private void closeDatabaseNow(String dbname) {
        SQLiteAndroidDatabase mydb;
        DBRunner r = (DBRunner) this.dbrmap.get(dbname);
        if (r != null && (mydb = r.mydb) != null) {
            mydb.closeDatabaseNow();
        }
    }

    private void deleteDatabase(String dbname, CallbackContext cbc) {
        DBRunner r = (DBRunner) this.dbrmap.get(dbname);
        if (r != null) {
            try {
                r.q.put(new DBQuery(true, cbc));
                return;
            } catch (Exception e) {
                if (cbc != null) {
                    cbc.error("couldn't close database" + e);
                }
                Log.e(SQLitePlugin.class.getSimpleName(), "couldn't close database", e);
                return;
            }
        }
        boolean deleteResult = deleteDatabaseNow(dbname);
        if (deleteResult) {
            cbc.success();
        } else {
            cbc.error("couldn't delete database");
        }
    }

    private boolean deleteDatabaseNow(String dbname) {
        File dbfile = this.cordova.getActivity().getDatabasePath(dbname);
        try {
            return this.cordova.getActivity().deleteDatabase(dbfile.getAbsolutePath());
        } catch (Exception e) {
            Log.e(SQLitePlugin.class.getSimpleName(), "couldn't delete database", e);
            return false;
        }
    }

    private class DBRunner implements Runnable {
        private boolean bugWorkaround;
        final String dbname;
        SQLiteAndroidDatabase mydb;
        private boolean oldImpl;
        final CallbackContext openCbc;
        final BlockingQueue q;

        DBRunner(String dbname, JSONObject options, CallbackContext cbc) {
            this.dbname = dbname;
            this.oldImpl = options.has("androidOldDatabaseImplementation");
            Log.v(SQLitePlugin.class.getSimpleName(), "Android db implementation: built-in android.database.sqlite package");
            this.bugWorkaround = this.oldImpl && options.has("androidBugWorkaround");
            if (this.bugWorkaround) {
                Log.v(SQLitePlugin.class.getSimpleName(), "Android db closing/locking workaround applied");
            }
            this.q = new LinkedBlockingQueue();
            this.openCbc = cbc;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0092 -> B:25:0x00dc). Please report as a decompilation issue!!! */
        public void run() {
            CallbackContext callbackContext = "couldn't delete database";
            try {
                this.mydb = SQLitePlugin.-$$Nest$mopenDatabase(SQLitePlugin.this, this.dbname, this.openCbc, this.oldImpl);
                DBQuery dbq = null;
                try {
                    DBQuery dBQuery = (DBQuery) this.q.take();
                    while (true) {
                        dbq = dBQuery;
                        if (dbq.stop) {
                            break;
                        }
                        this.mydb.executeSqlBatch(dbq.queries, dbq.jsonparams, dbq.cbc);
                        if (this.bugWorkaround && dbq.queries.length == 1 && dbq.queries[0] == "COMMIT") {
                            this.mydb.bugWorkaround();
                        }
                        dBQuery = (DBQuery) this.q.take();
                    }
                } catch (Exception e) {
                    Log.e(SQLitePlugin.class.getSimpleName(), "unexpected error", e);
                }
                if (dbq != null && dbq.close) {
                    try {
                        SQLitePlugin.-$$Nest$mcloseDatabaseNow(SQLitePlugin.this, this.dbname);
                        SQLitePlugin.-$$Nest$fgetdbrmap(SQLitePlugin.this).remove(this.dbname);
                        if (!dbq.delete) {
                            callbackContext = dbq.cbc;
                            callbackContext.success();
                        } else {
                            try {
                                boolean deleteResult = SQLitePlugin.-$$Nest$mdeleteDatabaseNow(SQLitePlugin.this, this.dbname);
                                if (!deleteResult) {
                                    dbq.cbc.error("couldn't delete database");
                                } else {
                                    dbq.cbc.success();
                                }
                            } catch (Exception e2) {
                                Log.e(SQLitePlugin.class.getSimpleName(), callbackContext, e2);
                                callbackContext = dbq.cbc;
                                callbackContext.error("couldn't delete database: " + e2);
                            }
                        }
                    } catch (Exception e3) {
                        Log.e(SQLitePlugin.class.getSimpleName(), "couldn't close database", e3);
                        if (dbq.cbc != null) {
                            dbq.cbc.error("couldn't close database: " + e3);
                        }
                    }
                }
            } catch (Exception e4) {
                Log.e(SQLitePlugin.class.getSimpleName(), "unexpected error, stopping db thread", e4);
                SQLitePlugin.-$$Nest$fgetdbrmap(SQLitePlugin.this).remove(this.dbname);
            }
        }
    }

    private final class DBQuery {
        final CallbackContext cbc;
        final boolean close;
        final boolean delete;
        final JSONArray[] jsonparams;
        final String[] queries;
        final boolean stop;

        DBQuery(String[] myqueries, JSONArray[] params, CallbackContext c) {
            this.stop = false;
            this.close = false;
            this.delete = false;
            this.queries = myqueries;
            this.jsonparams = params;
            this.cbc = c;
        }

        DBQuery(boolean delete, CallbackContext cbc) {
            this.stop = true;
            this.close = true;
            this.delete = delete;
            this.queries = null;
            this.jsonparams = null;
            this.cbc = cbc;
        }

        DBQuery() {
            this.stop = true;
            this.close = false;
            this.delete = false;
            this.queries = null;
            this.jsonparams = null;
            this.cbc = null;
        }
    }
}

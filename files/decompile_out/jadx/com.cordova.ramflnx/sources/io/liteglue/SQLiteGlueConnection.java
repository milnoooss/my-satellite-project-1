package io.liteglue;

import java.sql.SQLException;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class SQLiteGlueConnection implements SQLiteConnection {
    private SQLDatabaseHandle db;

    static /* synthetic */ SQLDatabaseHandle access$000(SQLiteGlueConnection sQLiteGlueConnection) {
        return sQLiteGlueConnection.db;
    }

    public SQLiteGlueConnection(String str, int i) throws SQLException {
        this.db = null;
        if (str == null) {
            throw new SQLException("null argument", "failed", 21);
        }
        SQLGDatabaseHandle sQLGDatabaseHandle = new SQLGDatabaseHandle(str, i);
        int open = sQLGDatabaseHandle.open();
        if (open != 0) {
            throw new SQLException("sqlite3_open_v2 failure: " + sQLGDatabaseHandle.getLastErrorMessage(), "failure", open);
        }
        this.db = sQLGDatabaseHandle;
    }

    public void dispose() throws SQLException {
        if (this.db == null) {
            throw new SQLException("already disposed", "failed", 21);
        }
        int close = this.db.close();
        if (close != 0) {
            throw new SQLException("sqlite3_close failure: " + this.db.getLastErrorMessage(), "failure", close);
        }
        this.db = null;
    }

    public SQLiteStatement prepareStatement(String str) throws SQLException {
        if (this.db == null) {
            throw new SQLException("already disposed", "failed", 21);
        }
        if (str == null) {
            throw new SQLException("null argument", "failed", 21);
        }
        SQLGStatement sQLGStatement = new SQLGStatement(str);
        int prepare = sQLGStatement.prepare();
        if (prepare != 0) {
            throw new SQLException("sqlite3_prepare_v2 failure: " + this.db.getLastErrorMessage(), "failure", prepare);
        }
        return sQLGStatement;
    }

    public long getLastInsertRowid() throws SQLException {
        if (this.db == null) {
            throw new SQLException("already disposed", "failed", 21);
        }
        return this.db.getLastInsertRowid();
    }

    public int getTotalChanges() throws SQLException {
        if (this.db == null) {
            throw new SQLException("already disposed", "failed", 21);
        }
        return this.db.getTotalChanges();
    }

    private class SQLGStatement implements SQLiteStatement {
        private String sql;
        private SQLStatementHandle sthandle;
        private boolean hasRow = false;
        private int columnCount = 0;

        SQLGStatement(String str) {
            this.sthandle = null;
            this.sql = null;
            this.sql = str;
            this.sthandle = SQLiteGlueConnection.access$000(SQLiteGlueConnection.this).newStatementHandle(str);
        }

        int prepare() {
            return this.sthandle.prepare();
        }

        public void bindDouble(int i, double d) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            int bindDouble = this.sthandle.bindDouble(i, d);
            if (bindDouble != 0) {
                throw new SQLException("sqlite3_bind_double failure: " + SQLiteGlueConnection.access$000(SQLiteGlueConnection.this).getLastErrorMessage(), "failure", bindDouble);
            }
        }

        public void bindInteger(int i, int i2) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            int bindInteger = this.sthandle.bindInteger(i, i2);
            if (bindInteger != 0) {
                throw new SQLException("sqlite3_bind_int failure: " + SQLiteGlueConnection.access$000(SQLiteGlueConnection.this).getLastErrorMessage(), "failure", bindInteger);
            }
        }

        public void bindLong(int i, long j) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            int bindLong = this.sthandle.bindLong(i, j);
            if (bindLong != 0) {
                throw new SQLException("sqlite3_bind_int64 (long) failure: " + SQLiteGlueConnection.access$000(SQLiteGlueConnection.this).getLastErrorMessage(), "failure", bindLong);
            }
        }

        public void bindNull(int i) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            int bindNull = this.sthandle.bindNull(i);
            if (bindNull != 0) {
                throw new SQLException("sqlite3_bind_null failure: " + SQLiteGlueConnection.access$000(SQLiteGlueConnection.this).getLastErrorMessage(), "failure", bindNull);
            }
        }

        public void bindTextNativeString(int i, String str) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (str == null) {
                throw new SQLException("null argument", "failed", 21);
            }
            int bindTextNativeString = this.sthandle.bindTextNativeString(i, str);
            if (bindTextNativeString != 0) {
                throw new SQLException("sqlite3_bind_text failure: " + SQLiteGlueConnection.access$000(SQLiteGlueConnection.this).getLastErrorMessage(), "failure", bindTextNativeString);
            }
        }

        public boolean step() throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            int step = this.sthandle.step();
            if (step == 0 || step == 100 || step == 101) {
                this.hasRow = step == 100;
                if (this.hasRow) {
                    this.columnCount = this.sthandle.getColumnCount();
                } else {
                    this.columnCount = 0;
                }
                return this.hasRow;
            }
            throw new SQLException("sqlite3_step failure: " + SQLiteGlueConnection.access$000(SQLiteGlueConnection.this).getLastErrorMessage(), "failure", step);
        }

        public int getColumnCount() throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (!this.hasRow) {
                throw new SQLException("no result available", "failed", 21);
            }
            return this.columnCount;
        }

        public String getColumnName(int i) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (!this.hasRow) {
                throw new SQLException("no result available", "failed", 21);
            }
            if (i < 0 || i >= this.columnCount) {
                throw new SQLException("no result available", "failed", 21);
            }
            return this.sthandle.getColumnName(i);
        }

        public int getColumnType(int i) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (!this.hasRow) {
                throw new SQLException("no result available", "failed", 21);
            }
            if (i < 0 || i >= this.columnCount) {
                throw new SQLException("no result available", "failed", 21);
            }
            return this.sthandle.getColumnType(i);
        }

        public double getColumnDouble(int i) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (!this.hasRow) {
                throw new SQLException("no result available", "failed", 21);
            }
            if (i < 0 || i >= this.columnCount) {
                throw new SQLException("no result available", "failed", 21);
            }
            return this.sthandle.getColumnDouble(i);
        }

        public int getColumnInteger(int i) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (!this.hasRow) {
                throw new SQLException("no result available", "failed", 21);
            }
            if (i < 0 || i >= this.columnCount) {
                throw new SQLException("no result available", "failed", 21);
            }
            return this.sthandle.getColumnInteger(i);
        }

        public long getColumnLong(int i) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (!this.hasRow) {
                throw new SQLException("no result available", "failed", 21);
            }
            if (i < 0 || i >= this.columnCount) {
                throw new SQLException("no result available", "failed", 21);
            }
            return this.sthandle.getColumnLong(i);
        }

        public String getColumnTextNativeString(int i) throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            if (!this.hasRow) {
                throw new SQLException("no result available", "failed", 21);
            }
            if (i < 0 || i >= this.columnCount) {
                throw new SQLException("no result available", "failed", 21);
            }
            return this.sthandle.getColumnTextNativeString(i);
        }

        public void dispose() throws SQLException {
            if (this.sthandle == null) {
                throw new SQLException("already disposed", "failed", 21);
            }
            this.sthandle.finish();
            this.sthandle = null;
        }
    }
}

package io.liteglue;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class SQLGDatabaseHandle implements SQLDatabaseHandle {
    String dbfilename;
    private long dbhandle = 0;
    int openflags;

    static /* synthetic */ long access$100(SQLGDatabaseHandle sQLGDatabaseHandle) {
        return sQLGDatabaseHandle.dbhandle;
    }

    public SQLGDatabaseHandle(String str, int i) {
        this.dbfilename = null;
        this.openflags = 0;
        this.dbfilename = str;
        this.openflags = i;
    }

    public int open() {
        if (this.dbfilename == null || this.dbhandle != 0) {
            return 21;
        }
        SQLiteNativeResponse sqlc_db_open = SQLiteNDKNativeDriver.sqlc_db_open(this.dbfilename, this.openflags);
        if (sqlc_db_open.getResult() != 0) {
            return -sqlc_db_open.getResult();
        }
        this.dbhandle = sqlc_db_open.getHandle();
        return 0;
    }

    public int close() {
        if (this.dbhandle == 0) {
            return 21;
        }
        return SQLiteNDKNativeDriver.sqlc_db_close(this.dbhandle);
    }

    public boolean isOpen() {
        return this.dbhandle != 0;
    }

    public SQLStatementHandle newStatementHandle(String str) {
        if (this.dbhandle == 0) {
            return null;
        }
        return new SQLGStatementHandle(this, str, null);
    }

    public long getLastInsertRowid() {
        if (this.dbhandle == 0) {
            return -1L;
        }
        return SQLiteNDKNativeDriver.sqlc_db_last_insert_rowid(this.dbhandle);
    }

    public int getTotalChanges() {
        if (this.dbhandle == 0) {
            return -1;
        }
        return SQLiteNDKNativeDriver.sqlc_db_total_changes(this.dbhandle);
    }

    public String getLastErrorMessage() {
        if (this.dbhandle == 0) {
            return null;
        }
        return SQLiteNDKNativeDriver.sqlc_db_errmsg_native(this.dbhandle);
    }

    private class SQLGStatementHandle implements SQLStatementHandle {
        String sql;
        private long sthandle;

        /* synthetic */ SQLGStatementHandle(SQLGDatabaseHandle sQLGDatabaseHandle, String str, 1 r3) {
            this(str);
        }

        private SQLGStatementHandle(String str) {
            this.sql = null;
            this.sthandle = 0L;
            this.sql = str;
        }

        public int prepare() {
            if (this.sql == null || this.sthandle != 0) {
                return 21;
            }
            SQLiteNativeResponse sqlc_db_prepare_st = SQLiteNDKNativeDriver.sqlc_db_prepare_st(SQLGDatabaseHandle.access$100(SQLGDatabaseHandle.this), this.sql);
            if (sqlc_db_prepare_st.getResult() != 0) {
                return -sqlc_db_prepare_st.getResult();
            }
            this.sthandle = sqlc_db_prepare_st.getHandle();
            return 0;
        }

        public int bindDouble(int i, double d) {
            if (this.sthandle == 0) {
                return 21;
            }
            return SQLiteNDKNativeDriver.sqlc_st_bind_double(this.sthandle, i, d);
        }

        public int bindInteger(int i, int i2) {
            if (this.sthandle == 0) {
                return 21;
            }
            return SQLiteNDKNativeDriver.sqlc_st_bind_int(this.sthandle, i, i2);
        }

        public int bindLong(int i, long j) {
            if (this.sthandle == 0) {
                return 21;
            }
            return SQLiteNDKNativeDriver.sqlc_st_bind_long(this.sthandle, i, j);
        }

        public int bindNull(int i) {
            if (this.sthandle == 0) {
                return 21;
            }
            return SQLiteNDKNativeDriver.sqlc_st_bind_null(this.sthandle, i);
        }

        public int bindTextNativeString(int i, String str) {
            if (this.sthandle == 0) {
                return 21;
            }
            return SQLiteNDKNativeDriver.sqlc_st_bind_text_native(this.sthandle, i, str);
        }

        public int step() {
            if (this.sthandle == 0) {
                return 21;
            }
            return SQLiteNDKNativeDriver.sqlc_st_step(this.sthandle);
        }

        public int getColumnCount() {
            if (this.sthandle == 0) {
                return -1;
            }
            return SQLiteNDKNativeDriver.sqlc_st_column_count(this.sthandle);
        }

        public String getColumnName(int i) {
            if (this.sthandle == 0) {
                return null;
            }
            return SQLiteNDKNativeDriver.sqlc_st_column_name(this.sthandle, i);
        }

        public int getColumnType(int i) {
            if (this.sthandle == 0) {
                return -1;
            }
            return SQLiteNDKNativeDriver.sqlc_st_column_type(this.sthandle, i);
        }

        public double getColumnDouble(int i) {
            if (this.sthandle == 0) {
                return -1.0d;
            }
            return SQLiteNDKNativeDriver.sqlc_st_column_double(this.sthandle, i);
        }

        public int getColumnInteger(int i) {
            if (this.sthandle == 0) {
                return -1;
            }
            return SQLiteNDKNativeDriver.sqlc_st_column_int(this.sthandle, i);
        }

        public long getColumnLong(int i) {
            if (this.sthandle == 0) {
                return -1L;
            }
            return SQLiteNDKNativeDriver.sqlc_st_column_long(this.sthandle, i);
        }

        public String getColumnTextNativeString(int i) {
            if (this.sthandle == 0) {
                return null;
            }
            return SQLiteNDKNativeDriver.sqlc_st_column_text_native(this.sthandle, i);
        }

        public int finish() {
            if (this.sthandle == 0) {
                return 21;
            }
            long j = this.sthandle;
            this.sql = null;
            this.sthandle = 0L;
            return SQLiteNDKNativeDriver.sqlc_st_finish(j);
        }
    }
}

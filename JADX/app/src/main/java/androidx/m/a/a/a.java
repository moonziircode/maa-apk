package androidx.m.a.a;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.util.Pair;
import androidx.m.a.f;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class a implements androidx.m.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f2738a = {BuildConfig.FLAVOR, " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f2739b = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SQLiteDatabase f2740c;

    a(SQLiteDatabase sQLiteDatabase) {
        this.f2740c = sQLiteDatabase;
    }

    @Override // androidx.m.a.b
    public f compileStatement(String str) {
        return new e(this.f2740c.compileStatement(str));
    }

    @Override // androidx.m.a.b
    public void beginTransaction() {
        this.f2740c.beginTransaction();
    }

    @Override // androidx.m.a.b
    public void endTransaction() {
        this.f2740c.endTransaction();
    }

    @Override // androidx.m.a.b
    public void setTransactionSuccessful() {
        this.f2740c.setTransactionSuccessful();
    }

    @Override // androidx.m.a.b
    public boolean inTransaction() {
        return this.f2740c.inTransaction();
    }

    @Override // androidx.m.a.b
    public Cursor query(String str) {
        return query(new androidx.m.a.a(str));
    }

    @Override // androidx.m.a.b
    public Cursor query(final androidx.m.a.e eVar) {
        return this.f2740c.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.m.a.a.a.1
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                eVar.a(new d(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, eVar.b(), f2739b, null);
    }

    @Override // androidx.m.a.b
    public void execSQL(String str) throws SQLException {
        this.f2740c.execSQL(str);
    }

    @Override // androidx.m.a.b
    public boolean isOpen() {
        return this.f2740c.isOpen();
    }

    @Override // androidx.m.a.b
    public String getPath() {
        return this.f2740c.getPath();
    }

    @Override // androidx.m.a.b
    public List<Pair<String, String>> getAttachedDbs() {
        return this.f2740c.getAttachedDbs();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2740c.close();
    }
}

package androidx.m.a.a;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes.dex */
class d implements androidx.m.a.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f2749a;

    d(SQLiteProgram sQLiteProgram) {
        this.f2749a = sQLiteProgram;
    }

    @Override // androidx.m.a.d
    public void bindNull(int i) {
        this.f2749a.bindNull(i);
    }

    @Override // androidx.m.a.d
    public void bindLong(int i, long j) {
        this.f2749a.bindLong(i, j);
    }

    @Override // androidx.m.a.d
    public void bindDouble(int i, double d2) {
        this.f2749a.bindDouble(i, d2);
    }

    @Override // androidx.m.a.d
    public void bindString(int i, String str) {
        this.f2749a.bindString(i, str);
    }

    @Override // androidx.m.a.d
    public void bindBlob(int i, byte[] bArr) {
        this.f2749a.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2749a.close();
    }
}

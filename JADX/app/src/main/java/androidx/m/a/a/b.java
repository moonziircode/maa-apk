package androidx.m.a.a;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.m.a.c;

/* JADX INFO: loaded from: classes.dex */
class b implements androidx.m.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2743a;

    b(Context context, String str, c.a aVar) {
        this.f2743a = a(context, str, aVar);
    }

    private a a(Context context, String str, c.a aVar) {
        return new a(context, str, new androidx.m.a.a.a[1], aVar);
    }

    @Override // androidx.m.a.c
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f2743a.setWriteAheadLoggingEnabled(z);
    }

    @Override // androidx.m.a.c
    public androidx.m.a.b getWritableDatabase() {
        return this.f2743a.a();
    }

    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.m.a.a.a[] f2744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c.a f2745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2746c;

        a(Context context, String str, final androidx.m.a.a.a[] aVarArr, final c.a aVar) {
            super(context, str, null, aVar.f2751a, new DatabaseErrorHandler() { // from class: androidx.m.a.a.b.a.1
                @Override // android.database.DatabaseErrorHandler
                public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    androidx.m.a.a.a aVar2 = aVarArr[0];
                    if (aVar2 != null) {
                        aVar.d(aVar2);
                    }
                }
            });
            this.f2745b = aVar;
            this.f2744a = aVarArr;
        }

        synchronized androidx.m.a.b a() {
            this.f2746c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.f2746c) {
                close();
                return a();
            }
            return a(writableDatabase);
        }

        androidx.m.a.a.a a(SQLiteDatabase sQLiteDatabase) {
            if (this.f2744a[0] == null) {
                this.f2744a[0] = new androidx.m.a.a.a(sQLiteDatabase);
            }
            return this.f2744a[0];
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f2745b.b(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f2746c = true;
            this.f2745b.a(a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f2745b.a(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f2746c = true;
            this.f2745b.b(a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f2746c) {
                return;
            }
            this.f2745b.c(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f2744a[0] = null;
        }
    }
}

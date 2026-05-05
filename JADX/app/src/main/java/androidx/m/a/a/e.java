package androidx.m.a.a;

import android.database.sqlite.SQLiteStatement;
import androidx.m.a.f;

/* JADX INFO: loaded from: classes.dex */
class e extends d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteStatement f2750a;

    e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f2750a = sQLiteStatement;
    }

    @Override // androidx.m.a.f
    public int executeUpdateDelete() {
        return this.f2750a.executeUpdateDelete();
    }

    @Override // androidx.m.a.f
    public long executeInsert() {
        return this.f2750a.executeInsert();
    }
}

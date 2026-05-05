package androidx.k;

import android.database.Cursor;
import androidx.m.a.c;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h extends c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.k.a f2593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f2594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2595d;
    private final String e;

    public h(androidx.k.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f2596a);
        this.f2593b = aVar;
        this.f2594c = aVar2;
        this.f2595d = str;
        this.e = str2;
    }

    @Override // androidx.m.a.c.a
    public void a(androidx.m.a.b bVar) {
        super.a(bVar);
    }

    @Override // androidx.m.a.c.a
    public void b(androidx.m.a.b bVar) {
        f(bVar);
        this.f2594c.b(bVar);
        this.f2594c.d(bVar);
    }

    @Override // androidx.m.a.c.a
    public void a(androidx.m.a.b bVar, int i, int i2) {
        boolean z;
        List<androidx.k.a.a> listA;
        androidx.k.a aVar = this.f2593b;
        if (aVar == null || (listA = aVar.f2545d.a(i, i2)) == null) {
            z = false;
        } else {
            Iterator<androidx.k.a.a> it = listA.iterator();
            while (it.hasNext()) {
                it.next().a(bVar);
            }
            this.f2594c.e(bVar);
            f(bVar);
            z = true;
        }
        if (z) {
            return;
        }
        androidx.k.a aVar2 = this.f2593b;
        if (aVar2 != null && !aVar2.a(i)) {
            this.f2594c.a(bVar);
            this.f2594c.b(bVar);
            return;
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    @Override // androidx.m.a.c.a
    public void b(androidx.m.a.b bVar, int i, int i2) {
        a(bVar, i, i2);
    }

    @Override // androidx.m.a.c.a
    public void c(androidx.m.a.b bVar) {
        super.c(bVar);
        e(bVar);
        this.f2594c.c(bVar);
        this.f2593b = null;
    }

    private void e(androidx.m.a.b bVar) {
        if (h(bVar)) {
            Cursor cursorQuery = bVar.query(new androidx.m.a.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
            } finally {
                cursorQuery.close();
            }
        }
        if (!this.f2595d.equals(string) && !this.e.equals(string)) {
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
        }
    }

    private void f(androidx.m.a.b bVar) {
        g(bVar);
        bVar.execSQL(g.a(this.f2595d));
    }

    private void g(androidx.m.a.b bVar) {
        bVar.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean h(androidx.m.a.b bVar) {
        Cursor cursorQuery = bVar.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (cursorQuery.moveToFirst()) {
                if (cursorQuery.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorQuery.close();
        }
    }

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2596a;

        protected abstract void a(androidx.m.a.b bVar);

        protected abstract void b(androidx.m.a.b bVar);

        protected abstract void c(androidx.m.a.b bVar);

        protected abstract void d(androidx.m.a.b bVar);

        protected abstract void e(androidx.m.a.b bVar);

        public a(int i) {
            this.f2596a = i;
        }
    }
}

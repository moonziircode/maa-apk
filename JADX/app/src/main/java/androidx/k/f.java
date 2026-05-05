package androidx.k;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.m.a.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile androidx.m.a.b f2580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<b> f2582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f2583d;
    private androidx.m.a.c e;
    private boolean g;
    private final ReentrantLock h = new ReentrantLock();
    private final androidx.k.d f = c();

    public static abstract class b {
        public void a(androidx.m.a.b bVar) {
        }

        public void b(androidx.m.a.b bVar) {
        }
    }

    protected abstract androidx.m.a.c b(androidx.k.a aVar);

    protected abstract androidx.k.d c();

    Lock a() {
        return this.h;
    }

    public void a(androidx.k.a aVar) {
        this.e = b(aVar);
        if (Build.VERSION.SDK_INT >= 16) {
            z = aVar.g == c.WRITE_AHEAD_LOGGING;
            this.e.setWriteAheadLoggingEnabled(z);
        }
        this.f2582c = aVar.e;
        this.f2583d = aVar.h;
        this.g = aVar.f;
        this.f2581b = z;
    }

    public androidx.m.a.c b() {
        return this.e;
    }

    public boolean d() {
        androidx.m.a.b bVar = this.f2580a;
        return bVar != null && bVar.isOpen();
    }

    public void e() {
        if (!this.g && k()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public Cursor a(String str, Object[] objArr) {
        return this.e.getWritableDatabase().query(new androidx.m.a.a(str, objArr));
    }

    public Cursor a(androidx.m.a.e eVar) {
        e();
        return this.e.getWritableDatabase().query(eVar);
    }

    public androidx.m.a.f a(String str) {
        e();
        return this.e.getWritableDatabase().compileStatement(str);
    }

    public void f() {
        e();
        androidx.m.a.b writableDatabase = this.e.getWritableDatabase();
        this.f.b(writableDatabase);
        writableDatabase.beginTransaction();
    }

    public void g() {
        this.e.getWritableDatabase().endTransaction();
        if (j()) {
            return;
        }
        this.f.b();
    }

    public Executor h() {
        return this.f2583d;
    }

    public void i() {
        this.e.getWritableDatabase().setTransactionSuccessful();
    }

    protected void a(androidx.m.a.b bVar) {
        this.f.a(bVar);
    }

    public boolean j() {
        return this.e.getWritableDatabase().inTransaction();
    }

    public enum c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        c a(Context context) {
            ActivityManager activityManager;
            if (this != AUTOMATIC) {
                return this;
            }
            if (Build.VERSION.SDK_INT >= 16 && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && !androidx.core.app.b.a(activityManager)) {
                return WRITE_AHEAD_LOGGING;
            }
            return TRUNCATE;
        }
    }

    public static class a<T extends f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f2584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f2586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<b> f2587d;
        private Executor e;
        private c.InterfaceC0069c f;
        private boolean g;
        private c h = c.AUTOMATIC;
        private boolean i = true;
        private final d j = new d();
        private Set<Integer> k;
        private Set<Integer> l;

        a(Context context, Class<T> cls, String str) {
            this.f2586c = context;
            this.f2584a = cls;
            this.f2585b = str;
        }

        public a<T> a(c.InterfaceC0069c interfaceC0069c) {
            this.f = interfaceC0069c;
            return this;
        }

        public a<T> a(androidx.k.a.a... aVarArr) {
            if (this.l == null) {
                this.l = new HashSet();
            }
            for (androidx.k.a.a aVar : aVarArr) {
                this.l.add(Integer.valueOf(aVar.f2546a));
                this.l.add(Integer.valueOf(aVar.f2547b));
            }
            this.j.a(aVarArr);
            return this;
        }

        public a<T> a() {
            this.g = true;
            return this;
        }

        public T b() {
            if (this.f2586c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.f2584a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            if (this.e == null) {
                this.e = androidx.a.a.a.a.b();
            }
            Set<Integer> set = this.l;
            if (set != null && this.k != null) {
                for (Integer num : set) {
                    if (this.k.contains(num)) {
                        throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                    }
                }
            }
            if (this.f == null) {
                this.f = new androidx.m.a.a.c();
            }
            Context context = this.f2586c;
            androidx.k.a aVar = new androidx.k.a(context, this.f2585b, this.f, this.j, this.f2587d, this.g, this.h.a(context), this.e, this.i, this.k);
            T t = (T) e.a(this.f2584a, "_Impl");
            t.a(aVar);
            return t;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.b.h<androidx.b.h<androidx.k.a.a>> f2592a = new androidx.b.h<>();

        public void a(androidx.k.a.a... aVarArr) {
            for (androidx.k.a.a aVar : aVarArr) {
                a(aVar);
            }
        }

        private void a(androidx.k.a.a aVar) {
            int i = aVar.f2546a;
            int i2 = aVar.f2547b;
            androidx.b.h<androidx.k.a.a> hVarA = this.f2592a.a(i);
            if (hVarA == null) {
                hVarA = new androidx.b.h<>();
                this.f2592a.b(i, hVarA);
            }
            androidx.k.a.a aVarA = hVarA.a(i2);
            if (aVarA != null) {
                Log.w("ROOM", "Overriding migration " + aVarA + " with " + aVar);
            }
            hVarA.c(i2, aVar);
        }

        public List<androidx.k.a.a> a(int i, int i2) {
            if (i == i2) {
                return Collections.emptyList();
            }
            return a(new ArrayList(), i2 > i, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0019 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.util.List<androidx.k.a.a> a(java.util.List<androidx.k.a.a> r11, boolean r12, int r13, int r14) {
            /*
                r10 = this;
                r0 = -1
                r1 = 1
                if (r12 == 0) goto L6
                r2 = -1
                goto L7
            L6:
                r2 = 1
            L7:
                if (r12 == 0) goto Lc
                if (r13 >= r14) goto L4d
                goto Le
            Lc:
                if (r13 <= r14) goto L4d
            Le:
                androidx.b.h<androidx.b.h<androidx.k.a.a>> r3 = r10.f2592a
                java.lang.Object r3 = r3.a(r13)
                androidx.b.h r3 = (androidx.b.h) r3
                r4 = 0
                if (r3 != 0) goto L1a
                return r4
            L1a:
                int r5 = r3.b()
                r6 = 0
                if (r12 == 0) goto L25
                int r5 = r5 + (-1)
                r7 = -1
                goto L27
            L25:
                r7 = r5
                r5 = 0
            L27:
                if (r5 == r7) goto L4a
                int r8 = r3.d(r5)
                if (r12 == 0) goto L37
                if (r8 > r14) goto L35
                if (r8 <= r13) goto L35
            L33:
                r9 = 1
                goto L3c
            L35:
                r9 = 0
                goto L3c
            L37:
                if (r8 < r14) goto L35
                if (r8 >= r13) goto L35
                goto L33
            L3c:
                if (r9 == 0) goto L48
                java.lang.Object r13 = r3.e(r5)
                r11.add(r13)
                r13 = r8
                r6 = 1
                goto L4a
            L48:
                int r5 = r5 + r2
                goto L27
            L4a:
                if (r6 != 0) goto L7
                return r4
            L4d:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.k.f.d.a(java.util.List, boolean, int, int):java.util.List");
        }
    }

    private static boolean k() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}

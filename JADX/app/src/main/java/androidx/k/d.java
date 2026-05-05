package androidx.k;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static final String[] j = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long[] f2568b;
    final f e;
    volatile androidx.m.a.f g;
    private String[] k;
    private a m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f2569c = new Object[1];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f2570d = 0;
    AtomicBoolean f = new AtomicBoolean(false);
    private volatile boolean l = false;
    final androidx.a.a.b.b<b, c> h = new androidx.a.a.b.b<>();
    Runnable i = new Runnable() { // from class: androidx.k.d.1
        @Override // java.lang.Runnable
        public void run() {
            Lock lockA = d.this.e.a();
            boolean zA = false;
            try {
                try {
                    lockA.lock();
                } catch (SQLiteException | IllegalStateException e) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                }
                if (d.this.a()) {
                    if (d.this.f.compareAndSet(true, false)) {
                        if (d.this.e.j()) {
                            return;
                        }
                        d.this.g.executeUpdateDelete();
                        d.this.f2569c[0] = Long.valueOf(d.this.f2570d);
                        if (d.this.e.f2581b) {
                            androidx.m.a.b writableDatabase = d.this.e.b().getWritableDatabase();
                            try {
                                writableDatabase.beginTransaction();
                                zA = a();
                                writableDatabase.setTransactionSuccessful();
                                writableDatabase.endTransaction();
                            } catch (Throwable th) {
                                writableDatabase.endTransaction();
                                throw th;
                            }
                        } else {
                            zA = a();
                        }
                        if (zA) {
                            synchronized (d.this.h) {
                                Iterator<Map.Entry<b, c>> it = d.this.h.iterator();
                                while (it.hasNext()) {
                                    it.next().getValue().a(d.this.f2568b);
                                }
                            }
                        }
                    }
                }
            } finally {
                lockA.unlock();
            }
        }

        private boolean a() {
            Cursor cursorA = d.this.e.a("SELECT * FROM room_table_modification_log WHERE version  > ? ORDER BY version ASC;", d.this.f2569c);
            boolean z = false;
            while (cursorA.moveToNext()) {
                try {
                    long j2 = cursorA.getLong(0);
                    d.this.f2568b[cursorA.getInt(1)] = j2;
                    d.this.f2570d = j2;
                    z = true;
                } finally {
                    cursorA.close();
                }
            }
            return z;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    androidx.b.a<String, Integer> f2567a = new androidx.b.a<>();

    public static abstract class b {
        public abstract void a(Set<String> set);
    }

    public d(f fVar, String... strArr) {
        this.e = fVar;
        this.m = new a(strArr.length);
        int length = strArr.length;
        this.k = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.f2567a.put(lowerCase, Integer.valueOf(i));
            this.k[i] = lowerCase;
        }
        long[] jArr = new long[strArr.length];
        this.f2568b = jArr;
        Arrays.fill(jArr, 0L);
    }

    void a(androidx.m.a.b bVar) {
        synchronized (this) {
            if (this.l) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            bVar.beginTransaction();
            try {
                bVar.execSQL("PRAGMA temp_store = MEMORY;");
                bVar.execSQL("PRAGMA recursive_triggers='ON';");
                bVar.execSQL("CREATE TEMP TABLE room_table_modification_log(version INTEGER PRIMARY KEY AUTOINCREMENT, table_id INTEGER)");
                bVar.setTransactionSuccessful();
                bVar.endTransaction();
                b(bVar);
                this.g = bVar.compileStatement("DELETE FROM room_table_modification_log WHERE version NOT IN( SELECT MAX(version) FROM room_table_modification_log GROUP BY table_id)");
                this.l = true;
            } catch (Throwable th) {
                bVar.endTransaction();
                throw th;
            }
        }
    }

    private static void a(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    private void a(androidx.m.a.b bVar, int i) {
        String str = this.k[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : j) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            a(sb, str, str2);
            bVar.execSQL(sb.toString());
        }
    }

    private void b(androidx.m.a.b bVar, int i) {
        String str = this.k[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : j) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            a(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN INSERT OR REPLACE INTO ");
            sb.append("room_table_modification_log");
            sb.append(" VALUES(null, ");
            sb.append(i);
            sb.append("); END");
            bVar.execSQL(sb.toString());
        }
    }

    boolean a() {
        if (!this.e.d()) {
            return false;
        }
        if (!this.l) {
            this.e.b().getWritableDatabase();
        }
        if (this.l) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public void b() {
        if (this.f.compareAndSet(false, true)) {
            this.e.h().execute(this.i);
        }
    }

    void b(androidx.m.a.b bVar) {
        if (bVar.inTransaction()) {
            return;
        }
        while (true) {
            try {
                Lock lockA = this.e.a();
                lockA.lock();
                try {
                    int[] iArrA = this.m.a();
                    if (iArrA == null) {
                        return;
                    }
                    int length = iArrA.length;
                    try {
                        bVar.beginTransaction();
                        for (int i = 0; i < length; i++) {
                            int i2 = iArrA[i];
                            if (i2 == 1) {
                                b(bVar, i);
                            } else if (i2 == 2) {
                                a(bVar, i);
                            }
                        }
                        bVar.setTransactionSuccessful();
                        bVar.endTransaction();
                        this.m.b();
                    } finally {
                    }
                } finally {
                    lockA.unlock();
                }
            } catch (SQLiteException | IllegalStateException e) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                return;
            }
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f2576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f2577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f2578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f2579d;
        private final Set<String> e;

        void a(long[] jArr) {
            int length = this.f2576a.length;
            Set<String> bVar = null;
            for (int i = 0; i < length; i++) {
                long j = jArr[this.f2576a[i]];
                long[] jArr2 = this.f2579d;
                if (jArr2[i] < j) {
                    jArr2[i] = j;
                    if (length == 1) {
                        bVar = this.e;
                    } else {
                        if (bVar == null) {
                            bVar = new androidx.b.b<>(length);
                        }
                        bVar.add(this.f2578c[i]);
                    }
                }
            }
            if (bVar != null) {
                this.f2577b.a(bVar);
            }
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f2572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean[] f2573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int[] f2574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2575d;
        boolean e;

        a(int i) {
            long[] jArr = new long[i];
            this.f2572a = jArr;
            boolean[] zArr = new boolean[i];
            this.f2573b = zArr;
            this.f2574c = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        int[] a() {
            synchronized (this) {
                if (this.f2575d && !this.e) {
                    int length = this.f2572a.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i < length) {
                            boolean z = this.f2572a[i] > 0;
                            boolean[] zArr = this.f2573b;
                            if (z != zArr[i]) {
                                int[] iArr = this.f2574c;
                                if (!z) {
                                    i2 = 2;
                                }
                                iArr[i] = i2;
                            } else {
                                this.f2574c[i] = 0;
                            }
                            zArr[i] = z;
                            i++;
                        } else {
                            this.e = true;
                            this.f2575d = false;
                            return this.f2574c;
                        }
                    }
                }
                return null;
            }
        }

        void b() {
            synchronized (this) {
                this.e = false;
            }
        }
    }
}

package androidx.k;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class i implements androidx.m.a.d, androidx.m.a.e {
    static final TreeMap<Integer, i> g = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long[] f2597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final double[] f2598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String[] f2599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[][] f2600d;
    final int e;
    int f;
    private volatile String h;
    private final int[] i;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public static i a(String str, int i) {
        TreeMap<Integer, i> treeMap = g;
        synchronized (treeMap) {
            Map.Entry<Integer, i> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry != null) {
                treeMap.remove(entryCeilingEntry.getKey());
                i value = entryCeilingEntry.getValue();
                value.b(str, i);
                return value;
            }
            i iVar = new i(i);
            iVar.b(str, i);
            return iVar;
        }
    }

    private i(int i) {
        this.e = i;
        int i2 = i + 1;
        this.i = new int[i2];
        this.f2597a = new long[i2];
        this.f2598b = new double[i2];
        this.f2599c = new String[i2];
        this.f2600d = new byte[i2][];
    }

    void b(String str, int i) {
        this.h = str;
        this.f = i;
    }

    public void a() {
        TreeMap<Integer, i> treeMap = g;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.e), this);
            d();
        }
    }

    private static void d() {
        TreeMap<Integer, i> treeMap = g;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator<Integer> it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i;
        }
    }

    @Override // androidx.m.a.e
    public String b() {
        return this.h;
    }

    @Override // androidx.m.a.e
    public int c() {
        return this.f;
    }

    @Override // androidx.m.a.e
    public void a(androidx.m.a.d dVar) {
        for (int i = 1; i <= this.f; i++) {
            int i2 = this.i[i];
            if (i2 == 1) {
                dVar.bindNull(i);
            } else if (i2 == 2) {
                dVar.bindLong(i, this.f2597a[i]);
            } else if (i2 == 3) {
                dVar.bindDouble(i, this.f2598b[i]);
            } else if (i2 == 4) {
                dVar.bindString(i, this.f2599c[i]);
            } else if (i2 == 5) {
                dVar.bindBlob(i, this.f2600d[i]);
            }
        }
    }

    @Override // androidx.m.a.d
    public void bindNull(int i) {
        this.i[i] = 1;
    }

    @Override // androidx.m.a.d
    public void bindLong(int i, long j) {
        this.i[i] = 2;
        this.f2597a[i] = j;
    }

    @Override // androidx.m.a.d
    public void bindDouble(int i, double d2) {
        this.i[i] = 3;
        this.f2598b[i] = d2;
    }

    @Override // androidx.m.a.d
    public void bindString(int i, String str) {
        this.i[i] = 4;
        this.f2599c[i] = str;
    }

    @Override // androidx.m.a.d
    public void bindBlob(int i, byte[] bArr) {
        this.i[i] = 5;
        this.f2600d[i] = bArr;
    }
}

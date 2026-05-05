package androidx.m.a;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f2737b;

    public a(String str, Object[] objArr) {
        this.f2736a = str;
        this.f2737b = objArr;
    }

    public a(String str) {
        this(str, null);
    }

    @Override // androidx.m.a.e
    public String b() {
        return this.f2736a;
    }

    @Override // androidx.m.a.e
    public void a(d dVar) {
        a(dVar, this.f2737b);
    }

    @Override // androidx.m.a.e
    public int c() {
        Object[] objArr = this.f2737b;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    public static void a(d dVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            a(dVar, i, obj);
        }
    }

    private static void a(d dVar, int i, Object obj) {
        if (obj == null) {
            dVar.bindNull(i);
            return;
        }
        if (obj instanceof byte[]) {
            dVar.bindBlob(i, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            dVar.bindDouble(i, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            dVar.bindDouble(i, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            dVar.bindLong(i, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            dVar.bindLong(i, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            dVar.bindLong(i, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            dVar.bindLong(i, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            dVar.bindString(i, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            dVar.bindLong(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }
}

package org.apache.b.a;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f18295a = new x(33639248);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f18296b = new x(67324752);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f18297c = new x(134695760);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final x f18298d = new x(4294967295L);
    private final long e;

    public x(long j) {
        this.e = j;
    }

    public x(byte[] bArr, int i) {
        this.e = b(bArr, i);
    }

    public byte[] a() {
        return a(this.e);
    }

    public long b() {
        return this.e;
    }

    public static byte[] a(long j) {
        byte[] bArr = new byte[4];
        a(j, bArr, 0);
        return bArr;
    }

    public static void a(long j, byte[] bArr, int i) {
        int i2 = i + 1;
        bArr[i] = (byte) (255 & j);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((65280 & j) >> 8);
        bArr[i3] = (byte) ((16711680 & j) >> 16);
        bArr[i3 + 1] = (byte) ((j & 4278190080L) >> 24);
    }

    public void a(byte[] bArr, int i) {
        a(this.e, bArr, i);
    }

    public static long b(byte[] bArr, int i) {
        return (((long) (bArr[i + 3] << 24)) & 4278190080L) + ((long) ((bArr[i + 2] << 16) & 16711680)) + ((long) ((bArr[i + 1] << 8) & 65280)) + ((long) (bArr[i] & 255));
    }

    public static long a(byte[] bArr) {
        return b(bArr, 0);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof x) && this.e == ((x) obj).b();
    }

    public int hashCode() {
        return (int) this.e;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return "ZipLong value: " + this.e;
    }
}

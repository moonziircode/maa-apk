package org.apache.b.a;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18307a;

    public static byte[] a(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i & 65280) >> 8)};
    }

    public z(int i) {
        this.f18307a = i;
    }

    public z(byte[] bArr, int i) {
        this.f18307a = a(bArr, i);
    }

    public byte[] a() {
        byte[] bArr = new byte[2];
        a(this.f18307a, bArr, 0);
        return bArr;
    }

    public static void a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i & 65280) >> 8);
    }

    public int b() {
        return this.f18307a;
    }

    public static int a(byte[] bArr, int i) {
        return ((bArr[i + 1] << 8) & 65280) + (bArr[i] & 255);
    }

    public static int a(byte[] bArr) {
        return a(bArr, 0);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof z) && this.f18307a == ((z) obj).b();
    }

    public int hashCode() {
        return this.f18307a;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return "ZipShort value: " + this.f18307a;
    }
}

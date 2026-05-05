package org.apache.b.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f18268a = new r(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f18269b;

    public r(long j) {
        this(BigInteger.valueOf(j));
    }

    public r(BigInteger bigInteger) {
        this.f18269b = bigInteger;
    }

    public r(byte[] bArr, int i) {
        this.f18269b = b(bArr, i);
    }

    public byte[] a() {
        return a(this.f18269b);
    }

    public long b() {
        return this.f18269b.longValue();
    }

    public BigInteger c() {
        return this.f18269b;
    }

    public static byte[] a(long j) {
        return a(BigInteger.valueOf(j));
    }

    public static byte[] a(BigInteger bigInteger) {
        long jLongValue = bigInteger.longValue();
        byte[] bArr = {(byte) (255 & jLongValue), (byte) ((65280 & jLongValue) >> 8), (byte) ((16711680 & jLongValue) >> 16), (byte) ((4278190080L & jLongValue) >> 24), (byte) ((1095216660480L & jLongValue) >> 32), (byte) ((280375465082880L & jLongValue) >> 40), (byte) ((71776119061217280L & jLongValue) >> 48), (byte) ((jLongValue & 9151314442816847872L) >> 56)};
        if (bigInteger.testBit(63)) {
            bArr[7] = (byte) (bArr[7] | (-128));
        }
        return bArr;
    }

    public static long a(byte[] bArr, int i) {
        return b(bArr, i).longValue();
    }

    public static BigInteger b(byte[] bArr, int i) {
        int i2 = i + 7;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(((((long) bArr[i2]) << 56) & 9151314442816847872L) + ((((long) bArr[i + 6]) << 48) & 71776119061217280L) + ((((long) bArr[i + 5]) << 40) & 280375465082880L) + ((((long) bArr[i + 4]) << 32) & 1095216660480L) + ((((long) bArr[i + 3]) << 24) & 4278190080L) + ((((long) bArr[i + 2]) << 16) & 16711680) + ((((long) bArr[i + 1]) << 8) & 65280) + (((long) bArr[i]) & 255));
        return (bArr[i2] & (-128)) == -128 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public static long a(byte[] bArr) {
        return a(bArr, 0);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof r)) {
            return false;
        }
        return this.f18269b.equals(((r) obj).c());
    }

    public int hashCode() {
        return this.f18269b.hashCode();
    }

    public String toString() {
        return "ZipEightByteInteger value: " + this.f18269b;
    }
}

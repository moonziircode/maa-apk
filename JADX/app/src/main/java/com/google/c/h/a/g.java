package com.google.c.h.a;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f9448a = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f9449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte f9450c;

    private g(int i) {
        this.f9449b = f.a((i >> 3) & 3);
        this.f9450c = (byte) (i & 7);
    }

    static int a(int i, int i2) {
        return Integer.bitCount(i ^ i2);
    }

    static g b(int i, int i2) {
        g gVarC = c(i, i2);
        return gVarC != null ? gVarC : c(i ^ 21522, i2 ^ 21522);
    }

    private static g c(int i, int i2) {
        int iA;
        int[][] iArr = f9448a;
        int i3 = Reader.READ_DONE;
        int i4 = 0;
        for (int[] iArr2 : iArr) {
            int i5 = iArr2[0];
            if (i5 == i || i5 == i2) {
                return new g(iArr2[1]);
            }
            int iA2 = a(i, i5);
            if (iA2 < i3) {
                i4 = iArr2[1];
                i3 = iA2;
            }
            if (i != i2 && (iA = a(i2, i5)) < i3) {
                i4 = iArr2[1];
                i3 = iA;
            }
        }
        if (i3 <= 3) {
            return new g(i4);
        }
        return null;
    }

    f a() {
        return this.f9449b;
    }

    byte b() {
        return this.f9450c;
    }

    public int hashCode() {
        return (this.f9449b.ordinal() << 3) | this.f9450c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f9449b == gVar.f9449b && this.f9450c == gVar.f9450c;
    }
}

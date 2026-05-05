package com.google.c.c;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f9201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9202b;

    public a() {
        this.f9202b = 0;
        this.f9201a = new int[1];
    }

    public a(int i) {
        this.f9202b = i;
        this.f9201a = f(i);
    }

    a(int[] iArr, int i) {
        this.f9201a = iArr;
        this.f9202b = i;
    }

    public int a() {
        return this.f9202b;
    }

    public int b() {
        return (this.f9202b + 7) / 8;
    }

    private void e(int i) {
        if (i > (this.f9201a.length << 5)) {
            int[] iArrF = f(i);
            int[] iArr = this.f9201a;
            System.arraycopy(iArr, 0, iArrF, 0, iArr.length);
            this.f9201a = iArrF;
        }
    }

    public boolean a(int i) {
        return ((1 << (i & 31)) & this.f9201a[i / 32]) != 0;
    }

    public void b(int i) {
        int[] iArr = this.f9201a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public int c(int i) {
        int i2 = this.f9202b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & this.f9201a[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f9201a;
            if (i3 == iArr.length) {
                return this.f9202b;
            }
            i4 = iArr[i3];
        }
        return Math.min((i3 << 5) + Integer.numberOfTrailingZeros(i4), this.f9202b);
    }

    public int d(int i) {
        int i2 = this.f9202b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & (~this.f9201a[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f9201a;
            if (i3 == iArr.length) {
                return this.f9202b;
            }
            i4 = ~iArr[i3];
        }
        return Math.min((i3 << 5) + Integer.numberOfTrailingZeros(i4), this.f9202b);
    }

    public void a(int i, int i2) {
        this.f9201a[i / 32] = i2;
    }

    public void c() {
        int length = this.f9201a.length;
        for (int i = 0; i < length; i++) {
            this.f9201a[i] = 0;
        }
    }

    public boolean a(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.f9202b) {
            throw new IllegalArgumentException();
        }
        if (i2 == i) {
            return true;
        }
        int i3 = i2 - 1;
        int i4 = i / 32;
        int i5 = i3 / 32;
        int i6 = i4;
        while (i6 <= i5) {
            int i7 = (2 << (i6 >= i5 ? 31 & i3 : 31)) - (1 << (i6 > i4 ? 0 : i & 31));
            int i8 = this.f9201a[i6] & i7;
            if (!z) {
                i7 = 0;
            }
            if (i8 != i7) {
                return false;
            }
            i6++;
        }
        return true;
    }

    public void a(boolean z) {
        e(this.f9202b + 1);
        if (z) {
            int[] iArr = this.f9201a;
            int i = this.f9202b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f9202b++;
    }

    public void b(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        e(this.f9202b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            a(z);
            i2--;
        }
    }

    public void a(a aVar) {
        int i = aVar.f9202b;
        e(this.f9202b + i);
        for (int i2 = 0; i2 < i; i2++) {
            a(aVar.a(i2));
        }
    }

    public void b(a aVar) {
        if (this.f9202b != aVar.f9202b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f9201a;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = iArr[i] ^ aVar.f9201a[i];
            i++;
        }
    }

    public void a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (a(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }

    public int[] d() {
        return this.f9201a;
    }

    public void e() {
        int[] iArr = new int[this.f9201a.length];
        int i = (this.f9202b - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.f9201a[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
        }
        int i4 = this.f9202b;
        int i5 = i2 << 5;
        if (i4 != i5) {
            int i6 = i5 - i4;
            int i7 = iArr[0] >>> i6;
            for (int i8 = 1; i8 < i2; i8++) {
                int i9 = iArr[i8];
                iArr[i8 - 1] = i7 | (i9 << (32 - i6));
                i7 = i9 >>> i6;
            }
            iArr[i2 - 1] = i7;
        }
        this.f9201a = iArr;
    }

    private static int[] f(int i) {
        return new int[(i + 31) / 32];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9202b == aVar.f9202b && Arrays.equals(this.f9201a, aVar.f9201a);
    }

    public int hashCode() {
        return (this.f9202b * 31) + Arrays.hashCode(this.f9201a);
    }

    public String toString() {
        int i = this.f9202b;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.f9202b; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(a(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f9201a.clone(), this.f9202b);
    }
}

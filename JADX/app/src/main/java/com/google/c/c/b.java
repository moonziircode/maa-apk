package com.google.c.c;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f9210d;

    public b(int i) {
        this(i, i);
    }

    public b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f9207a = i;
        this.f9208b = i2;
        int i3 = (i + 31) / 32;
        this.f9209c = i3;
        this.f9210d = new int[i3 * i2];
    }

    private b(int i, int i2, int i3, int[] iArr) {
        this.f9207a = i;
        this.f9208b = i2;
        this.f9209c = i3;
        this.f9210d = iArr;
    }

    public boolean a(int i, int i2) {
        return ((this.f9210d[(i2 * this.f9209c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    public void b(int i, int i2) {
        int i3 = (i2 * this.f9209c) + (i / 32);
        int[] iArr = this.f9210d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public void c(int i, int i2) {
        int i3 = (i2 * this.f9209c) + (i / 32);
        int[] iArr = this.f9210d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public void a(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.f9208b || i5 > this.f9207a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.f9209c * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.f9210d;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public a a(int i, a aVar) {
        if (aVar == null || aVar.a() < this.f9207a) {
            aVar = new a(this.f9207a);
        } else {
            aVar.c();
        }
        int i2 = i * this.f9209c;
        for (int i3 = 0; i3 < this.f9209c; i3++) {
            aVar.a(i3 << 5, this.f9210d[i2 + i3]);
        }
        return aVar;
    }

    public void b(int i, a aVar) {
        int[] iArrD = aVar.d();
        int[] iArr = this.f9210d;
        int i2 = this.f9209c;
        System.arraycopy(iArrD, 0, iArr, i * i2, i2);
    }

    public void a() {
        a aVar = new a(this.f9207a);
        a aVar2 = new a(this.f9207a);
        int i = (this.f9208b + 1) / 2;
        for (int i2 = 0; i2 < i; i2++) {
            aVar = a(i2, aVar);
            int i3 = (this.f9208b - 1) - i2;
            aVar2 = a(i3, aVar2);
            aVar.e();
            aVar2.e();
            b(i2, aVar2);
            b(i3, aVar);
        }
    }

    public int[] b() {
        int i = this.f9207a;
        int i2 = this.f9208b;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < this.f9208b; i5++) {
            int i6 = 0;
            while (true) {
                int i7 = this.f9209c;
                if (i6 < i7) {
                    int i8 = this.f9210d[(i7 * i5) + i6];
                    if (i8 != 0) {
                        if (i5 < i2) {
                            i2 = i5;
                        }
                        if (i5 > i4) {
                            i4 = i5;
                        }
                        int i9 = i6 << 5;
                        if (i9 < i) {
                            int i10 = 0;
                            while ((i8 << (31 - i10)) == 0) {
                                i10++;
                            }
                            int i11 = i10 + i9;
                            if (i11 < i) {
                                i = i11;
                            }
                        }
                        if (i9 + 31 > i3) {
                            int i12 = 31;
                            while ((i8 >>> i12) == 0) {
                                i12--;
                            }
                            int i13 = i9 + i12;
                            if (i13 > i3) {
                                i3 = i13;
                            }
                        }
                    }
                    i6++;
                }
            }
        }
        if (i3 < i || i4 < i2) {
            return null;
        }
        return new int[]{i, i2, (i3 - i) + 1, (i4 - i2) + 1};
    }

    public int[] c() {
        int[] iArr;
        int i = 0;
        while (true) {
            iArr = this.f9210d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        if (i == iArr.length) {
            return null;
        }
        int i2 = this.f9209c;
        int i3 = i / i2;
        int i4 = (i % i2) << 5;
        int i5 = iArr[i];
        int i6 = 0;
        while ((i5 << (31 - i6)) == 0) {
            i6++;
        }
        return new int[]{i4 + i6, i3};
    }

    public int[] d() {
        int length = this.f9210d.length - 1;
        while (length >= 0 && this.f9210d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f9209c;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.f9210d[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    public int e() {
        return this.f9207a;
    }

    public int f() {
        return this.f9208b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9207a == bVar.f9207a && this.f9208b == bVar.f9208b && this.f9209c == bVar.f9209c && Arrays.equals(this.f9210d, bVar.f9210d);
    }

    public int hashCode() {
        int i = this.f9207a;
        return (((((((i * 31) + i) * 31) + this.f9208b) * 31) + this.f9209c) * 31) + Arrays.hashCode(this.f9210d);
    }

    public String toString() {
        return a("X ", "  ");
    }

    public String a(String str, String str2) {
        return a(str, str2, "\n");
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f9208b * (this.f9207a + 1));
        for (int i = 0; i < this.f9208b; i++) {
            for (int i2 = 0; i2 < this.f9207a; i2++) {
                sb.append(a(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f9207a, this.f9208b, this.f9209c, (int[]) this.f9210d.clone());
    }
}

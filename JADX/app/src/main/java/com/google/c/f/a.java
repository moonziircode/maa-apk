package com.google.c.f;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final char[] f9286a = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f9287b = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f9288c = {'A', 'B', 'C', 'D'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StringBuilder f9289d = new StringBuilder(20);
    private int[] e = new int[80];
    private int f = 0;

    @Override // com.google.c.f.k
    public com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k {
        Arrays.fill(this.e, 0);
        a(aVar);
        int iB = b();
        this.f9289d.setLength(0);
        int i2 = iB;
        do {
            int iC = c(i2);
            if (iC == -1) {
                throw com.google.c.k.a();
            }
            this.f9289d.append((char) iC);
            i2 += 8;
            if (this.f9289d.length() > 1 && a(f9288c, f9286a[iC])) {
                break;
            }
        } while (i2 < this.f);
        int i3 = i2 - 1;
        int i4 = this.e[i3];
        int i5 = 0;
        for (int i6 = -8; i6 < -1; i6++) {
            i5 += this.e[i2 + i6];
        }
        if (i2 < this.f && i4 < i5 / 2) {
            throw com.google.c.k.a();
        }
        a(iB);
        for (int i7 = 0; i7 < this.f9289d.length(); i7++) {
            StringBuilder sb = this.f9289d;
            sb.setCharAt(i7, f9286a[sb.charAt(i7)]);
        }
        char cCharAt = this.f9289d.charAt(0);
        char[] cArr = f9288c;
        if (!a(cArr, cCharAt)) {
            throw com.google.c.k.a();
        }
        StringBuilder sb2 = this.f9289d;
        if (!a(cArr, sb2.charAt(sb2.length() - 1))) {
            throw com.google.c.k.a();
        }
        if (this.f9289d.length() <= 3) {
            throw com.google.c.k.a();
        }
        if (map == null || !map.containsKey(com.google.c.e.RETURN_CODABAR_START_END)) {
            StringBuilder sb3 = this.f9289d;
            sb3.deleteCharAt(sb3.length() - 1);
            this.f9289d.deleteCharAt(0);
        }
        int i8 = 0;
        for (int i9 = 0; i9 < iB; i9++) {
            i8 += this.e[i9];
        }
        float f = i8;
        while (iB < i3) {
            i8 += this.e[iB];
            iB++;
        }
        float f2 = i;
        return new com.google.c.o(this.f9289d.toString(), null, new com.google.c.q[]{new com.google.c.q(f, f2), new com.google.c.q(i8, f2)}, com.google.c.a.CODABAR);
    }

    private void a(int i) throws com.google.c.k {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f9289d.length() - 1;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (true) {
            int i5 = f9287b[this.f9289d.charAt(i4)];
            for (int i6 = 6; i6 >= 0; i6--) {
                int i7 = (i6 & 1) + ((i5 & 1) << 1);
                iArr[i7] = iArr[i7] + this.e[i3 + i6];
                iArr2[i7] = iArr2[i7] + 1;
                i5 >>= 1;
            }
            if (i4 >= length) {
                break;
            }
            i3 += 8;
            i4++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i8 = 0; i8 < 2; i8++) {
            fArr2[i8] = 0.0f;
            int i9 = i8 + 2;
            fArr2[i9] = ((iArr[i8] / iArr2[i8]) + (iArr[i9] / iArr2[i9])) / 2.0f;
            fArr[i8] = fArr2[i9];
            fArr[i9] = ((iArr[i9] * 2.0f) + 1.5f) / iArr2[i9];
        }
        loop3: while (true) {
            int i10 = f9287b[this.f9289d.charAt(i2)];
            for (int i11 = 6; i11 >= 0; i11--) {
                int i12 = (i11 & 1) + ((i10 & 1) << 1);
                float f = this.e[i + i11];
                if (f < fArr2[i12] || f > fArr[i12]) {
                    break loop3;
                }
                i10 >>= 1;
            }
            if (i2 >= length) {
                return;
            }
            i += 8;
            i2++;
        }
        throw com.google.c.k.a();
    }

    private void a(com.google.c.c.a aVar) throws com.google.c.k {
        int i = 0;
        this.f = 0;
        int iD = aVar.d(0);
        int iA = aVar.a();
        if (iD >= iA) {
            throw com.google.c.k.a();
        }
        boolean z = true;
        while (iD < iA) {
            if (aVar.a(iD) != z) {
                i++;
            } else {
                b(i);
                z = !z;
                i = 1;
            }
            iD++;
        }
        b(i);
    }

    private void b(int i) {
        int[] iArr = this.e;
        int i2 = this.f;
        iArr[i2] = i;
        int i3 = i2 + 1;
        this.f = i3;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.e = iArr2;
        }
    }

    private int b() throws com.google.c.k {
        for (int i = 1; i < this.f; i += 2) {
            int iC = c(i);
            if (iC != -1 && a(f9288c, f9286a[iC])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.e[i3];
                }
                if (i == 1 || this.e[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw com.google.c.k.a();
    }

    static boolean a(char[] cArr, char c2) {
        if (cArr != null) {
            for (char c3 : cArr) {
                if (c3 == c2) {
                    return true;
                }
            }
        }
        return false;
    }

    private int c(int i) {
        int i2 = i + 7;
        if (i2 >= this.f) {
            return -1;
        }
        int[] iArr = this.e;
        int i3 = Reader.READ_DONE;
        int i4 = 0;
        int i5 = Reader.READ_DONE;
        int i6 = 0;
        for (int i7 = i; i7 < i2; i7 += 2) {
            int i8 = iArr[i7];
            if (i8 < i5) {
                i5 = i8;
            }
            if (i8 > i6) {
                i6 = i8;
            }
        }
        int i9 = (i5 + i6) / 2;
        int i10 = 0;
        for (int i11 = i + 1; i11 < i2; i11 += 2) {
            int i12 = iArr[i11];
            if (i12 < i3) {
                i3 = i12;
            }
            if (i12 > i10) {
                i10 = i12;
            }
        }
        int i13 = (i3 + i10) / 2;
        int i14 = 128;
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            i14 >>= 1;
            if (iArr[i + i16] > ((i16 & 1) == 0 ? i9 : i13)) {
                i15 |= i14;
            }
        }
        while (true) {
            int[] iArr2 = f9287b;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i15) {
                return i4;
            }
            i4++;
        }
    }
}

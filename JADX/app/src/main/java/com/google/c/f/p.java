package com.google.c.f;

import com.google.c.r;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f9371b = {1, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f9372c = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f9373d = {1, 1, 1, 1, 1, 1};
    static final int[][] e;
    static final int[][] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f9374a = new StringBuilder(20);
    private final o g = new o();
    private final g h = new g();

    protected abstract int a(com.google.c.c.a aVar, int[] iArr, StringBuilder sb) throws com.google.c.k;

    abstract com.google.c.a b();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        e = iArr;
        int[][] iArr2 = new int[20][];
        f = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = e[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            f[i] = iArr4;
        }
    }

    protected p() {
    }

    static int[] a(com.google.c.c.a aVar) throws com.google.c.k {
        int[] iArr = new int[f9371b.length];
        int[] iArrA = null;
        boolean zA = false;
        int i = 0;
        while (!zA) {
            int[] iArr2 = f9371b;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrA = a(aVar, i, false, iArr2, iArr);
            int i2 = iArrA[0];
            int i3 = iArrA[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                zA = aVar.a(i4, i2, false);
            }
            i = i3;
        }
        return iArrA;
    }

    @Override // com.google.c.f.k
    public com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g, com.google.c.d {
        return a(i, aVar, a(aVar), map);
    }

    public com.google.c.o a(int i, com.google.c.c.a aVar, int[] iArr, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g, com.google.c.d {
        int length;
        String strA;
        r rVar = map == null ? null : (r) map.get(com.google.c.e.NEED_RESULT_POINT_CALLBACK);
        boolean z = true;
        if (rVar != null) {
            rVar.a(new com.google.c.q((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f9374a;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        if (rVar != null) {
            rVar.a(new com.google.c.q(iA, i));
        }
        int[] iArrA = a(aVar, iA);
        if (rVar != null) {
            rVar.a(new com.google.c.q((iArrA[0] + iArrA[1]) / 2.0f, i));
        }
        int i2 = iArrA[1];
        int i3 = (i2 - iArrA[0]) + i2;
        if (i3 >= aVar.a() || !aVar.a(i2, i3, false)) {
            throw com.google.c.k.a();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw com.google.c.g.a();
        }
        if (!a(string)) {
            throw com.google.c.d.a();
        }
        com.google.c.a aVarB = b();
        float f2 = i;
        com.google.c.o oVar = new com.google.c.o(string, null, new com.google.c.q[]{new com.google.c.q((iArr[1] + iArr[0]) / 2.0f, f2), new com.google.c.q((iArrA[1] + iArrA[0]) / 2.0f, f2)}, aVarB);
        try {
            com.google.c.o oVarA = this.g.a(i, aVar, iArrA[1]);
            oVar.a(com.google.c.p.UPC_EAN_EXTENSION, oVarA.a());
            oVar.a(oVarA.e());
            oVar.a(oVarA.c());
            length = oVarA.a().length();
        } catch (com.google.c.n unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(com.google.c.e.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    z = false;
                    break;
                }
                if (length == iArr2[i4]) {
                    break;
                }
                i4++;
            }
            if (!z) {
                throw com.google.c.k.a();
            }
        }
        if ((aVarB == com.google.c.a.EAN_13 || aVarB == com.google.c.a.UPC_A) && (strA = this.h.a(string)) != null) {
            oVar.a(com.google.c.p.POSSIBLE_COUNTRY, strA);
        }
        return oVar;
    }

    boolean a(String str) throws com.google.c.g {
        return a((CharSequence) str);
    }

    static boolean a(CharSequence charSequence) throws com.google.c.g {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return b(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    static int b(CharSequence charSequence) throws com.google.c.g {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw com.google.c.g.a();
            }
            i += iCharAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw com.google.c.g.a();
            }
            i3 += iCharAt2;
        }
        return (1000 - i3) % 10;
    }

    int[] a(com.google.c.c.a aVar, int i) throws com.google.c.k {
        return a(aVar, i, false, f9371b);
    }

    static int[] a(com.google.c.c.a aVar, int i, boolean z, int[] iArr) throws com.google.c.k {
        return a(aVar, i, z, iArr, new int[iArr.length]);
    }

    private static int[] a(com.google.c.c.a aVar, int i, boolean z, int[] iArr, int[] iArr2) throws com.google.c.k {
        int iA = aVar.a();
        int iD = z ? aVar.d(i) : aVar.c(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = iD;
        while (iD < iA) {
            if (aVar.a(iD) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else {
                    if (a(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i3, iD};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i2] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            iD++;
        }
        throw com.google.c.k.a();
    }

    static int a(com.google.c.c.a aVar, int[] iArr, int i, int[][] iArr2) throws com.google.c.k {
        a(aVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fA = a(iArr, iArr2[i3], 0.7f);
            if (fA < f2) {
                i2 = i3;
                f2 = fA;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw com.google.c.k.a();
    }
}

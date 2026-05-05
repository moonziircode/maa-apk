package com.google.c.f;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f9363a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f9364b = new StringBuilder();

    m() {
    }

    com.google.c.o a(int i, com.google.c.c.a aVar, int[] iArr) throws com.google.c.k {
        StringBuilder sb = this.f9364b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<com.google.c.p, Object> mapA = a(string);
        float f = i;
        com.google.c.o oVar = new com.google.c.o(string, null, new com.google.c.q[]{new com.google.c.q((iArr[0] + iArr[1]) / 2.0f, f), new com.google.c.q(iA, f)}, com.google.c.a.UPC_EAN_EXTENSION);
        if (mapA != null) {
            oVar.a(mapA);
        }
        return oVar;
    }

    private int a(com.google.c.c.a aVar, int[] iArr, StringBuilder sb) throws com.google.c.k {
        int[] iArr2 = this.f9363a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iA = aVar.a();
        int iD = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 2 && iD < iA; i2++) {
            int iA2 = p.a(aVar, iArr2, iD, p.f);
            sb.append((char) ((iA2 % 10) + 48));
            for (int i3 : iArr2) {
                iD += i3;
            }
            if (iA2 >= 10) {
                i |= 1 << (1 - i2);
            }
            if (i2 != 1) {
                iD = aVar.d(aVar.c(iD));
            }
        }
        if (sb.length() != 2) {
            throw com.google.c.k.a();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iD;
        }
        throw com.google.c.k.a();
    }

    private static Map<com.google.c.p, Object> a(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.c.p.class);
        enumMap.put(com.google.c.p.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }
}

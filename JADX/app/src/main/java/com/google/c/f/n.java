package com.google.c.f;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9365a = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9366b = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f9367c = new StringBuilder();

    n() {
    }

    com.google.c.o a(int i, com.google.c.c.a aVar, int[] iArr) throws com.google.c.k {
        StringBuilder sb = this.f9367c;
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
        int[] iArr2 = this.f9366b;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iA = aVar.a();
        int iD = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 5 && iD < iA; i2++) {
            int iA2 = p.a(aVar, iArr2, iD, p.f);
            sb.append((char) ((iA2 % 10) + 48));
            for (int i3 : iArr2) {
                iD += i3;
            }
            if (iA2 >= 10) {
                i |= 1 << (4 - i2);
            }
            if (i2 != 4) {
                iD = aVar.d(aVar.c(iD));
            }
        }
        if (sb.length() != 5) {
            throw com.google.c.k.a();
        }
        if (a((CharSequence) sb.toString()) == a(i)) {
            return iD;
        }
        throw com.google.c.k.a();
    }

    private static int a(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i = length - 2; i >= 0; i -= 2) {
            iCharAt += charSequence.charAt(i) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            iCharAt2 += charSequence.charAt(i2) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    private static int a(int i) throws com.google.c.k {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f9365a[i2]) {
                return i2;
            }
        }
        throw com.google.c.k.a();
    }

    private static Map<com.google.c.p, Object> a(String str) {
        String strB;
        if (str.length() != 5 || (strB = b(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.c.p.class);
        enumMap.put(com.google.c.p.SUGGESTED_PRICE, strB);
        return enumMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String b(java.lang.String r5) {
        /*
            r0 = 0
            char r1 = r5.charAt(r0)
            r2 = 48
            java.lang.String r3 = ""
            r4 = 1
            if (r1 == r2) goto L50
            r2 = 53
            if (r1 == r2) goto L4d
            r2 = 57
            if (r1 == r2) goto L15
            goto L52
        L15:
            r5.hashCode()
            r1 = -1
            int r2 = r5.hashCode()
            switch(r2) {
                case 54118329: goto L38;
                case 54395376: goto L2d;
                case 54395377: goto L22;
                default: goto L20;
            }
        L20:
            r0 = -1
            goto L41
        L22:
            java.lang.String r0 = "99991"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L2b
            goto L20
        L2b:
            r0 = 2
            goto L41
        L2d:
            java.lang.String r0 = "99990"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L36
            goto L20
        L36:
            r0 = 1
            goto L41
        L38:
            java.lang.String r2 = "90000"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L41
            goto L20
        L41:
            switch(r0) {
                case 0: goto L4b;
                case 1: goto L48;
                case 2: goto L45;
                default: goto L44;
            }
        L44:
            goto L52
        L45:
            java.lang.String r5 = "0.00"
            return r5
        L48:
            java.lang.String r5 = "Used"
            return r5
        L4b:
            r5 = 0
            return r5
        L4d:
            java.lang.String r3 = "$"
            goto L52
        L50:
            java.lang.String r3 = "£"
        L52:
            java.lang.String r5 = r5.substring(r4)
            int r5 = java.lang.Integer.parseInt(r5)
            int r0 = r5 / 100
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r5 = r5 % 100
            r1 = 10
            if (r5 >= r1) goto L71
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r1 = "0"
            java.lang.String r5 = r1.concat(r5)
            goto L75
        L71:
            java.lang.String r5 = java.lang.String.valueOf(r5)
        L75:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r0)
            r0 = 46
            r1.append(r0)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.f.n.b(java.lang.String):java.lang.String");
    }
}

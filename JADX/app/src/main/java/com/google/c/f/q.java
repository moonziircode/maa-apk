package com.google.c.f;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p {
    private final int[] h = new int[4];
    private static final int[] g = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[][] f9375a = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    @Override // com.google.c.f.p
    protected int a(com.google.c.c.a aVar, int[] iArr, StringBuilder sb) throws com.google.c.k {
        int[] iArr2 = this.h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iA = aVar.a();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < iA; i3++) {
            int iA2 = a(aVar, iArr2, i, f);
            sb.append((char) ((iA2 % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (iA2 >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        a(sb, i2);
        return i;
    }

    @Override // com.google.c.f.p
    protected int[] a(com.google.c.c.a aVar, int i) throws com.google.c.k {
        return a(aVar, i, true, g);
    }

    @Override // com.google.c.f.p
    protected boolean a(String str) throws com.google.c.g {
        return super.a(b(str));
    }

    private static void a(StringBuilder sb, int i) throws com.google.c.k {
        for (int i2 = 0; i2 <= 1; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (i == f9375a[i2][i3]) {
                    sb.insert(0, (char) (i2 + 48));
                    sb.append((char) (i3 + 48));
                    return;
                }
            }
        }
        throw com.google.c.k.a();
    }

    @Override // com.google.c.f.p
    com.google.c.a b() {
        return com.google.c.a.UPC_E;
    }

    public static String b(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c2 = cArr[5];
        switch (c2) {
            case '0':
            case '1':
            case '2':
                sb.append(cArr, 0, 2);
                sb.append(c2);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case '3':
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case '4':
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c2);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }
}

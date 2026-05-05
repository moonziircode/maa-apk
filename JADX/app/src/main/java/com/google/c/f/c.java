package com.google.c.f;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.R;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f9342a = {52, 289, 97, 352, 49, 304, R.styleable.AppCompatTheme_tooltipForegroundColor, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StringBuilder f9345d;
    private final int[] e;

    public c() {
        this(false);
    }

    public c(boolean z) {
        this(z, false);
    }

    public c(boolean z, boolean z2) {
        this.f9343b = z;
        this.f9344c = z2;
        this.f9345d = new StringBuilder(20);
        this.e = new int[9];
    }

    @Override // com.google.c.f.k
    public com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g, com.google.c.d {
        String string;
        int[] iArr = this.e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f9345d;
        sb.setLength(0);
        int iC = aVar.c(a(aVar, iArr)[1]);
        int iA = aVar.a();
        while (true) {
            a(aVar, iC, iArr);
            int iA2 = a(iArr);
            if (iA2 < 0) {
                throw com.google.c.k.a();
            }
            char cA = a(iA2);
            sb.append(cA);
            int i2 = iC;
            for (int i3 : iArr) {
                i2 += i3;
            }
            int iC2 = aVar.c(i2);
            if (cA == '*') {
                sb.setLength(sb.length() - 1);
                int i4 = 0;
                for (int i5 : iArr) {
                    i4 += i5;
                }
                int i6 = (iC2 - iC) - i4;
                if (iC2 != iA && (i6 << 1) < i4) {
                    throw com.google.c.k.a();
                }
                if (this.f9343b) {
                    int length = sb.length() - 1;
                    int iIndexOf = 0;
                    for (int i7 = 0; i7 < length; i7++) {
                        iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f9345d.charAt(i7));
                    }
                    if (sb.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                        throw com.google.c.d.a();
                    }
                    sb.setLength(length);
                }
                if (sb.length() == 0) {
                    throw com.google.c.k.a();
                }
                if (this.f9344c) {
                    string = a(sb);
                } else {
                    string = sb.toString();
                }
                float f = i;
                return new com.google.c.o(string, null, new com.google.c.q[]{new com.google.c.q((r2[1] + r2[0]) / 2.0f, f), new com.google.c.q(iC + (i4 / 2.0f), f)}, com.google.c.a.CODE_39);
            }
            iC = iC2;
        }
    }

    private static int[] a(com.google.c.c.a aVar, int[] iArr) throws com.google.c.k {
        int iA = aVar.a();
        int iC = aVar.c(0);
        int length = iArr.length;
        int i = iC;
        boolean z = false;
        int i2 = 0;
        while (iC < iA) {
            if (aVar.a(iC) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else {
                    if (a(iArr) == 148 && aVar.a(Math.max(0, i - ((iC - i) / 2)), i, false)) {
                        return new int[]{i, iC};
                    }
                    i += iArr[0] + iArr[1];
                    int i3 = i2 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i3);
                    iArr[i3] = 0;
                    iArr[i2] = 0;
                    i2--;
                }
                iArr[i2] = 1;
                z = !z;
            }
            iC++;
        }
        throw com.google.c.k.a();
    }

    private static int a(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        while (true) {
            int i2 = Reader.READ_DONE;
            for (int i3 : iArr) {
                if (i3 < i2 && i3 > i) {
                    i2 = i3;
                }
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                int i8 = iArr[i7];
                if (i8 > i2) {
                    i5 |= 1 << ((length - 1) - i7);
                    i4++;
                    i6 += i8;
                }
            }
            if (i4 == 3) {
                for (int i9 = 0; i9 < length && i4 > 0; i9++) {
                    int i10 = iArr[i9];
                    if (i10 > i2) {
                        i4--;
                        if ((i10 << 1) >= i6) {
                            return -1;
                        }
                    }
                }
                return i5;
            }
            if (i4 <= 3) {
                return -1;
            }
            i = i2;
        }
    }

    private static char a(int i) throws com.google.c.k {
        int i2 = 0;
        while (true) {
            int[] iArr = f9342a;
            if (i2 >= iArr.length) {
                if (i == 148) {
                    return '*';
                }
                throw com.google.c.k.a();
            }
            if (iArr[i2] == i) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i2);
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String a(java.lang.CharSequence r12) throws com.google.c.g {
        /*
            int r0 = r12.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r2 = 0
            r3 = 0
        Lb:
            if (r3 >= r0) goto Lbe
            char r4 = r12.charAt(r3)
            r5 = 47
            r6 = 37
            r7 = 36
            r8 = 43
            if (r4 == r8) goto L27
            if (r4 == r7) goto L27
            if (r4 == r6) goto L27
            if (r4 != r5) goto L22
            goto L27
        L22:
            r1.append(r4)
            goto Lb5
        L27:
            int r3 = r3 + 1
            char r9 = r12.charAt(r3)
            r10 = 90
            r11 = 65
            if (r4 == r7) goto Lab
            r7 = 79
            if (r4 == r6) goto L5d
            if (r4 == r8) goto L51
            if (r4 == r5) goto L3e
        L3b:
            r4 = 0
            goto Lb2
        L3e:
            if (r9 < r11) goto L46
            if (r9 > r7) goto L46
            int r9 = r9 + (-32)
            goto Lb1
        L46:
            if (r9 != r10) goto L4c
            r4 = 58
            goto Lb2
        L4c:
            com.google.c.g r12 = com.google.c.g.a()
            throw r12
        L51:
            if (r9 < r11) goto L58
            if (r9 > r10) goto L58
            int r9 = r9 + 32
            goto Lb1
        L58:
            com.google.c.g r12 = com.google.c.g.a()
            throw r12
        L5d:
            if (r9 < r11) goto L66
            r4 = 69
            if (r9 > r4) goto L66
            int r9 = r9 + (-38)
            goto Lb1
        L66:
            r4 = 70
            if (r9 < r4) goto L71
            r4 = 74
            if (r9 > r4) goto L71
            int r9 = r9 + (-11)
            goto Lb1
        L71:
            r4 = 75
            if (r9 < r4) goto L7a
            if (r9 > r7) goto L7a
            int r9 = r9 + 16
            goto Lb1
        L7a:
            r4 = 80
            if (r9 < r4) goto L85
            r4 = 84
            if (r9 > r4) goto L85
            int r9 = r9 + 43
            goto Lb1
        L85:
            r4 = 85
            if (r9 != r4) goto L8a
            goto L3b
        L8a:
            r4 = 86
            if (r9 != r4) goto L91
            r4 = 64
            goto Lb2
        L91:
            r4 = 87
            if (r9 != r4) goto L98
            r4 = 96
            goto Lb2
        L98:
            r4 = 88
            if (r9 == r4) goto La8
            r4 = 89
            if (r9 == r4) goto La8
            if (r9 != r10) goto La3
            goto La8
        La3:
            com.google.c.g r12 = com.google.c.g.a()
            throw r12
        La8:
            r4 = 127(0x7f, float:1.78E-43)
            goto Lb2
        Lab:
            if (r9 < r11) goto Lb9
            if (r9 > r10) goto Lb9
            int r9 = r9 + (-64)
        Lb1:
            char r4 = (char) r9
        Lb2:
            r1.append(r4)
        Lb5:
            int r3 = r3 + 1
            goto Lb
        Lb9:
            com.google.c.g r12 = com.google.c.g.a()
            throw r12
        Lbe:
            java.lang.String r12 = r1.toString()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.f.c.a(java.lang.CharSequence):java.lang.String");
    }
}

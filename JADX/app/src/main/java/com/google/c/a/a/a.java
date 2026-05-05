package com.google.c.a.a;

import com.google.c.c.b;
import com.google.c.c.b.c;
import com.google.c.c.e;
import com.google.c.g;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f9145a = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f9146b = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f9147c = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f9148d = {BuildConfig.FLAVOR, "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    private static final String[] e = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};
    private com.google.c.a.a f;

    /* JADX INFO: renamed from: com.google.c.a.a.a$a, reason: collision with other inner class name */
    private enum EnumC0193a {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    private static int a(int i, boolean z) {
        return ((z ? 88 : R.styleable.AppCompatTheme_tooltipForegroundColor) + (i << 4)) * i;
    }

    public e a(com.google.c.a.a aVar) throws g {
        this.f = aVar;
        boolean[] zArrC = c(a(aVar.d()));
        e eVar = new e(a(zArrC), b(zArrC), null, null);
        eVar.a(zArrC.length);
        return eVar;
    }

    private static String b(boolean[] zArr) {
        int length = zArr.length;
        EnumC0193a enumC0193aA = EnumC0193a.UPPER;
        EnumC0193a enumC0193a = EnumC0193a.UPPER;
        StringBuilder sb = new StringBuilder(20);
        int i = 0;
        while (i < length) {
            if (enumC0193a != EnumC0193a.BINARY) {
                int i2 = enumC0193a == EnumC0193a.DIGIT ? 4 : 5;
                if (length - i < i2) {
                    break;
                }
                int iA = a(zArr, i, i2);
                i += i2;
                String strA = a(enumC0193a, iA);
                if (strA.startsWith("CTRL_")) {
                    enumC0193aA = a(strA.charAt(5));
                    if (strA.charAt(6) != 'L') {
                        EnumC0193a enumC0193a2 = enumC0193a;
                        enumC0193a = enumC0193aA;
                        enumC0193aA = enumC0193a2;
                    }
                } else {
                    sb.append(strA);
                }
                enumC0193a = enumC0193aA;
            } else {
                if (length - i < 5) {
                    break;
                }
                int iA2 = a(zArr, i, 5);
                i += 5;
                if (iA2 == 0) {
                    if (length - i < 11) {
                        break;
                    }
                    iA2 = a(zArr, i, 11) + 31;
                    i += 11;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= iA2) {
                        break;
                    }
                    if (length - i < 8) {
                        i = length;
                        break;
                    }
                    sb.append((char) a(zArr, i, 8));
                    i += 8;
                    i3++;
                }
                enumC0193a = enumC0193aA;
            }
        }
        return sb.toString();
    }

    private static EnumC0193a a(char c2) {
        if (c2 == 'B') {
            return EnumC0193a.BINARY;
        }
        if (c2 == 'D') {
            return EnumC0193a.DIGIT;
        }
        if (c2 == 'P') {
            return EnumC0193a.PUNCT;
        }
        if (c2 == 'L') {
            return EnumC0193a.LOWER;
        }
        if (c2 == 'M') {
            return EnumC0193a.MIXED;
        }
        return EnumC0193a.UPPER;
    }

    /* JADX INFO: renamed from: com.google.c.a.a.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9149a;

        static {
            int[] iArr = new int[EnumC0193a.values().length];
            f9149a = iArr;
            try {
                iArr[EnumC0193a.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9149a[EnumC0193a.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9149a[EnumC0193a.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9149a[EnumC0193a.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9149a[EnumC0193a.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static String a(EnumC0193a enumC0193a, int i) {
        int i2 = AnonymousClass1.f9149a[enumC0193a.ordinal()];
        if (i2 == 1) {
            return f9145a[i];
        }
        if (i2 == 2) {
            return f9146b[i];
        }
        if (i2 == 3) {
            return f9147c[i];
        }
        if (i2 == 4) {
            return f9148d[i];
        }
        if (i2 == 5) {
            return e[i];
        }
        throw new IllegalStateException("Bad table");
    }

    private boolean[] c(boolean[] zArr) throws g {
        com.google.c.c.b.a aVar;
        int i = 8;
        if (this.f.a() <= 2) {
            i = 6;
            aVar = com.google.c.c.b.a.f9213c;
        } else if (this.f.a() <= 8) {
            aVar = com.google.c.c.b.a.g;
        } else if (this.f.a() <= 22) {
            i = 10;
            aVar = com.google.c.c.b.a.f9212b;
        } else {
            i = 12;
            aVar = com.google.c.c.b.a.f9211a;
        }
        int iB = this.f.b();
        int length = zArr.length / i;
        if (length < iB) {
            throw g.a();
        }
        int length2 = zArr.length % i;
        int[] iArr = new int[length];
        int i2 = 0;
        while (i2 < length) {
            iArr[i2] = a(zArr, length2, i);
            i2++;
            length2 += i;
        }
        try {
            new c(aVar).a(iArr, length - iB);
            int i3 = (1 << i) - 1;
            int i4 = 0;
            for (int i5 = 0; i5 < iB; i5++) {
                int i6 = iArr[i5];
                if (i6 == 0 || i6 == i3) {
                    throw g.a();
                }
                if (i6 == 1 || i6 == i3 - 1) {
                    i4++;
                }
            }
            boolean[] zArr2 = new boolean[(iB * i) - i4];
            int i7 = 0;
            for (int i8 = 0; i8 < iB; i8++) {
                int i9 = iArr[i8];
                if (i9 == 1 || i9 == i3 - 1) {
                    Arrays.fill(zArr2, i7, (i7 + i) - 1, i9 > 1);
                    i7 += i - 1;
                } else {
                    int i10 = i - 1;
                    while (i10 >= 0) {
                        int i11 = i7 + 1;
                        zArr2[i7] = ((1 << i10) & i9) != 0;
                        i10--;
                        i7 = i11;
                    }
                }
            }
            return zArr2;
        } catch (com.google.c.c.b.e e2) {
            throw g.a(e2);
        }
    }

    private boolean[] a(b bVar) {
        boolean zC = this.f.c();
        int iA = this.f.a();
        int i = (zC ? 11 : 14) + (iA << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[a(iA, zC)];
        int i2 = 2;
        if (zC) {
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                iArr[(i4 - i6) - 1] = (i5 - r12) - 1;
                iArr[i4 + i6] = (i6 / 15) + i6 + i5 + 1;
            }
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < iA) {
            int i9 = ((iA - i7) << i2) + (zC ? 9 : 12);
            int i10 = i7 << 1;
            int i11 = (i - 1) - i10;
            int i12 = 0;
            while (i12 < i9) {
                int i13 = i12 << 1;
                int i14 = 0;
                while (i14 < i2) {
                    int i15 = i10 + i14;
                    int i16 = i10 + i12;
                    zArr[i8 + i13 + i14] = bVar.a(iArr[i15], iArr[i16]);
                    int i17 = iArr[i16];
                    int i18 = i11 - i14;
                    zArr[(i9 * 2) + i8 + i13 + i14] = bVar.a(i17, iArr[i18]);
                    int i19 = i11 - i12;
                    zArr[(i9 * 4) + i8 + i13 + i14] = bVar.a(iArr[i18], iArr[i19]);
                    zArr[(i9 * 6) + i8 + i13 + i14] = bVar.a(iArr[i19], iArr[i15]);
                    i14++;
                    iA = iA;
                    zC = zC;
                    i2 = 2;
                }
                i12++;
                i2 = 2;
            }
            i8 += i9 << 3;
            i7++;
            i2 = 2;
        }
        return zArr;
    }

    private static int a(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    private static byte a(boolean[] zArr, int i) {
        int iA;
        int length = zArr.length - i;
        if (length >= 8) {
            iA = a(zArr, i, 8);
        } else {
            iA = a(zArr, i, length) << (8 - length);
        }
        return (byte) iA;
    }

    static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = a(zArr, i << 3);
        }
        return bArr;
    }
}

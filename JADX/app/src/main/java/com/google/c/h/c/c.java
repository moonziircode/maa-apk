package com.google.c.h.c;

import com.google.c.h.a.h;
import com.google.c.h.a.j;
import com.google.c.s;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9485a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    private static int a(b bVar) {
        return d.a(bVar) + d.b(bVar) + d.c(bVar) + d.d(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.c.h.c.f a(java.lang.String r7, com.google.c.h.a.f r8, java.util.Map<com.google.c.f, ?> r9) throws com.google.c.s {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.h.c.c.a(java.lang.String, com.google.c.h.a.f, java.util.Map):com.google.c.h.c.f");
    }

    private static j a(com.google.c.h.a.f fVar, h hVar, com.google.c.c.a aVar, com.google.c.c.a aVar2) throws s {
        return a(a(hVar, aVar, aVar2, a(a(hVar, aVar, aVar2, j.b(1)), fVar)), fVar);
    }

    private static int a(h hVar, com.google.c.c.a aVar, com.google.c.c.a aVar2, j jVar) {
        return aVar.a() + hVar.a(jVar) + aVar2.a();
    }

    static int a(int i) {
        int[] iArr = f9485a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    private static h a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && a(str)) {
            return h.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (a(cCharAt) == -1) {
                    return h.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return h.ALPHANUMERIC;
        }
        if (z2) {
            return h.NUMERIC;
        }
        return h.BYTE;
    }

    private static boolean a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static int a(com.google.c.c.a aVar, com.google.c.h.a.f fVar, j jVar, b bVar) throws s {
        int i = Reader.READ_DONE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            e.a(aVar, fVar, jVar, i3, bVar);
            int iA = a(bVar);
            if (iA < i) {
                i2 = i3;
                i = iA;
            }
        }
        return i2;
    }

    private static j a(int i, com.google.c.h.a.f fVar) throws s {
        for (int i2 = 1; i2 <= 40; i2++) {
            j jVarB = j.b(i2);
            if (a(i, jVarB, fVar)) {
                return jVarB;
            }
        }
        throw new s("Data too big");
    }

    private static boolean a(int i, j jVar, com.google.c.h.a.f fVar) {
        return jVar.c() - jVar.a(fVar).c() >= (i + 7) / 8;
    }

    static void a(int i, com.google.c.c.a aVar) throws s {
        int i2 = i << 3;
        if (aVar.a() > i2) {
            throw new s("data bits cannot fit in the QR Code" + aVar.a() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && aVar.a() < i2; i3++) {
            aVar.a(false);
        }
        int iA = aVar.a() & 7;
        if (iA > 0) {
            while (iA < 8) {
                aVar.a(false);
                iA++;
            }
        }
        int iB = i - aVar.b();
        for (int i4 = 0; i4 < iB; i4++) {
            aVar.b((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.a() != i2) {
            throw new s("Bits size does not equal capacity");
        }
    }

    static void a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws s {
        if (i4 >= i3) {
            throw new s("Block ID too large");
        }
        int i5 = i % i3;
        int i6 = i3 - i5;
        int i7 = i / i3;
        int i8 = i7 + 1;
        int i9 = i2 / i3;
        int i10 = i9 + 1;
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        if (i11 != i12) {
            throw new s("EC bytes mismatch");
        }
        if (i3 != i6 + i5) {
            throw new s("RS blocks mismatch");
        }
        if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
            throw new s("Total bytes mismatch");
        }
        if (i4 < i6) {
            iArr[0] = i9;
            iArr2[0] = i11;
        } else {
            iArr[0] = i10;
            iArr2[0] = i12;
        }
    }

    static com.google.c.c.a a(com.google.c.c.a aVar, int i, int i2, int i3) throws s {
        if (aVar.b() != i2) {
            throw new s("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            a(i, i2, i3, i5, iArr, iArr2);
            int i6 = iArr[0];
            byte[] bArr = new byte[i6];
            aVar.a(i4 << 3, bArr, 0, i6);
            byte[] bArrA = a(bArr, iArr2[0]);
            arrayList.add(new a(bArr, bArrA));
            iMax = Math.max(iMax, i6);
            iMax2 = Math.max(iMax2, bArrA.length);
            i4 += iArr[0];
        }
        if (i2 != i4) {
            throw new s("Data bytes does not match offset");
        }
        com.google.c.c.a aVar2 = new com.google.c.c.a();
        for (int i7 = 0; i7 < iMax; i7++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA2 = ((a) it.next()).a();
                if (i7 < bArrA2.length) {
                    aVar2.b(bArrA2[i7], 8);
                }
            }
        }
        for (int i8 = 0; i8 < iMax2; i8++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((a) it2.next()).b();
                if (i8 < bArrB.length) {
                    aVar2.b(bArrB[i8], 8);
                }
            }
        }
        if (i == aVar2.b()) {
            return aVar2;
        }
        throw new s("Interleaving error: " + i + " and " + aVar2.b() + " differ.");
    }

    static byte[] a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new com.google.c.c.b.d(com.google.c.c.b.a.e).a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    static void a(h hVar, com.google.c.c.a aVar) {
        aVar.b(hVar.a(), 4);
    }

    static void a(int i, j jVar, h hVar, com.google.c.c.a aVar) throws s {
        int iA = hVar.a(jVar);
        int i2 = 1 << iA;
        if (i >= i2) {
            throw new s(i + " is bigger than " + (i2 - 1));
        }
        aVar.b(i, iA);
    }

    /* JADX INFO: renamed from: com.google.c.h.c.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9486a;

        static {
            int[] iArr = new int[h.values().length];
            f9486a = iArr;
            try {
                iArr[h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9486a[h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9486a[h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9486a[h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void a(String str, h hVar, com.google.c.c.a aVar, String str2) throws s {
        int i = AnonymousClass1.f9486a[hVar.ordinal()];
        if (i == 1) {
            a((CharSequence) str, aVar);
            return;
        }
        if (i == 2) {
            b(str, aVar);
        } else if (i == 3) {
            a(str, aVar, str2);
        } else {
            if (i == 4) {
                a(str, aVar);
                return;
            }
            throw new s("Invalid mode: ".concat(String.valueOf(hVar)));
        }
    }

    static void a(CharSequence charSequence, com.google.c.c.a aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.b((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.b((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.b(iCharAt, 4);
                }
            }
        }
    }

    static void b(CharSequence charSequence, com.google.c.c.a aVar) throws s {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iA = a(charSequence.charAt(i));
            if (iA == -1) {
                throw new s();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iA2 = a(charSequence.charAt(i2));
                if (iA2 == -1) {
                    throw new s();
                }
                aVar.b((iA * 45) + iA2, 11);
                i += 2;
            } else {
                aVar.b(iA, 6);
                i = i2;
            }
        }
    }

    static void a(String str, com.google.c.c.a aVar, String str2) throws s {
        try {
            for (byte b2 : str.getBytes(str2)) {
                aVar.b(b2, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new s(e);
        }
    }

    static void a(String str, com.google.c.c.a aVar) throws s {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            if (bytes.length % 2 != 0) {
                throw new s("Kanji byte size not even");
            }
            int length = bytes.length - 1;
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                int i4 = 33088;
                if (i3 >= 33088 && i3 <= 40956) {
                    i = i3 - i4;
                } else if (i3 < 57408 || i3 > 60351) {
                    i = -1;
                } else {
                    i4 = 49472;
                    i = i3 - i4;
                }
                if (i == -1) {
                    throw new s("Invalid byte sequence");
                }
                aVar.b(((i >> 8) * 192) + (i & 255), 13);
            }
        } catch (UnsupportedEncodingException e) {
            throw new s(e);
        }
    }

    private static void a(com.google.c.c.d dVar, com.google.c.c.a aVar) {
        aVar.b(h.ECI.a(), 4);
        aVar.b(dVar.a(), 8);
    }
}

package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class hh {
    static int a(int i, byte[] bArr, int i2, int i3, je<?> jeVar, hg hgVar) {
        iy iyVar = (iy) jeVar;
        int iD = d(bArr, i2, hgVar);
        iyVar.d(hgVar.f6002a);
        while (iD < i3) {
            int iD2 = d(bArr, iD, hgVar);
            if (i != hgVar.f6002a) {
                break;
            }
            iD = d(bArr, iD2, hgVar);
            iyVar.d(hgVar.f6002a);
        }
        return iD;
    }

    static int a(int i, byte[] bArr, int i2, int i3, lj ljVar, hg hgVar) throws jh {
        if ((i >>> 3) == 0) {
            throw jh.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iE = e(bArr, i2, hgVar);
            ljVar.a(i, Long.valueOf(hgVar.f6003b));
            return iE;
        }
        if (i4 == 1) {
            ljVar.a(i, Long.valueOf(b(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iD = d(bArr, i2, hgVar);
            int i5 = hgVar.f6002a;
            if (i5 < 0) {
                throw jh.d();
            }
            if (i5 > bArr.length - iD) {
                throw jh.f();
            }
            if (i5 == 0) {
                ljVar.a(i, hu.f6015b);
            } else {
                ljVar.a(i, hu.a(bArr, iD, i5));
            }
            return iD + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw jh.b();
            }
            ljVar.a(i, Integer.valueOf(a(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        lj ljVarD = lj.d();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iD2 = d(bArr, i2, hgVar);
            int i8 = hgVar.f6002a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iD2;
                break;
            }
            i7 = i8;
            i2 = a(i8, bArr, iD2, i3, ljVarD, hgVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw jh.e();
        }
        ljVar.a(i, ljVarD);
        return i2;
    }

    static int a(int i, byte[] bArr, int i2, hg hgVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            hgVar.f6002a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            hgVar.f6002a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            hgVar.f6002a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            hgVar.f6002a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                hgVar.f6002a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int a(kq<?> kqVar, int i, byte[] bArr, int i2, int i3, je<?> jeVar, hg hgVar) throws IOException {
        int iA = a(kqVar, bArr, i2, i3, hgVar);
        jeVar.add(hgVar.f6004c);
        while (iA < i3) {
            int iD = d(bArr, iA, hgVar);
            if (i != hgVar.f6002a) {
                break;
            }
            iA = a(kqVar, bArr, iD, i3, hgVar);
            jeVar.add(hgVar.f6004c);
        }
        return iA;
    }

    static int a(kq kqVar, byte[] bArr, int i, int i2, int i3, hg hgVar) throws IOException {
        ki kiVar = (ki) kqVar;
        Object objA = kiVar.a();
        int iA = kiVar.a(objA, bArr, i, i2, i3, hgVar);
        kiVar.d(objA);
        hgVar.f6004c = objA;
        return iA;
    }

    static int a(kq kqVar, byte[] bArr, int i, int i2, hg hgVar) throws IOException {
        int iA = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iA = a(i3, bArr, iA, hgVar);
            i3 = hgVar.f6002a;
        }
        int i4 = iA;
        if (i3 < 0 || i3 > i2 - i4) {
            throw jh.f();
        }
        Object objA = kqVar.a();
        int i5 = i3 + i4;
        kqVar.a(objA, bArr, i4, i5, hgVar);
        kqVar.d(objA);
        hgVar.f6004c = objA;
        return i5;
    }

    static int a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int a(byte[] bArr, int i, hg hgVar) throws jh {
        int iD = d(bArr, i, hgVar);
        int i2 = hgVar.f6002a;
        if (i2 < 0) {
            throw jh.d();
        }
        if (i2 > bArr.length - iD) {
            throw jh.f();
        }
        if (i2 == 0) {
            hgVar.f6004c = hu.f6015b;
            return iD;
        }
        hgVar.f6004c = hu.a(bArr, iD, i2);
        return iD + i2;
    }

    static int a(byte[] bArr, int i, je<?> jeVar, hg hgVar) throws IOException {
        iy iyVar = (iy) jeVar;
        int iD = d(bArr, i, hgVar);
        int i2 = hgVar.f6002a + iD;
        while (iD < i2) {
            iD = d(bArr, iD, hgVar);
            iyVar.d(hgVar.f6002a);
        }
        if (iD == i2) {
            return iD;
        }
        throw jh.f();
    }

    static int b(byte[] bArr, int i, hg hgVar) throws jh {
        int iD = d(bArr, i, hgVar);
        int i2 = hgVar.f6002a;
        if (i2 < 0) {
            throw jh.d();
        }
        if (i2 == 0) {
            hgVar.f6004c = BuildConfig.FLAVOR;
            return iD;
        }
        hgVar.f6004c = new String(bArr, iD, i2, jf.f6066a);
        return iD + i2;
    }

    static long b(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int c(byte[] bArr, int i, hg hgVar) throws jh {
        int iD = d(bArr, i, hgVar);
        int i2 = hgVar.f6002a;
        if (i2 < 0) {
            throw jh.d();
        }
        if (i2 == 0) {
            hgVar.f6004c = BuildConfig.FLAVOR;
            return iD;
        }
        hgVar.f6004c = lx.b(bArr, iD, i2);
        return iD + i2;
    }

    static int d(byte[] bArr, int i, hg hgVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return a(b2, bArr, i2, hgVar);
        }
        hgVar.f6002a = b2;
        return i2;
    }

    static int e(byte[] bArr, int i, hg hgVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            hgVar.f6003b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        hgVar.f6003b = j2;
        return i3;
    }
}

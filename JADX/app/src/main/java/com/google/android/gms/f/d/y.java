package com.google.android.gms.f.d;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class y {
    static int a(int i, byte[] bArr, int i2, int i3, bq<?> bqVar, z zVar) {
        bk bkVar = (bk) bqVar;
        int iA = a(bArr, i2, zVar);
        while (true) {
            bkVar.c(zVar.f5709a);
            if (iA >= i3) {
                break;
            }
            int iA2 = a(bArr, iA, zVar);
            if (i != zVar.f5709a) {
                break;
            }
            iA = a(bArr, iA2, zVar);
        }
        return iA;
    }

    static int a(int i, byte[] bArr, int i2, int i3, ed edVar, z zVar) throws IOException {
        if ((i >>> 3) == 0) {
            throw br.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iB = b(bArr, i2, zVar);
            edVar.a(i, Long.valueOf(zVar.f5710b));
            return iB;
        }
        if (i4 == 1) {
            edVar.a(i, Long.valueOf(b(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iA = a(bArr, i2, zVar);
            int i5 = zVar.f5709a;
            edVar.a(i, i5 == 0 ? ad.f5365a : ad.a(bArr, iA, i5));
            return iA + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw br.b();
            }
            edVar.a(i, Integer.valueOf(a(bArr, i2)));
            return i2 + 4;
        }
        ed edVarB = ed.b();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iA2 = a(bArr, i2, zVar);
            int i8 = zVar.f5709a;
            i7 = i8;
            if (i8 == i6) {
                i2 = iA2;
                break;
            }
            int iA3 = a(i7, bArr, iA2, i3, edVarB, zVar);
            i7 = i8;
            i2 = iA3;
        }
        if (i2 > i3 || i7 != i6) {
            throw br.d();
        }
        edVar.a(i, edVarB);
        return i2;
    }

    static int a(int i, byte[] bArr, int i2, int i3, z zVar) throws br {
        if ((i >>> 3) == 0) {
            throw br.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return b(bArr, i2, zVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return a(bArr, i2, zVar) + zVar.f5709a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw br.b();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = a(bArr, i2, zVar);
            i6 = zVar.f5709a;
            if (i6 == i5) {
                break;
            }
            i2 = a(i6, bArr, i2, i3, zVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw br.d();
        }
        return i2;
    }

    static int a(int i, byte[] bArr, int i2, z zVar) {
        int i3;
        int i4;
        int i5 = i & 127;
        int i6 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            int i7 = i5 | ((b2 & 127) << 7);
            int i8 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 >= 0) {
                i3 = b3 << 14;
            } else {
                i5 = i7 | ((b3 & 127) << 14);
                i6 = i8 + 1;
                byte b4 = bArr[i8];
                if (b4 >= 0) {
                    i4 = b4 << 21;
                } else {
                    i7 = i5 | ((b4 & 127) << 21);
                    i8 = i6 + 1;
                    byte b5 = bArr[i6];
                    if (b5 >= 0) {
                        i3 = b5 << 28;
                    } else {
                        int i9 = i7 | ((b5 & 127) << 28);
                        while (true) {
                            int i10 = i8 + 1;
                            if (bArr[i8] >= 0) {
                                zVar.f5709a = i9;
                                return i10;
                            }
                            i8 = i10;
                        }
                    }
                }
            }
            zVar.f5709a = i7 | i3;
            return i8;
        }
        i4 = b2 << 7;
        zVar.f5709a = i5 | i4;
        return i6;
    }

    static int a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int a(byte[] bArr, int i, bq<?> bqVar, z zVar) throws IOException {
        bk bkVar = (bk) bqVar;
        int iA = a(bArr, i, zVar);
        int i2 = zVar.f5709a + iA;
        while (iA < i2) {
            iA = a(bArr, iA, zVar);
            bkVar.c(zVar.f5709a);
        }
        if (iA == i2) {
            return iA;
        }
        throw br.a();
    }

    static int a(byte[] bArr, int i, z zVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return a(b2, bArr, i2, zVar);
        }
        zVar.f5709a = b2;
        return i2;
    }

    static int b(byte[] bArr, int i, z zVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zVar.f5710b = j;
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
        zVar.f5710b = j2;
        return i3;
    }

    static long b(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static double c(byte[] bArr, int i) {
        return Double.longBitsToDouble(b(bArr, i));
    }

    static int c(byte[] bArr, int i, z zVar) {
        int iA = a(bArr, i, zVar);
        int i2 = zVar.f5709a;
        if (i2 == 0) {
            zVar.f5711c = BuildConfig.FLAVOR;
            return iA;
        }
        zVar.f5711c = new String(bArr, iA, i2, bl.f5452a);
        return iA + i2;
    }

    static float d(byte[] bArr, int i) {
        return Float.intBitsToFloat(a(bArr, i));
    }

    static int d(byte[] bArr, int i, z zVar) throws IOException {
        int iA = a(bArr, i, zVar);
        int i2 = zVar.f5709a;
        if (i2 == 0) {
            zVar.f5711c = BuildConfig.FLAVOR;
            return iA;
        }
        int i3 = iA + i2;
        if (!el.a(bArr, iA, i3)) {
            throw br.e();
        }
        zVar.f5711c = new String(bArr, iA, i2, bl.f5452a);
        return i3;
    }

    static int e(byte[] bArr, int i, z zVar) {
        int iA = a(bArr, i, zVar);
        int i2 = zVar.f5709a;
        if (i2 == 0) {
            zVar.f5711c = ad.f5365a;
            return iA;
        }
        zVar.f5711c = ad.a(bArr, iA, i2);
        return iA + i2;
    }
}

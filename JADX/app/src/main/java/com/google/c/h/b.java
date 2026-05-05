package com.google.c.h;

import com.google.c.f;
import com.google.c.h.c.c;
import com.google.c.s;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public com.google.c.c.b a(String str, com.google.c.a aVar, int i, int i2) throws s {
        return a(str, aVar, i, i2, null);
    }

    public com.google.c.c.b a(String str, com.google.c.a aVar, int i, int i2, Map<f, ?> map) throws s {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.c.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(aVar)));
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        }
        com.google.c.h.a.f fVarValueOf = com.google.c.h.a.f.L;
        int i3 = 4;
        if (map != null) {
            if (map.containsKey(f.ERROR_CORRECTION)) {
                fVarValueOf = com.google.c.h.a.f.valueOf(map.get(f.ERROR_CORRECTION).toString());
            }
            if (map.containsKey(f.MARGIN)) {
                i3 = Integer.parseInt(map.get(f.MARGIN).toString());
            }
        }
        return a(c.a(str, fVarValueOf, map), i, i2, i3);
    }

    private static com.google.c.c.b a(com.google.c.h.c.f fVar, int i, int i2, int i3) {
        com.google.c.h.c.b bVarA = fVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iB = bVarA.b();
        int iA = bVarA.a();
        int i4 = i3 << 1;
        int i5 = iB + i4;
        int i6 = i4 + iA;
        int iMax = Math.max(i, i5);
        int iMax2 = Math.max(i2, i6);
        int iMin = Math.min(iMax / i5, iMax2 / i6);
        int i7 = (iMax - (iB * iMin)) / 2;
        int i8 = (iMax2 - (iA * iMin)) / 2;
        com.google.c.c.b bVar = new com.google.c.c.b(iMax, iMax2);
        int i9 = 0;
        while (i9 < iA) {
            int i10 = i7;
            int i11 = 0;
            while (i11 < iB) {
                if (bVarA.a(i11, i9) == 1) {
                    bVar.a(i10, i8, iMin, iMin);
                }
                i11++;
                i10 += iMin;
            }
            i9++;
            i8 += iMin;
        }
        return bVar;
    }
}

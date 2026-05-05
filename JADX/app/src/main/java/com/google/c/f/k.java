package com.google.c.f;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements com.google.c.m {
    public abstract com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g, com.google.c.d;

    @Override // com.google.c.m
    public void a() {
    }

    @Override // com.google.c.m
    public com.google.c.o a(com.google.c.c cVar) throws com.google.c.k, com.google.c.g {
        return a(cVar, null);
    }

    @Override // com.google.c.m
    public com.google.c.o a(com.google.c.c cVar, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g {
        try {
            return b(cVar, map);
        } catch (com.google.c.k e) {
            if ((map != null && map.containsKey(com.google.c.e.TRY_HARDER)) && cVar.d()) {
                com.google.c.c cVarE = cVar.e();
                com.google.c.o oVarB = b(cVarE, map);
                Map<com.google.c.p, Object> mapE = oVarB.e();
                int iIntValue = 270;
                if (mapE != null && mapE.containsKey(com.google.c.p.ORIENTATION)) {
                    iIntValue = (((Integer) mapE.get(com.google.c.p.ORIENTATION)).intValue() + 270) % 360;
                }
                oVarB.a(com.google.c.p.ORIENTATION, Integer.valueOf(iIntValue));
                com.google.c.q[] qVarArrC = oVarB.c();
                if (qVarArrC != null) {
                    int iB = cVarE.b();
                    for (int i = 0; i < qVarArrC.length; i++) {
                        qVarArrC[i] = new com.google.c.q((iB - qVarArrC[i].b()) - 1.0f, qVarArrC[i].a());
                    }
                }
                return oVarB;
            }
            throw e;
        }
    }

    private com.google.c.o b(com.google.c.c cVar, Map<com.google.c.e, ?> map) throws com.google.c.k {
        Map<com.google.c.e, ?> map2;
        int i;
        Map<com.google.c.e, ?> map3 = map;
        int iA = cVar.a();
        int iB = cVar.b();
        com.google.c.c.a aVar = new com.google.c.c.a(iA);
        char c2 = 0;
        int i2 = 1;
        boolean z = map3 != null && map3.containsKey(com.google.c.e.TRY_HARDER);
        int iMax = Math.max(1, iB >> (z ? 8 : 5));
        int i3 = z ? iB : 15;
        int i4 = iB / 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i6 / 2;
            if (!((i5 & 1) == 0)) {
                i7 = -i7;
            }
            int i8 = (i7 * iMax) + i4;
            if (i8 < 0 || i8 >= iB) {
                break;
            }
            try {
                aVar = cVar.a(i8, aVar);
                int i9 = 0;
                while (i9 < 2) {
                    if (i9 == i2) {
                        aVar.e();
                        if (map3 != null && map3.containsKey(com.google.c.e.NEED_RESULT_POINT_CALLBACK)) {
                            EnumMap enumMap = new EnumMap(com.google.c.e.class);
                            enumMap.putAll(map3);
                            enumMap.remove(com.google.c.e.NEED_RESULT_POINT_CALLBACK);
                            map3 = enumMap;
                        }
                    }
                    try {
                        com.google.c.o oVarA = a(i8, aVar, map3);
                        if (i9 == i2) {
                            oVarA.a(com.google.c.p.ORIENTATION, 180);
                            com.google.c.q[] qVarArrC = oVarA.c();
                            if (qVarArrC != null) {
                                map2 = map3;
                                float f = iA;
                                try {
                                    i = iA;
                                    try {
                                        qVarArrC[0] = new com.google.c.q((f - qVarArrC[c2].a()) - 1.0f, qVarArrC[c2].b());
                                    } catch (com.google.c.n unused) {
                                        i9++;
                                        map3 = map2;
                                        iA = i;
                                        c2 = 0;
                                        i2 = 1;
                                    }
                                    try {
                                        qVarArrC[1] = new com.google.c.q((f - qVarArrC[1].a()) - 1.0f, qVarArrC[1].b());
                                    } catch (com.google.c.n unused2) {
                                        continue;
                                        i9++;
                                        map3 = map2;
                                        iA = i;
                                        c2 = 0;
                                        i2 = 1;
                                    }
                                } catch (com.google.c.n unused3) {
                                    i = iA;
                                    i9++;
                                    map3 = map2;
                                    iA = i;
                                    c2 = 0;
                                    i2 = 1;
                                }
                            }
                        }
                        return oVarA;
                    } catch (com.google.c.n unused4) {
                        map2 = map3;
                    }
                }
            } catch (com.google.c.k unused5) {
            }
            i5 = i6;
            iA = iA;
            c2 = 0;
            i2 = 1;
        }
        throw com.google.c.k.a();
    }

    protected static void a(com.google.c.c.a aVar, int i, int[] iArr) throws com.google.c.k {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iA = aVar.a();
        if (i >= iA) {
            throw com.google.c.k.a();
        }
        boolean z = !aVar.a(i);
        while (i < iA) {
            if (aVar.a(i) == z) {
                i2++;
                if (i2 == length) {
                    break;
                }
                iArr[i2] = 1;
                z = !z;
            } else {
                iArr[i2] = iArr[i2] + 1;
            }
            i++;
        }
        if (i2 != length) {
            if (i2 != length - 1 || i != iA) {
                throw com.google.c.k.a();
            }
        }
    }

    protected static void b(com.google.c.c.a aVar, int i, int[] iArr) throws com.google.c.k {
        int length = iArr.length;
        boolean zA = aVar.a(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.a(i) != zA) {
                length--;
                zA = !zA;
            }
        }
        if (length >= 0) {
            throw com.google.c.k.a();
        }
        a(aVar, i + 1, iArr);
    }

    protected static float a(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }
}

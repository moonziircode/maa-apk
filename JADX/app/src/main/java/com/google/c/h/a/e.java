package com.google.c.h.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b.c f9443a = new com.google.c.c.b.c(com.google.c.c.b.a.e);

    public com.google.c.c.e a(com.google.c.c.b bVar, Map<com.google.c.e, ?> map) throws com.google.c.g, com.google.c.d {
        com.google.c.d e;
        a aVar = new a(bVar);
        com.google.c.g gVar = null;
        try {
            return a(aVar, map);
        } catch (com.google.c.d e2) {
            e = e2;
            try {
                aVar.d();
                aVar.a(true);
                aVar.b();
                aVar.a();
                aVar.e();
                com.google.c.c.e eVarA = a(aVar, map);
                eVarA.a(new i(true));
                return eVarA;
            } catch (com.google.c.d | com.google.c.g unused) {
                if (gVar != null) {
                    throw gVar;
                }
                throw e;
            }
        } catch (com.google.c.g e3) {
            e = null;
            gVar = e3;
            aVar.d();
            aVar.a(true);
            aVar.b();
            aVar.a();
            aVar.e();
            com.google.c.c.e eVarA2 = a(aVar, map);
            eVarA2.a(new i(true));
            return eVarA2;
        }
    }

    private com.google.c.c.e a(a aVar, Map<com.google.c.e, ?> map) throws com.google.c.g, com.google.c.d {
        j jVarB = aVar.b();
        f fVarA = aVar.a().a();
        b[] bVarArrA = b.a(aVar.c(), jVarB, fVarA);
        int iA = 0;
        for (b bVar : bVarArrA) {
            iA += bVar.a();
        }
        byte[] bArr = new byte[iA];
        int i = 0;
        for (b bVar2 : bVarArrA) {
            byte[] bArrB = bVar2.b();
            int iA2 = bVar2.a();
            a(bArrB, iA2);
            int i2 = 0;
            while (i2 < iA2) {
                bArr[i] = bArrB[i2];
                i2++;
                i++;
            }
        }
        return d.a(bArr, jVarB, fVarA, map);
    }

    private void a(byte[] bArr, int i) throws com.google.c.d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f9443a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (com.google.c.c.b.e unused) {
            throw com.google.c.d.a();
        }
    }
}

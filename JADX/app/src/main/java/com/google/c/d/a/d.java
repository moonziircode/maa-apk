package com.google.c.d.a;

import com.google.c.g;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b.c f9261a = new com.google.c.c.b.c(com.google.c.c.b.a.f);

    public com.google.c.c.e a(com.google.c.c.b bVar) throws g, com.google.c.d {
        a aVar = new a(bVar);
        b[] bVarArrA = b.a(aVar.b(), aVar.a());
        int iA = 0;
        for (b bVar2 : bVarArrA) {
            iA += bVar2.a();
        }
        byte[] bArr = new byte[iA];
        int length = bVarArrA.length;
        for (int i = 0; i < length; i++) {
            b bVar3 = bVarArrA[i];
            byte[] bArrB = bVar3.b();
            int iA2 = bVar3.a();
            a(bArrB, iA2);
            for (int i2 = 0; i2 < iA2; i2++) {
                bArr[(i2 * length) + i] = bArrB[i2];
            }
        }
        return c.a(bArr);
    }

    private void a(byte[] bArr, int i) throws com.google.c.d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f9261a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (com.google.c.c.b.e unused) {
            throw com.google.c.d.a();
        }
    }
}

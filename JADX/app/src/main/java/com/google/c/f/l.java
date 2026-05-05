package com.google.c.f;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f9362a = new e();

    @Override // com.google.c.f.p
    public com.google.c.o a(int i, com.google.c.c.a aVar, int[] iArr, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g, com.google.c.d {
        return a(this.f9362a.a(i, aVar, iArr, map));
    }

    @Override // com.google.c.f.p, com.google.c.f.k
    public com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g, com.google.c.d {
        return a(this.f9362a.a(i, aVar, map));
    }

    @Override // com.google.c.f.k, com.google.c.m
    public com.google.c.o a(com.google.c.c cVar) throws com.google.c.k, com.google.c.g {
        return a(this.f9362a.a(cVar));
    }

    @Override // com.google.c.f.k, com.google.c.m
    public com.google.c.o a(com.google.c.c cVar, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g {
        return a(this.f9362a.a(cVar, map));
    }

    @Override // com.google.c.f.p
    com.google.c.a b() {
        return com.google.c.a.UPC_A;
    }

    @Override // com.google.c.f.p
    protected int a(com.google.c.c.a aVar, int[] iArr, StringBuilder sb) throws com.google.c.k {
        return this.f9362a.a(aVar, iArr, sb);
    }

    private static com.google.c.o a(com.google.c.o oVar) throws com.google.c.g {
        String strA = oVar.a();
        if (strA.charAt(0) == '0') {
            com.google.c.o oVar2 = new com.google.c.o(strA.substring(1), null, oVar.c(), com.google.c.a.UPC_A);
            if (oVar.e() != null) {
                oVar2.a(oVar.e());
            }
            return oVar2;
        }
        throw com.google.c.g.a();
    }
}

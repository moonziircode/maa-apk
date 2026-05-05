package com.google.c.f.a.a.a;

/* JADX INFO: loaded from: classes.dex */
final class c extends h {
    c(com.google.c.c.a aVar) {
        super(aVar);
    }

    @Override // com.google.c.f.a.a.a.j
    public String a() throws com.google.c.k, com.google.c.g {
        if (b().a() < 48) {
            throw com.google.c.k.a();
        }
        StringBuilder sb = new StringBuilder();
        b(sb, 8);
        int iA = c().a(48, 2);
        sb.append("(392");
        sb.append(iA);
        sb.append(')');
        sb.append(c().a(50, (String) null).a());
        return sb.toString();
    }
}

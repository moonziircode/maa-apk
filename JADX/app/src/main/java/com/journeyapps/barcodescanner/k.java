package com.journeyapps.barcodescanner;

/* JADX INFO: loaded from: classes2.dex */
public class k extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11046a;

    public k(com.google.c.m mVar) {
        super(mVar);
        this.f11046a = true;
    }

    @Override // com.journeyapps.barcodescanner.e
    protected com.google.c.c b(com.google.c.i iVar) {
        if (this.f11046a) {
            this.f11046a = false;
            return new com.google.c.c(new com.google.c.c.j(iVar.c()));
        }
        this.f11046a = true;
        return new com.google.c.c(new com.google.c.c.j(iVar));
    }
}

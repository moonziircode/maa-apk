package com.google.firebase.installations;

import com.google.android.gms.j.m;

/* JADX INFO: loaded from: classes.dex */
class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f10173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<h> f10174b;

    public f(k kVar, m<h> mVar) {
        this.f10173a = kVar;
        this.f10174b = mVar;
    }

    @Override // com.google.firebase.installations.j
    public boolean a(com.google.firebase.installations.b.d dVar) {
        if (!dVar.i() || this.f10173a.a(dVar)) {
            return false;
        }
        this.f10174b.a(h.d().a(dVar.c()).a(dVar.e()).b(dVar.f()).a());
        return true;
    }

    @Override // com.google.firebase.installations.j
    public boolean a(Exception exc) {
        this.f10174b.b(exc);
        return true;
    }
}

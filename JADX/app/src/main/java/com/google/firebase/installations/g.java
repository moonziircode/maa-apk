package com.google.firebase.installations;

import com.google.android.gms.j.m;

/* JADX INFO: loaded from: classes.dex */
class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final m<String> f10175a;

    @Override // com.google.firebase.installations.j
    public boolean a(Exception exc) {
        return false;
    }

    public g(m<String> mVar) {
        this.f10175a = mVar;
    }

    @Override // com.google.firebase.installations.j
    public boolean a(com.google.firebase.installations.b.d dVar) {
        if (!dVar.k() && !dVar.i() && !dVar.j()) {
            return false;
        }
        this.f10175a.b(dVar.a());
        return true;
    }
}

package com.google.android.gms.measurement.internal;

import com.google.android.gms.f.j.oo;

/* JADX INFO: loaded from: classes.dex */
final class fk implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f7825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kk f7826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ fr f7827c;

    fk(fr frVar, u uVar, kk kkVar) {
        this.f7827c = frVar;
        this.f7825a = uVar;
        this.f7826b = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVarB = this.f7827c.b(this.f7825a, this.f7826b);
        oo.c();
        if (this.f7827c.f7845a.f().e(null, da.av)) {
            this.f7827c.c(uVarB, this.f7826b);
        } else {
            this.f7827c.d(uVarB, this.f7826b);
        }
    }
}

package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class jb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f8067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f8068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ jc f8069c;

    jb(jc jcVar, long j, long j2) {
        this.f8069c = jcVar;
        this.f8067a = j;
        this.f8068b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8069c.f8070a.s.z_().b(new Runnable() { // from class: com.google.android.gms.measurement.internal.ja
            @Override // java.lang.Runnable
            public final void run() {
                jb jbVar = this.f8066a;
                jc jcVar = jbVar.f8069c;
                long j = jbVar.f8067a;
                long j2 = jbVar.f8068b;
                jcVar.f8070a.u_();
                jcVar.f8070a.s.y_().J_().a("Application going to the background");
                boolean z = true;
                jcVar.f8070a.s.m().l.a(true);
                Bundle bundle = new Bundle();
                if (!jcVar.f8070a.s.f().h()) {
                    jcVar.f8070a.f8079b.a(j2);
                    if (jcVar.f8070a.s.f().e(null, da.ag)) {
                        je jeVar = jcVar.f8070a.f8079b;
                        long j3 = jeVar.f8074b;
                        jeVar.f8074b = j2;
                        bundle.putLong("_et", j2 - j3);
                        kd.a(jcVar.f8070a.s.r().a(true), bundle, true);
                    } else {
                        z = false;
                    }
                    jcVar.f8070a.f8079b.a(false, z, j2);
                }
                jcVar.f8070a.s.p().a("auto", "_ab", j, bundle);
            }
        });
    }
}

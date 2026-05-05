package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class jg extends ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final jf f8078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final je f8079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final jc f8080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f8081d;

    jg(ey eyVar) {
        super(eyVar);
        this.f8078a = new jf(this);
        this.f8079b = new je(this);
        this.f8080c = new jc(this);
    }

    static /* synthetic */ void a(jg jgVar, long j) {
        jgVar.u_();
        jgVar.d();
        jgVar.s.y_().h().a("Activity paused, time", Long.valueOf(j));
        jgVar.f8080c.a(j);
        if (jgVar.s.f().h()) {
            jgVar.f8079b.a(j);
        }
    }

    static /* synthetic */ void b(jg jgVar, long j) {
        jgVar.u_();
        jgVar.d();
        jgVar.s.y_().h().a("Activity resumed, time", Long.valueOf(j));
        if (jgVar.s.f().h() || jgVar.s.m().l.a()) {
            jgVar.f8079b.b(j);
        }
        jgVar.f8080c.a();
        jf jfVar = jgVar.f8078a;
        jfVar.f8077a.u_();
        if (jfVar.f8077a.s.D()) {
            jfVar.a(jfVar.f8077a.s.c().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        u_();
        if (this.f8081d == null) {
            this.f8081d = new com.google.android.gms.f.j.ba(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.ef
    protected final boolean j() {
        return false;
    }
}

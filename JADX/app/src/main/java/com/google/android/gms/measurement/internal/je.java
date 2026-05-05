package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.f.j.nj;

/* JADX INFO: loaded from: classes.dex */
final class je {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f8073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f8074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ jg f8075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f8076d;

    public je(jg jgVar) {
        this.f8075c = jgVar;
        this.f8076d = new jd(this, jgVar.s);
        long jB = jgVar.s.c().b();
        this.f8073a = jB;
        this.f8074b = jB;
    }

    final void a() {
        this.f8076d.a();
        this.f8073a = 0L;
        this.f8074b = 0L;
    }

    final void a(long j) {
        this.f8076d.a();
    }

    public final boolean a(boolean z, boolean z2, long j) {
        this.f8075c.u_();
        this.f8075c.k();
        nj.c();
        if (!this.f8075c.s.f().e(null, da.aj) || this.f8075c.s.D()) {
            this.f8075c.s.m().j.a(this.f8075c.s.c().a());
        }
        long j2 = j - this.f8073a;
        if (!z && j2 < 1000) {
            this.f8075c.s.y_().h().a("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.f8074b;
            this.f8074b = j;
        }
        this.f8075c.s.y_().h().a("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        kd.a(this.f8075c.s.r().a(!this.f8075c.s.f().h()), bundle, true);
        if (!this.f8075c.s.f().e(null, da.T) && z2) {
            bundle.putLong("_fr", 1L);
        }
        if (!this.f8075c.s.f().e(null, da.T) || !z2) {
            this.f8075c.s.p().c("auto", "_e", bundle);
        }
        this.f8073a = j;
        this.f8076d.a();
        this.f8076d.a(3600000L);
        return true;
    }

    final void b(long j) {
        this.f8075c.u_();
        this.f8076d.a();
        this.f8073a = j;
        this.f8074b = j;
    }
}

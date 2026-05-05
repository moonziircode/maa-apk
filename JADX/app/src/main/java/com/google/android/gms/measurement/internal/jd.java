package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class jd extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ je f8072a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    jd(je jeVar, fu fuVar) {
        super(fuVar);
        this.f8072a = jeVar;
    }

    @Override // com.google.android.gms.measurement.internal.n
    public final void b() {
        je jeVar = this.f8072a;
        jeVar.f8075c.u_();
        jeVar.a(false, false, jeVar.f8075c.s.c().b());
        jeVar.f8075c.s.d().a(jeVar.f8075c.s.c().b());
    }
}

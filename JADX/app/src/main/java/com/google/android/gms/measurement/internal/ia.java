package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ia extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ir f7998a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ia(ir irVar, fu fuVar) {
        super(fuVar);
        this.f7998a = irVar;
    }

    @Override // com.google.android.gms.measurement.internal.n
    public final void b() {
        ir irVar = this.f7998a;
        irVar.u_();
        if (irVar.q()) {
            irVar.s.y_().h().a("Inactivity, disconnecting from the service");
            irVar.h();
        }
    }
}

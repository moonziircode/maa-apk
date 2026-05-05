package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class jj extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jk f8086a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    jj(jk jkVar, fu fuVar) {
        super(fuVar);
        this.f8086a = jkVar;
    }

    @Override // com.google.android.gms.measurement.internal.n
    public final void b() {
        this.f8086a.d();
        this.f8086a.s.y_().h().a("Starting upload from DelayedRunnable");
        this.f8086a.f.x();
    }
}

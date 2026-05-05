package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
abstract class ef extends de {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7752a;

    ef(ey eyVar) {
        super(eyVar);
        this.s.A();
    }

    protected void i() {
    }

    protected abstract boolean j();

    protected final void k() {
        if (!n()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void l() {
        if (this.f7752a) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.s.z();
        this.f7752a = true;
    }

    final boolean n() {
        return this.f7752a;
    }

    public final void m() {
        if (this.f7752a) {
            throw new IllegalStateException("Can't initialize twice");
        }
        i();
        this.s.z();
        this.f7752a = true;
    }
}

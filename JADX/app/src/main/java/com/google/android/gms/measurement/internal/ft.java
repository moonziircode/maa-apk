package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
abstract class ft extends fs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7848a;

    ft(ey eyVar) {
        super(eyVar);
        this.s.A();
    }

    protected void e() {
    }

    protected abstract boolean f();

    protected final void m() {
        if (!q()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    final boolean q() {
        return this.f7848a;
    }

    public final void o() {
        if (this.f7848a) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (f()) {
            return;
        }
        this.s.z();
        this.f7848a = true;
    }

    public final void p() {
        if (this.f7848a) {
            throw new IllegalStateException("Can't initialize twice");
        }
        e();
        this.s.z();
        this.f7848a = true;
    }
}

package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
abstract class jm extends jl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8090a;

    jm(jw jwVar) {
        super(jwVar);
        this.f.v();
    }

    protected abstract boolean m();

    protected final void v() {
        if (!x()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    final boolean x() {
        return this.f8090a;
    }

    public final void w() {
        if (this.f8090a) {
            throw new IllegalStateException("Can't initialize twice");
        }
        m();
        this.f.u();
        this.f8090a = true;
    }
}

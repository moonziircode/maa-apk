package com.google.android.gms.f.g;

/* JADX INFO: loaded from: classes.dex */
final class w extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f5773a = new v();

    w() {
    }

    @Override // com.google.android.gms.f.g.t
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f5773a.a(th, true).add(th2);
    }
}

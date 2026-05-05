package com.google.android.gms.f.k;

/* JADX INFO: loaded from: classes.dex */
final class v extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f6357a = new u();

    v() {
    }

    @Override // com.google.android.gms.f.k.s
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f6357a.a(th, true).add(th2);
    }
}

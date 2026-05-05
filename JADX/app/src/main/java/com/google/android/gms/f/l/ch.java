package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
final class ch extends ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cg f6422a = new cg();

    ch() {
    }

    @Override // com.google.android.gms.f.l.ce
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f6422a.a(th, true).add(th2);
    }
}

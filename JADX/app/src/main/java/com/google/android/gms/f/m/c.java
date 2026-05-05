package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
final class c extends hz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f7108a = new b();

    c() {
    }

    @Override // com.google.android.gms.f.m.hz
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f7108a.a(th, true).add(th2);
    }
}

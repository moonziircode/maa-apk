package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ w f5059a;

    x(w wVar) {
        this.f5059a = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5059a.f5058a.f5030c.a(String.valueOf(this.f5059a.f5058a.f5030c.getClass().getName()).concat(" disconnecting because it was signed out."));
    }
}

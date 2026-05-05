package com.google.android.gms.j;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class an implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ aj f7440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Callable f7441b;

    an(aj ajVar, Callable callable) {
        this.f7440a = ajVar;
        this.f7441b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7440a.a(this.f7441b.call());
        } catch (Exception e) {
            this.f7440a.a(e);
        } catch (Throwable th) {
            this.f7440a.a((Exception) new RuntimeException(th));
        }
    }
}

package com.google.android.gms.j;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
final class ad implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ l f7424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ ae f7425b;

    ad(ae aeVar, l lVar) {
        this.f7425b = aeVar;
        this.f7424a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            l lVarThen = this.f7425b.f7427b.then(this.f7424a.d());
            if (lVarThen == null) {
                this.f7425b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            lVarThen.a(n.f7446b, (h) this.f7425b);
            lVarThen.a(n.f7446b, (g) this.f7425b);
            lVarThen.a(n.f7446b, (e) this.f7425b);
        } catch (j e) {
            if (e.getCause() instanceof Exception) {
                this.f7425b.onFailure((Exception) e.getCause());
            } else {
                this.f7425b.onFailure(e);
            }
        } catch (CancellationException unused) {
            this.f7425b.a();
        } catch (Exception e2) {
            this.f7425b.onFailure(e2);
        }
    }
}

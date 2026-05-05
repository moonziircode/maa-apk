package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ l f7463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ s f7464b;

    u(s sVar, l lVar) {
        this.f7464b = sVar;
        this.f7463a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            l lVar = (l) this.f7464b.f7459b.then(this.f7463a);
            if (lVar == null) {
                this.f7464b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            lVar.a(n.f7446b, (h) this.f7464b);
            lVar.a(n.f7446b, (g) this.f7464b);
            lVar.a(n.f7446b, (e) this.f7464b);
        } catch (j e) {
            if (e.getCause() instanceof Exception) {
                this.f7464b.f7460c.a((Exception) e.getCause());
            } else {
                this.f7464b.f7460c.a((Exception) e);
            }
        } catch (Exception e2) {
            this.f7464b.f7460c.a(e2);
        }
    }
}

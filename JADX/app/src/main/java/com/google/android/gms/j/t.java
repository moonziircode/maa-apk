package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ l f7461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ r f7462b;

    t(r rVar, l lVar) {
        this.f7462b = rVar;
        this.f7461a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7461a.c()) {
            this.f7462b.f7457c.f();
            return;
        }
        try {
            this.f7462b.f7457c.a(this.f7462b.f7456b.then(this.f7461a));
        } catch (j e) {
            if (e.getCause() instanceof Exception) {
                this.f7462b.f7457c.a((Exception) e.getCause());
            } else {
                this.f7462b.f7457c.a((Exception) e);
            }
        } catch (Exception e2) {
            this.f7462b.f7457c.a(e2);
        }
    }
}

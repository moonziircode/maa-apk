package com.a.a;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class f implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f3622a;

    public f(final Handler handler) {
        this.f3622a = new Executor() { // from class: com.a.a.f.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    @Override // com.a.a.q
    public void a(n<?> nVar, p<?> pVar) {
        a(nVar, pVar, null);
    }

    @Override // com.a.a.q
    public void a(n<?> nVar, p<?> pVar, Runnable runnable) {
        nVar.markDelivered();
        nVar.addMarker("post-response");
        this.f3622a.execute(new a(nVar, pVar, runnable));
    }

    @Override // com.a.a.q
    public void a(n<?> nVar, u uVar) {
        nVar.addMarker("post-error");
        this.f3622a.execute(new a(nVar, p.a(uVar), null));
    }

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f3625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p f3626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f3627c;

        public a(n nVar, p pVar, Runnable runnable) {
            this.f3625a = nVar;
            this.f3626b = pVar;
            this.f3627c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3625a.isCanceled()) {
                this.f3625a.finish("canceled-at-delivery");
                return;
            }
            if (this.f3626b.a()) {
                this.f3625a.deliverResponse(this.f3626b.f3649a);
            } else {
                this.f3625a.deliverError(this.f3626b.f3651c);
            }
            if (this.f3626b.f3652d) {
                this.f3625a.addMarker("intermediate-response");
            } else {
                this.f3625a.finish("done");
            }
            Runnable runnable = this.f3627c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}

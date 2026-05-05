package androidx.camera.a;

import androidx.camera.a.u;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class y extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f1273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ac f1274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f1275d = new Object();
    private a e;

    y(Executor executor) {
        this.f1273b = executor;
    }

    @Override // androidx.camera.a.w
    ac a(androidx.camera.a.a.ah ahVar) {
        return ahVar.a();
    }

    @Override // androidx.camera.a.w
    void a(ac acVar) {
        synchronized (this.f1275d) {
            if (!this.f1267a) {
                acVar.close();
                return;
            }
            if (this.e == null) {
                final a aVar = new a(acVar, this);
                this.e = aVar;
                androidx.camera.a.a.a.b.e.a(b(aVar), new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.a.y.1
                    @Override // androidx.camera.a.a.a.b.c
                    public void a(Void r1) {
                    }

                    @Override // androidx.camera.a.a.a.b.c
                    public void a(Throwable th) {
                        aVar.close();
                    }
                }, androidx.camera.a.a.a.a.a.c());
            } else {
                if (acVar.f().b() <= this.e.f().b()) {
                    acVar.close();
                } else {
                    ac acVar2 = this.f1274c;
                    if (acVar2 != null) {
                        acVar2.close();
                    }
                    this.f1274c = acVar;
                }
            }
        }
    }

    @Override // androidx.camera.a.w
    void a() {
        synchronized (this.f1275d) {
            ac acVar = this.f1274c;
            if (acVar != null) {
                acVar.close();
                this.f1274c = null;
            }
        }
    }

    void d() {
        synchronized (this.f1275d) {
            this.e = null;
            ac acVar = this.f1274c;
            if (acVar != null) {
                this.f1274c = null;
                a(acVar);
            }
        }
    }

    static class a extends u {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WeakReference<y> f1278b;

        a(ac acVar, y yVar) {
            super(acVar);
            this.f1278b = new WeakReference<>(yVar);
            a(new u.a() { // from class: androidx.camera.a.-$$Lambda$y$a$M3FSZGo_Np0umx_DKHulHVaek_s
                @Override // androidx.camera.a.u.a
                public final void onImageClose(ac acVar2) {
                    this.f$0.a(acVar2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(ac acVar) {
            final y yVar = this.f1278b.get();
            if (yVar != null) {
                Executor executor = yVar.f1273b;
                Objects.requireNonNull(yVar);
                executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$K_Fu0j0Q0ObFkFykVmIK__Gxd-4
                    @Override // java.lang.Runnable
                    public final void run() {
                        yVar.d();
                    }
                });
            }
        }
    }
}

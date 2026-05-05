package androidx.camera.a;

import android.view.Surface;
import androidx.camera.a.a.ah;
import androidx.camera.a.u;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class aq implements androidx.camera.a.a.ah {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.camera.a.a.ah f1132d;
    private final Surface e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1129a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f1130b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f1131c = false;
    private u.a f = new u.a() { // from class: androidx.camera.a.-$$Lambda$aq$0LlbsWFVMwcwdHyQQN1_-ovfNL8
        @Override // androidx.camera.a.u.a
        public final void onImageClose(ac acVar) {
            this.f$0.b(acVar);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ac acVar) {
        synchronized (this.f1129a) {
            this.f1130b--;
            if (this.f1131c && this.f1130b == 0) {
                c();
            }
        }
    }

    aq(androidx.camera.a.a.ah ahVar) {
        this.f1132d = ahVar;
        this.e = ahVar.g();
    }

    @Override // androidx.camera.a.a.ah
    public ac a() {
        ac acVarA;
        synchronized (this.f1129a) {
            acVarA = a(this.f1132d.a());
        }
        return acVarA;
    }

    @Override // androidx.camera.a.a.ah
    public ac b() {
        ac acVarA;
        synchronized (this.f1129a) {
            acVarA = a(this.f1132d.b());
        }
        return acVarA;
    }

    @Override // androidx.camera.a.a.ah
    public void c() {
        synchronized (this.f1129a) {
            Surface surface = this.e;
            if (surface != null) {
                surface.release();
            }
            this.f1132d.c();
        }
    }

    private ac a(ac acVar) {
        synchronized (this.f1129a) {
            if (acVar == null) {
                return null;
            }
            this.f1130b++;
            at atVar = new at(acVar);
            atVar.a(this.f);
            return atVar;
        }
    }

    void i() {
        synchronized (this.f1129a) {
            this.f1131c = true;
            this.f1132d.h();
            if (this.f1130b == 0) {
                c();
            }
        }
    }

    @Override // androidx.camera.a.a.ah
    public int d() {
        int iD;
        synchronized (this.f1129a) {
            iD = this.f1132d.d();
        }
        return iD;
    }

    @Override // androidx.camera.a.a.ah
    public int e() {
        int iE;
        synchronized (this.f1129a) {
            iE = this.f1132d.e();
        }
        return iE;
    }

    @Override // androidx.camera.a.a.ah
    public int f() {
        int iF;
        synchronized (this.f1129a) {
            iF = this.f1132d.f();
        }
        return iF;
    }

    @Override // androidx.camera.a.a.ah
    public Surface g() {
        Surface surfaceG;
        synchronized (this.f1129a) {
            surfaceG = this.f1132d.g();
        }
        return surfaceG;
    }

    @Override // androidx.camera.a.a.ah
    public void a(final ah.a aVar, Executor executor) {
        synchronized (this.f1129a) {
            this.f1132d.a(new ah.a() { // from class: androidx.camera.a.-$$Lambda$aq$zruT59UdTym3mWcrVYCqUrQk2FU
                @Override // androidx.camera.a.a.ah.a
                public final void onImageAvailable(androidx.camera.a.a.ah ahVar) {
                    this.f$0.a(aVar, ahVar);
                }
            }, executor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ah.a aVar, androidx.camera.a.a.ah ahVar) {
        aVar.onImageAvailable(this);
    }

    @Override // androidx.camera.a.a.ah
    public void h() {
        synchronized (this.f1129a) {
            this.f1132d.h();
        }
    }
}

package androidx.camera.a;

import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import androidx.camera.a.a.ah;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class ao extends androidx.camera.a.a.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1123a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final aj f1125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Surface f1126d;
    final androidx.camera.a.a.x e;
    final androidx.camera.a.a.w f;
    private final ah.a g;
    private final Size h;
    private final Handler i;
    private final androidx.camera.a.a.e j;
    private final androidx.camera.a.a.z k;
    private String l;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(androidx.camera.a.a.ah ahVar) {
        synchronized (this.f1123a) {
            a(ahVar);
        }
    }

    ao(int i, int i2, int i3, Handler handler, androidx.camera.a.a.x xVar, androidx.camera.a.a.w wVar, androidx.camera.a.a.z zVar, String str) {
        ah.a aVar = new ah.a() { // from class: androidx.camera.a.-$$Lambda$ao$QYjtuxlk0bFQLODfqobVXIJmC_o
            @Override // androidx.camera.a.a.ah.a
            public final void onImageAvailable(androidx.camera.a.a.ah ahVar) {
                this.f$0.b(ahVar);
            }
        };
        this.g = aVar;
        this.f1124b = false;
        Size size = new Size(i, i2);
        this.h = size;
        if (handler != null) {
            this.i = handler;
        } else {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("Creating a ProcessingSurface requires a non-null Handler, or be created  on a thread with a Looper.");
            }
            this.i = new Handler(looperMyLooper);
        }
        ScheduledExecutorService scheduledExecutorServiceA = androidx.camera.a.a.a.a.a.a(this.i);
        aj ajVar = new aj(i, i2, i3, 2);
        this.f1125c = ajVar;
        ajVar.a(aVar, scheduledExecutorServiceA);
        this.f1126d = ajVar.g();
        this.j = ajVar.i();
        this.f = wVar;
        wVar.a(size);
        this.e = xVar;
        this.k = zVar;
        this.l = str;
        androidx.camera.a.a.a.b.e.a(zVar.c(), new androidx.camera.a.a.a.b.c<Surface>() { // from class: androidx.camera.a.ao.1
            @Override // androidx.camera.a.a.a.b.c
            public void a(Surface surface) {
                synchronized (ao.this.f1123a) {
                    ao.this.f.a(surface, 1);
                }
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                ai.d("ProcessingSurfaceTextur", "Failed to extract Listenable<Surface>.", th);
            }
        }, androidx.camera.a.a.a.a.a.c());
        d().a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$ao$SC46kKKMWpQRiiFPZeDwoFLPzso
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h();
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    @Override // androidx.camera.a.a.z
    public com.google.a.a.a.a<Surface> a() {
        com.google.a.a.a.a<Surface> aVarA;
        synchronized (this.f1123a) {
            aVarA = androidx.camera.a.a.a.b.e.a(this.f1126d);
        }
        return aVarA;
    }

    androidx.camera.a.a.e b() {
        androidx.camera.a.a.e eVar;
        synchronized (this.f1123a) {
            if (this.f1124b) {
                throw new IllegalStateException("ProcessingSurface already released!");
            }
            eVar = this.j;
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        synchronized (this.f1123a) {
            if (this.f1124b) {
                return;
            }
            this.f1125c.c();
            this.f1126d.release();
            this.k.f();
            this.f1124b = true;
        }
    }

    void a(androidx.camera.a.a.ah ahVar) {
        if (this.f1124b) {
            return;
        }
        ac acVarB = null;
        try {
            acVarB = ahVar.b();
        } catch (IllegalStateException e) {
            ai.d("ProcessingSurfaceTextur", "Failed to acquire next image.", e);
        }
        if (acVarB == null) {
            return;
        }
        ab abVarF = acVarB.f();
        if (abVarF == null) {
            acVarB.close();
            return;
        }
        Integer numA = abVarF.a().a(this.l);
        if (numA == null) {
            acVarB.close();
            return;
        }
        if (this.e.a() != numA.intValue()) {
            ai.c("ProcessingSurfaceTextur", "ImageProxyBundle does not contain this id: " + numA);
            acVarB.close();
            return;
        }
        androidx.camera.a.a.aw awVar = new androidx.camera.a.a.aw(acVarB, this.l);
        this.f.a(awVar);
        awVar.b();
    }
}

package androidx.camera.camera2.b;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import androidx.c.a.b;
import androidx.camera.a.az;
import androidx.camera.a.i;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.b.d;
import androidx.lifecycle.LiveData;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f1499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f1500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f1501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final al f1502d;
    private final androidx.lifecycle.w<az> e;
    private boolean f = false;
    private d.c g = new d.c() { // from class: androidx.camera.camera2.b.ak.1
        @Override // androidx.camera.camera2.b.d.c
        public boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
            ak.this.f1499a.a(totalCaptureResult);
            return false;
        }
    };

    interface a {
        float a();

        void a(float f, b.a<Void> aVar);

        void a(TotalCaptureResult totalCaptureResult);

        void a(a.C0028a c0028a);

        float b();

        void c();

        Rect d();
    }

    ak(d dVar, androidx.camera.camera2.b.a.e eVar, Executor executor) {
        this.f1500b = dVar;
        this.f1501c = executor;
        a aVarB = b(eVar);
        this.f1499a = aVarB;
        al alVar = new al(aVarB.b(), aVarB.a());
        this.f1502d = alVar;
        alVar.a(1.0f);
        this.e = new androidx.lifecycle.w<>(androidx.camera.a.b.d.a(alVar));
        dVar.b(this.g);
    }

    static az a(androidx.camera.camera2.b.a.e eVar) {
        a aVarB = b(eVar);
        al alVar = new al(aVarB.b(), aVarB.a());
        alVar.a(1.0f);
        return androidx.camera.a.b.d.a(alVar);
    }

    private static a b(androidx.camera.camera2.b.a.e eVar) {
        if (c(eVar)) {
            return new androidx.camera.camera2.b.a(eVar);
        }
        return new x(eVar);
    }

    private static boolean c(androidx.camera.camera2.b.a.e eVar) {
        return Build.VERSION.SDK_INT >= 30 && eVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE) != null;
    }

    void a(a.C0028a c0028a) {
        this.f1499a.a(c0028a);
    }

    Rect a() {
        return this.f1499a.d();
    }

    void a(boolean z) {
        az azVarA;
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            return;
        }
        synchronized (this.f1502d) {
            this.f1502d.a(1.0f);
            azVarA = androidx.camera.a.b.d.a(this.f1502d);
        }
        a(azVarA);
        this.f1499a.c();
        this.f1500b.l();
    }

    com.google.a.a.a.a<Void> a(float f) {
        final az azVarA;
        synchronized (this.f1502d) {
            try {
                this.f1502d.a(f);
                azVarA = androidx.camera.a.b.d.a(this.f1502d);
            } catch (IllegalArgumentException e) {
                return androidx.camera.a.a.a.b.e.a((Throwable) e);
            }
        }
        a(azVarA);
        return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$ak$_Fcb1HvAq9Qqit_3xgZ4LAL9mV4
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(azVarA, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(final az azVar, final b.a aVar) throws Exception {
        this.f1501c.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$ak$oTFHpeWjJNoYPTBLj2HQvKhghgg
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(aVar, azVar);
            }
        });
        return "setZoomRatio";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b.a aVar, az azVar) {
        a((b.a<Void>) aVar, azVar);
    }

    private void a(b.a<Void> aVar, az azVar) {
        az azVarA;
        if (!this.f) {
            synchronized (this.f1502d) {
                this.f1502d.a(1.0f);
                azVarA = androidx.camera.a.b.d.a(this.f1502d);
            }
            a(azVarA);
            aVar.a(new i.a("Camera is not active."));
            return;
        }
        a(azVar);
        this.f1499a.a(azVar.a(), aVar);
        this.f1500b.l();
    }

    private void a(az azVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.e.b(azVar);
        } else {
            this.e.a(azVar);
        }
    }

    LiveData<az> b() {
        return this.e;
    }
}

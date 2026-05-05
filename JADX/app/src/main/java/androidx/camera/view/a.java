package androidx.camera.view;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import androidx.camera.a.ai;
import androidx.camera.a.al;
import androidx.camera.a.am;
import androidx.camera.a.ay;
import androidx.camera.a.az;
import androidx.camera.a.s;
import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final am f1634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.camera.a.g f1635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    androidx.camera.lifecycle.b f1636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ay f1637d;
    am.c e;
    Display f;
    final i g;
    private final C0031a h;
    private boolean i;
    private boolean j;
    private final c<az> k;
    private final c<Integer> l;
    private final Context m;

    private float c(float f) {
        return f > 1.0f ? ((f - 1.0f) * 2.0f) + 1.0f : 1.0f - ((1.0f - f) * 2.0f);
    }

    abstract androidx.camera.a.g a();

    private boolean e() {
        return this.f1635b != null;
    }

    void a(am.c cVar, ay ayVar, Display display) {
        androidx.camera.a.a.a.j.b();
        if (this.e != cVar) {
            this.e = cVar;
            this.f1634a.a(cVar);
        }
        this.f1637d = ayVar;
        this.f = display;
        f();
        d();
    }

    void b() {
        androidx.camera.a.a.a.j.b();
        androidx.camera.lifecycle.b bVar = this.f1636c;
        if (bVar != null) {
            bVar.a();
        }
        this.f1634a.a((am.c) null);
        this.f1635b = null;
        this.e = null;
        this.f1637d = null;
        this.f = null;
        g();
    }

    private void f() {
        h().registerDisplayListener(this.h, new Handler(Looper.getMainLooper()));
        if (this.g.canDetectOrientation()) {
            this.g.enable();
        }
    }

    private void g() {
        h().unregisterDisplayListener(this.h);
        this.g.disable();
    }

    private DisplayManager h() {
        return (DisplayManager) this.m.getSystemService("display");
    }

    void a(float f) {
        if (!e()) {
            ai.c("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.i) {
            ai.a("CameraController", "Pinch to zoom disabled.");
            return;
        }
        ai.a("CameraController", "Pinch to zoom with scale: " + f);
        az azVarA = c().a();
        if (azVarA == null) {
            return;
        }
        b(Math.min(Math.max(azVarA.a() * c(f), azVarA.c()), azVarA.b()));
    }

    void a(al alVar, float f, float f2) {
        if (!e()) {
            ai.c("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.j) {
            ai.a("CameraController", "Tap to focus disabled. ");
            return;
        }
        ai.a("CameraController", "Tap to focus: " + f + ", " + f2);
        this.f1635b.j().a(new s.a(alVar.a(f, f2, 0.16666667f), 1).a(alVar.a(f, f2, 0.25f), 2).a());
    }

    public LiveData<az> c() {
        androidx.camera.a.a.a.j.b();
        return this.k;
    }

    public com.google.a.a.a.a<Void> b(float f) {
        androidx.camera.a.a.a.j.b();
        if (!e()) {
            ai.c("CameraController", "Use cases not attached to camera.");
            return androidx.camera.a.a.a.b.e.a((Object) null);
        }
        return this.f1635b.j().a(f);
    }

    void d() {
        a((Runnable) null);
    }

    void a(Runnable runnable) {
        try {
            this.f1635b = a();
            if (!e()) {
                ai.a("CameraController", "Use cases not attached to camera.");
            } else {
                this.k.a(this.f1635b.k().g());
                this.l.a(this.f1635b.k().f());
            }
        } catch (IllegalArgumentException e) {
            if (runnable != null) {
                runnable.run();
            }
            throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.a$a, reason: collision with other inner class name */
    class C0031a implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f1638a;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (this.f1638a.f == null || this.f1638a.f.getDisplayId() != i) {
                return;
            }
            this.f1638a.f1634a.a(this.f1638a.f.getRotation());
        }
    }
}

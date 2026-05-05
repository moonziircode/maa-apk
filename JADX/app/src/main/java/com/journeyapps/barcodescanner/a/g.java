package com.journeyapps.barcodescanner.a;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11001a = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f11002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f11003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HandlerThread f11004d;
    private int e = 0;
    private final Object f = new Object();

    public static g a() {
        if (f11002b == null) {
            f11002b = new g();
        }
        return f11002b;
    }

    private g() {
    }

    protected void a(Runnable runnable) {
        synchronized (this.f) {
            c();
            this.f11003c.post(runnable);
        }
    }

    private void c() {
        synchronized (this.f) {
            if (this.f11003c == null) {
                if (this.e <= 0) {
                    throw new IllegalStateException("CameraThread is not open");
                }
                HandlerThread handlerThread = new HandlerThread("CameraThread");
                this.f11004d = handlerThread;
                handlerThread.start();
                this.f11003c = new Handler(this.f11004d.getLooper());
            }
        }
    }

    private void d() {
        synchronized (this.f) {
            this.f11004d.quit();
            this.f11004d = null;
            this.f11003c = null;
        }
    }

    protected void b() {
        synchronized (this.f) {
            int i = this.e - 1;
            this.e = i;
            if (i == 0) {
                d();
            }
        }
    }

    protected void b(Runnable runnable) {
        synchronized (this.f) {
            this.e++;
            a(runnable);
        }
    }
}

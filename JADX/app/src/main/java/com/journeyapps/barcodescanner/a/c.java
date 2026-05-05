package com.journeyapps.barcodescanner.a;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.google.c.b.a.f;
import com.journeyapps.barcodescanner.o;
import com.journeyapps.barcodescanner.q;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10976a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f10977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f10978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f10979d;
    private Handler e;
    private i f;
    private Handler i;
    private boolean g = false;
    private boolean h = true;
    private e j = new e();
    private Runnable k = new Runnable() { // from class: com.journeyapps.barcodescanner.a.c.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(c.f10976a, "Opening camera");
                c.this.f10979d.a();
            } catch (Exception e) {
                c.this.a(e);
                Log.e(c.f10976a, "Failed to open camera", e);
            }
        }
    };
    private Runnable l = new Runnable() { // from class: com.journeyapps.barcodescanner.a.c.2
        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(c.f10976a, "Configuring camera");
                c.this.f10979d.b();
                if (c.this.e != null) {
                    c.this.e.obtainMessage(f.b.j, c.this.h()).sendToTarget();
                }
            } catch (Exception e) {
                c.this.a(e);
                Log.e(c.f10976a, "Failed to configure camera", e);
            }
        }
    };
    private Runnable m = new Runnable() { // from class: com.journeyapps.barcodescanner.a.c.3
        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(c.f10976a, "Starting preview");
                c.this.f10979d.a(c.this.f10978c);
                c.this.f10979d.c();
            } catch (Exception e) {
                c.this.a(e);
                Log.e(c.f10976a, "Failed to start preview", e);
            }
        }
    };
    private Runnable n = new Runnable() { // from class: com.journeyapps.barcodescanner.a.c.4
        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(c.f10976a, "Closing camera");
                c.this.f10979d.d();
                c.this.f10979d.e();
            } catch (Exception e) {
                Log.e(c.f10976a, "Failed to close camera", e);
            }
            c.this.h = true;
            c.this.e.sendEmptyMessage(f.b.f9187c);
            c.this.f10977b.b();
        }
    };

    public c(Context context) {
        q.a();
        this.f10977b = g.a();
        d dVar = new d(context);
        this.f10979d = dVar;
        dVar.a(this.j);
        this.i = new Handler();
    }

    public void a(i iVar) {
        this.f = iVar;
        this.f10979d.a(iVar);
    }

    public i a() {
        return this.f;
    }

    public void a(Handler handler) {
        this.e = handler;
    }

    public void a(f fVar) {
        this.f10978c = fVar;
    }

    public void a(e eVar) {
        if (this.g) {
            return;
        }
        this.j = eVar;
        this.f10979d.a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o h() {
        return this.f10979d.h();
    }

    public void b() {
        q.a();
        this.g = true;
        this.h = false;
        this.f10977b.b(this.k);
    }

    public void c() {
        q.a();
        i();
        this.f10977b.a(this.l);
    }

    public void d() {
        q.a();
        i();
        this.f10977b.a(this.m);
    }

    public void a(final boolean z) {
        q.a();
        if (this.g) {
            this.f10977b.a(new Runnable() { // from class: com.journeyapps.barcodescanner.a.-$$Lambda$c$epQMH18WGcurZeeYrzZZw-mPqS4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z) {
        this.f10979d.a(z);
    }

    public void e() {
        q.a();
        if (this.g) {
            this.f10977b.a(this.n);
        } else {
            this.h = true;
        }
        this.g = false;
    }

    public boolean f() {
        return this.h;
    }

    public void a(final l lVar) {
        this.i.post(new Runnable() { // from class: com.journeyapps.barcodescanner.a.-$$Lambda$c$oDhgZbJrrzI1VNukyVw9xVYbCZc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(lVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final l lVar) {
        if (!this.g) {
            Log.d(f10976a, "Camera is closed, not requesting preview");
        } else {
            this.f10977b.a(new Runnable() { // from class: com.journeyapps.barcodescanner.a.-$$Lambda$c$_GF9FsIPvdfc_vtyTnOKFsqYqKo
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(lVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(l lVar) {
        this.f10979d.a(lVar);
    }

    private void i() {
        if (!this.g) {
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Exception exc) {
        Handler handler = this.e;
        if (handler != null) {
            handler.obtainMessage(f.b.f9188d, exc).sendToTarget();
        }
    }
}

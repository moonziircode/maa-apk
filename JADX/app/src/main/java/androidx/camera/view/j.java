package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.a.ai;
import androidx.camera.a.au;
import androidx.camera.view.f;

/* JADX INFO: loaded from: classes.dex */
final class j extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SurfaceView f1669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a f1670d;
    private f.a e;

    @Override // androidx.camera.view.f
    void e() {
    }

    @Override // androidx.camera.view.f
    void f() {
    }

    j(FrameLayout frameLayout, e eVar) {
        super(frameLayout, eVar);
        this.f1670d = new a();
    }

    @Override // androidx.camera.view.f
    void a(final au auVar, f.a aVar) {
        this.f1658a = auVar.b();
        this.e = aVar;
        a();
        auVar.a(androidx.core.content.a.d(this.f1669c.getContext()), new Runnable() { // from class: androidx.camera.view.-$$Lambda$2yx41fBBIrzDx_uEY79jYvLXZAY
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.j();
            }
        });
        this.f1669c.post(new Runnable() { // from class: androidx.camera.view.-$$Lambda$j$NYL0gxxyRIufiy8r2PRAwM3V-T4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(auVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(au auVar) {
        this.f1670d.a(auVar);
    }

    @Override // androidx.camera.view.f
    void a() {
        androidx.core.f.f.a(this.f1659b);
        androidx.core.f.f.a(this.f1658a);
        SurfaceView surfaceView = new SurfaceView(this.f1659b.getContext());
        this.f1669c = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f1658a.getWidth(), this.f1658a.getHeight()));
        this.f1659b.removeAllViews();
        this.f1659b.addView(this.f1669c);
        this.f1669c.getHolder().addCallback(this.f1670d);
    }

    @Override // androidx.camera.view.f
    View b() {
        return this.f1669c;
    }

    void j() {
        f.a aVar = this.e;
        if (aVar != null) {
            aVar.onSurfaceNotInUse();
            this.e = null;
        }
    }

    @Override // androidx.camera.view.f
    Bitmap i() {
        SurfaceView surfaceView = this.f1669c;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f1669c.getHolder().getSurface().isValid()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f1669c.getWidth(), this.f1669c.getHeight(), Bitmap.Config.ARGB_8888);
        PixelCopy.request(this.f1669c, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.camera.view.-$$Lambda$j$nhAY0g_k2OLp1wXDgCiyswx5Xk4
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                j.a(i);
            }
        }, this.f1669c.getHandler());
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(int i) {
        if (i == 0) {
            ai.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
            return;
        }
        ai.d("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i);
    }

    class a implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Size f1672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private au f1673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Size f1674d;
        private boolean e = false;

        a() {
        }

        void a(au auVar) {
            c();
            this.f1673c = auVar;
            Size sizeB = auVar.b();
            this.f1672b = sizeB;
            this.e = false;
            if (a()) {
                return;
            }
            ai.a("SurfaceViewImpl", "Wait for new Surface creation.");
            j.this.f1669c.getHolder().setFixedSize(sizeB.getWidth(), sizeB.getHeight());
        }

        private boolean a() {
            Surface surface = j.this.f1669c.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            ai.a("SurfaceViewImpl", "Surface set on Preview.");
            this.f1673c.a(surface, androidx.core.content.a.d(j.this.f1669c.getContext()), new androidx.core.f.a() { // from class: androidx.camera.view.-$$Lambda$j$a$x-E6nRv5REUu1s69ubK_gOHx8ng
                @Override // androidx.core.f.a
                public final void accept(Object obj) {
                    this.f$0.a((au.b) obj);
                }
            });
            this.e = true;
            j.this.d();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(au.b bVar) {
            ai.a("SurfaceViewImpl", "Safe to release surface.");
            j.this.j();
        }

        private boolean b() {
            Size size;
            return (this.e || this.f1673c == null || (size = this.f1672b) == null || !size.equals(this.f1674d)) ? false : true;
        }

        private void c() {
            if (this.f1673c != null) {
                ai.a("SurfaceViewImpl", "Request canceled: " + this.f1673c);
                this.f1673c.e();
            }
        }

        private void d() {
            if (this.f1673c != null) {
                ai.a("SurfaceViewImpl", "Surface invalidated " + this.f1673c);
                this.f1673c.a().f();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            ai.a("SurfaceViewImpl", "Surface created.");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            ai.a("SurfaceViewImpl", "Surface changed. Size: " + i2 + "x" + i3);
            this.f1674d = new Size(i2, i3);
            a();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            ai.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.e) {
                d();
            } else {
                c();
            }
            this.e = false;
            this.f1673c = null;
            this.f1674d = null;
            this.f1672b = null;
        }
    }

    @Override // androidx.camera.view.f
    com.google.a.a.a.a<Void> g() {
        return androidx.camera.a.a.a.b.e.a((Object) null);
    }
}

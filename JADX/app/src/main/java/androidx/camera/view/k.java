package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.c.a.b;
import androidx.camera.a.ai;
import androidx.camera.a.au;
import androidx.camera.view.f;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class k extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextureView f1675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SurfaceTexture f1676d;
    com.google.a.a.a.a<au.b> e;
    au f;
    boolean g;
    SurfaceTexture h;
    AtomicReference<b.a<Void>> i;
    f.a j;

    k(FrameLayout frameLayout, e eVar) {
        super(frameLayout, eVar);
        this.g = false;
        this.i = new AtomicReference<>();
    }

    @Override // androidx.camera.view.f
    View b() {
        return this.f1675c;
    }

    @Override // androidx.camera.view.f
    void e() {
        l();
    }

    @Override // androidx.camera.view.f
    void f() {
        this.g = true;
    }

    @Override // androidx.camera.view.f
    void a(final au auVar, f.a aVar) {
        this.f1658a = auVar.b();
        this.j = aVar;
        a();
        au auVar2 = this.f;
        if (auVar2 != null) {
            auVar2.e();
        }
        this.f = auVar;
        auVar.a(androidx.core.content.a.d(this.f1675c.getContext()), new Runnable() { // from class: androidx.camera.view.-$$Lambda$k$pvdolHmqDbEz0ZjnOWYpKuffQT4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(auVar);
            }
        });
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(au auVar) {
        au auVar2 = this.f;
        if (auVar2 != null && auVar2 == auVar) {
            this.f = null;
            this.e = null;
        }
        k();
    }

    private void k() {
        f.a aVar = this.j;
        if (aVar != null) {
            aVar.onSurfaceNotInUse();
            this.j = null;
        }
    }

    @Override // androidx.camera.view.f
    public void a() {
        androidx.core.f.f.a(this.f1659b);
        androidx.core.f.f.a(this.f1658a);
        TextureView textureView = new TextureView(this.f1659b.getContext());
        this.f1675c = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f1658a.getWidth(), this.f1658a.getHeight()));
        this.f1675c.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: androidx.camera.view.k.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                ai.a("TextureViewImpl", "SurfaceTexture available. Size: " + i + "x" + i2);
                k.this.f1676d = surfaceTexture;
                if (k.this.e != null) {
                    androidx.core.f.f.a(k.this.f);
                    ai.a("TextureViewImpl", "Surface invalidated " + k.this.f);
                    k.this.f.a().f();
                    return;
                }
                k.this.j();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                ai.a("TextureViewImpl", "SurfaceTexture size changed: " + i + "x" + i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(final SurfaceTexture surfaceTexture) {
                k.this.f1676d = null;
                if (k.this.e != null) {
                    androidx.camera.a.a.a.b.e.a(k.this.e, new androidx.camera.a.a.a.b.c<au.b>() { // from class: androidx.camera.view.k.1.1
                        @Override // androidx.camera.a.a.a.b.c
                        public void a(au.b bVar) {
                            androidx.core.f.f.a(bVar.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                            ai.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                            surfaceTexture.release();
                            if (k.this.h != null) {
                                k.this.h = null;
                            }
                        }

                        @Override // androidx.camera.a.a.a.b.c
                        public void a(Throwable th) {
                            throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
                        }
                    }, androidx.core.content.a.d(k.this.f1675c.getContext()));
                    k.this.h = surfaceTexture;
                    return false;
                }
                ai.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                b.a<Void> andSet = k.this.i.getAndSet(null);
                if (andSet != null) {
                    andSet.a((Void) null);
                }
            }
        });
        this.f1659b.removeAllViews();
        this.f1659b.addView(this.f1675c);
    }

    void j() {
        SurfaceTexture surfaceTexture;
        if (this.f1658a == null || (surfaceTexture = this.f1676d) == null || this.f == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(this.f1658a.getWidth(), this.f1658a.getHeight());
        final Surface surface = new Surface(this.f1676d);
        final au auVar = this.f;
        final com.google.a.a.a.a<au.b> aVarA = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.view.-$$Lambda$k$07PHaSSGCCporql30zNIdmlwYdk
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(surface, aVar);
            }
        });
        this.e = aVarA;
        aVarA.a(new Runnable() { // from class: androidx.camera.view.-$$Lambda$k$TsLFTT8W2smxjbx0KCpC6YWRB8U
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(surface, aVarA, auVar);
            }
        }, androidx.core.content.a.d(this.f1675c.getContext()));
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(Surface surface, final b.a aVar) throws Exception {
        ai.a("TextureViewImpl", "Surface set on Preview.");
        au auVar = this.f;
        Executor executorC = androidx.camera.a.a.a.a.a.c();
        Objects.requireNonNull(aVar);
        auVar.a(surface, executorC, new androidx.core.f.a() { // from class: androidx.camera.view.-$$Lambda$85tEM3zD_gW2aDm_GJyHaRBbX_0
            @Override // androidx.core.f.a
            public final void accept(Object obj) {
                aVar.a((au.b) obj);
            }
        });
        return "provideSurface[request=" + this.f + " surface=" + surface + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Surface surface, com.google.a.a.a.a aVar, au auVar) {
        ai.a("TextureViewImpl", "Safe to release surface.");
        k();
        surface.release();
        if (this.e == aVar) {
            this.e = null;
        }
        if (this.f == auVar) {
            this.f = null;
        }
    }

    private void l() {
        if (!this.g || this.h == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f1675c.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.h;
        if (surfaceTexture != surfaceTexture2) {
            this.f1675c.setSurfaceTexture(surfaceTexture2);
            this.h = null;
            this.g = false;
        }
    }

    @Override // androidx.camera.view.f
    com.google.a.a.a.a<Void> g() {
        return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.view.-$$Lambda$k$U1DrxTsR9r40kQ0JIyHYVjxnTcI
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b.a aVar) throws Exception {
        this.i.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    @Override // androidx.camera.view.f
    Bitmap i() {
        TextureView textureView = this.f1675c;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f1675c.getBitmap();
    }
}

package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.c.b.a.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11018a = "c";
    private final a A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.journeyapps.barcodescanner.a.c f11019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WindowManager f11020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f11021d;
    private boolean e;
    private SurfaceView f;
    private TextureView g;
    private boolean h;
    private n i;
    private int j;
    private List<a> k;
    private com.journeyapps.barcodescanner.a.i l;
    private com.journeyapps.barcodescanner.a.e m;
    private o n;
    private o o;
    private Rect p;
    private o q;
    private Rect r;
    private Rect s;
    private o t;
    private double u;
    private com.journeyapps.barcodescanner.a.m v;
    private boolean w;
    private final SurfaceHolder.Callback x;
    private final Handler.Callback y;
    private m z;

    public interface a {
        void a();

        void a(Exception exc);

        void b();

        void c();

        void d();
    }

    protected void c() {
    }

    private TextureView.SurfaceTextureListener a() {
        return new TextureView.SurfaceTextureListener() { // from class: com.journeyapps.barcodescanner.c.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                c.this.q = new o(i, i2);
                c.this.n();
            }
        };
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.c$4, reason: invalid class name */
    class AnonymousClass4 implements m {
        AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            c.this.b();
        }

        @Override // com.journeyapps.barcodescanner.m
        public void a(int i) {
            c.this.f11021d.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.-$$Lambda$c$4$QcGa768ZbhdRUTKd1m7OmiNKgfU
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            }, 250L);
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = false;
        this.h = false;
        this.j = -1;
        this.k = new ArrayList();
        this.m = new com.journeyapps.barcodescanner.a.e();
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = 0.1d;
        this.v = null;
        this.w = false;
        this.x = new SurfaceHolder.Callback() { // from class: com.journeyapps.barcodescanner.c.2
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                c.this.q = null;
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                if (surfaceHolder == null) {
                    Log.e(c.f11018a, "*** WARNING *** surfaceChanged() gave us a null surface!");
                    return;
                }
                c.this.q = new o(i2, i3);
                c.this.n();
            }
        };
        this.y = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.c.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == f.b.j) {
                    c.this.b((o) message.obj);
                    return true;
                }
                if (message.what == f.b.f9188d) {
                    Exception exc = (Exception) message.obj;
                    if (!c.this.g()) {
                        return false;
                    }
                    c.this.d();
                    c.this.A.a(exc);
                    return false;
                }
                if (message.what != f.b.f9187c) {
                    return false;
                }
                c.this.A.d();
                return false;
            }
        };
        this.z = new AnonymousClass4();
        this.A = new a() { // from class: com.journeyapps.barcodescanner.c.5
            @Override // com.journeyapps.barcodescanner.c.a
            public void a() {
                Iterator it = c.this.k.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a();
                }
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void b() {
                Iterator it = c.this.k.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).b();
                }
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void c() {
                Iterator it = c.this.k.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).c();
                }
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void a(Exception exc) {
                Iterator it = c.this.k.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(exc);
                }
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void d() {
                Iterator it = c.this.k.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).d();
                }
            }
        };
        a(context, attributeSet, 0, 0);
    }

    private void a(Context context, AttributeSet attributeSet, int i, int i2) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        a(attributeSet);
        this.f11020c = (WindowManager) context.getSystemService("window");
        this.f11021d = new Handler(this.y);
        this.i = new n();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        l();
    }

    protected void a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.C0195f.h);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(f.C0195f.j, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(f.C0195f.i, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.t = new o(dimension, dimension2);
        }
        this.e = typedArrayObtainStyledAttributes.getBoolean(f.C0195f.l, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(f.C0195f.k, -1);
        if (integer == 1) {
            this.v = new com.journeyapps.barcodescanner.a.h();
        } else if (integer == 2) {
            this.v = new com.journeyapps.barcodescanner.a.j();
        } else if (integer == 3) {
            this.v = new com.journeyapps.barcodescanner.a.k();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (!g() || getDisplayRotation() == this.j) {
            return;
        }
        d();
        e();
    }

    private void l() {
        if (this.e) {
            TextureView textureView = new TextureView(getContext());
            this.g = textureView;
            textureView.setSurfaceTextureListener(a());
            addView(this.g);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f = surfaceView;
        surfaceView.getHolder().addCallback(this.x);
        addView(this.f);
    }

    public void a(a aVar) {
        this.k.add(aVar);
    }

    private void m() {
        o oVar;
        if (this.n == null || (oVar = this.o) == null || this.l == null) {
            this.s = null;
            this.r = null;
            this.p = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
        int i = oVar.f11055a;
        int i2 = this.o.f11056b;
        int i3 = this.n.f11055a;
        int i4 = this.n.f11056b;
        Rect rectA = this.l.a(this.o);
        if (rectA.width() <= 0 || rectA.height() <= 0) {
            return;
        }
        this.p = rectA;
        this.r = a(new Rect(0, 0, i3, i4), this.p);
        Rect rect = new Rect(this.r);
        rect.offset(-this.p.left, -this.p.top);
        Rect rect2 = new Rect((rect.left * i) / this.p.width(), (rect.top * i2) / this.p.height(), (rect.right * i) / this.p.width(), (rect.bottom * i2) / this.p.height());
        this.s = rect2;
        if (rect2 == null || rect2.width() <= 0 || this.s.height() <= 0) {
            this.s = null;
            this.r = null;
            Log.w(f11018a, "Preview frame is too small");
            return;
        }
        this.A.a();
    }

    public void setTorch(boolean z) {
        this.w = z;
        com.journeyapps.barcodescanner.a.c cVar = this.f11019b;
        if (cVar != null) {
            cVar.a(z);
        }
    }

    private void a(o oVar) {
        this.n = oVar;
        com.journeyapps.barcodescanner.a.c cVar = this.f11019b;
        if (cVar == null || cVar.a() != null) {
            return;
        }
        com.journeyapps.barcodescanner.a.i iVar = new com.journeyapps.barcodescanner.a.i(getDisplayRotation(), oVar);
        this.l = iVar;
        iVar.a(getPreviewScalingStrategy());
        this.f11019b.a(this.l);
        this.f11019b.c();
        boolean z = this.w;
        if (z) {
            this.f11019b.a(z);
        }
    }

    public void setPreviewScalingStrategy(com.journeyapps.barcodescanner.a.m mVar) {
        this.v = mVar;
    }

    public com.journeyapps.barcodescanner.a.m getPreviewScalingStrategy() {
        com.journeyapps.barcodescanner.a.m mVar = this.v;
        if (mVar != null) {
            return mVar;
        }
        if (this.g != null) {
            return new com.journeyapps.barcodescanner.a.h();
        }
        return new com.journeyapps.barcodescanner.a.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(o oVar) {
        this.o = oVar;
        if (this.n != null) {
            m();
            requestLayout();
            n();
        }
    }

    protected Matrix a(o oVar, o oVar2) {
        float f;
        float f2 = oVar.f11055a / oVar.f11056b;
        float f3 = oVar2.f11055a / oVar2.f11056b;
        float f4 = 1.0f;
        if (f2 < f3) {
            f4 = f3 / f2;
            f = 1.0f;
        } else {
            f = f2 / f3;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f4, f);
        matrix.postTranslate((oVar.f11055a - (oVar.f11055a * f4)) / 2.0f, (oVar.f11056b - (oVar.f11056b * f)) / 2.0f);
        return matrix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        Rect rect;
        o oVar = this.q;
        if (oVar == null || this.o == null || (rect = this.p) == null) {
            return;
        }
        if (this.f != null && oVar.equals(new o(rect.width(), this.p.height()))) {
            a(new com.journeyapps.barcodescanner.a.f(this.f.getHolder()));
            return;
        }
        TextureView textureView = this.g;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.o != null) {
            this.g.setTransform(a(new o(this.g.getWidth(), this.g.getHeight()), this.o));
        }
        a(new com.journeyapps.barcodescanner.a.f(this.g.getSurfaceTexture()));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a(new o(i3 - i, i4 - i2));
        SurfaceView surfaceView = this.f;
        if (surfaceView != null) {
            Rect rect = this.p;
            if (rect == null) {
                surfaceView.layout(0, 0, getWidth(), getHeight());
                return;
            } else {
                surfaceView.layout(rect.left, this.p.top, this.p.right, this.p.bottom);
                return;
            }
        }
        TextureView textureView = this.g;
        if (textureView != null) {
            textureView.layout(0, 0, getWidth(), getHeight());
        }
    }

    public Rect getFramingRect() {
        return this.r;
    }

    public Rect getPreviewFramingRect() {
        return this.s;
    }

    public o getPreviewSize() {
        return this.o;
    }

    public com.journeyapps.barcodescanner.a.e getCameraSettings() {
        return this.m;
    }

    public void setCameraSettings(com.journeyapps.barcodescanner.a.e eVar) {
        this.m = eVar;
    }

    public void e() {
        q.a();
        Log.d(f11018a, "resume()");
        o();
        if (this.q != null) {
            n();
        } else {
            SurfaceView surfaceView = this.f;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.x);
            } else {
                TextureView textureView = this.g;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        a().onSurfaceTextureAvailable(this.g.getSurfaceTexture(), this.g.getWidth(), this.g.getHeight());
                    } else {
                        this.g.setSurfaceTextureListener(a());
                    }
                }
            }
        }
        requestLayout();
        this.i.a(getContext(), this.z);
    }

    public void d() {
        TextureView textureView;
        SurfaceView surfaceView;
        q.a();
        Log.d(f11018a, "pause()");
        this.j = -1;
        com.journeyapps.barcodescanner.a.c cVar = this.f11019b;
        if (cVar != null) {
            cVar.e();
            this.f11019b = null;
            this.h = false;
        } else {
            this.f11021d.sendEmptyMessage(f.b.f9187c);
        }
        if (this.q == null && (surfaceView = this.f) != null) {
            surfaceView.getHolder().removeCallback(this.x);
        }
        if (this.q == null && (textureView = this.g) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.n = null;
        this.o = null;
        this.s = null;
        this.i.a();
        this.A.c();
    }

    public void f() {
        com.journeyapps.barcodescanner.a.c cameraInstance = getCameraInstance();
        d();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.f() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public o getFramingRectSize() {
        return this.t;
    }

    public void setFramingRectSize(o oVar) {
        this.t = oVar;
    }

    public double getMarginFraction() {
        return this.u;
    }

    public void setMarginFraction(double d2) {
        if (d2 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.u = d2;
    }

    public void setUseTextureView(boolean z) {
        this.e = z;
    }

    protected boolean g() {
        return this.f11019b != null;
    }

    private int getDisplayRotation() {
        return this.f11020c.getDefaultDisplay().getRotation();
    }

    private void o() {
        if (this.f11019b != null) {
            Log.w(f11018a, "initCamera called twice");
            return;
        }
        com.journeyapps.barcodescanner.a.c cVarH = h();
        this.f11019b = cVarH;
        cVarH.a(this.f11021d);
        this.f11019b.b();
        this.j = getDisplayRotation();
    }

    protected com.journeyapps.barcodescanner.a.c h() {
        com.journeyapps.barcodescanner.a.c cVar = new com.journeyapps.barcodescanner.a.c(getContext());
        cVar.a(this.m);
        return cVar;
    }

    private void a(com.journeyapps.barcodescanner.a.f fVar) {
        if (this.h || this.f11019b == null) {
            return;
        }
        Log.i(f11018a, "Starting preview");
        this.f11019b.a(fVar);
        this.f11019b.d();
        this.h = true;
        c();
        this.A.b();
    }

    public com.journeyapps.barcodescanner.a.c getCameraInstance() {
        return this.f11019b;
    }

    public boolean i() {
        return this.h;
    }

    protected Rect a(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.t != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.t.f11055a) / 2), Math.max(0, (rect3.height() - this.t.f11056b) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.u, ((double) rect3.height()) * this.u);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.w);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    public boolean j() {
        com.journeyapps.barcodescanner.a.c cVar = this.f11019b;
        return cVar == null || cVar.f();
    }
}

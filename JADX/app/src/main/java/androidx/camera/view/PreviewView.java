package androidx.camera.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.camera.a.a.o;
import androidx.camera.a.a.p;
import androidx.camera.a.ai;
import androidx.camera.a.al;
import androidx.camera.a.am;
import androidx.camera.a.au;
import androidx.camera.a.ay;
import androidx.camera.view.f;
import androidx.camera.view.h;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class PreviewView extends FrameLayout {
    private static final a i = a.PERFORMANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f1615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f1616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final e f1617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final w<d> f1618d;
    final AtomicReference<androidx.camera.view.d> e;
    androidx.camera.view.a f;
    g g;
    final am.c h;
    private final ScaleGestureDetector j;
    private MotionEvent k;
    private final View.OnLayoutChangeListener l;

    public enum d {
        IDLE,
        STREAMING
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if ((i4 - i2 == i8 - i6 && i5 - i3 == i9 - i7) ? false : true) {
            a();
            a(true);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$1, reason: invalid class name */
    class AnonymousClass1 implements am.c {
        AnonymousClass1() {
        }

        @Override // androidx.camera.a.am.c
        public void a(final au auVar) {
            f jVar;
            if (!androidx.camera.a.a.a.j.a()) {
                androidx.core.content.a.d(PreviewView.this.getContext()).execute(new Runnable() { // from class: androidx.camera.view.-$$Lambda$PreviewView$1$_KjdcoVJWHTDt9Q0cqnGiDzlpOo
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(auVar);
                    }
                });
                return;
            }
            ai.a("PreviewView", "Surface requested by Preview.");
            final p pVarC = auVar.c();
            auVar.a(androidx.core.content.a.d(PreviewView.this.getContext()), new au.d() { // from class: androidx.camera.view.-$$Lambda$PreviewView$1$htxrgZgZgu0J_rffG7Jjk2SwtF8
                @Override // androidx.camera.a.au.d
                public final void onTransformationInfoUpdate(au.c cVar) {
                    this.f$0.a(pVarC, auVar, cVar);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (previewView.a(auVar, previewView.f1615a)) {
                PreviewView previewView2 = PreviewView.this;
                jVar = new k(previewView2, previewView2.f1617c);
            } else {
                PreviewView previewView3 = PreviewView.this;
                jVar = new j(previewView3, previewView3.f1617c);
            }
            previewView.f1616b = jVar;
            final androidx.camera.view.d dVar = new androidx.camera.view.d((o) pVarC.k(), PreviewView.this.f1618d, PreviewView.this.f1616b);
            PreviewView.this.e.set(dVar);
            pVarC.d().a(androidx.core.content.a.d(PreviewView.this.getContext()), dVar);
            PreviewView.this.f1616b.a(auVar, new f.a() { // from class: androidx.camera.view.-$$Lambda$PreviewView$1$3h1x0j_LgC0A_h3TiHSPgcJqaQs
                @Override // androidx.camera.view.f.a
                public final void onSurfaceNotInUse() {
                    this.f$0.a(dVar, pVarC);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(au auVar) {
            PreviewView.this.h.a(auVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(p pVar, au auVar, au.c cVar) {
            ai.a("PreviewView", "Preview transformation info updated. " + cVar);
            PreviewView.this.f1617c.a(cVar, auVar.b(), pVar.e().c().intValue() == 0);
            PreviewView.this.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(androidx.camera.view.d dVar, p pVar) {
            if (PreviewView.this.e.compareAndSet(dVar, null)) {
                dVar.a(d.IDLE);
            }
            dVar.a();
            pVar.d().a(dVar);
        }
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a aVar = i;
        this.f1615a = aVar;
        e eVar = new e();
        this.f1617c = eVar;
        this.f1618d = new w<>(d.IDLE);
        this.e = new AtomicReference<>();
        this.g = new g(eVar);
        this.l = new View.OnLayoutChangeListener() { // from class: androidx.camera.view.-$$Lambda$PreviewView$yVEJ822ydMAEgBjHzR6lT1NLoo0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                this.f$0.a(view, i4, i5, i6, i7, i8, i9, i10, i11);
            }
        };
        this.h = new AnonymousClass1();
        androidx.camera.a.a.a.j.b();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h.a.G, i2, i3);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, h.a.G, attributeSet, typedArrayObtainStyledAttributes, i2, i3);
        }
        try {
            setScaleType(c.a(typedArrayObtainStyledAttributes.getInteger(h.a.I, eVar.b().a())));
            setImplementationMode(a.a(typedArrayObtainStyledAttributes.getInteger(h.a.H, aVar.a())));
            typedArrayObtainStyledAttributes.recycle();
            this.j = new ScaleGestureDetector(context, new b());
            if (getBackground() == null) {
                setBackgroundColor(androidx.core.content.a.c(getContext(), R.color.black));
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnLayoutChangeListener(this.l);
        f fVar = this.f1616b;
        if (fVar != null) {
            fVar.e();
        }
        a(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.l);
        f fVar = this.f1616b;
        if (fVar != null) {
            fVar.f();
        }
        androidx.camera.view.a aVar = this.f;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f == null) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z = motionEvent.getPointerCount() == 1;
        boolean z2 = motionEvent.getAction() == 1;
        boolean z3 = motionEvent.getEventTime() - motionEvent.getDownTime() < ((long) ViewConfiguration.getLongPressTimeout());
        if (!z || !z2 || !z3) {
            return this.j.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
        }
        this.k = motionEvent;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f != null) {
            MotionEvent motionEvent = this.k;
            float x = motionEvent != null ? motionEvent.getX() : getWidth() / 2.0f;
            MotionEvent motionEvent2 = this.k;
            this.f.a(this.g, x, motionEvent2 != null ? motionEvent2.getY() : getHeight() / 2.0f);
        }
        this.k = null;
        return super.performClick();
    }

    public void setImplementationMode(a aVar) {
        androidx.camera.a.a.a.j.b();
        this.f1615a = aVar;
    }

    public a getImplementationMode() {
        androidx.camera.a.a.a.j.b();
        return this.f1615a;
    }

    public am.c getSurfaceProvider() {
        androidx.camera.a.a.a.j.b();
        return this.h;
    }

    public void setScaleType(c cVar) {
        androidx.camera.a.a.a.j.b();
        this.f1617c.a(cVar);
        a();
        a(false);
    }

    public c getScaleType() {
        androidx.camera.a.a.a.j.b();
        return this.f1617c.b();
    }

    public al getMeteringPointFactory() {
        androidx.camera.a.a.a.j.b();
        return this.g;
    }

    public LiveData<d> getPreviewStreamState() {
        return this.f1618d;
    }

    public Bitmap getBitmap() {
        androidx.camera.a.a.a.j.b();
        f fVar = this.f1616b;
        if (fVar == null) {
            return null;
        }
        return fVar.h();
    }

    public ay getViewPort() {
        androidx.camera.a.a.a.j.b();
        if (getDisplay() == null) {
            return null;
        }
        return a(getDisplay().getRotation());
    }

    public ay a(int i2) {
        androidx.camera.a.a.a.j.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new ay.a(new Rational(getWidth(), getHeight()), i2).a(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    private int getViewPortScaleType() {
        switch (AnonymousClass2.f1620a[getScaleType().ordinal()]) {
            case 1:
                return 2;
            case 2:
                return 1;
            case 3:
                return 0;
            case 4:
            case 5:
            case 6:
                return 3;
            default:
                throw new IllegalStateException("Unexpected scale type: " + getScaleType());
        }
    }

    void a() {
        f fVar = this.f1616b;
        if (fVar != null) {
            fVar.c();
        }
        this.g.a(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    boolean a(au auVar, a aVar) {
        int i2;
        boolean zEquals = auVar.c().k().h().equals("androidx.camera.camera2.legacy");
        if (auVar.d() || Build.VERSION.SDK_INT <= 24 || zEquals || (i2 = AnonymousClass2.f1621b[aVar.ordinal()]) == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + aVar);
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f1621b;

        static {
            int[] iArr = new int[a.values().length];
            f1621b = iArr;
            try {
                iArr[a.COMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1621b[a.PERFORMANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[c.values().length];
            f1620a = iArr2;
            try {
                iArr2[c.FILL_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1620a[c.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1620a[c.FILL_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1620a[c.FIT_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1620a[c.FIT_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1620a[c.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum a {
        PERFORMANCE(0),
        COMPATIBLE(1);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1625c;

        a(int i) {
            this.f1625c = i;
        }

        int a() {
            return this.f1625c;
        }

        static a a(int i) {
            for (a aVar : values()) {
                if (aVar.f1625c == i) {
                    return aVar;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i);
        }
    }

    public enum c {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);

        private final int g;

        c(int i) {
            this.g = i;
        }

        int a() {
            return this.g;
        }

        static c a(int i) {
            for (c cVar : values()) {
                if (cVar.g == i) {
                    return cVar;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i);
        }
    }

    class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        b() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            if (PreviewView.this.f == null) {
                return true;
            }
            PreviewView.this.f.a(scaleGestureDetector.getScaleFactor());
            return true;
        }
    }

    public void setController(androidx.camera.view.a aVar) {
        androidx.camera.a.a.a.j.b();
        androidx.camera.view.a aVar2 = this.f;
        if (aVar2 != null && aVar2 != aVar) {
            aVar2.b();
        }
        this.f = aVar;
        a(false);
    }

    public androidx.camera.view.a getController() {
        androidx.camera.a.a.a.j.b();
        return this.f;
    }

    private void a(boolean z) {
        Display display = getDisplay();
        ay viewPort = getViewPort();
        if (this.f == null || viewPort == null || !isAttachedToWindow() || display == null) {
            return;
        }
        try {
            this.f.a(getSurfaceProvider(), viewPort, display);
        } catch (IllegalStateException e) {
            if (z) {
                ai.d("PreviewView", e.getMessage(), e);
                return;
            }
            throw e;
        }
    }
}

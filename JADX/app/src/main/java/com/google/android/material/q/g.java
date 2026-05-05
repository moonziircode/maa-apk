package com.google.android.material.q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import com.google.android.material.a;
import com.google.android.material.q.k;
import com.google.android.material.q.l;
import com.google.android.material.q.m;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements androidx.core.graphics.drawable.b, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8682a = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Paint f8683b = new Paint(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f8684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m.f[] f8685d;
    private final m.f[] e;
    private final BitSet f;
    private boolean g;
    private final Matrix h;
    private final Path i;
    private final Path j;
    private final RectF k;
    private final RectF l;
    private final Region m;
    private final Region n;
    private k o;
    private final Paint p;
    private final Paint q;
    private final com.google.android.material.p.a r;
    private final l.a s;
    private final l t;
    private PorterDuffColorFilter u;
    private PorterDuffColorFilter v;
    private final RectF w;
    private boolean x;

    private static int a(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public static g a(Context context, float f) {
        int iA = com.google.android.material.g.a.a(context, a.b.o, g.class.getSimpleName());
        g gVar = new g();
        gVar.a(context);
        gVar.g(ColorStateList.valueOf(iA));
        gVar.r(f);
        return gVar;
    }

    public g() {
        this(new k());
    }

    public g(Context context, AttributeSet attributeSet, int i, int i2) {
        this(k.a(context, attributeSet, i, i2).a());
    }

    public g(k kVar) {
        this(new a(kVar, null));
    }

    private g(a aVar) {
        this.f8685d = new m.f[4];
        this.e = new m.f[4];
        this.f = new BitSet(8);
        this.h = new Matrix();
        this.i = new Path();
        this.j = new Path();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new Region();
        this.n = new Region();
        Paint paint = new Paint(1);
        this.p = paint;
        Paint paint2 = new Paint(1);
        this.q = paint2;
        this.r = new com.google.android.material.p.a();
        this.t = new l();
        this.w = new RectF();
        this.x = true;
        this.f8684c = aVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f8683b;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        g();
        a(getState());
        this.s = new l.a() { // from class: com.google.android.material.q.g.1
            @Override // com.google.android.material.q.l.a
            public void a(m mVar, Matrix matrix, int i) {
                g.this.f.set(i, mVar.a());
                g.this.f8685d[i] = mVar.a(matrix);
            }

            @Override // com.google.android.material.q.l.a
            public void b(m mVar, Matrix matrix, int i) {
                g.this.f.set(i + 4, mVar.a());
                g.this.e[i] = mVar.a(matrix);
            }
        };
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f8684c;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f8684c = new a(this.f8684c);
        return this;
    }

    @Override // com.google.android.material.q.n
    public void setShapeAppearanceModel(k kVar) {
        this.f8684c.f8689a = kVar;
        invalidateSelf();
    }

    public k M() {
        return this.f8684c.f8689a;
    }

    public void g(ColorStateList colorStateList) {
        if (this.f8684c.f8692d != colorStateList) {
            this.f8684c.f8692d = colorStateList;
            onStateChange(getState());
        }
    }

    public ColorStateList N() {
        return this.f8684c.f8692d;
    }

    public void h(ColorStateList colorStateList) {
        if (this.f8684c.e != colorStateList) {
            this.f8684c.e = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f8684c.h != mode) {
            this.f8684c.h = mode;
            g();
            b();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        this.f8684c.g = colorStateList;
        g();
        b();
    }

    public ColorStateList O() {
        return this.f8684c.g;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    public void a(float f, int i) {
        n(f);
        h(ColorStateList.valueOf(i));
    }

    public void a(float f, ColorStateList colorStateList) {
        n(f);
        h(colorStateList);
    }

    public void n(float f) {
        this.f8684c.l = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f8684c.m != i) {
            this.f8684c.m = i;
            b();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8684c.f8691c = colorFilter;
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.m.set(getBounds());
        b(P(), this.i);
        this.n.setPath(this.i, this.m);
        this.m.op(this.n, Region.Op.DIFFERENCE);
        return this.m;
    }

    protected RectF P() {
        this.k.set(getBounds());
        return this.k;
    }

    public void o(float f) {
        setShapeAppearanceModel(this.f8684c.f8689a.a(f));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (this.f8684c.i != null) {
            rect.set(this.f8684c.i);
            return true;
        }
        return super.getPadding(rect);
    }

    public void a(int i, int i2, int i3, int i4) {
        if (this.f8684c.i == null) {
            this.f8684c.i = new Rect();
        }
        this.f8684c.i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    public void D(int i) {
        if (this.f8684c.q != i) {
            this.f8684c.q = i;
            b();
        }
    }

    public boolean Q() {
        return this.f8684c.f8690b != null && this.f8684c.f8690b.a();
    }

    public void a(Context context) {
        this.f8684c.f8690b = new com.google.android.material.j.a(context);
        a();
    }

    private int a(int i) {
        return this.f8684c.f8690b != null ? this.f8684c.f8690b.a(i, V() + S()) : i;
    }

    public float R() {
        return this.f8684c.k;
    }

    public void p(float f) {
        if (this.f8684c.k != f) {
            this.f8684c.k = f;
            this.g = true;
            invalidateSelf();
        }
    }

    public float S() {
        return this.f8684c.n;
    }

    public void q(float f) {
        if (this.f8684c.n != f) {
            this.f8684c.n = f;
            a();
        }
    }

    public float T() {
        return this.f8684c.o;
    }

    public void r(float f) {
        if (this.f8684c.o != f) {
            this.f8684c.o = f;
            a();
        }
    }

    public float U() {
        return this.f8684c.p;
    }

    public float V() {
        return T() + U();
    }

    private void a() {
        float fV = V();
        this.f8684c.r = (int) Math.ceil(0.75f * fV);
        this.f8684c.s = (int) Math.ceil(fV * 0.25f);
        g();
        b();
    }

    public void g(boolean z) {
        this.x = z;
    }

    public void E(int i) {
        if (this.f8684c.t != i) {
            this.f8684c.t = i;
            b();
        }
    }

    public int W() {
        return this.f8684c.r;
    }

    public boolean X() {
        return Build.VERSION.SDK_INT < 21 || !(ae() || this.i.isConvex() || Build.VERSION.SDK_INT >= 29);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.g = true;
        super.invalidateSelf();
    }

    private void b() {
        super.invalidateSelf();
    }

    public void F(int i) {
        this.r.a(i);
        this.f8684c.u = false;
        b();
    }

    public void a(Paint.Style style) {
        this.f8684c.v = style;
        b();
    }

    private boolean c() {
        return this.f8684c.q != 1 && this.f8684c.r > 0 && (this.f8684c.q == 2 || X());
    }

    private boolean d() {
        return this.f8684c.v == Paint.Style.FILL_AND_STROKE || this.f8684c.v == Paint.Style.FILL;
    }

    private boolean e() {
        return (this.f8684c.v == Paint.Style.FILL_AND_STROKE || this.f8684c.v == Paint.Style.STROKE) && this.q.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.p.setColorFilter(this.u);
        int alpha = this.p.getAlpha();
        this.p.setAlpha(a(alpha, this.f8684c.m));
        this.q.setColorFilter(this.v);
        this.q.setStrokeWidth(this.f8684c.l);
        int alpha2 = this.q.getAlpha();
        this.q.setAlpha(a(alpha2, this.f8684c.m));
        if (this.g) {
            f();
            b(P(), this.i);
            this.g = false;
        }
        a(canvas);
        if (d()) {
            b(canvas);
        }
        if (e()) {
            c(canvas);
        }
        this.p.setAlpha(alpha);
        this.q.setAlpha(alpha2);
    }

    private void a(Canvas canvas) {
        if (c()) {
            canvas.save();
            d(canvas);
            if (!this.x) {
                e(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.w.width() - getBounds().width());
            int iHeight = (int) (this.w.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.w.width()) + (this.f8684c.r * 2) + iWidth, ((int) this.w.height()) + (this.f8684c.r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = (getBounds().left - this.f8684c.r) - iWidth;
            float f2 = (getBounds().top - this.f8684c.r) - iHeight;
            canvas2.translate(-f, -f2);
            e(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    protected void a(Canvas canvas, Paint paint, Path path, RectF rectF) {
        a(canvas, paint, path, this.f8684c.f8689a, rectF);
    }

    private void a(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (kVar.a(rectF)) {
            float fA = kVar.g().a(rectF) * this.f8684c.k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    private void b(Canvas canvas) {
        a(canvas, this.p, this.i, this.f8684c.f8689a, P());
    }

    private void c(Canvas canvas) {
        a(canvas, this.q, this.j, this.o, i());
    }

    private void d(Canvas canvas) {
        int iY = Y();
        int iZ = Z();
        if (Build.VERSION.SDK_INT < 21 && this.x) {
            Rect clipBounds = canvas.getClipBounds();
            clipBounds.inset(-this.f8684c.r, -this.f8684c.r);
            clipBounds.offset(iY, iZ);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(iY, iZ);
    }

    private void e(Canvas canvas) {
        if (this.f.cardinality() > 0) {
            Log.w(f8682a, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f8684c.s != 0) {
            canvas.drawPath(this.i, this.r.a());
        }
        for (int i = 0; i < 4; i++) {
            this.f8685d[i].a(this.r, this.f8684c.r, canvas);
            this.e[i].a(this.r, this.f8684c.r, canvas);
        }
        if (this.x) {
            int iY = Y();
            int iZ = Z();
            canvas.translate(-iY, -iZ);
            canvas.drawPath(this.i, f8683b);
            canvas.translate(iY, iZ);
        }
    }

    public int Y() {
        return (int) (((double) this.f8684c.s) * Math.sin(Math.toRadians(this.f8684c.t)));
    }

    public int Z() {
        return (int) (((double) this.f8684c.s) * Math.cos(Math.toRadians(this.f8684c.t)));
    }

    protected final void a(RectF rectF, Path path) {
        this.t.a(this.f8684c.f8689a, this.f8684c.k, rectF, this.s, path);
    }

    private void f() {
        final float f = -h();
        k kVarA = M().a(new k.b() { // from class: com.google.android.material.q.g.2
            @Override // com.google.android.material.q.k.b
            public c a(c cVar) {
                return cVar instanceof i ? cVar : new b(f, cVar);
            }
        });
        this.o = kVarA;
        this.t.a(kVarA, this.f8684c.k, i(), this.j);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f8684c.q == 2) {
            return;
        }
        if (ae()) {
            outline.setRoundRect(getBounds(), aa() * this.f8684c.k);
            return;
        }
        b(P(), this.i);
        if (this.i.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.i);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    private void b(RectF rectF, Path path) {
        a(rectF, path);
        if (this.f8684c.j != 1.0f) {
            this.h.reset();
            this.h.setScale(this.f8684c.j, this.f8684c.j, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.h);
        }
        path.computeBounds(this.w, true);
    }

    private boolean g() {
        PorterDuffColorFilter porterDuffColorFilter = this.u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.v;
        this.u = a(this.f8684c.g, this.f8684c.h, this.p, true);
        this.v = a(this.f8684c.f, this.f8684c.h, this.q, false);
        if (this.f8684c.u) {
            this.r.a(this.f8684c.g.getColorForState(getState(), 0));
        }
        return (androidx.core.f.c.a(porterDuffColorFilter, this.u) && androidx.core.f.c.a(porterDuffColorFilter2, this.v)) ? false : true;
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        if (colorStateList == null || mode == null) {
            return a(paint, z);
        }
        return a(colorStateList, mode, z);
    }

    private PorterDuffColorFilter a(Paint paint, boolean z) {
        int color;
        int iA;
        if (!z || (iA = a((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(iA, PorterDuff.Mode.SRC_IN);
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = a(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return super.isStateful() || (this.f8684c.g != null && this.f8684c.g.isStateful()) || ((this.f8684c.f != null && this.f8684c.f.isStateful()) || ((this.f8684c.e != null && this.f8684c.e.isStateful()) || (this.f8684c.f8692d != null && this.f8684c.f8692d.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.i.a
    protected boolean onStateChange(int[] iArr) {
        boolean z = a(iArr) || g();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    private boolean a(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f8684c.f8692d == null || color2 == (colorForState2 = this.f8684c.f8692d.getColorForState(iArr, (color2 = this.p.getColor())))) {
            z = false;
        } else {
            this.p.setColor(colorForState2);
            z = true;
        }
        if (this.f8684c.e == null || color == (colorForState = this.f8684c.e.getColorForState(iArr, (color = this.q.getColor())))) {
            return z;
        }
        this.q.setColor(colorForState);
        return true;
    }

    private float h() {
        if (e()) {
            return this.q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private RectF i() {
        this.l.set(P());
        float fH = h();
        this.l.inset(fH, fH);
        return this.l;
    }

    public float aa() {
        return this.f8684c.f8689a.f().a(P());
    }

    public float ab() {
        return this.f8684c.f8689a.g().a(P());
    }

    public float ac() {
        return this.f8684c.f8689a.i().a(P());
    }

    public float ad() {
        return this.f8684c.f8689a.h().a(P());
    }

    public boolean ae() {
        return this.f8684c.f8689a.a(P());
    }

    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f8689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.google.android.material.j.a f8690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f8691c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f8692d;
        public ColorStateList e;
        public ColorStateList f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public Rect i;
        public float j;
        public float k;
        public float l;
        public int m;
        public float n;
        public float o;
        public float p;
        public int q;
        public int r;
        public int s;
        public int t;
        public boolean u;
        public Paint.Style v;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public a(k kVar, com.google.android.material.j.a aVar) {
            this.f8692d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f8689a = kVar;
            this.f8690b = aVar;
        }

        public a(a aVar) {
            this.f8692d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f8689a = aVar.f8689a;
            this.f8690b = aVar.f8690b;
            this.l = aVar.l;
            this.f8691c = aVar.f8691c;
            this.f8692d = aVar.f8692d;
            this.e = aVar.e;
            this.h = aVar.h;
            this.g = aVar.g;
            this.m = aVar.m;
            this.j = aVar.j;
            this.s = aVar.s;
            this.q = aVar.q;
            this.u = aVar.u;
            this.k = aVar.k;
            this.n = aVar.n;
            this.o = aVar.o;
            this.p = aVar.p;
            this.r = aVar.r;
            this.t = aVar.t;
            this.f = aVar.f;
            this.v = aVar.v;
            if (aVar.i != null) {
                this.i = new Rect(aVar.i);
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.g = true;
            return gVar;
        }
    }
}

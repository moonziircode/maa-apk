package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.b;
import com.google.android.material.a;
import com.google.android.material.a.h;
import com.google.android.material.internal.i;
import com.google.android.material.internal.k;
import com.google.android.material.n.c;
import com.google.android.material.n.d;
import com.google.android.material.q.g;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a extends g implements Drawable.Callback, b, i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f8423a = {R.attr.state_enabled};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ShapeDrawable f8424b = new ShapeDrawable(new OvalShape());
    private h A;
    private float B;
    private float C;
    private float D;
    private float E;
    private float F;
    private float G;
    private float H;
    private float I;
    private final Context J;
    private final Paint K;
    private final Paint L;
    private final Paint.FontMetrics M;
    private final RectF N;
    private final PointF O;
    private final Path P;
    private final i Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;
    private boolean X;
    private int Y;
    private int Z;
    private ColorFilter aa;
    private PorterDuffColorFilter ab;
    private ColorStateList ac;
    private PorterDuff.Mode ad;
    private int[] ae;
    private boolean af;
    private ColorStateList ag;
    private WeakReference<InterfaceC0180a> ah;
    private TextUtils.TruncateAt ai;
    private boolean aj;
    private int ak;
    private boolean al;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorStateList f8425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f8426d;
    private float e;
    private float f;
    private ColorStateList g;
    private float h;
    private ColorStateList i;
    private CharSequence j;
    private boolean k;
    private Drawable l;
    private ColorStateList m;
    private float n;
    private boolean o;
    private boolean p;
    private Drawable q;
    private Drawable r;
    private ColorStateList s;
    private float t;
    private CharSequence u;
    private boolean v;
    private boolean w;
    private Drawable x;
    private ColorStateList y;
    private h z;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0180a {
        void a();
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public static a a(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.a(attributeSet, i, i2);
        return aVar;
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = -1.0f;
        this.K = new Paint(1);
        this.M = new Paint.FontMetrics();
        this.N = new RectF();
        this.O = new PointF();
        this.P = new Path();
        this.Z = 255;
        this.ad = PorterDuff.Mode.SRC_IN;
        this.ah = new WeakReference<>(null);
        a(context);
        this.J = context;
        i iVar = new i(this);
        this.Q = iVar;
        this.j = BuildConfig.FLAVOR;
        iVar.a().density = context.getResources().getDisplayMetrics().density;
        this.L = null;
        int[] iArr = f8423a;
        setState(iArr);
        a(iArr);
        this.aj = true;
        if (com.google.android.material.o.b.f8670a) {
            f8424b.setTint(-1);
        }
    }

    private void a(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayA = k.a(this.J, attributeSet, a.l.aq, i, i2, new int[0]);
        this.al = typedArrayA.hasValue(a.l.bb);
        j(c.a(this.J, typedArrayA, a.l.aO));
        a(c.a(this.J, typedArrayA, a.l.aB));
        a(typedArrayA.getDimension(a.l.aJ, 0.0f));
        if (typedArrayA.hasValue(a.l.aC)) {
            b(typedArrayA.getDimension(a.l.aC, 0.0f));
        }
        b(c.a(this.J, typedArrayA, a.l.aM));
        c(typedArrayA.getDimension(a.l.aN, 0.0f));
        c(c.a(this.J, typedArrayA, a.l.ba));
        a(typedArrayA.getText(a.l.av));
        a(c.c(this.J, typedArrayA, a.l.ar));
        int i3 = typedArrayA.getInt(a.l.at, 0);
        if (i3 == 1) {
            a(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            a(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            a(TextUtils.TruncateAt.END);
        }
        b(typedArrayA.getBoolean(a.l.aI, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            b(typedArrayA.getBoolean(a.l.aF, false));
        }
        a(c.b(this.J, typedArrayA, a.l.aE));
        if (typedArrayA.hasValue(a.l.aH)) {
            d(c.a(this.J, typedArrayA, a.l.aH));
        }
        d(typedArrayA.getDimension(a.l.aG, 0.0f));
        c(typedArrayA.getBoolean(a.l.aV, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            c(typedArrayA.getBoolean(a.l.aQ, false));
        }
        b(c.b(this.J, typedArrayA, a.l.aP));
        e(c.a(this.J, typedArrayA, a.l.aU));
        e(typedArrayA.getDimension(a.l.aS, 0.0f));
        d(typedArrayA.getBoolean(a.l.aw, false));
        e(typedArrayA.getBoolean(a.l.aA, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            e(typedArrayA.getBoolean(a.l.ay, false));
        }
        c(c.b(this.J, typedArrayA, a.l.ax));
        if (typedArrayA.hasValue(a.l.az)) {
            f(c.a(this.J, typedArrayA, a.l.az));
        }
        a(h.a(this.J, typedArrayA, a.l.bc));
        b(h.a(this.J, typedArrayA, a.l.aX));
        f(typedArrayA.getDimension(a.l.aL, 0.0f));
        g(typedArrayA.getDimension(a.l.aZ, 0.0f));
        h(typedArrayA.getDimension(a.l.aY, 0.0f));
        i(typedArrayA.getDimension(a.l.be, 0.0f));
        j(typedArrayA.getDimension(a.l.bd, 0.0f));
        k(typedArrayA.getDimension(a.l.aT, 0.0f));
        l(typedArrayA.getDimension(a.l.aR, 0.0f));
        m(typedArrayA.getDimension(a.l.aD, 0.0f));
        C(typedArrayA.getDimensionPixelSize(a.l.au, Reader.READ_DONE));
        typedArrayA.recycle();
    }

    public void a(boolean z) {
        if (this.af != z) {
            this.af = z;
            al();
            onStateChange(getState());
        }
    }

    public boolean a() {
        return this.af;
    }

    public void a(InterfaceC0180a interfaceC0180a) {
        this.ah = new WeakReference<>(interfaceC0180a);
    }

    protected void b() {
        InterfaceC0180a interfaceC0180a = this.ah.get();
        if (interfaceC0180a != null) {
            interfaceC0180a.a();
        }
    }

    public void a(RectF rectF) {
        e(getBounds(), rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.B + c() + this.E + this.Q.a(n().toString()) + this.F + d() + this.I), this.ak);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.e;
    }

    private boolean af() {
        return this.k && this.l != null;
    }

    private boolean ag() {
        return this.w && this.x != null && this.X;
    }

    private boolean ah() {
        return this.p && this.q != null;
    }

    private boolean ai() {
        return this.w && this.x != null && this.v;
    }

    float c() {
        if (af() || ag()) {
            return this.C + this.n + this.D;
        }
        return 0.0f;
    }

    float d() {
        if (ah()) {
            return this.G + this.t + this.H;
        }
        return 0.0f;
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int iA = this.Z < 255 ? com.google.android.material.c.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, this.Z) : 0;
        a(canvas, bounds);
        b(canvas, bounds);
        if (this.al) {
            super.draw(canvas);
        }
        c(canvas, bounds);
        d(canvas, bounds);
        e(canvas, bounds);
        f(canvas, bounds);
        if (this.aj) {
            g(canvas, bounds);
        }
        h(canvas, bounds);
        i(canvas, bounds);
        if (this.Z < 255) {
            canvas.restoreToCount(iA);
        }
    }

    private void a(Canvas canvas, Rect rect) {
        if (this.al) {
            return;
        }
        this.K.setColor(this.R);
        this.K.setStyle(Paint.Style.FILL);
        this.N.set(rect);
        canvas.drawRoundRect(this.N, j(), j(), this.K);
    }

    private void b(Canvas canvas, Rect rect) {
        if (this.al) {
            return;
        }
        this.K.setColor(this.S);
        this.K.setStyle(Paint.Style.FILL);
        this.K.setColorFilter(ak());
        this.N.set(rect);
        canvas.drawRoundRect(this.N, j(), j(), this.K);
    }

    private void c(Canvas canvas, Rect rect) {
        if (this.h <= 0.0f || this.al) {
            return;
        }
        this.K.setColor(this.U);
        this.K.setStyle(Paint.Style.STROKE);
        if (!this.al) {
            this.K.setColorFilter(ak());
        }
        this.N.set(rect.left + (this.h / 2.0f), rect.top + (this.h / 2.0f), rect.right - (this.h / 2.0f), rect.bottom - (this.h / 2.0f));
        float f = this.f - (this.h / 2.0f);
        canvas.drawRoundRect(this.N, f, f, this.K);
    }

    private void d(Canvas canvas, Rect rect) {
        this.K.setColor(this.V);
        this.K.setStyle(Paint.Style.FILL);
        this.N.set(rect);
        if (!this.al) {
            canvas.drawRoundRect(this.N, j(), j(), this.K);
        } else {
            a(new RectF(rect), this.P);
            super.a(canvas, this.K, this.P, P());
        }
    }

    private void e(Canvas canvas, Rect rect) {
        if (af()) {
            a(rect, this.N);
            float f = this.N.left;
            float f2 = this.N.top;
            canvas.translate(f, f2);
            this.l.setBounds(0, 0, (int) this.N.width(), (int) this.N.height());
            this.l.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void f(Canvas canvas, Rect rect) {
        if (ag()) {
            a(rect, this.N);
            float f = this.N.left;
            float f2 = this.N.top;
            canvas.translate(f, f2);
            this.x.setBounds(0, 0, (int) this.N.width(), (int) this.N.height());
            this.x.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void g(Canvas canvas, Rect rect) {
        if (this.j != null) {
            Paint.Align alignA = a(rect, this.O);
            b(rect, this.N);
            if (this.Q.b() != null) {
                this.Q.a().drawableState = getState();
                this.Q.a(this.J);
            }
            this.Q.a().setTextAlign(alignA);
            int iSave = 0;
            boolean z = Math.round(this.Q.a(n().toString())) > Math.round(this.N.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.N);
            }
            CharSequence charSequenceEllipsize = this.j;
            if (z && this.ai != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.Q.a(), this.N.width(), this.ai);
            }
            CharSequence charSequence = charSequenceEllipsize;
            canvas.drawText(charSequence, 0, charSequence.length(), this.O.x, this.O.y, this.Q.a());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private void h(Canvas canvas, Rect rect) {
        if (ah()) {
            c(rect, this.N);
            float f = this.N.left;
            float f2 = this.N.top;
            canvas.translate(f, f2);
            this.q.setBounds(0, 0, (int) this.N.width(), (int) this.N.height());
            if (com.google.android.material.o.b.f8670a) {
                this.r.setBounds(this.q.getBounds());
                this.r.jumpToCurrentState();
                this.r.draw(canvas);
            } else {
                this.q.draw(canvas);
            }
            canvas.translate(-f, -f2);
        }
    }

    private void i(Canvas canvas, Rect rect) {
        Paint paint = this.L;
        if (paint != null) {
            paint.setColor(androidx.core.graphics.a.b(-16777216, 127));
            canvas.drawRect(rect, this.L);
            if (af() || ag()) {
                a(rect, this.N);
                canvas.drawRect(this.N, this.L);
            }
            if (this.j != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.L);
            }
            if (ah()) {
                c(rect, this.N);
                canvas.drawRect(this.N, this.L);
            }
            this.L.setColor(androidx.core.graphics.a.b(-65536, 127));
            d(rect, this.N);
            canvas.drawRect(this.N, this.L);
            this.L.setColor(androidx.core.graphics.a.b(-16711936, 127));
            e(rect, this.N);
            canvas.drawRect(this.N, this.L);
        }
    }

    private void a(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (af() || ag()) {
            float f = this.B + this.C;
            if (androidx.core.graphics.drawable.a.i(this) == 0) {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.n;
            } else {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.n;
            }
            rectF.top = rect.exactCenterY() - (this.n / 2.0f);
            rectF.bottom = rectF.top + this.n;
        }
    }

    Paint.Align a(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.j != null) {
            float fC = this.B + c() + this.E;
            if (androidx.core.graphics.drawable.a.i(this) == 0) {
                pointF.x = rect.left + fC;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - fC;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - aj();
        }
        return align;
    }

    private float aj() {
        this.Q.a().getFontMetrics(this.M);
        return (this.M.descent + this.M.ascent) / 2.0f;
    }

    private void b(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.j != null) {
            float fC = this.B + c() + this.E;
            float fD = this.I + d() + this.F;
            if (androidx.core.graphics.drawable.a.i(this) == 0) {
                rectF.left = rect.left + fC;
                rectF.right = rect.right - fD;
            } else {
                rectF.left = rect.left + fD;
                rectF.right = rect.right - fC;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void c(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (ah()) {
            float f = this.I + this.H;
            if (androidx.core.graphics.drawable.a.i(this) == 0) {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.t;
            } else {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.t;
            }
            rectF.top = rect.exactCenterY() - (this.t / 2.0f);
            rectF.bottom = rectF.top + this.t;
        }
    }

    private void d(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (ah()) {
            float f = this.I + this.H + this.t + this.G + this.F;
            if (androidx.core.graphics.drawable.a.i(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    private void e(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (ah()) {
            float f = this.I + this.H + this.t + this.G + this.F;
            if (androidx.core.graphics.drawable.a.i(this) == 0) {
                rectF.right = rect.right;
                rectF.left = rectF.right - f;
            } else {
                rectF.left = rect.left;
                rectF.right = rect.left + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return i(this.f8425c) || i(this.f8426d) || i(this.g) || (this.af && i(this.ag)) || b(this.Q.b()) || ai() || d(this.l) || d(this.x) || i(this.ac);
    }

    public boolean f() {
        return d(this.q);
    }

    public boolean a(int[] iArr) {
        if (Arrays.equals(this.ae, iArr)) {
            return false;
        }
        this.ae = iArr;
        if (ah()) {
            return a(getState(), iArr);
        }
        return false;
    }

    public int[] g() {
        return this.ae;
    }

    @Override // com.google.android.material.internal.i.a
    public void e() {
        b();
        invalidateSelf();
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable, com.google.android.material.internal.i.a
    public boolean onStateChange(int[] iArr) {
        if (this.al) {
            super.onStateChange(iArr);
        }
        return a(iArr, g());
    }

    private boolean a(int[] iArr, int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f8425c;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, this.R) : 0;
        boolean state = true;
        if (this.R != colorForState) {
            this.R = colorForState;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f8426d;
        int colorForState2 = colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.S) : 0;
        if (this.S != colorForState2) {
            this.S = colorForState2;
            zOnStateChange = true;
        }
        int iA = com.google.android.material.g.a.a(colorForState, colorForState2);
        if ((this.T != iA) | (N() == null)) {
            this.T = iA;
            g(ColorStateList.valueOf(iA));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.g;
        int colorForState3 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.U) : 0;
        if (this.U != colorForState3) {
            this.U = colorForState3;
            zOnStateChange = true;
        }
        int colorForState4 = (this.ag == null || !com.google.android.material.o.b.a(iArr)) ? 0 : this.ag.getColorForState(iArr, this.V);
        if (this.V != colorForState4) {
            this.V = colorForState4;
            if (this.af) {
                zOnStateChange = true;
            }
        }
        int colorForState5 = (this.Q.b() == null || this.Q.b().f8658b == null) ? 0 : this.Q.b().f8658b.getColorForState(iArr, this.W);
        if (this.W != colorForState5) {
            this.W = colorForState5;
            zOnStateChange = true;
        }
        boolean z2 = a(getState(), R.attr.state_checked) && this.v;
        if (this.X == z2 || this.x == null) {
            z = false;
        } else {
            float fC = c();
            this.X = z2;
            if (fC != c()) {
                zOnStateChange = true;
                z = true;
            } else {
                zOnStateChange = true;
                z = false;
            }
        }
        ColorStateList colorStateList4 = this.ac;
        int colorForState6 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.Y) : 0;
        if (this.Y != colorForState6) {
            this.Y = colorForState6;
            this.ab = com.google.android.material.i.a.a(this, this.ac, this.ad);
        } else {
            state = zOnStateChange;
        }
        if (d(this.l)) {
            state |= this.l.setState(iArr);
        }
        if (d(this.x)) {
            state |= this.x.setState(iArr);
        }
        if (d(this.q)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.q.setState(iArr3);
        }
        if (com.google.android.material.o.b.f8670a && d(this.r)) {
            state |= this.r.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            b();
        }
        return state;
    }

    private static boolean i(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean d(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean b(d dVar) {
        return (dVar == null || dVar.f8658b == null || !dVar.f8658b.isStateful()) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (af()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.b(this.l, i);
        }
        if (ag()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.b(this.x, i);
        }
        if (ah()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.b(this.q, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (af()) {
            zOnLevelChange |= this.l.setLevel(i);
        }
        if (ag()) {
            zOnLevelChange |= this.x.setLevel(i);
        }
        if (ah()) {
            zOnLevelChange |= this.q.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (af()) {
            visible |= this.l.setVisible(z, z2);
        }
        if (ag()) {
            visible |= this.x.setVisible(z, z2);
        }
        if (ah()) {
            visible |= this.q.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.Z != i) {
            this.Z = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.Z;
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.aa != colorFilter) {
            this.aa = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.aa;
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        if (this.ac != colorStateList) {
            this.ac = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.ad != mode) {
            this.ad = mode;
            this.ab = com.google.android.material.i.a.a(this, this.ac, mode);
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.al) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    private void e(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void f(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        androidx.core.graphics.drawable.a.b(drawable, androidx.core.graphics.drawable.a.i(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.q) {
            if (drawable.isStateful()) {
                drawable.setState(g());
            }
            androidx.core.graphics.drawable.a.a(drawable, this.s);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.l;
        if (drawable == drawable2 && this.o) {
            androidx.core.graphics.drawable.a.a(drawable2, this.m);
        }
    }

    private ColorFilter ak() {
        ColorFilter colorFilter = this.aa;
        return colorFilter != null ? colorFilter : this.ab;
    }

    private void al() {
        this.ag = this.af ? com.google.android.material.o.b.b(this.i) : null;
    }

    private void j(ColorStateList colorStateList) {
        if (this.f8425c != colorStateList) {
            this.f8425c = colorStateList;
            onStateChange(getState());
        }
    }

    private static boolean a(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public ColorStateList h() {
        return this.f8426d;
    }

    public void a(int i) {
        a(androidx.appcompat.a.a.a.a(this.J, i));
    }

    public void a(ColorStateList colorStateList) {
        if (this.f8426d != colorStateList) {
            this.f8426d = colorStateList;
            onStateChange(getState());
        }
    }

    public float i() {
        return this.e;
    }

    public void b(int i) {
        a(this.J.getResources().getDimension(i));
    }

    public void a(float f) {
        if (this.e != f) {
            this.e = f;
            invalidateSelf();
            b();
        }
    }

    public float j() {
        return this.al ? aa() : this.f;
    }

    @Deprecated
    public void c(int i) {
        b(this.J.getResources().getDimension(i));
    }

    @Deprecated
    public void b(float f) {
        if (this.f != f) {
            this.f = f;
            setShapeAppearanceModel(M().a(f));
        }
    }

    public ColorStateList k() {
        return this.g;
    }

    public void d(int i) {
        b(androidx.appcompat.a.a.a.a(this.J, i));
    }

    public void b(ColorStateList colorStateList) {
        if (this.g != colorStateList) {
            this.g = colorStateList;
            if (this.al) {
                h(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float l() {
        return this.h;
    }

    public void e(int i) {
        c(this.J.getResources().getDimension(i));
    }

    public void c(float f) {
        if (this.h != f) {
            this.h = f;
            this.K.setStrokeWidth(f);
            if (this.al) {
                super.n(f);
            }
            invalidateSelf();
        }
    }

    public ColorStateList m() {
        return this.i;
    }

    public void f(int i) {
        c(androidx.appcompat.a.a.a.a(this.J, i));
    }

    public void c(ColorStateList colorStateList) {
        if (this.i != colorStateList) {
            this.i = colorStateList;
            al();
            onStateChange(getState());
        }
    }

    public CharSequence n() {
        return this.j;
    }

    public void a(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = BuildConfig.FLAVOR;
        }
        if (TextUtils.equals(this.j, charSequence)) {
            return;
        }
        this.j = charSequence;
        this.Q.a(true);
        invalidateSelf();
        b();
    }

    public d o() {
        return this.Q.b();
    }

    public void g(int i) {
        a(new d(this.J, i));
    }

    public void a(d dVar) {
        this.Q.a(dVar, this.J);
    }

    public TextUtils.TruncateAt p() {
        return this.ai;
    }

    public void a(TextUtils.TruncateAt truncateAt) {
        this.ai = truncateAt;
    }

    public void h(int i) {
        b(this.J.getResources().getBoolean(i));
    }

    public void b(boolean z) {
        if (this.k != z) {
            boolean zAf = af();
            this.k = z;
            boolean zAf2 = af();
            if (zAf != zAf2) {
                if (zAf2) {
                    f(this.l);
                } else {
                    e(this.l);
                }
                invalidateSelf();
                b();
            }
        }
    }

    public Drawable q() {
        Drawable drawable = this.l;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return null;
    }

    public void i(int i) {
        a(androidx.appcompat.a.a.a.b(this.J, i));
    }

    public void a(Drawable drawable) {
        Drawable drawableQ = q();
        if (drawableQ != drawable) {
            float fC = c();
            this.l = drawable != null ? androidx.core.graphics.drawable.a.g(drawable).mutate() : null;
            float fC2 = c();
            e(drawableQ);
            if (af()) {
                f(this.l);
            }
            invalidateSelf();
            if (fC != fC2) {
                b();
            }
        }
    }

    public ColorStateList r() {
        return this.m;
    }

    public void j(int i) {
        d(androidx.appcompat.a.a.a.a(this.J, i));
    }

    public void d(ColorStateList colorStateList) {
        this.o = true;
        if (this.m != colorStateList) {
            this.m = colorStateList;
            if (af()) {
                androidx.core.graphics.drawable.a.a(this.l, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float s() {
        return this.n;
    }

    public void k(int i) {
        d(this.J.getResources().getDimension(i));
    }

    public void d(float f) {
        if (this.n != f) {
            float fC = c();
            this.n = f;
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                b();
            }
        }
    }

    public boolean t() {
        return this.p;
    }

    public void c(boolean z) {
        if (this.p != z) {
            boolean zAh = ah();
            this.p = z;
            boolean zAh2 = ah();
            if (zAh != zAh2) {
                if (zAh2) {
                    f(this.q);
                } else {
                    e(this.q);
                }
                invalidateSelf();
                b();
            }
        }
    }

    public Drawable u() {
        Drawable drawable = this.q;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return null;
    }

    public void l(int i) {
        b(androidx.appcompat.a.a.a.b(this.J, i));
    }

    public void b(Drawable drawable) {
        Drawable drawableU = u();
        if (drawableU != drawable) {
            float fD = d();
            this.q = drawable != null ? androidx.core.graphics.drawable.a.g(drawable).mutate() : null;
            if (com.google.android.material.o.b.f8670a) {
                am();
            }
            float fD2 = d();
            e(drawableU);
            if (ah()) {
                f(this.q);
            }
            invalidateSelf();
            if (fD != fD2) {
                b();
            }
        }
    }

    private void am() {
        this.r = new RippleDrawable(com.google.android.material.o.b.b(m()), this.q, f8424b);
    }

    public ColorStateList v() {
        return this.s;
    }

    public void m(int i) {
        e(androidx.appcompat.a.a.a.a(this.J, i));
    }

    public void e(ColorStateList colorStateList) {
        if (this.s != colorStateList) {
            this.s = colorStateList;
            if (ah()) {
                androidx.core.graphics.drawable.a.a(this.q, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float w() {
        return this.t;
    }

    public void n(int i) {
        e(this.J.getResources().getDimension(i));
    }

    public void e(float f) {
        if (this.t != f) {
            this.t = f;
            invalidateSelf();
            if (ah()) {
                b();
            }
        }
    }

    public void b(CharSequence charSequence) {
        if (this.u != charSequence) {
            this.u = androidx.core.e.a.a().a(charSequence);
            invalidateSelf();
        }
    }

    public CharSequence x() {
        return this.u;
    }

    public boolean y() {
        return this.v;
    }

    public void o(int i) {
        d(this.J.getResources().getBoolean(i));
    }

    public void d(boolean z) {
        if (this.v != z) {
            this.v = z;
            float fC = c();
            if (!z && this.X) {
                this.X = false;
            }
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                b();
            }
        }
    }

    public void p(int i) {
        e(this.J.getResources().getBoolean(i));
    }

    public void e(boolean z) {
        if (this.w != z) {
            boolean zAg = ag();
            this.w = z;
            boolean zAg2 = ag();
            if (zAg != zAg2) {
                if (zAg2) {
                    f(this.x);
                } else {
                    e(this.x);
                }
                invalidateSelf();
                b();
            }
        }
    }

    public Drawable z() {
        return this.x;
    }

    public void q(int i) {
        c(androidx.appcompat.a.a.a.b(this.J, i));
    }

    public void c(Drawable drawable) {
        if (this.x != drawable) {
            float fC = c();
            this.x = drawable;
            float fC2 = c();
            e(this.x);
            f(this.x);
            invalidateSelf();
            if (fC != fC2) {
                b();
            }
        }
    }

    public ColorStateList A() {
        return this.y;
    }

    public void r(int i) {
        f(androidx.appcompat.a.a.a.a(this.J, i));
    }

    public void f(ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            if (ai()) {
                androidx.core.graphics.drawable.a.a(this.x, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public h B() {
        return this.z;
    }

    public void s(int i) {
        a(h.a(this.J, i));
    }

    public void a(h hVar) {
        this.z = hVar;
    }

    public h C() {
        return this.A;
    }

    public void t(int i) {
        b(h.a(this.J, i));
    }

    public void b(h hVar) {
        this.A = hVar;
    }

    public float D() {
        return this.B;
    }

    public void u(int i) {
        f(this.J.getResources().getDimension(i));
    }

    public void f(float f) {
        if (this.B != f) {
            this.B = f;
            invalidateSelf();
            b();
        }
    }

    public float E() {
        return this.C;
    }

    public void v(int i) {
        g(this.J.getResources().getDimension(i));
    }

    public void g(float f) {
        if (this.C != f) {
            float fC = c();
            this.C = f;
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                b();
            }
        }
    }

    public float F() {
        return this.D;
    }

    public void w(int i) {
        h(this.J.getResources().getDimension(i));
    }

    public void h(float f) {
        if (this.D != f) {
            float fC = c();
            this.D = f;
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                b();
            }
        }
    }

    public float G() {
        return this.E;
    }

    public void x(int i) {
        i(this.J.getResources().getDimension(i));
    }

    public void i(float f) {
        if (this.E != f) {
            this.E = f;
            invalidateSelf();
            b();
        }
    }

    public float H() {
        return this.F;
    }

    public void y(int i) {
        j(this.J.getResources().getDimension(i));
    }

    public void j(float f) {
        if (this.F != f) {
            this.F = f;
            invalidateSelf();
            b();
        }
    }

    public float I() {
        return this.G;
    }

    public void z(int i) {
        k(this.J.getResources().getDimension(i));
    }

    public void k(float f) {
        if (this.G != f) {
            this.G = f;
            invalidateSelf();
            if (ah()) {
                b();
            }
        }
    }

    public float J() {
        return this.H;
    }

    public void A(int i) {
        l(this.J.getResources().getDimension(i));
    }

    public void l(float f) {
        if (this.H != f) {
            this.H = f;
            invalidateSelf();
            if (ah()) {
                b();
            }
        }
    }

    public float K() {
        return this.I;
    }

    public void B(int i) {
        m(this.J.getResources().getDimension(i));
    }

    public void m(float f) {
        if (this.I != f) {
            this.I = f;
            invalidateSelf();
            b();
        }
    }

    public void C(int i) {
        this.ak = i;
    }

    boolean L() {
        return this.aj;
    }

    void f(boolean z) {
        this.aj = z;
    }
}

package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.g.v;
import com.google.android.material.internal.h;
import com.google.android.material.n.a;
import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f8597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Paint f8598b;
    private CharSequence A;
    private boolean B;
    private boolean C;
    private Bitmap D;
    private Paint E;
    private float F;
    private float G;
    private int[] H;
    private boolean I;
    private final TextPaint J;
    private final TextPaint K;
    private TimeInterpolator L;
    private TimeInterpolator M;
    private float N;
    private float O;
    private float P;
    private ColorStateList Q;
    private float R;
    private float S;
    private float T;
    private ColorStateList U;
    private StaticLayout V;
    private float W;
    private float X;
    private float Y;
    private CharSequence Z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f8599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8600d;
    private float e;
    private final Rect f;
    private final Rect g;
    private final RectF h;
    private ColorStateList m;
    private ColorStateList n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;
    private float t;
    private Typeface u;
    private Typeface v;
    private Typeface w;
    private com.google.android.material.n.a x;
    private com.google.android.material.n.a y;
    private CharSequence z;
    private int i = 16;
    private int j = 16;
    private float k = 15.0f;
    private float l = 15.0f;
    private int aa = 1;

    static {
        f8597a = Build.VERSION.SDK_INT < 18;
        Paint paint = null;
        f8598b = null;
        if (0 != 0) {
            paint.setAntiAlias(true);
            paint.setColor(-65281);
        }
    }

    public a(View view) {
        this.f8599c = view;
        TextPaint textPaint = new TextPaint(129);
        this.J = textPaint;
        this.K = new TextPaint(textPaint);
        this.g = new Rect();
        this.f = new Rect();
        this.h = new RectF();
    }

    public void a(TimeInterpolator timeInterpolator) {
        this.M = timeInterpolator;
        h();
    }

    public void b(TimeInterpolator timeInterpolator) {
        this.L = timeInterpolator;
        h();
    }

    public void a(float f) {
        if (this.k != f) {
            this.k = f;
            h();
        }
    }

    public void a(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            h();
        }
    }

    public void b(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            h();
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        if (a(this.f, i, i2, i3, i4)) {
            return;
        }
        this.f.set(i, i2, i3, i4);
        this.I = true;
        d();
    }

    public void a(Rect rect) {
        a(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void b(int i, int i2, int i3, int i4) {
        if (a(this.g, i, i2, i3, i4)) {
            return;
        }
        this.g.set(i, i2, i3, i4);
        this.I = true;
        d();
    }

    public void b(Rect rect) {
        b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void a(RectF rectF, int i, int i2) {
        this.B = b(this.z);
        rectF.left = a(i, i2);
        rectF.top = this.g.top;
        rectF.right = b(rectF, i, i2);
        rectF.bottom = this.g.top + c();
    }

    private float a(int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) - (a() / 2.0f);
        }
        return ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.B ? this.g.left : this.g.right - a() : this.B ? this.g.right - a() : this.g.left;
    }

    private float b(RectF rectF, int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) + (a() / 2.0f);
        }
        return ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.B ? rectF.left + a() : this.g.right : this.B ? this.g.right : rectF.left + a();
    }

    public float a() {
        if (this.z == null) {
            return 0.0f;
        }
        b(this.K);
        TextPaint textPaint = this.K;
        CharSequence charSequence = this.z;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public float b() {
        a(this.K);
        return -this.K.ascent();
    }

    public float c() {
        b(this.K);
        return -this.K.ascent();
    }

    private void a(TextPaint textPaint) {
        textPaint.setTextSize(this.k);
        textPaint.setTypeface(this.v);
    }

    private void b(TextPaint textPaint) {
        textPaint.setTextSize(this.l);
        textPaint.setTypeface(this.u);
    }

    void d() {
        this.f8600d = this.g.width() > 0 && this.g.height() > 0 && this.f.width() > 0 && this.f.height() > 0;
    }

    public void a(int i) {
        if (this.i != i) {
            this.i = i;
            h();
        }
    }

    public void b(int i) {
        if (this.j != i) {
            this.j = i;
            h();
        }
    }

    public void c(int i) {
        com.google.android.material.n.d dVar = new com.google.android.material.n.d(this.f8599c.getContext(), i);
        if (dVar.f8658b != null) {
            this.n = dVar.f8658b;
        }
        if (dVar.f8657a != 0.0f) {
            this.l = dVar.f8657a;
        }
        if (dVar.i != null) {
            this.Q = dVar.i;
        }
        this.O = dVar.j;
        this.P = dVar.k;
        this.N = dVar.l;
        com.google.android.material.n.a aVar = this.y;
        if (aVar != null) {
            aVar.a();
        }
        this.y = new com.google.android.material.n.a(new a.InterfaceC0186a() { // from class: com.google.android.material.internal.a.1
            @Override // com.google.android.material.n.a.InterfaceC0186a
            public void a(Typeface typeface) {
                a.this.a(typeface);
            }
        }, dVar.a());
        dVar.a(this.f8599c.getContext(), this.y);
        h();
    }

    public void a(Typeface typeface) {
        if (c(typeface)) {
            h();
        }
    }

    public void b(Typeface typeface) {
        boolean zC = c(typeface);
        boolean zD = d(typeface);
        if (zC || zD) {
            h();
        }
    }

    private boolean c(Typeface typeface) {
        com.google.android.material.n.a aVar = this.y;
        if (aVar != null) {
            aVar.a();
        }
        if (this.u == typeface) {
            return false;
        }
        this.u = typeface;
        return true;
    }

    private boolean d(Typeface typeface) {
        com.google.android.material.n.a aVar = this.x;
        if (aVar != null) {
            aVar.a();
        }
        if (this.v == typeface) {
            return false;
        }
        this.v = typeface;
        return true;
    }

    public void b(float f) {
        float fA = androidx.core.b.a.a(f, 0.0f, 1.0f);
        if (fA != this.e) {
            this.e = fA;
            j();
        }
    }

    public final boolean a(int[] iArr) {
        this.H = iArr;
        if (!e()) {
            return false;
        }
        h();
        return true;
    }

    public final boolean e() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.n;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.m) != null && colorStateList.isStateful());
    }

    public float f() {
        return this.e;
    }

    private void j() {
        c(this.e);
    }

    private void c(float f) {
        d(f);
        this.s = a(this.q, this.r, f, this.L);
        this.t = a(this.o, this.p, f, this.L);
        g(a(this.k, this.l, f, this.M));
        e(1.0f - a(0.0f, 1.0f, 1.0f - f, com.google.android.material.a.a.f8237b));
        f(a(1.0f, 0.0f, f, com.google.android.material.a.a.f8237b));
        if (this.n != this.m) {
            this.J.setColor(a(k(), g(), f));
        } else {
            this.J.setColor(g());
        }
        this.J.setShadowLayer(a(this.R, this.N, f, (TimeInterpolator) null), a(this.S, this.O, f, (TimeInterpolator) null), a(this.T, this.P, f, (TimeInterpolator) null), a(c(this.U), c(this.Q), f));
        v.e(this.f8599c);
    }

    private int k() {
        return c(this.m);
    }

    public int g() {
        return c(this.n);
    }

    private int c(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.H;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    private void l() {
        StaticLayout staticLayout;
        float f = this.G;
        h(this.l);
        CharSequence charSequence = this.A;
        if (charSequence != null && (staticLayout = this.V) != null) {
            this.Z = TextUtils.ellipsize(charSequence, this.J, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.Z;
        float fMeasureText = charSequence2 != null ? this.J.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int iA = androidx.core.g.d.a(this.j, this.B ? 1 : 0);
        int i = iA & R.styleable.AppCompatTheme_tooltipForegroundColor;
        if (i == 48) {
            this.p = this.g.top;
        } else if (i == 80) {
            this.p = this.g.bottom + this.J.ascent();
        } else {
            this.p = this.g.centerY() - ((this.J.descent() - this.J.ascent()) / 2.0f);
        }
        int i2 = iA & 8388615;
        if (i2 == 1) {
            this.r = this.g.centerX() - (fMeasureText / 2.0f);
        } else if (i2 == 5) {
            this.r = this.g.right - fMeasureText;
        } else {
            this.r = this.g.left;
        }
        h(this.k);
        float height = this.V != null ? r1.getHeight() : 0.0f;
        CharSequence charSequence3 = this.A;
        float fMeasureText2 = charSequence3 != null ? this.J.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        StaticLayout staticLayout2 = this.V;
        if (staticLayout2 != null && this.aa > 1 && !this.B) {
            fMeasureText2 = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.V;
        this.Y = staticLayout3 != null ? staticLayout3.getLineLeft(0) : 0.0f;
        int iA2 = androidx.core.g.d.a(this.i, this.B ? 1 : 0);
        int i3 = iA2 & R.styleable.AppCompatTheme_tooltipForegroundColor;
        if (i3 == 48) {
            this.o = this.f.top;
        } else if (i3 != 80) {
            this.o = this.f.centerY() - (height / 2.0f);
        } else {
            this.o = (this.f.bottom - height) + this.J.descent();
        }
        int i4 = iA2 & 8388615;
        if (i4 == 1) {
            this.q = this.f.centerX() - (fMeasureText2 / 2.0f);
        } else if (i4 == 5) {
            this.q = this.f.right - fMeasureText2;
        } else {
            this.q = this.f.left;
        }
        p();
        g(f);
    }

    private void d(float f) {
        this.h.left = a(this.f.left, this.g.left, f, this.L);
        this.h.top = a(this.o, this.p, f, this.L);
        this.h.right = a(this.f.right, this.g.right, f, this.L);
        this.h.bottom = a(this.f.bottom, this.g.bottom, f, this.L);
    }

    private void e(float f) {
        this.W = f;
        v.e(this.f8599c);
    }

    private void f(float f) {
        this.X = f;
        v.e(this.f8599c);
    }

    public void a(Canvas canvas) {
        int iSave = canvas.save();
        if (this.A == null || !this.f8600d) {
            return;
        }
        boolean z = false;
        float lineLeft = (this.s + this.V.getLineLeft(0)) - (this.Y * 2.0f);
        this.J.setTextSize(this.G);
        float f = this.s;
        float f2 = this.t;
        if (this.C && this.D != null) {
            z = true;
        }
        float f3 = this.F;
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.D, f, f2, this.E);
            canvas.restoreToCount(iSave);
            return;
        }
        if (m()) {
            a(canvas, lineLeft, f2);
        } else {
            canvas.translate(f, f2);
            this.V.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    private boolean m() {
        return (this.aa <= 1 || this.B || this.C) ? false : true;
    }

    private void a(Canvas canvas, float f, float f2) {
        int alpha = this.J.getAlpha();
        canvas.translate(f, f2);
        float f3 = alpha;
        this.J.setAlpha((int) (this.X * f3));
        this.V.draw(canvas);
        this.J.setAlpha((int) (this.W * f3));
        int lineBaseline = this.V.getLineBaseline(0);
        CharSequence charSequence = this.Z;
        float f4 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.J);
        String strTrim = this.Z.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.J.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.V.getLineEnd(0), str.length()), 0.0f, f4, (Paint) this.J);
    }

    private boolean b(CharSequence charSequence) {
        return (n() ? androidx.core.e.e.f2024d : androidx.core.e.e.f2023c).a(charSequence, 0, charSequence.length());
    }

    private boolean n() {
        return v.g(this.f8599c) == 1;
    }

    private void g(float f) {
        h(f);
        boolean z = f8597a && this.F != 1.0f;
        this.C = z;
        if (z) {
            o();
        }
        v.e(this.f8599c);
    }

    private void h(float f) {
        boolean z;
        float f2;
        boolean z2;
        if (this.z == null) {
            return;
        }
        float fWidth = this.g.width();
        float fWidth2 = this.f.width();
        if (a(f, this.l)) {
            f2 = this.l;
            this.F = 1.0f;
            Typeface typeface = this.w;
            Typeface typeface2 = this.u;
            if (typeface != typeface2) {
                this.w = typeface2;
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            float f3 = this.k;
            Typeface typeface3 = this.w;
            Typeface typeface4 = this.v;
            if (typeface3 != typeface4) {
                this.w = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (a(f, f3)) {
                this.F = 1.0f;
            } else {
                this.F = f / this.k;
            }
            float f4 = this.l / this.k;
            fWidth = fWidth2 * f4 > fWidth ? Math.min(fWidth / f4, fWidth2) : fWidth2;
            f2 = f3;
            z2 = z;
        }
        if (fWidth > 0.0f) {
            z2 = this.G != f2 || this.I || z2;
            this.G = f2;
            this.I = false;
        }
        if (this.A == null || z2) {
            this.J.setTextSize(this.G);
            this.J.setTypeface(this.w);
            this.J.setLinearText(this.F != 1.0f);
            this.B = b(this.z);
            StaticLayout staticLayoutA = a(m() ? this.aa : 1, fWidth, this.B);
            this.V = staticLayoutA;
            this.A = staticLayoutA.getText();
        }
    }

    private StaticLayout a(int i, float f, boolean z) {
        StaticLayout staticLayoutA;
        try {
            staticLayoutA = h.a(this.z, this.J, (int) f).a(TextUtils.TruncateAt.END).b(z).a(Layout.Alignment.ALIGN_NORMAL).a(false).a(i).a();
        } catch (h.a e) {
            Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
            staticLayoutA = null;
        }
        return (StaticLayout) androidx.core.f.f.a(staticLayoutA);
    }

    private void o() {
        if (this.D != null || this.f.isEmpty() || TextUtils.isEmpty(this.A)) {
            return;
        }
        c(0.0f);
        int width = this.V.getWidth();
        int height = this.V.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.D = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.V.draw(new Canvas(this.D));
        if (this.E == null) {
            this.E = new Paint(3);
        }
    }

    public void h() {
        if (this.f8599c.getHeight() <= 0 || this.f8599c.getWidth() <= 0) {
            return;
        }
        l();
        j();
    }

    public void a(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.z, charSequence)) {
            this.z = charSequence;
            this.A = null;
            p();
            h();
        }
    }

    private void p() {
        Bitmap bitmap = this.D;
        if (bitmap != null) {
            bitmap.recycle();
            this.D = null;
        }
    }

    private static boolean a(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    public ColorStateList i() {
        return this.n;
    }

    private static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    private static float a(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return com.google.android.material.a.a.a(f, f2, f3);
    }

    private static boolean a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}

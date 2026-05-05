package com.github.gcacace.signaturepad.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.github.gcacace.signaturepad.a;
import com.github.gcacace.signaturepad.a.b;
import com.github.gcacace.signaturepad.a.c;
import com.github.gcacace.signaturepad.a.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SignaturePad extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<f> f4592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f4594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f4595d;
    private float e;
    private float f;
    private RectF g;
    private final c h;
    private List<f> i;
    private b j;
    private com.github.gcacace.signaturepad.a.a k;
    private int l;
    private int m;
    private float n;
    private a o;
    private boolean p;
    private long q;
    private int r;
    private final int s;
    private final int t;
    private final int u;
    private final float v;
    private final boolean w;
    private Paint x;
    private Bitmap y;
    private Canvas z;

    public interface a {
        void a();

        void b();

        void c();
    }

    public SignaturePad(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new c();
        this.i = new ArrayList();
        this.j = new b();
        this.k = new com.github.gcacace.signaturepad.a.a();
        this.s = 3;
        this.t = 7;
        this.u = -16777216;
        this.v = 0.9f;
        this.w = false;
        this.x = new Paint();
        this.y = null;
        this.z = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.C0115a.f4571a, 0, 0);
        try {
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.C0115a.e, b(3.0f));
            this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.C0115a.f4574d, b(7.0f));
            this.x.setColor(typedArrayObtainStyledAttributes.getColor(a.C0115a.f4573c, -16777216));
            this.n = typedArrayObtainStyledAttributes.getFloat(a.C0115a.f, 0.9f);
            this.p = typedArrayObtainStyledAttributes.getBoolean(a.C0115a.f4572b, false);
            typedArrayObtainStyledAttributes.recycle();
            this.x.setAntiAlias(true);
            this.x.setStyle(Paint.Style.STROKE);
            this.x.setStrokeCap(Paint.Cap.ROUND);
            this.x.setStrokeJoin(Paint.Join.ROUND);
            this.g = new RectF();
            a();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setPenColorRes(int i) {
        try {
            setPenColor(getResources().getColor(i));
        } catch (Resources.NotFoundException unused) {
            setPenColor(Color.parseColor("#000000"));
        }
    }

    public void setPenColor(int i) {
        this.x.setColor(i);
    }

    public void setMinWidth(float f) {
        this.l = b(f);
    }

    public void setMaxWidth(float f) {
        this.m = b(f);
    }

    public void setVelocityFilterWeight(float f) {
        this.n = f;
    }

    public void a() {
        this.h.a();
        this.f4592a = new ArrayList();
        this.e = 0.0f;
        this.f = (this.l + this.m) / 2;
        if (this.y != null) {
            this.y = null;
            d();
        }
        setIsEmpty(true);
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.f4592a.clear();
            if (!c()) {
                this.f4594c = x;
                this.f4595d = y;
                b(a(x, y));
                a aVar = this.o;
                if (aVar != null) {
                    aVar.a();
                }
                c(x, y);
                b(a(x, y));
            }
        } else if (action != 1) {
            if (action != 2) {
                return false;
            }
            c(x, y);
            b(a(x, y));
        } else {
            c(x, y);
            b(a(x, y));
            getParent().requestDisallowInterceptTouchEvent(true);
            setIsEmpty(false);
        }
        invalidate((int) (this.g.left - this.m), (int) (this.g.top - this.m), (int) (this.g.right + this.m), (int) (this.g.bottom + this.m));
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.y;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.x);
        }
    }

    public void setOnSignedListener(a aVar) {
        this.o = aVar;
    }

    public boolean b() {
        return this.f4593b;
    }

    public String getSignatureSvg() {
        return this.h.a(getTransparentSignatureBitmap().getWidth(), getTransparentSignatureBitmap().getHeight());
    }

    public Bitmap getSignatureBitmap() {
        Bitmap transparentSignatureBitmap = getTransparentSignatureBitmap();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(transparentSignatureBitmap.getWidth(), transparentSignatureBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(transparentSignatureBitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public void setSignatureBitmap(final Bitmap bitmap) {
        if (com.github.gcacace.signaturepad.b.a.a(this)) {
            a();
            d();
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int width2 = getWidth();
            int height2 = getHeight();
            rectF.set(0.0f, 0.0f, width, height);
            rectF2.set(0.0f, 0.0f, width2, height2);
            Matrix matrix = new Matrix();
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            new Canvas(this.y).drawBitmap(bitmap, matrix, null);
            setIsEmpty(false);
            invalidate();
            return;
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.github.gcacace.signaturepad.views.SignaturePad.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                com.github.gcacace.signaturepad.b.b.a(SignaturePad.this.getViewTreeObserver(), this);
                SignaturePad.this.setSignatureBitmap(bitmap);
            }
        });
    }

    public Bitmap getTransparentSignatureBitmap() {
        d();
        return this.y;
    }

    private boolean c() {
        if (this.p) {
            if (this.q != 0 && System.currentTimeMillis() - this.q > 200) {
                this.r = 0;
            }
            int i = this.r + 1;
            this.r = i;
            if (i == 1) {
                this.q = System.currentTimeMillis();
            } else if (i == 2 && System.currentTimeMillis() - this.q < 200) {
                a();
                return true;
            }
        }
        return false;
    }

    private f a(float f, float f2) {
        f fVarRemove;
        int size = this.i.size();
        if (size == 0) {
            fVarRemove = new f();
        } else {
            fVarRemove = this.i.remove(size - 1);
        }
        return fVarRemove.a(f, f2);
    }

    private void a(f fVar) {
        this.i.add(fVar);
    }

    private void b(f fVar) {
        this.f4592a.add(fVar);
        int size = this.f4592a.size();
        if (size <= 3) {
            if (size == 1) {
                f fVar2 = this.f4592a.get(0);
                this.f4592a.add(a(fVar2.f4589a, fVar2.f4590b));
                return;
            }
            return;
        }
        b bVarA = a(this.f4592a.get(0), this.f4592a.get(1), this.f4592a.get(2));
        f fVar3 = bVarA.f4580b;
        a(bVarA.f4579a);
        b bVarA2 = a(this.f4592a.get(1), this.f4592a.get(2), this.f4592a.get(3));
        f fVar4 = bVarA2.f4579a;
        a(bVarA2.f4580b);
        com.github.gcacace.signaturepad.a.a aVarA = this.k.a(this.f4592a.get(1), fVar3, fVar4, this.f4592a.get(2));
        float fA = aVarA.f4578d.a(aVarA.f4575a);
        if (Float.isNaN(fA)) {
            fA = 0.0f;
        }
        float f = this.n;
        float f2 = (fA * f) + ((1.0f - f) * this.e);
        float fA2 = a(f2);
        a(aVarA, this.f, fA2);
        this.e = f2;
        this.f = fA2;
        a(this.f4592a.remove(0));
        a(fVar3);
        a(fVar4);
    }

    private void a(com.github.gcacace.signaturepad.a.a aVar, float f, float f2) {
        this.h.a(aVar, (f + f2) / 2.0f);
        d();
        float strokeWidth = this.x.getStrokeWidth();
        float f3 = f2 - f;
        float fFloor = (float) Math.floor(aVar.a());
        int i = 0;
        while (true) {
            float f4 = i;
            if (f4 < fFloor) {
                float f5 = f4 / fFloor;
                float f6 = f5 * f5;
                float f7 = f6 * f5;
                float f8 = 1.0f - f5;
                float f9 = f8 * f8;
                float f10 = f9 * f8;
                float f11 = f9 * 3.0f * f5;
                float f12 = f8 * 3.0f * f6;
                float f13 = (aVar.f4575a.f4589a * f10) + (aVar.f4576b.f4589a * f11) + (aVar.f4577c.f4589a * f12) + (aVar.f4578d.f4589a * f7);
                float f14 = (f10 * aVar.f4575a.f4590b) + (f11 * aVar.f4576b.f4590b) + (f12 * aVar.f4577c.f4590b) + (aVar.f4578d.f4590b * f7);
                this.x.setStrokeWidth((f7 * f3) + f);
                this.z.drawPoint(f13, f14, this.x);
                b(f13, f14);
                i++;
            } else {
                this.x.setStrokeWidth(strokeWidth);
                return;
            }
        }
    }

    private b a(f fVar, f fVar2, f fVar3) {
        float f = fVar.f4589a - fVar2.f4589a;
        float f2 = fVar.f4590b - fVar2.f4590b;
        float f3 = fVar2.f4589a - fVar3.f4589a;
        float f4 = fVar2.f4590b - fVar3.f4590b;
        float f5 = (fVar.f4589a + fVar2.f4589a) / 2.0f;
        float f6 = (fVar.f4590b + fVar2.f4590b) / 2.0f;
        float f7 = (fVar2.f4589a + fVar3.f4589a) / 2.0f;
        float f8 = (fVar2.f4590b + fVar3.f4590b) / 2.0f;
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float fSqrt2 = (float) Math.sqrt((f3 * f3) + (f4 * f4));
        float f9 = f5 - f7;
        float f10 = f6 - f8;
        float f11 = fSqrt2 / (fSqrt + fSqrt2);
        if (Float.isNaN(f11)) {
            f11 = 0.0f;
        }
        float f12 = fVar2.f4589a - ((f9 * f11) + f7);
        float f13 = fVar2.f4590b - ((f10 * f11) + f8);
        return this.j.a(a(f5 + f12, f6 + f13), a(f7 + f12, f8 + f13));
    }

    private float a(float f) {
        return Math.max(this.m / (f + 1.0f), this.l);
    }

    private void b(float f, float f2) {
        if (f < this.g.left) {
            this.g.left = f;
        } else if (f > this.g.right) {
            this.g.right = f;
        }
        if (f2 < this.g.top) {
            this.g.top = f2;
        } else if (f2 > this.g.bottom) {
            this.g.bottom = f2;
        }
    }

    private void c(float f, float f2) {
        this.g.left = Math.min(this.f4594c, f);
        this.g.right = Math.max(this.f4594c, f);
        this.g.top = Math.min(this.f4595d, f2);
        this.g.bottom = Math.max(this.f4595d, f2);
    }

    private void setIsEmpty(boolean z) {
        this.f4593b = z;
        a aVar = this.o;
        if (aVar != null) {
            if (z) {
                aVar.c();
            } else {
                aVar.b();
            }
        }
    }

    private void d() {
        if (this.y == null) {
            this.y = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.z = new Canvas(this.y);
        }
    }

    private int b(float f) {
        return Math.round(getContext().getResources().getDisplayMetrics().density * f);
    }
}

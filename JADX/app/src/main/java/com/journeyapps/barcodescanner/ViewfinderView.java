package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.c.b.a.f;
import com.journeyapps.barcodescanner.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewfinderView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f10964a = "ViewfinderView";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final int[] f10965b = {0, 64, 128, 192, 255, 192, 128, 64};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Paint f10966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Bitmap f10967d;
    protected int e;
    protected final int f;
    protected final int g;
    protected final int h;
    protected boolean i;
    protected int j;
    protected List<com.google.c.q> k;
    protected List<com.google.c.q> l;
    protected c m;
    protected Rect n;
    protected o o;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10966c = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.C0195f.m);
        this.e = typedArrayObtainStyledAttributes.getColor(f.C0195f.r, resources.getColor(f.a.f9184d));
        this.f = typedArrayObtainStyledAttributes.getColor(f.C0195f.o, resources.getColor(f.a.f9182b));
        this.g = typedArrayObtainStyledAttributes.getColor(f.C0195f.p, resources.getColor(f.a.f9183c));
        this.h = typedArrayObtainStyledAttributes.getColor(f.C0195f.n, resources.getColor(f.a.f9181a));
        this.i = typedArrayObtainStyledAttributes.getBoolean(f.C0195f.q, true);
        typedArrayObtainStyledAttributes.recycle();
        this.j = 0;
        this.k = new ArrayList(20);
        this.l = new ArrayList(20);
    }

    public void setCameraPreview(c cVar) {
        this.m = cVar;
        cVar.a(new c.a() { // from class: com.journeyapps.barcodescanner.ViewfinderView.1
            @Override // com.journeyapps.barcodescanner.c.a
            public void a(Exception exc) {
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void b() {
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void c() {
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void d() {
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void a() {
                ViewfinderView.this.a();
                ViewfinderView.this.invalidate();
            }
        });
    }

    protected void a() {
        c cVar = this.m;
        if (cVar == null) {
            return;
        }
        Rect framingRect = cVar.getFramingRect();
        o previewSize = this.m.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.n = framingRect;
        this.o = previewSize;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o oVar;
        a();
        Rect rect = this.n;
        if (rect == null || (oVar = this.o) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.f10966c.setColor(this.f10967d != null ? this.f : this.e);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, this.f10966c);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f10966c);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.f10966c);
        canvas.drawRect(0.0f, rect.bottom + 1, f, height, this.f10966c);
        if (this.f10967d != null) {
            this.f10966c.setAlpha(160);
            canvas.drawBitmap(this.f10967d, (Rect) null, rect, this.f10966c);
            return;
        }
        if (this.i) {
            this.f10966c.setColor(this.g);
            Paint paint = this.f10966c;
            int[] iArr = f10965b;
            paint.setAlpha(iArr[this.j]);
            this.j = (this.j + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.f10966c);
        }
        float width2 = getWidth() / oVar.f11055a;
        float height2 = getHeight() / oVar.f11056b;
        if (!this.l.isEmpty()) {
            this.f10966c.setAlpha(80);
            this.f10966c.setColor(this.h);
            for (com.google.c.q qVar : this.l) {
                canvas.drawCircle((int) (qVar.a() * width2), (int) (qVar.b() * height2), 3.0f, this.f10966c);
            }
            this.l.clear();
        }
        if (!this.k.isEmpty()) {
            this.f10966c.setAlpha(160);
            this.f10966c.setColor(this.h);
            for (com.google.c.q qVar2 : this.k) {
                canvas.drawCircle((int) (qVar2.a() * width2), (int) (qVar2.b() * height2), 6.0f, this.f10966c);
            }
            List<com.google.c.q> list = this.k;
            List<com.google.c.q> list2 = this.l;
            this.k = list2;
            this.l = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void a(com.google.c.q qVar) {
        if (this.k.size() < 20) {
            this.k.add(qVar);
        }
    }

    public void setMaskColor(int i) {
        this.e = i;
    }

    public void setLaserVisibility(boolean z) {
        this.i = z;
    }
}

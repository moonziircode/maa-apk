package com.google.android.material.n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.b.f;
import com.google.android.material.a;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f8658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f8659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f8660d;
    public final int e;
    public final int f;
    public final String g;
    public final boolean h;
    public final ColorStateList i;
    public final float j;
    public final float k;
    public final float l;
    private final int m;
    private boolean n = false;
    private Typeface o;

    public d(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, a.l.eJ);
        this.f8657a = typedArrayObtainStyledAttributes.getDimension(a.l.eK, 0.0f);
        this.f8658b = c.a(context, typedArrayObtainStyledAttributes, a.l.eN);
        this.f8659c = c.a(context, typedArrayObtainStyledAttributes, a.l.eO);
        this.f8660d = c.a(context, typedArrayObtainStyledAttributes, a.l.eP);
        this.e = typedArrayObtainStyledAttributes.getInt(a.l.eM, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(a.l.eL, 1);
        int iA = c.a(typedArrayObtainStyledAttributes, a.l.eV, a.l.eU);
        this.m = typedArrayObtainStyledAttributes.getResourceId(iA, 0);
        this.g = typedArrayObtainStyledAttributes.getString(iA);
        this.h = typedArrayObtainStyledAttributes.getBoolean(a.l.eW, false);
        this.i = c.a(context, typedArrayObtainStyledAttributes, a.l.eQ);
        this.j = typedArrayObtainStyledAttributes.getFloat(a.l.eR, 0.0f);
        this.k = typedArrayObtainStyledAttributes.getFloat(a.l.eS, 0.0f);
        this.l = typedArrayObtainStyledAttributes.getFloat(a.l.eT, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public Typeface a(Context context) {
        if (this.n) {
            return this.o;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = androidx.core.content.b.f.a(context, this.m);
                this.o = typefaceA;
                if (typefaceA != null) {
                    this.o = Typeface.create(typefaceA, this.e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.g, e);
            }
        }
        b();
        this.n = true;
        return this.o;
    }

    public void a(Context context, final f fVar) {
        if (e.a()) {
            a(context);
        } else {
            b();
        }
        int i = this.m;
        if (i == 0) {
            this.n = true;
        }
        if (this.n) {
            fVar.a(this.o, true);
            return;
        }
        try {
            androidx.core.content.b.f.a(context, i, new f.a() { // from class: com.google.android.material.n.d.1
                @Override // androidx.core.content.b.f.a
                public void a(Typeface typeface) {
                    d dVar = d.this;
                    dVar.o = Typeface.create(typeface, dVar.e);
                    d.this.n = true;
                    fVar.a(d.this.o, false);
                }

                @Override // androidx.core.content.b.f.a
                public void a(int i2) {
                    d.this.n = true;
                    fVar.a(i2);
                }
            }, null);
        } catch (Resources.NotFoundException unused) {
            this.n = true;
            fVar.a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.g, e);
            this.n = true;
            fVar.a(-3);
        }
    }

    public void a(Context context, final TextPaint textPaint, final f fVar) {
        a(textPaint, a());
        a(context, new f() { // from class: com.google.android.material.n.d.2
            @Override // com.google.android.material.n.f
            public void a(Typeface typeface, boolean z) {
                d.this.a(textPaint, typeface);
                fVar.a(typeface, z);
            }

            @Override // com.google.android.material.n.f
            public void a(int i) {
                fVar.a(i);
            }
        });
    }

    public Typeface a() {
        b();
        return this.o;
    }

    private void b() {
        String str;
        if (this.o == null && (str = this.g) != null) {
            this.o = Typeface.create(str, this.e);
        }
        if (this.o == null) {
            int i = this.f;
            if (i == 1) {
                this.o = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.o = Typeface.SERIF;
            } else if (i == 3) {
                this.o = Typeface.MONOSPACE;
            } else {
                this.o = Typeface.DEFAULT;
            }
            this.o = Typeface.create(this.o, this.e);
        }
    }

    public void b(Context context, TextPaint textPaint, f fVar) {
        c(context, textPaint, fVar);
        ColorStateList colorStateList = this.f8658b;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, this.f8658b.getDefaultColor()) : -16777216);
        float f = this.l;
        float f2 = this.j;
        float f3 = this.k;
        ColorStateList colorStateList2 = this.i;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, this.i.getDefaultColor()) : 0);
    }

    public void c(Context context, TextPaint textPaint, f fVar) {
        if (e.a()) {
            a(textPaint, a(context));
        } else {
            a(context, textPaint, fVar);
        }
    }

    public void a(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.e;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f8657a);
    }
}

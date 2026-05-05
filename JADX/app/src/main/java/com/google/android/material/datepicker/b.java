package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;
import androidx.core.g.v;
import com.google.android.material.a;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f8442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f8443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f8444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f8445d;
    private final int e;
    private final com.google.android.material.q.k f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, com.google.android.material.q.k kVar, Rect rect) {
        androidx.core.f.f.a(rect.left);
        androidx.core.f.f.a(rect.top);
        androidx.core.f.f.a(rect.right);
        androidx.core.f.f.a(rect.bottom);
        this.f8442a = rect;
        this.f8443b = colorStateList2;
        this.f8444c = colorStateList;
        this.f8445d = colorStateList3;
        this.e = i;
        this.f = kVar;
    }

    static b a(Context context, int i) {
        androidx.core.f.f.a(i != 0, (Object) "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, a.l.cQ);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.l.cR, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.l.cT, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.l.cS, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.l.cU, 0));
        ColorStateList colorStateListA = com.google.android.material.n.c.a(context, typedArrayObtainStyledAttributes, a.l.cV);
        ColorStateList colorStateListA2 = com.google.android.material.n.c.a(context, typedArrayObtainStyledAttributes, a.l.da);
        ColorStateList colorStateListA3 = com.google.android.material.n.c.a(context, typedArrayObtainStyledAttributes, a.l.cY);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.l.cZ, 0);
        com.google.android.material.q.k kVarA = com.google.android.material.q.k.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cW, 0), typedArrayObtainStyledAttributes.getResourceId(a.l.cX, 0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarA, rect);
    }

    void a(TextView textView) {
        com.google.android.material.q.g gVar = new com.google.android.material.q.g();
        com.google.android.material.q.g gVar2 = new com.google.android.material.q.g();
        gVar.setShapeAppearanceModel(this.f);
        gVar2.setShapeAppearanceModel(this.f);
        gVar.g(this.f8444c);
        gVar.a(this.e, this.f8445d);
        textView.setTextColor(this.f8443b);
        v.a(textView, new InsetDrawable(Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f8443b.withAlpha(30), gVar, gVar2) : gVar, this.f8442a.left, this.f8442a.top, this.f8442a.right, this.f8442a.bottom));
    }

    int a() {
        return this.f8442a.top;
    }

    int b() {
        return this.f8442a.bottom;
    }
}

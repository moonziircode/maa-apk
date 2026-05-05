package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.a;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f8446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f8447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f8448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f8449d;
    final b e;
    final b f;
    final b g;
    final Paint h;

    c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.google.android.material.n.b.a(context, a.b.v, h.class.getCanonicalName()), a.l.cH);
        this.f8446a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cK, 0));
        this.g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cI, 0));
        this.f8447b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cJ, 0));
        this.f8448c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cL, 0));
        ColorStateList colorStateListA = com.google.android.material.n.c.a(context, typedArrayObtainStyledAttributes, a.l.cM);
        this.f8449d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cO, 0));
        this.e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cN, 0));
        this.f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(a.l.cP, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}

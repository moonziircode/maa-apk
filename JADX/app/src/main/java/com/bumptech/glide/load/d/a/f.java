package com.bumptech.glide.load.d.a;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements com.bumptech.glide.load.m<Bitmap> {
    protected abstract Bitmap a(com.bumptech.glide.load.b.a.e eVar, Bitmap bitmap, int i, int i2);

    @Override // com.bumptech.glide.load.m
    public final com.bumptech.glide.load.b.v<Bitmap> a(Context context, com.bumptech.glide.load.b.v<Bitmap> vVar, int i, int i2) {
        if (!com.bumptech.glide.h.k.a(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        com.bumptech.glide.load.b.a.e eVarA = com.bumptech.glide.b.a(context).a();
        Bitmap bitmapD = vVar.d();
        if (i == Integer.MIN_VALUE) {
            i = bitmapD.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmapD.getHeight();
        }
        Bitmap bitmapA = a(eVarA, bitmapD, i, i2);
        return bitmapD.equals(bitmapA) ? vVar : e.a(bitmapA, eVarA);
    }
}

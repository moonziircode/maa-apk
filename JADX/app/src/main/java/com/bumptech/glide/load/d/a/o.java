package com.bumptech.glide.load.d.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class o implements com.bumptech.glide.load.m<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.m<Bitmap> f4325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4326c;

    public com.bumptech.glide.load.m<BitmapDrawable> a() {
        return this;
    }

    public o(com.bumptech.glide.load.m<Bitmap> mVar, boolean z) {
        this.f4325b = mVar;
        this.f4326c = z;
    }

    @Override // com.bumptech.glide.load.m
    public com.bumptech.glide.load.b.v<Drawable> a(Context context, com.bumptech.glide.load.b.v<Drawable> vVar, int i, int i2) {
        com.bumptech.glide.load.b.a.e eVarA = com.bumptech.glide.b.a(context).a();
        Drawable drawableD = vVar.d();
        com.bumptech.glide.load.b.v<Bitmap> vVarA = n.a(eVarA, drawableD, i, i2);
        if (vVarA == null) {
            if (!this.f4326c) {
                return vVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawableD + " to a Bitmap");
        }
        com.bumptech.glide.load.b.v<Bitmap> vVarA2 = this.f4325b.a(context, vVarA, i, i2);
        if (vVarA2.equals(vVarA)) {
            vVarA2.f();
            return vVar;
        }
        return a(context, vVarA2);
    }

    private com.bumptech.glide.load.b.v<Drawable> a(Context context, com.bumptech.glide.load.b.v<Bitmap> vVar) {
        return u.a(context.getResources(), vVar);
    }

    @Override // com.bumptech.glide.load.g
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f4325b.equals(((o) obj).f4325b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.g
    public int hashCode() {
        return this.f4325b.hashCode();
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
        this.f4325b.a(messageDigest);
    }
}

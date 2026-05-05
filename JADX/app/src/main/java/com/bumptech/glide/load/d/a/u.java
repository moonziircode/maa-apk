package com.bumptech.glide.load.d.a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class u implements com.bumptech.glide.load.b.r, com.bumptech.glide.load.b.v<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f4339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.b.v<Bitmap> f4340b;

    public static com.bumptech.glide.load.b.v<BitmapDrawable> a(Resources resources, com.bumptech.glide.load.b.v<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new u(resources, vVar);
    }

    private u(Resources resources, com.bumptech.glide.load.b.v<Bitmap> vVar) {
        this.f4339a = (Resources) com.bumptech.glide.h.j.a(resources);
        this.f4340b = (com.bumptech.glide.load.b.v) com.bumptech.glide.h.j.a(vVar);
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.b.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable d() {
        return new BitmapDrawable(this.f4339a, this.f4340b.d());
    }

    @Override // com.bumptech.glide.load.b.v
    public int e() {
        return this.f4340b.e();
    }

    @Override // com.bumptech.glide.load.b.v
    public void f() {
        this.f4340b.f();
    }

    @Override // com.bumptech.glide.load.b.r
    public void a() {
        com.bumptech.glide.load.b.v<Bitmap> vVar = this.f4340b;
        if (vVar instanceof com.bumptech.glide.load.b.r) {
            ((com.bumptech.glide.load.b.r) vVar).a();
        }
    }
}

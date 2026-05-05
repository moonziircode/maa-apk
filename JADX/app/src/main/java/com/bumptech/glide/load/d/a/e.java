package com.bumptech.glide.load.d.a;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.bumptech.glide.load.b.r, com.bumptech.glide.load.b.v<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f4302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.e f4303b;

    public static e a(Bitmap bitmap, com.bumptech.glide.load.b.a.e eVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, eVar);
    }

    public e(Bitmap bitmap, com.bumptech.glide.load.b.a.e eVar) {
        this.f4302a = (Bitmap) com.bumptech.glide.h.j.a(bitmap, "Bitmap must not be null");
        this.f4303b = (com.bumptech.glide.load.b.a.e) com.bumptech.glide.h.j.a(eVar, "BitmapPool must not be null");
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.b.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap d() {
        return this.f4302a;
    }

    @Override // com.bumptech.glide.load.b.v
    public int e() {
        return com.bumptech.glide.h.k.a(this.f4302a);
    }

    @Override // com.bumptech.glide.load.b.v
    public void f() {
        this.f4303b.a(this.f4302a);
    }

    @Override // com.bumptech.glide.load.b.r
    public void a() {
        this.f4302a.prepareToDraw();
    }
}

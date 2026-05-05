package com.bumptech.glide.load.d.a;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class aa implements com.bumptech.glide.load.k<Bitmap, Bitmap> {
    @Override // com.bumptech.glide.load.k
    public boolean a(Bitmap bitmap, com.bumptech.glide.load.i iVar) {
        return true;
    }

    @Override // com.bumptech.glide.load.k
    public com.bumptech.glide.load.b.v<Bitmap> a(Bitmap bitmap, int i, int i2, com.bumptech.glide.load.i iVar) {
        return new a(bitmap);
    }

    private static final class a implements com.bumptech.glide.load.b.v<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f4287a;

        @Override // com.bumptech.glide.load.b.v
        public void f() {
        }

        a(Bitmap bitmap) {
            this.f4287a = bitmap;
        }

        @Override // com.bumptech.glide.load.b.v
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.b.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap d() {
            return this.f4287a;
        }

        @Override // com.bumptech.glide.load.b.v
        public int e() {
            return com.bumptech.glide.h.k.a(this.f4287a);
        }
    }
}

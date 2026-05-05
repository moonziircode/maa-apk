package com.bumptech.glide.load.d.c;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.b.v;

/* JADX INFO: loaded from: classes.dex */
final class d extends b<Drawable> {
    @Override // com.bumptech.glide.load.b.v
    public void f() {
    }

    static v<Drawable> a(Drawable drawable) {
        if (drawable != null) {
            return new d(drawable);
        }
        return null;
    }

    private d(Drawable drawable) {
        super(drawable);
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<Drawable> c() {
        return this.f4361a.getClass();
    }

    @Override // com.bumptech.glide.load.b.v
    public int e() {
        return Math.max(1, this.f4361a.getIntrinsicWidth() * this.f4361a.getIntrinsicHeight() * 4);
    }
}

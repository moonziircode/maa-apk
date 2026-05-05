package com.bumptech.glide.load.d.f;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.e f4394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<Bitmap, byte[]> f4395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e<com.bumptech.glide.load.d.e.c, byte[]> f4396c;

    /* JADX WARN: Multi-variable type inference failed */
    private static v<com.bumptech.glide.load.d.e.c> a(v<Drawable> vVar) {
        return vVar;
    }

    public c(com.bumptech.glide.load.b.a.e eVar, e<Bitmap, byte[]> eVar2, e<com.bumptech.glide.load.d.e.c, byte[]> eVar3) {
        this.f4394a = eVar;
        this.f4395b = eVar2;
        this.f4396c = eVar3;
    }

    @Override // com.bumptech.glide.load.d.f.e
    public v<byte[]> a(v<Drawable> vVar, i iVar) {
        Drawable drawableD = vVar.d();
        if (drawableD instanceof BitmapDrawable) {
            return this.f4395b.a(com.bumptech.glide.load.d.a.e.a(((BitmapDrawable) drawableD).getBitmap(), this.f4394a), iVar);
        }
        if (drawableD instanceof com.bumptech.glide.load.d.e.c) {
            return this.f4396c.a(a(vVar), iVar);
        }
        return null;
    }
}

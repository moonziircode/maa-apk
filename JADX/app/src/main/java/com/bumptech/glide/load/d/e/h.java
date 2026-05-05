package com.bumptech.glide.load.d.e;

import android.graphics.Bitmap;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.k;

/* JADX INFO: loaded from: classes.dex */
public final class h implements k<com.bumptech.glide.b.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.e f4385a;

    @Override // com.bumptech.glide.load.k
    public boolean a(com.bumptech.glide.b.a aVar, com.bumptech.glide.load.i iVar) {
        return true;
    }

    public h(com.bumptech.glide.load.b.a.e eVar) {
        this.f4385a = eVar;
    }

    @Override // com.bumptech.glide.load.k
    public v<Bitmap> a(com.bumptech.glide.b.a aVar, int i, int i2, com.bumptech.glide.load.i iVar) {
        return com.bumptech.glide.load.d.a.e.a(aVar.h(), this.f4385a);
    }
}

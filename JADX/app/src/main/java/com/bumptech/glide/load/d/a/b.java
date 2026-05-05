package com.bumptech.glide.load.d.a;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.bumptech.glide.load.l<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.e f4296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.l<Bitmap> f4297b;

    public b(com.bumptech.glide.load.b.a.e eVar, com.bumptech.glide.load.l<Bitmap> lVar) {
        this.f4296a = eVar;
        this.f4297b = lVar;
    }

    @Override // com.bumptech.glide.load.d
    public boolean a(com.bumptech.glide.load.b.v<BitmapDrawable> vVar, File file, com.bumptech.glide.load.i iVar) {
        return this.f4297b.a((Bitmap) new e(vVar.d().getBitmap(), this.f4296a), file, iVar);
    }

    @Override // com.bumptech.glide.load.l
    public com.bumptech.glide.load.c a(com.bumptech.glide.load.i iVar) {
        return this.f4297b.a(iVar);
    }
}

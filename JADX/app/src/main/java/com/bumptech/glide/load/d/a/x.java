package com.bumptech.glide.load.d.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class x implements com.bumptech.glide.load.k<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.d.c.e f4346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.e f4347b;

    public x(com.bumptech.glide.load.d.c.e eVar, com.bumptech.glide.load.b.a.e eVar2) {
        this.f4346a = eVar;
        this.f4347b = eVar2;
    }

    @Override // com.bumptech.glide.load.k
    public boolean a(Uri uri, com.bumptech.glide.load.i iVar) {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // com.bumptech.glide.load.k
    public com.bumptech.glide.load.b.v<Bitmap> a(Uri uri, int i, int i2, com.bumptech.glide.load.i iVar) {
        com.bumptech.glide.load.b.v<Drawable> vVarA = this.f4346a.a(uri, i, i2, iVar);
        if (vVarA == null) {
            return null;
        }
        return n.a(this.f4347b, vVarA.d(), i, i2);
    }
}

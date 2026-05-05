package com.bumptech.glide.load.d.a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class a<DataType> implements com.bumptech.glide.load.k<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.k<DataType, Bitmap> f4285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f4286b;

    public a(Resources resources, com.bumptech.glide.load.k<DataType, Bitmap> kVar) {
        this.f4286b = (Resources) com.bumptech.glide.h.j.a(resources);
        this.f4285a = (com.bumptech.glide.load.k) com.bumptech.glide.h.j.a(kVar);
    }

    @Override // com.bumptech.glide.load.k
    public boolean a(DataType datatype, com.bumptech.glide.load.i iVar) throws IOException {
        return this.f4285a.a(datatype, iVar);
    }

    @Override // com.bumptech.glide.load.k
    public com.bumptech.glide.load.b.v<BitmapDrawable> a(DataType datatype, int i, int i2, com.bumptech.glide.load.i iVar) throws IOException {
        return u.a(this.f4286b, this.f4285a.a(datatype, i, i2, iVar));
    }
}

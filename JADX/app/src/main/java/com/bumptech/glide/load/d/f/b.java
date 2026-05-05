package com.bumptech.glide.load.d.f;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.h.j;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.d.a.u;
import com.bumptech.glide.load.i;

/* JADX INFO: loaded from: classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f4393a;

    public b(Resources resources) {
        this.f4393a = (Resources) j.a(resources);
    }

    @Override // com.bumptech.glide.load.d.f.e
    public v<BitmapDrawable> a(v<Bitmap> vVar, i iVar) {
        return u.a(this.f4393a, vVar);
    }
}

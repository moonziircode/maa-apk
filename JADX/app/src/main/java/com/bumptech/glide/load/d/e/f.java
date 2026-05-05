package com.bumptech.glide.load.d.e;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.m;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class f implements m<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<Bitmap> f4375b;

    public f(m<Bitmap> mVar) {
        this.f4375b = (m) com.bumptech.glide.h.j.a(mVar);
    }

    @Override // com.bumptech.glide.load.m
    public v<c> a(Context context, v<c> vVar, int i, int i2) {
        c cVarD = vVar.d();
        v<Bitmap> eVar = new com.bumptech.glide.load.d.a.e(cVarD.b(), com.bumptech.glide.b.a(context).a());
        v<Bitmap> vVarA = this.f4375b.a(context, eVar, i, i2);
        if (!eVar.equals(vVarA)) {
            eVar.f();
        }
        cVarD.a(this.f4375b, vVarA.d());
        return vVar;
    }

    @Override // com.bumptech.glide.load.g
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f4375b.equals(((f) obj).f4375b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.g
    public int hashCode() {
        return this.f4375b.hashCode();
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
        this.f4375b.a(messageDigest);
    }
}

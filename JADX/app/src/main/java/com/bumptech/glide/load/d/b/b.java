package com.bumptech.glide.load.d.b;

import com.bumptech.glide.h.j;
import com.bumptech.glide.load.b.v;

/* JADX INFO: loaded from: classes.dex */
public class b implements v<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f4358a;

    @Override // com.bumptech.glide.load.b.v
    public void f() {
    }

    public b(byte[] bArr) {
        this.f4358a = (byte[]) j.a(bArr);
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.b.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] d() {
        return this.f4358a;
    }

    @Override // com.bumptech.glide.load.b.v
    public int e() {
        return this.f4358a.length;
    }
}

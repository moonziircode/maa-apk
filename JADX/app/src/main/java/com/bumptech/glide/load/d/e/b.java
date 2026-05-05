package com.bumptech.glide.load.d.e;

import android.graphics.Bitmap;
import com.bumptech.glide.b.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a.InterfaceC0092a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.e f4368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.b f4369b;

    public b(com.bumptech.glide.load.b.a.e eVar, com.bumptech.glide.load.b.a.b bVar) {
        this.f4368a = eVar;
        this.f4369b = bVar;
    }

    @Override // com.bumptech.glide.b.a.InterfaceC0092a
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.f4368a.b(i, i2, config);
    }

    @Override // com.bumptech.glide.b.a.InterfaceC0092a
    public void a(Bitmap bitmap) {
        this.f4368a.a(bitmap);
    }

    @Override // com.bumptech.glide.b.a.InterfaceC0092a
    public byte[] a(int i) {
        com.bumptech.glide.load.b.a.b bVar = this.f4369b;
        if (bVar == null) {
            return new byte[i];
        }
        return (byte[]) bVar.a(i, byte[].class);
    }

    @Override // com.bumptech.glide.b.a.InterfaceC0092a
    public void a(byte[] bArr) {
        com.bumptech.glide.load.b.a.b bVar = this.f4369b;
        if (bVar == null) {
            return;
        }
        bVar.a(bArr);
    }

    @Override // com.bumptech.glide.b.a.InterfaceC0092a
    public int[] b(int i) {
        com.bumptech.glide.load.b.a.b bVar = this.f4369b;
        if (bVar == null) {
            return new int[i];
        }
        return (int[]) bVar.a(i, int[].class);
    }

    @Override // com.bumptech.glide.b.a.InterfaceC0092a
    public void a(int[] iArr) {
        com.bumptech.glide.load.b.a.b bVar = this.f4369b;
        if (bVar == null) {
            return;
        }
        bVar.a(iArr);
    }
}

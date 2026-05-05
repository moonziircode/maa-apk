package com.bumptech.glide.load.b.a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a<byte[]> {
    @Override // com.bumptech.glide.load.b.a.a
    public String a() {
        return "ByteArrayPool";
    }

    @Override // com.bumptech.glide.load.b.a.a
    public int b() {
        return 1;
    }

    @Override // com.bumptech.glide.load.b.a.a
    public int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.bumptech.glide.load.b.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] a(int i) {
        return new byte[i];
    }
}

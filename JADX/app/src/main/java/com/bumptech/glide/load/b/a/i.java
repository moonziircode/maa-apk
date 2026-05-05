package com.bumptech.glide.load.b.a;

/* JADX INFO: loaded from: classes.dex */
public final class i implements a<int[]> {
    @Override // com.bumptech.glide.load.b.a.a
    public String a() {
        return "IntegerArrayPool";
    }

    @Override // com.bumptech.glide.load.b.a.a
    public int b() {
        return 4;
    }

    @Override // com.bumptech.glide.load.b.a.a
    public int a(int[] iArr) {
        return iArr.length;
    }

    @Override // com.bumptech.glide.load.b.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int[] a(int i) {
        return new int[i];
    }
}

package com.bumptech.glide.load.b;

import com.bumptech.glide.load.b.b.a;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class e<DataType> implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.d<DataType> f4067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f4068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.i f4069c;

    e(com.bumptech.glide.load.d<DataType> dVar, DataType datatype, com.bumptech.glide.load.i iVar) {
        this.f4067a = dVar;
        this.f4068b = datatype;
        this.f4069c = iVar;
    }

    @Override // com.bumptech.glide.load.b.b.a.b
    public boolean a(File file) {
        return this.f4067a.a(this.f4068b, file, this.f4069c);
    }
}

package com.bumptech.glide.load.b.b;

import com.bumptech.glide.load.b.b.h;
import com.bumptech.glide.load.b.v;

/* JADX INFO: loaded from: classes.dex */
public class g extends com.bumptech.glide.h.g<com.bumptech.glide.load.g, v<?>> implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h.a f4029a;

    @Override // com.bumptech.glide.load.b.b.h
    public /* synthetic */ v a(com.bumptech.glide.load.g gVar) {
        return (v) super.c(gVar);
    }

    @Override // com.bumptech.glide.load.b.b.h
    public /* bridge */ /* synthetic */ v b(com.bumptech.glide.load.g gVar, v vVar) {
        return (v) super.b(gVar, vVar);
    }

    public g(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.b.b.h
    public void a(h.a aVar) {
        this.f4029a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.h.g
    public void a(com.bumptech.glide.load.g gVar, v<?> vVar) {
        h.a aVar = this.f4029a;
        if (aVar == null || vVar == null) {
            return;
        }
        aVar.b(vVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.h.g
    public int a(v<?> vVar) {
        if (vVar == null) {
            return super.a((Object) null);
        }
        return vVar.e();
    }

    @Override // com.bumptech.glide.load.b.b.h
    public void a(int i) {
        if (i >= 40) {
            a();
        } else if (i >= 20 || i == 15) {
            a(b() / 2);
        }
    }
}

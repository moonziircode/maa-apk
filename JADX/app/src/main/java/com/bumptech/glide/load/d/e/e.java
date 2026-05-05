package com.bumptech.glide.load.d.e;

import com.bumptech.glide.load.b.r;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.bumptech.glide.load.d.c.b<c> implements r {
    public e(c cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<c> c() {
        return c.class;
    }

    @Override // com.bumptech.glide.load.b.v
    public int e() {
        return ((c) this.f4361a).a();
    }

    @Override // com.bumptech.glide.load.b.v
    public void f() {
        ((c) this.f4361a).stop();
        ((c) this.f4361a).g();
    }

    @Override // com.bumptech.glide.load.d.c.b, com.bumptech.glide.load.b.r
    public void a() {
        ((c) this.f4361a).b().prepareToDraw();
    }
}

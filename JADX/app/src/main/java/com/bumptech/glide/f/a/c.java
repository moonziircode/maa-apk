package com.bumptech.glide.f.a;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.h.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.f.c f3833c;

    @Override // com.bumptech.glide.f.a.h
    public void b(Drawable drawable) {
    }

    @Override // com.bumptech.glide.f.a.h
    public final void b(g gVar) {
    }

    @Override // com.bumptech.glide.f.a.h
    public void c(Drawable drawable) {
    }

    @Override // com.bumptech.glide.c.i
    public void e() {
    }

    @Override // com.bumptech.glide.c.i
    public void f() {
    }

    @Override // com.bumptech.glide.c.i
    public void g() {
    }

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public c(int i, int i2) {
        if (!k.a(i, i2)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
        }
        this.f3831a = i;
        this.f3832b = i2;
    }

    @Override // com.bumptech.glide.f.a.h
    public final void a(g gVar) {
        gVar.a(this.f3831a, this.f3832b);
    }

    @Override // com.bumptech.glide.f.a.h
    public final void a(com.bumptech.glide.f.c cVar) {
        this.f3833c = cVar;
    }

    @Override // com.bumptech.glide.f.a.h
    public final com.bumptech.glide.f.c a() {
        return this.f3833c;
    }
}

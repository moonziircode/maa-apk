package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.b;
import com.bumptech.glide.c.l;
import com.bumptech.glide.load.b.b.a;
import com.bumptech.glide.load.b.b.i;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bumptech.glide.load.b.k f3766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.b.a.e f3767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bumptech.glide.load.b.a.b f3768d;
    private com.bumptech.glide.load.b.b.h e;
    private com.bumptech.glide.load.b.c.a f;
    private com.bumptech.glide.load.b.c.a g;
    private a.InterfaceC0100a h;
    private com.bumptech.glide.load.b.b.i i;
    private com.bumptech.glide.c.d j;
    private l.a m;
    private com.bumptech.glide.load.b.c.a n;
    private boolean o;
    private List<com.bumptech.glide.f.e<Object>> p;
    private boolean q;
    private boolean r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, k<?, ?>> f3765a = new androidx.b.a();
    private int k = 4;
    private b.a l = new b.a() { // from class: com.bumptech.glide.c.1
        @Override // com.bumptech.glide.b.a
        public com.bumptech.glide.f.f a() {
            return new com.bumptech.glide.f.f();
        }
    };

    void a(l.a aVar) {
        this.m = aVar;
    }

    b a(Context context) {
        if (this.f == null) {
            this.f = com.bumptech.glide.load.b.c.a.d();
        }
        if (this.g == null) {
            this.g = com.bumptech.glide.load.b.c.a.b();
        }
        if (this.n == null) {
            this.n = com.bumptech.glide.load.b.c.a.g();
        }
        if (this.i == null) {
            this.i = new i.a(context).a();
        }
        if (this.j == null) {
            this.j = new com.bumptech.glide.c.f();
        }
        if (this.f3767c == null) {
            int iB = this.i.b();
            if (iB > 0) {
                this.f3767c = new com.bumptech.glide.load.b.a.k(iB);
            } else {
                this.f3767c = new com.bumptech.glide.load.b.a.f();
            }
        }
        if (this.f3768d == null) {
            this.f3768d = new com.bumptech.glide.load.b.a.j(this.i.c());
        }
        if (this.e == null) {
            this.e = new com.bumptech.glide.load.b.b.g(this.i.a());
        }
        if (this.h == null) {
            this.h = new com.bumptech.glide.load.b.b.f(context);
        }
        if (this.f3766b == null) {
            this.f3766b = new com.bumptech.glide.load.b.k(this.e, this.h, this.g, this.f, com.bumptech.glide.load.b.c.a.e(), this.n, this.o);
        }
        List<com.bumptech.glide.f.e<Object>> list = this.p;
        if (list == null) {
            this.p = Collections.emptyList();
        } else {
            this.p = Collections.unmodifiableList(list);
        }
        return new b(context, this.f3766b, this.e, this.f3767c, this.f3768d, new l(this.m), this.j, this.k, this.l, this.f3765a, this.p, this.q, this.r);
    }
}

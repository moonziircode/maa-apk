package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.b;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k<?, ?> f3796a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.b f3797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f3798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.f.a.f f3799d;
    private final b.a e;
    private final List<com.bumptech.glide.f.e<Object>> f;
    private final Map<Class<?>, k<?, ?>> g;
    private final com.bumptech.glide.load.b.k h;
    private final boolean i;
    private final int j;
    private com.bumptech.glide.f.f k;

    public d(Context context, com.bumptech.glide.load.b.a.b bVar, h hVar, com.bumptech.glide.f.a.f fVar, b.a aVar, Map<Class<?>, k<?, ?>> map, List<com.bumptech.glide.f.e<Object>> list, com.bumptech.glide.load.b.k kVar, boolean z, int i) {
        super(context.getApplicationContext());
        this.f3797b = bVar;
        this.f3798c = hVar;
        this.f3799d = fVar;
        this.e = aVar;
        this.f = list;
        this.g = map;
        this.h = kVar;
        this.i = z;
        this.j = i;
    }

    public List<com.bumptech.glide.f.e<Object>> a() {
        return this.f;
    }

    public synchronized com.bumptech.glide.f.f b() {
        if (this.k == null) {
            this.k = this.e.a().k();
        }
        return this.k;
    }

    public <T> k<?, T> a(Class<T> cls) {
        k<?, T> kVar = (k) this.g.get(cls);
        if (kVar == null) {
            for (Map.Entry<Class<?>, k<?, ?>> entry : this.g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    kVar = (k) entry.getValue();
                }
            }
        }
        return kVar == null ? (k<?, T>) f3796a : kVar;
    }

    public <X> com.bumptech.glide.f.a.i<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f3799d.a(imageView, cls);
    }

    public com.bumptech.glide.load.b.k c() {
        return this.h;
    }

    public h d() {
        return this.f3798c;
    }

    public int e() {
        return this.j;
    }

    public com.bumptech.glide.load.b.a.b f() {
        return this.f3797b;
    }

    public boolean g() {
        return this.i;
    }
}

package com.bumptech.glide.e;

import com.bumptech.glide.load.b.i;
import com.bumptech.glide.load.b.t;
import com.bumptech.glide.load.d.f.g;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t<?, ?, ?> f3809a = new t<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.b.a<com.bumptech.glide.h.i, t<?, ?, ?>> f3810b = new androidx.b.a<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference<com.bumptech.glide.h.i> f3811c = new AtomicReference<>();

    public boolean a(t<?, ?, ?> tVar) {
        return f3809a.equals(tVar);
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVar;
        com.bumptech.glide.h.i iVarB = b(cls, cls2, cls3);
        synchronized (this.f3810b) {
            tVar = (t) this.f3810b.get(iVarB);
        }
        this.f3811c.set(iVarB);
        return tVar;
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3, t<?, ?, ?> tVar) {
        synchronized (this.f3810b) {
            androidx.b.a<com.bumptech.glide.h.i, t<?, ?, ?>> aVar = this.f3810b;
            com.bumptech.glide.h.i iVar = new com.bumptech.glide.h.i(cls, cls2, cls3);
            if (tVar == null) {
                tVar = f3809a;
            }
            aVar.put(iVar, tVar);
        }
    }

    private com.bumptech.glide.h.i b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        com.bumptech.glide.h.i andSet = this.f3811c.getAndSet(null);
        if (andSet == null) {
            andSet = new com.bumptech.glide.h.i();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }
}

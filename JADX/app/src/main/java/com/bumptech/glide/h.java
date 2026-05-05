package com.bumptech.glide;

import androidx.core.f.e;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.a.e;
import com.bumptech.glide.load.b.t;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.c.n;
import com.bumptech.glide.load.c.o;
import com.bumptech.glide.load.c.p;
import com.bumptech.glide.load.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.e.a f3880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.e.e f3881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.e.f f3882d;
    private final com.bumptech.glide.load.a.f e;
    private final com.bumptech.glide.load.d.f.f f;
    private final com.bumptech.glide.e.b g;
    private final com.bumptech.glide.e.d h = new com.bumptech.glide.e.d();
    private final com.bumptech.glide.e.c i = new com.bumptech.glide.e.c();
    private final e.a<List<Throwable>> j;

    public h() {
        e.a<List<Throwable>> aVarA = com.bumptech.glide.h.a.a.a();
        this.j = aVarA;
        this.f3879a = new p(aVarA);
        this.f3880b = new com.bumptech.glide.e.a();
        this.f3881c = new com.bumptech.glide.e.e();
        this.f3882d = new com.bumptech.glide.e.f();
        this.e = new com.bumptech.glide.load.a.f();
        this.f = new com.bumptech.glide.load.d.f.f();
        this.g = new com.bumptech.glide.e.b();
        a(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    public <Data> h a(Class<Data> cls, com.bumptech.glide.load.d<Data> dVar) {
        this.f3880b.a(cls, dVar);
        return this;
    }

    public <Data, TResource> h a(Class<Data> cls, Class<TResource> cls2, com.bumptech.glide.load.k<Data, TResource> kVar) {
        a("legacy_append", cls, cls2, kVar);
        return this;
    }

    public <Data, TResource> h a(String str, Class<Data> cls, Class<TResource> cls2, com.bumptech.glide.load.k<Data, TResource> kVar) {
        this.f3881c.a(str, kVar, cls, cls2);
        return this;
    }

    public final h a(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        this.f3881c.a(arrayList);
        return this;
    }

    public <TResource> h a(Class<TResource> cls, l<TResource> lVar) {
        this.f3882d.a(cls, lVar);
        return this;
    }

    public h a(e.a<?> aVar) {
        this.e.a(aVar);
        return this;
    }

    public <TResource, Transcode> h a(Class<TResource> cls, Class<Transcode> cls2, com.bumptech.glide.load.d.f.e<TResource, Transcode> eVar) {
        this.f.a(cls, cls2, eVar);
        return this;
    }

    public h a(ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    public <Model, Data> h a(Class<Model> cls, Class<Data> cls2, o<Model, Data> oVar) {
        this.f3879a.a(cls, cls2, oVar);
        return this;
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVarA = this.i.a(cls, cls2, cls3);
        if (this.i.a(tVarA)) {
            return null;
        }
        if (tVarA == null) {
            List<com.bumptech.glide.load.b.i<Data, TResource, Transcode>> listC = c(cls, cls2, cls3);
            tVarA = listC.isEmpty() ? null : new t<>(cls, cls2, cls3, listC, this.j);
            this.i.a(cls, cls2, cls3, tVarA);
        }
        return tVarA;
    }

    private <Data, TResource, Transcode> List<com.bumptech.glide.load.b.i<Data, TResource, Transcode>> c(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f3881c.b(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.b.i(cls, cls4, cls5, this.f3881c.a(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    public <Model, TResource, Transcode> List<Class<?>> b(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f3879a.a((Class<?>) cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f3881c.b(it.next(), cls2)) {
                    if (!this.f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.a(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public boolean a(v<?> vVar) {
        return this.f3882d.a(vVar.c()) != null;
    }

    public <X> l<X> b(v<X> vVar) throws d {
        l<X> lVarA = this.f3882d.a(vVar.c());
        if (lVarA != null) {
            return lVarA;
        }
        throw new d(vVar.c());
    }

    public <X> com.bumptech.glide.load.d<X> a(X x) throws e {
        com.bumptech.glide.load.d<X> dVarA = this.f3880b.a(x.getClass());
        if (dVarA != null) {
            return dVarA;
        }
        throw new e(x.getClass());
    }

    public <X> com.bumptech.glide.load.a.e<X> b(X x) {
        return this.e.a(x);
    }

    public <Model> List<n<Model, ?>> c(Model model) {
        return this.f3879a.a(model);
    }

    public List<ImageHeaderParser> a() {
        List<ImageHeaderParser> listA = this.g.a();
        if (listA.isEmpty()) {
            throw new b();
        }
        return listA;
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> c(M m, List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }
}

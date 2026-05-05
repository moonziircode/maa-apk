package com.bumptech.glide.load.b;

import com.bumptech.glide.h;
import com.bumptech.glide.load.b.h;
import com.bumptech.glide.load.c.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n.a<?>> f4070a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.load.g> f4071b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.d f4072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f4073d;
    private int e;
    private int f;
    private Class<?> g;
    private h.d h;
    private com.bumptech.glide.load.i i;
    private Map<Class<?>, com.bumptech.glide.load.m<?>> j;
    private Class<Transcode> k;
    private boolean l;
    private boolean m;
    private com.bumptech.glide.load.g n;
    private com.bumptech.glide.f o;
    private j p;
    private boolean q;
    private boolean r;

    g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void a(com.bumptech.glide.d dVar, Object obj, com.bumptech.glide.load.g gVar, int i, int i2, j jVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar, com.bumptech.glide.load.i iVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z, boolean z2, h.d dVar2) {
        this.f4072c = dVar;
        this.f4073d = obj;
        this.n = gVar;
        this.e = i;
        this.f = i2;
        this.p = jVar;
        this.g = cls;
        this.h = dVar2;
        this.k = cls2;
        this.o = fVar;
        this.i = iVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    void a() {
        this.f4072c = null;
        this.f4073d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.f4070a.clear();
        this.l = false;
        this.f4071b.clear();
        this.m = false;
    }

    com.bumptech.glide.load.b.b.a b() {
        return this.h.a();
    }

    j c() {
        return this.p;
    }

    com.bumptech.glide.f d() {
        return this.o;
    }

    com.bumptech.glide.load.i e() {
        return this.i;
    }

    com.bumptech.glide.load.g f() {
        return this.n;
    }

    int g() {
        return this.e;
    }

    int h() {
        return this.f;
    }

    com.bumptech.glide.load.b.a.b i() {
        return this.f4072c.f();
    }

    Class<?> j() {
        return this.k;
    }

    Class<?> k() {
        return this.f4073d.getClass();
    }

    List<Class<?>> l() {
        return this.f4072c.d().b(this.f4073d.getClass(), this.g, this.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean a(Class<?> cls) {
        return b(cls) != null;
    }

    <Data> t<Data, ?, Transcode> b(Class<Data> cls) {
        return this.f4072c.d().a(cls, this.g, this.k);
    }

    boolean m() {
        return this.r;
    }

    <Z> com.bumptech.glide.load.m<Z> c(Class<Z> cls) {
        com.bumptech.glide.load.m<Z> mVar = (com.bumptech.glide.load.m) this.j.get(cls);
        if (mVar == null) {
            Iterator<Map.Entry<Class<?>, com.bumptech.glide.load.m<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, com.bumptech.glide.load.m<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    mVar = (com.bumptech.glide.load.m) next.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (this.j.isEmpty() && this.q) {
            throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        }
        return com.bumptech.glide.load.d.c.a();
    }

    boolean a(v<?> vVar) {
        return this.f4072c.d().a(vVar);
    }

    <Z> com.bumptech.glide.load.l<Z> b(v<Z> vVar) {
        return this.f4072c.d().b((v) vVar);
    }

    List<com.bumptech.glide.load.c.n<File, ?>> a(File file) throws h.c {
        return this.f4072c.d().c(file);
    }

    boolean a(com.bumptech.glide.load.g gVar) {
        List<n.a<?>> listN = n();
        int size = listN.size();
        for (int i = 0; i < size; i++) {
            if (listN.get(i).f4241a.equals(gVar)) {
                return true;
            }
        }
        return false;
    }

    List<n.a<?>> n() {
        if (!this.l) {
            this.l = true;
            this.f4070a.clear();
            List listC = this.f4072c.d().c(this.f4073d);
            int size = listC.size();
            for (int i = 0; i < size; i++) {
                n.a<?> aVarA = ((com.bumptech.glide.load.c.n) listC.get(i)).a(this.f4073d, this.e, this.f, this.i);
                if (aVarA != null) {
                    this.f4070a.add(aVarA);
                }
            }
        }
        return this.f4070a;
    }

    List<com.bumptech.glide.load.g> o() {
        if (!this.m) {
            this.m = true;
            this.f4071b.clear();
            List<n.a<?>> listN = n();
            int size = listN.size();
            for (int i = 0; i < size; i++) {
                n.a<?> aVar = listN.get(i);
                if (!this.f4071b.contains(aVar.f4241a)) {
                    this.f4071b.add(aVar.f4241a);
                }
                for (int i2 = 0; i2 < aVar.f4242b.size(); i2++) {
                    if (!this.f4071b.contains(aVar.f4242b.get(i2))) {
                        this.f4071b.add(aVar.f4242b.get(i2));
                    }
                }
            }
        }
        return this.f4071b;
    }

    <X> com.bumptech.glide.load.d<X> a(X x) throws h.e {
        return this.f4072c.d().a(x);
    }
}

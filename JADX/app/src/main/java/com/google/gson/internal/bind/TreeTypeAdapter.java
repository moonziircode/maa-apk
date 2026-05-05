package com.google.gson.internal.bind;

import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class TreeTypeAdapter<T> extends v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.gson.f f10688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s<T> f10689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k<T> f10690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.gson.b.a<T> f10691d;
    private final w e;
    private final TreeTypeAdapter<T>.a f = new a();
    private v<T> g;

    public TreeTypeAdapter(s<T> sVar, k<T> kVar, com.google.gson.f fVar, com.google.gson.b.a<T> aVar, w wVar) {
        this.f10689b = sVar;
        this.f10690c = kVar;
        this.f10688a = fVar;
        this.f10691d = aVar;
        this.e = wVar;
    }

    @Override // com.google.gson.v
    public T b(com.google.gson.c.a aVar) throws IOException {
        if (this.f10690c == null) {
            return b().b(aVar);
        }
        l lVarA = com.google.gson.internal.k.a(aVar);
        if (lVarA.j()) {
            return null;
        }
        return this.f10690c.a(lVarA, this.f10691d.b(), this.f);
    }

    @Override // com.google.gson.v
    public void a(com.google.gson.c.c cVar, T t) throws IOException {
        s<T> sVar = this.f10689b;
        if (sVar == null) {
            b().a(cVar, t);
        } else if (t == null) {
            cVar.f();
        } else {
            com.google.gson.internal.k.a(sVar.a(t, this.f10691d.b(), this.f), cVar);
        }
    }

    private v<T> b() {
        v<T> vVar = this.g;
        if (vVar != null) {
            return vVar;
        }
        v<T> vVarA = this.f10688a.a(this.e, this.f10691d);
        this.g = vVarA;
        return vVarA;
    }

    private static final class SingleTypeFactory implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.b.a<?> f10692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f10693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<?> f10694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final s<?> f10695d;
        private final k<?> e;

        @Override // com.google.gson.w
        public <T> v<T> a(com.google.gson.f fVar, com.google.gson.b.a<T> aVar) {
            boolean zIsAssignableFrom;
            com.google.gson.b.a<?> aVar2 = this.f10692a;
            if (aVar2 != null) {
                zIsAssignableFrom = aVar2.equals(aVar) || (this.f10693b && this.f10692a.b() == aVar.a());
            } else {
                zIsAssignableFrom = this.f10694c.isAssignableFrom(aVar.a());
            }
            if (zIsAssignableFrom) {
                return new TreeTypeAdapter(this.f10695d, this.e, fVar, aVar, this);
            }
            return null;
        }
    }

    private final class a implements j, r {
        private a() {
        }
    }
}

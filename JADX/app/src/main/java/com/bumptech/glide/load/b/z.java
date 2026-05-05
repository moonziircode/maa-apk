package com.bumptech.glide.load.b;

import android.util.Log;
import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.b.f;
import com.bumptech.glide.load.c.n;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class z implements f, f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<?> f4166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f4167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f4169d;
    private Object e;
    private volatile n.a<?> f;
    private d g;

    z(g<?> gVar, f.a aVar) {
        this.f4166a = gVar;
        this.f4167b = aVar;
    }

    @Override // com.bumptech.glide.load.b.f
    public boolean a() {
        Object obj = this.e;
        if (obj != null) {
            this.e = null;
            a(obj);
        }
        c cVar = this.f4169d;
        if (cVar != null && cVar.a()) {
            return true;
        }
        this.f4169d = null;
        this.f = null;
        boolean z = false;
        while (!z && d()) {
            List<n.a<?>> listN = this.f4166a.n();
            int i = this.f4168c;
            this.f4168c = i + 1;
            this.f = listN.get(i);
            if (this.f != null && (this.f4166a.c().a(this.f.f4243c.d()) || this.f4166a.a(this.f.f4243c.a()))) {
                b(this.f);
                z = true;
            }
        }
        return z;
    }

    private void b(final n.a<?> aVar) {
        this.f.f4243c.a(this.f4166a.d(), new d.a<Object>() { // from class: com.bumptech.glide.load.b.z.1
            @Override // com.bumptech.glide.load.a.d.a
            public void a(Object obj) {
                if (z.this.a(aVar)) {
                    z.this.a(aVar, obj);
                }
            }

            @Override // com.bumptech.glide.load.a.d.a
            public void a(Exception exc) {
                if (z.this.a(aVar)) {
                    z.this.a(aVar, exc);
                }
            }
        });
    }

    boolean a(n.a<?> aVar) {
        n.a<?> aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    private boolean d() {
        return this.f4168c < this.f4166a.n().size();
    }

    private void a(Object obj) {
        long jA = com.bumptech.glide.h.f.a();
        try {
            com.bumptech.glide.load.d<X> dVarA = this.f4166a.a(obj);
            e eVar = new e(dVarA, obj, this.f4166a.e());
            this.g = new d(this.f.f4241a, this.f4166a.f());
            this.f4166a.b().a(this.g, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.g + ", data: " + obj + ", encoder: " + dVarA + ", duration: " + com.bumptech.glide.h.f.a(jA));
            }
            this.f.f4243c.b();
            this.f4169d = new c(Collections.singletonList(this.f.f4241a), this.f4166a, this);
        } catch (Throwable th) {
            this.f.f4243c.b();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.b.f
    public void b() {
        n.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.f4243c.c();
        }
    }

    void a(n.a<?> aVar, Object obj) {
        j jVarC = this.f4166a.c();
        if (obj != null && jVarC.a(aVar.f4243c.d())) {
            this.e = obj;
            this.f4167b.c();
        } else {
            this.f4167b.a(aVar.f4241a, obj, aVar.f4243c, aVar.f4243c.d(), this.g);
        }
    }

    void a(n.a<?> aVar, Exception exc) {
        this.f4167b.a(this.g, exc, aVar.f4243c, aVar.f4243c.d());
    }

    @Override // com.bumptech.glide.load.b.f.a
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.b.f.a
    public void a(com.bumptech.glide.load.g gVar, Object obj, com.bumptech.glide.load.a.d<?> dVar, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.g gVar2) {
        this.f4167b.a(gVar, obj, dVar, this.f.f4243c.d(), gVar);
    }

    @Override // com.bumptech.glide.load.b.f.a
    public void a(com.bumptech.glide.load.g gVar, Exception exc, com.bumptech.glide.load.a.d<?> dVar, com.bumptech.glide.load.a aVar) {
        this.f4167b.a(gVar, exc, dVar, this.f.f4243c.d());
    }
}

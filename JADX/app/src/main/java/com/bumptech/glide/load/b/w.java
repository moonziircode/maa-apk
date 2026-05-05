package com.bumptech.glide.load.b;

import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.b.f;
import com.bumptech.glide.load.c.n;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class w implements d.a<Object>, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f4157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f4158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4160d = -1;
    private com.bumptech.glide.load.g e;
    private List<com.bumptech.glide.load.c.n<File, ?>> f;
    private int g;
    private volatile n.a<?> h;
    private File i;
    private x j;

    w(g<?> gVar, f.a aVar) {
        this.f4158b = gVar;
        this.f4157a = aVar;
    }

    @Override // com.bumptech.glide.load.b.f
    public boolean a() {
        List<com.bumptech.glide.load.g> listO = this.f4158b.o();
        boolean z = false;
        if (listO.isEmpty()) {
            return false;
        }
        List<Class<?>> listL = this.f4158b.l();
        if (listL.isEmpty()) {
            if (File.class.equals(this.f4158b.j())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f4158b.k() + " to " + this.f4158b.j());
        }
        while (true) {
            if (this.f == null || !c()) {
                int i = this.f4160d + 1;
                this.f4160d = i;
                if (i >= listL.size()) {
                    int i2 = this.f4159c + 1;
                    this.f4159c = i2;
                    if (i2 >= listO.size()) {
                        return false;
                    }
                    this.f4160d = 0;
                }
                com.bumptech.glide.load.g gVar = listO.get(this.f4159c);
                Class<?> cls = listL.get(this.f4160d);
                this.j = new x(this.f4158b.i(), gVar, this.f4158b.f(), this.f4158b.g(), this.f4158b.h(), this.f4158b.c(cls), cls, this.f4158b.e());
                File fileA = this.f4158b.b().a(this.j);
                this.i = fileA;
                if (fileA != null) {
                    this.e = gVar;
                    this.f = this.f4158b.a(fileA);
                    this.g = 0;
                }
            } else {
                this.h = null;
                while (!z && c()) {
                    List<com.bumptech.glide.load.c.n<File, ?>> list = this.f;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    this.h = list.get(i3).a(this.i, this.f4158b.g(), this.f4158b.h(), this.f4158b.e());
                    if (this.h != null && this.f4158b.a(this.h.f4243c.a())) {
                        this.h.f4243c.a(this.f4158b.d(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    private boolean c() {
        return this.g < this.f.size();
    }

    @Override // com.bumptech.glide.load.b.f
    public void b() {
        n.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.f4243c.c();
        }
    }

    @Override // com.bumptech.glide.load.a.d.a
    public void a(Object obj) {
        this.f4157a.a(this.e, obj, this.h.f4243c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE, this.j);
    }

    @Override // com.bumptech.glide.load.a.d.a
    public void a(Exception exc) {
        this.f4157a.a(this.j, exc, this.h.f4243c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE);
    }
}

package com.bumptech.glide.load.b;

import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.b.f;
import com.bumptech.glide.load.c.n;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c implements d.a<Object>, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.bumptech.glide.load.g> f4044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f4045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a f4046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4047d;
    private com.bumptech.glide.load.g e;
    private List<com.bumptech.glide.load.c.n<File, ?>> f;
    private int g;
    private volatile n.a<?> h;
    private File i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.o(), gVar, aVar);
    }

    c(List<com.bumptech.glide.load.g> list, g<?> gVar, f.a aVar) {
        this.f4047d = -1;
        this.f4044a = list;
        this.f4045b = gVar;
        this.f4046c = aVar;
    }

    @Override // com.bumptech.glide.load.b.f
    public boolean a() {
        while (true) {
            boolean z = false;
            if (this.f == null || !c()) {
                int i = this.f4047d + 1;
                this.f4047d = i;
                if (i >= this.f4044a.size()) {
                    return false;
                }
                com.bumptech.glide.load.g gVar = this.f4044a.get(this.f4047d);
                File fileA = this.f4045b.b().a(new d(gVar, this.f4045b.f()));
                this.i = fileA;
                if (fileA != null) {
                    this.e = gVar;
                    this.f = this.f4045b.a(fileA);
                    this.g = 0;
                }
            } else {
                this.h = null;
                while (!z && c()) {
                    List<com.bumptech.glide.load.c.n<File, ?>> list = this.f;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    this.h = list.get(i2).a(this.i, this.f4045b.g(), this.f4045b.h(), this.f4045b.e());
                    if (this.h != null && this.f4045b.a(this.h.f4243c.a())) {
                        this.h.f4243c.a(this.f4045b.d(), this);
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
        this.f4046c.a(this.e, obj, this.h.f4243c, com.bumptech.glide.load.a.DATA_DISK_CACHE, this.e);
    }

    @Override // com.bumptech.glide.load.a.d.a
    public void a(Exception exc) {
        this.f4046c.a(this.e, exc, this.h.f4243c, com.bumptech.glide.load.a.DATA_DISK_CACHE);
    }
}

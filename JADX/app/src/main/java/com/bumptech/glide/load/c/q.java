package com.bumptech.glide.load.c;

import androidx.core.f.e;
import com.bumptech.glide.load.a.d;
import com.bumptech.glide.load.c.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class q<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n<Model, Data>> f4248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a<List<Throwable>> f4249b;

    q(List<n<Model, Data>> list, e.a<List<Throwable>> aVar) {
        this.f4248a = list;
        this.f4249b = aVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(Model model, int i, int i2, com.bumptech.glide.load.i iVar) {
        n.a<Data> aVarA;
        int size = this.f4248a.size();
        ArrayList arrayList = new ArrayList(size);
        com.bumptech.glide.load.g gVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            n<Model, Data> nVar = this.f4248a.get(i3);
            if (nVar.a(model) && (aVarA = nVar.a(model, i, i2, iVar)) != null) {
                gVar = aVarA.f4241a;
                arrayList.add(aVarA.f4243c);
            }
        }
        if (arrayList.isEmpty() || gVar == null) {
            return null;
        }
        return new n.a<>(gVar, new a(arrayList, this.f4249b));
    }

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Model model) {
        Iterator<n<Model, Data>> it = this.f4248a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f4248a.toArray()) + '}';
    }

    static class a<Data> implements com.bumptech.glide.load.a.d<Data>, d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.bumptech.glide.load.a.d<Data>> f4250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e.a<List<Throwable>> f4251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.bumptech.glide.f f4253d;
        private d.a<? super Data> e;
        private List<Throwable> f;
        private boolean g;

        a(List<com.bumptech.glide.load.a.d<Data>> list, e.a<List<Throwable>> aVar) {
            this.f4251b = aVar;
            com.bumptech.glide.h.j.a(list);
            this.f4250a = list;
            this.f4252c = 0;
        }

        @Override // com.bumptech.glide.load.a.d
        public void a(com.bumptech.glide.f fVar, d.a<? super Data> aVar) {
            this.f4253d = fVar;
            this.e = aVar;
            this.f = this.f4251b.a();
            this.f4250a.get(this.f4252c).a(fVar, this);
            if (this.g) {
                c();
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public void b() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.f4251b.a(list);
            }
            this.f = null;
            Iterator<com.bumptech.glide.load.a.d<Data>> it = this.f4250a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public void c() {
            this.g = true;
            Iterator<com.bumptech.glide.load.a.d<Data>> it = this.f4250a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }

        @Override // com.bumptech.glide.load.a.d
        public Class<Data> a() {
            return this.f4250a.get(0).a();
        }

        @Override // com.bumptech.glide.load.a.d
        public com.bumptech.glide.load.a d() {
            return this.f4250a.get(0).d();
        }

        @Override // com.bumptech.glide.load.a.d.a
        public void a(Data data) {
            if (data != null) {
                this.e.a(data);
            } else {
                e();
            }
        }

        @Override // com.bumptech.glide.load.a.d.a
        public void a(Exception exc) {
            ((List) com.bumptech.glide.h.j.a(this.f)).add(exc);
            e();
        }

        private void e() {
            if (this.g) {
                return;
            }
            if (this.f4252c < this.f4250a.size() - 1) {
                this.f4252c++;
                a(this.f4253d, this.e);
            } else {
                com.bumptech.glide.h.j.a(this.f);
                this.e.a((Exception) new com.bumptech.glide.load.b.q("Fetch failed", new ArrayList(this.f)));
            }
        }
    }
}

package com.b.a;

import androidx.recyclerview.widget.RecyclerView;
import com.a.a.a.k;
import com.b.a.a;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecyclerView f3708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RecyclerView.a f3709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3711d;

    private b(a aVar) {
        this.f3708a = aVar.f3713b;
        this.f3709b = aVar.f3712a;
        e eVar = new e();
        this.f3710c = eVar;
        eVar.b(aVar.f3715d);
        eVar.a(aVar.e);
        eVar.a(aVar.f);
        eVar.a(aVar.f3714c);
        eVar.c(aVar.g);
        eVar.e(aVar.i);
        eVar.d(aVar.h);
        this.f3711d = aVar.j;
    }

    @Override // com.b.a.f
    public void a() {
        this.f3708a.setAdapter(this.f3710c);
        if (this.f3708a.o() || !this.f3711d) {
            return;
        }
        this.f3708a.setLayoutFrozen(true);
    }

    @Override // com.b.a.f
    public void b() {
        this.f3708a.setAdapter(this.f3709b);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RecyclerView.a f3712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RecyclerView f3713b;
        private int[] f;
        private int g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3714c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3715d = 10;
        private int e = a.b.f3706a;
        private int h = k.DEFAULT_IMAGE_TIMEOUT_MS;
        private int i = 20;
        private boolean j = true;

        public a(RecyclerView recyclerView) {
            this.f3713b = recyclerView;
            this.g = androidx.core.content.a.c(recyclerView.getContext(), a.C0090a.f3705a);
        }

        public a a(RecyclerView.a aVar) {
            this.f3712a = aVar;
            return this;
        }

        public a a(int i) {
            this.f3715d = i;
            return this;
        }

        public a a(boolean z) {
            this.f3714c = z;
            return this;
        }

        public a b(int i) {
            this.h = i;
            return this;
        }

        public a c(int i) {
            this.i = i;
            return this;
        }

        public a d(int i) {
            this.e = i;
            return this;
        }

        public a b(boolean z) {
            this.j = z;
            return this;
        }

        public b a() {
            b bVar = new b(this);
            bVar.a();
            return bVar;
        }
    }
}

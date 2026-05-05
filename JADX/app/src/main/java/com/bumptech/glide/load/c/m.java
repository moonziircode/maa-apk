package com.bumptech.glide.load.c;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class m<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.h.g<a<A>, B> f4235a;

    public m() {
        this(250L);
    }

    public m(long j) {
        this.f4235a = new com.bumptech.glide.h.g<a<A>, B>(j) { // from class: com.bumptech.glide.load.c.m.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bumptech.glide.h.g
            public void a(a<A> aVar, B b2) {
                aVar.a();
            }
        };
    }

    public B a(A a2, int i, int i2) {
        a<A> aVarA = a.a(a2, i, i2);
        B b2 = this.f4235a.b(aVarA);
        aVarA.a();
        return b2;
    }

    public void a(A a2, int i, int i2, B b2) {
        this.f4235a.b(a.a(a2, i, i2), b2);
    }

    static final class a<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Queue<a<?>> f4237a = com.bumptech.glide.h.k.a(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private A f4240d;

        static <A> a<A> a(A a2, int i, int i2) {
            a<A> aVar;
            Queue<a<?>> queue = f4237a;
            synchronized (queue) {
                aVar = (a) queue.poll();
            }
            if (aVar == null) {
                aVar = new a<>();
            }
            aVar.b(a2, i, i2);
            return aVar;
        }

        private a() {
        }

        private void b(A a2, int i, int i2) {
            this.f4240d = a2;
            this.f4239c = i;
            this.f4238b = i2;
        }

        public void a() {
            Queue<a<?>> queue = f4237a;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4239c == aVar.f4239c && this.f4238b == aVar.f4238b && this.f4240d.equals(aVar.f4240d);
        }

        public int hashCode() {
            return (((this.f4238b * 31) + this.f4239c) * 31) + this.f4240d.hashCode();
        }
    }
}

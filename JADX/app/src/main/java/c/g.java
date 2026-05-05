package c;

import c.c;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class g extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f3488a;

    g(Executor executor) {
        this.f3488a = executor;
    }

    @Override // c.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, n nVar) {
        if (b(type) != b.class) {
            return null;
        }
        final Type typeE = p.e(type);
        return new c<Object, b<?>>() { // from class: c.g.1
            @Override // c.c
            public Type a() {
                return typeE;
            }

            @Override // c.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b<Object> b(b<Object> bVar) {
                return new a(g.this.f3488a, bVar);
            }
        };
    }

    static final class a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f3491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T> f3492b;

        a(Executor executor, b<T> bVar) {
            this.f3491a = executor;
            this.f3492b = bVar;
        }

        @Override // c.b
        public void a(final d<T> dVar) {
            p.a(dVar, "callback == null");
            this.f3492b.a(new d<T>() { // from class: c.g.a.1
                @Override // c.d
                public void a(b<T> bVar, final m<T> mVar) {
                    a.this.f3491a.execute(new Runnable() { // from class: c.g.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (a.this.f3492b.c()) {
                                dVar.a(a.this, new IOException("Canceled"));
                            } else {
                                dVar.a(a.this, mVar);
                            }
                        }
                    });
                }

                @Override // c.d
                public void a(b<T> bVar, final Throwable th) {
                    a.this.f3491a.execute(new Runnable() { // from class: c.g.a.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            dVar.a(a.this, th);
                        }
                    });
                }
            });
        }

        @Override // c.b
        public m<T> a() throws IOException {
            return this.f3492b.a();
        }

        @Override // c.b
        public void b() {
            this.f3492b.b();
        }

        @Override // c.b
        public boolean c() {
            return this.f3492b.c();
        }

        @Override // c.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b<T> clone() {
            return new a(this.f3491a, this.f3492b.clone());
        }
    }
}

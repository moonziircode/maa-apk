package androidx.camera.a.a;

import androidx.camera.a.a.ap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ak<T> implements ap<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.lifecycle.w<b<T>> f955a = new androidx.lifecycle.w<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<ap.a<T>, a<T>> f956b = new HashMap();

    public void a(T t) {
        this.f955a.a(b.a(t));
    }

    @Override // androidx.camera.a.a.ap
    public void a(Executor executor, ap.a<T> aVar) {
        synchronized (this.f956b) {
            final a<T> aVar2 = this.f956b.get(aVar);
            if (aVar2 != null) {
                aVar2.a();
            }
            final a<T> aVar3 = new a<>(executor, aVar);
            this.f956b.put(aVar, aVar3);
            androidx.camera.a.a.a.a.a.a().execute(new Runnable() { // from class: androidx.camera.a.a.ak.1
                @Override // java.lang.Runnable
                public void run() {
                    ak.this.f955a.b(aVar2);
                    ak.this.f955a.a(aVar3);
                }
            });
        }
    }

    @Override // androidx.camera.a.a.ap
    public void a(ap.a<T> aVar) {
        synchronized (this.f956b) {
            final a<T> aVarRemove = this.f956b.remove(aVar);
            if (aVarRemove != null) {
                aVarRemove.a();
                androidx.camera.a.a.a.a.a.a().execute(new Runnable() { // from class: androidx.camera.a.a.ak.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ak.this.f955a.b(aVarRemove);
                    }
                });
            }
        }
    }

    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Throwable f968b;

        private b(T t, Throwable th) {
            this.f967a = t;
            this.f968b = th;
        }

        static <T> b<T> a(T t) {
            return new b<>(t, null);
        }

        public boolean a() {
            return this.f968b == null;
        }

        public T b() {
            if (!a()) {
                throw new IllegalStateException("Result contains an error. Does not contain a value.");
            }
            return this.f967a;
        }

        public Throwable c() {
            return this.f968b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[Result: <");
            if (a()) {
                str = "Value: " + this.f967a;
            } else {
                str = "Error: " + this.f968b;
            }
            sb.append(str);
            sb.append(">]");
            return sb.toString();
        }
    }

    private static final class a<T> implements androidx.lifecycle.x<b<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f962a = new AtomicBoolean(true);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ap.a<T> f963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f964c;

        a(Executor executor, ap.a<T> aVar) {
            this.f964c = executor;
            this.f963b = aVar;
        }

        void a() {
            this.f962a.set(false);
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(final b<T> bVar) {
            this.f964c.execute(new Runnable() { // from class: androidx.camera.a.a.ak.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.f962a.get()) {
                        if (bVar.a()) {
                            a.this.f963b.a((T) bVar.b());
                        } else {
                            androidx.core.f.f.a(bVar.c());
                            a.this.f963b.a(bVar.c());
                        }
                    }
                }
            });
        }
    }
}

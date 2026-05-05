package androidx.c.a;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    public interface c<T> {
        Object attachCompleter(a<T> aVar) throws Exception;
    }

    public static <T> com.google.a.a.a.a<T> a(c<T> cVar) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f832b = dVar;
        aVar.f831a = cVar.getClass();
        try {
            Object objAttachCompleter = cVar.attachCompleter(aVar);
            if (objAttachCompleter != null) {
                aVar.f831a = objAttachCompleter;
            }
        } catch (Exception e) {
            dVar.a((Throwable) e);
        }
        return dVar;
    }

    private static final class d<T> implements com.google.a.a.a.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a<T>> f835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.c.a.a<T> f836b = new androidx.c.a.a<T>() { // from class: androidx.c.a.b.d.1
            @Override // androidx.c.a.a
            protected String c() {
                a<T> aVar = d.this.f835a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f831a + "]";
            }
        };

        d(a<T> aVar) {
            this.f835a = new WeakReference<>(aVar);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            a<T> aVar = this.f835a.get();
            boolean zCancel = this.f836b.cancel(z);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        boolean a(boolean z) {
            return this.f836b.cancel(z);
        }

        boolean a(T t) {
            return this.f836b.a(t);
        }

        boolean a(Throwable th) {
            return this.f836b.a(th);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f836b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f836b.isDone();
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.f836b.get();
        }

        @Override // java.util.concurrent.Future
        public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f836b.get(j, timeUnit);
        }

        @Override // com.google.a.a.a.a
        public void a(Runnable runnable, Executor executor) {
            this.f836b.a(runnable, executor);
        }

        public String toString() {
            return this.f836b.toString();
        }
    }

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.c.a.c<Void> f833c = androidx.c.a.c.d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f834d;

        a() {
        }

        public boolean a(T t) {
            this.f834d = true;
            d<T> dVar = this.f832b;
            boolean z = dVar != null && dVar.a(t);
            if (z) {
                c();
            }
            return z;
        }

        public boolean a(Throwable th) {
            this.f834d = true;
            d<T> dVar = this.f832b;
            boolean z = dVar != null && dVar.a(th);
            if (z) {
                c();
            }
            return z;
        }

        public boolean a() {
            this.f834d = true;
            d<T> dVar = this.f832b;
            boolean z = dVar != null && dVar.a(true);
            if (z) {
                c();
            }
            return z;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.c.a.c<Void> cVar = this.f833c;
            if (cVar != null) {
                cVar.a(runnable, executor);
            }
        }

        void b() {
            this.f831a = null;
            this.f832b = null;
            this.f833c.a((Void) null);
        }

        private void c() {
            this.f831a = null;
            this.f832b = null;
            this.f833c = null;
        }

        protected void finalize() {
            androidx.c.a.c<Void> cVar;
            d<T> dVar = this.f832b;
            if (dVar != null && !dVar.isDone()) {
                dVar.a((Throwable) new C0020b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f831a));
            }
            if (this.f834d || (cVar = this.f833c) == null) {
                return;
            }
            cVar.a((Void) null);
        }
    }

    /* JADX INFO: renamed from: androidx.c.a.b$b, reason: collision with other inner class name */
    static final class C0020b extends Throwable {
        C0020b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }
}

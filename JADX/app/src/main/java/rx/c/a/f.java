package rx.c.a;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.a;
import rx.c.e.a;
import rx.d;

/* JADX INFO: loaded from: classes2.dex */
public class f<T> implements d.b<T, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f18345a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rx.b.a f18346b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.d f18347c = rx.a.f18309b;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f<?> f18352a = new f<>();
    }

    public static <T> f<T> a() {
        return (f<T>) b.f18352a;
    }

    f() {
    }

    @Override // rx.b.d
    public rx.i<? super T> a(rx.i<? super T> iVar) {
        a aVar = new a(iVar, this.f18345a, this.f18346b, this.f18347c);
        iVar.a(aVar);
        iVar.a(aVar.f());
        return aVar;
    }

    static final class a<T> extends rx.i<T> implements a.InterfaceC0289a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicLong f18349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final rx.i<? super T> f18350c;
        private final rx.c.e.a e;
        private final rx.b.a f;
        private final a.d g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ConcurrentLinkedQueue<Object> f18348a = new ConcurrentLinkedQueue<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicBoolean f18351d = new AtomicBoolean(false);

        public a(rx.i<? super T> iVar, Long l, rx.b.a aVar, a.d dVar) {
            this.f18350c = iVar;
            this.f18349b = l != null ? new AtomicLong(l.longValue()) : null;
            this.f = aVar;
            this.e = new rx.c.e.a(this);
            this.g = dVar;
        }

        @Override // rx.i
        public void c() {
            a(Long.MAX_VALUE);
        }

        @Override // rx.e
        public void ah_() throws Throwable {
            if (this.f18351d.get()) {
                return;
            }
            this.e.a();
        }

        @Override // rx.e
        public void a(Throwable th) throws Throwable {
            if (this.f18351d.get()) {
                return;
            }
            this.e.a(th);
        }

        @Override // rx.e
        public void b(T t) throws Throwable {
            if (g()) {
                this.f18348a.offer(c.a(t));
                this.e.b();
            }
        }

        @Override // rx.c.e.a.InterfaceC0289a
        public boolean a(Object obj) {
            return c.a(this.f18350c, obj);
        }

        @Override // rx.c.e.a.InterfaceC0289a
        public void b(Throwable th) {
            if (th != null) {
                this.f18350c.a(th);
            } else {
                this.f18350c.ah_();
            }
        }

        @Override // rx.c.e.a.InterfaceC0289a
        public Object d() {
            return this.f18348a.peek();
        }

        @Override // rx.c.e.a.InterfaceC0289a
        public Object e() {
            Object objPoll = this.f18348a.poll();
            AtomicLong atomicLong = this.f18349b;
            if (atomicLong != null && objPoll != null) {
                atomicLong.incrementAndGet();
            }
            return objPoll;
        }

        private boolean g() throws Throwable {
            long j;
            if (this.f18349b == null) {
                return true;
            }
            do {
                j = this.f18349b.get();
                if (j <= 0) {
                    try {
                    } catch (rx.a.c e) {
                        if (this.f18351d.compareAndSet(false, true)) {
                            ag_();
                            this.f18350c.a(e);
                        }
                    }
                    boolean z = this.g.a() && e() != null;
                    rx.b.a aVar = this.f;
                    if (aVar != null) {
                        try {
                            aVar.c();
                        } catch (Throwable th) {
                            rx.a.b.a(th);
                            this.e.a(th);
                            return false;
                        }
                    }
                    if (!z) {
                        return false;
                    }
                }
            } while (!this.f18349b.compareAndSet(j, j - 1));
            return true;
        }

        protected rx.f f() {
            return this.e;
        }
    }
}

package rx.c.a;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import rx.d;

/* JADX INFO: loaded from: classes2.dex */
public final class b<T> extends rx.f.c<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final rx.e f18327c = new rx.e() { // from class: rx.c.a.b.1
        @Override // rx.e
        public void a(Throwable th) {
        }

        @Override // rx.e
        public void ah_() {
        }

        @Override // rx.e
        public void b(Object obj) {
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C0285b<T> f18328b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18329d;

    public static <T> b<T> b() {
        return new b<>(new C0285b());
    }

    /* JADX INFO: renamed from: rx.c.a.b$b, reason: collision with other inner class name */
    static final class C0285b<T> extends AtomicReference<rx.e<? super T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f18333b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f18332a = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ConcurrentLinkedQueue<Object> f18334c = new ConcurrentLinkedQueue<>();

        C0285b() {
        }

        boolean a(rx.e<? super T> eVar, rx.e<? super T> eVar2) {
            return compareAndSet(eVar, eVar2);
        }
    }

    static final class a<T> implements d.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C0285b<T> f18330a;

        public a(C0285b<T> c0285b) {
            this.f18330a = c0285b;
        }

        @Override // rx.b.b
        public void a(rx.i<? super T> iVar) {
            boolean z;
            if (this.f18330a.a(null, iVar)) {
                iVar.a(rx.g.d.a(new rx.b.a() { // from class: rx.c.a.b.a.1
                    @Override // rx.b.a
                    public void c() {
                        a.this.f18330a.set(b.f18327c);
                    }
                }));
                synchronized (this.f18330a.f18332a) {
                    z = true;
                    if (this.f18330a.f18333b) {
                        z = false;
                    } else {
                        this.f18330a.f18333b = true;
                    }
                }
                if (!z) {
                    return;
                }
                while (true) {
                    Object objPoll = this.f18330a.f18334c.poll();
                    if (objPoll != null) {
                        c.a(this.f18330a.get(), objPoll);
                    } else {
                        synchronized (this.f18330a.f18332a) {
                            if (this.f18330a.f18334c.isEmpty()) {
                                this.f18330a.f18333b = false;
                                return;
                            }
                        }
                    }
                }
            } else {
                iVar.a(new IllegalStateException("Only one subscriber allowed!"));
            }
        }
    }

    private b(C0285b<T> c0285b) {
        super(new a(c0285b));
        this.f18328b = c0285b;
    }

    private void a(Object obj) {
        synchronized (this.f18328b.f18332a) {
            this.f18328b.f18334c.add(obj);
            if (this.f18328b.get() != null && !this.f18328b.f18333b) {
                this.f18329d = true;
                this.f18328b.f18333b = true;
            }
        }
        if (!this.f18329d) {
            return;
        }
        while (true) {
            Object objPoll = this.f18328b.f18334c.poll();
            if (objPoll == null) {
                return;
            } else {
                c.a(this.f18328b.get(), objPoll);
            }
        }
    }

    @Override // rx.e
    public void ah_() {
        if (this.f18329d) {
            this.f18328b.get().ah_();
        } else {
            a(c.a());
        }
    }

    @Override // rx.e
    public void a(Throwable th) {
        if (this.f18329d) {
            this.f18328b.get().a(th);
        } else {
            a(c.a(th));
        }
    }

    @Override // rx.e
    public void b(T t) {
        if (this.f18329d) {
            this.f18328b.get().b(t);
        } else {
            a(c.a(t));
        }
    }
}

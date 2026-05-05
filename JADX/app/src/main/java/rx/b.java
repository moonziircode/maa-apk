package rx;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f18322a = new b(new a() { // from class: rx.b.1
        @Override // rx.b.b
        public void a(c cVar) {
            cVar.a(rx.g.d.a());
            cVar.a();
        }
    }, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final b f18323b = new b(new a() { // from class: rx.b.2
        @Override // rx.b.b
        public void a(c cVar) {
            cVar.a(rx.g.d.a());
        }
    }, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f18324c;

    public interface a extends rx.b.b<c> {
    }

    /* JADX INFO: renamed from: rx.b$b, reason: collision with other inner class name */
    public interface InterfaceC0284b extends rx.b.d<c, c> {
    }

    public static b a(a aVar) {
        a(aVar);
        try {
            return new b(aVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            rx.e.c.a(th);
            throw a(th);
        }
    }

    static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    static NullPointerException a(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    protected b(a aVar) {
        this.f18324c = rx.e.c.a(aVar);
    }

    protected b(a aVar, boolean z) {
        this.f18324c = z ? rx.e.c.a(aVar) : aVar;
    }

    public final j a() {
        final rx.g.c cVar = new rx.g.c();
        a(new c() { // from class: rx.b.3
            @Override // rx.c
            public void a() {
                cVar.ag_();
            }

            @Override // rx.c
            public void a(j jVar) {
                cVar.a(jVar);
            }
        });
        return cVar;
    }

    public final void a(c cVar) {
        a(cVar);
        try {
            rx.e.c.a(this, this.f18324c).a(cVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            rx.a.b.a(th);
            Throwable thD = rx.e.c.d(th);
            rx.e.c.a(thD);
            throw a(thD);
        }
    }
}

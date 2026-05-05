package rx.f;

import rx.d;
import rx.i;

/* JADX INFO: loaded from: classes2.dex */
public class b<T, R> extends c<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rx.d.a<T> f18468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c<T, R> f18469c;

    public b(final c<T, R> cVar) {
        super(new d.a<R>() { // from class: rx.f.b.1
            @Override // rx.b.b
            public void a(i<? super R> iVar) {
                cVar.a(iVar);
            }
        });
        this.f18469c = cVar;
        this.f18468b = new rx.d.a<>(cVar);
    }

    @Override // rx.e
    public void ah_() {
        this.f18468b.ah_();
    }

    @Override // rx.e
    public void a(Throwable th) {
        this.f18468b.a(th);
    }

    @Override // rx.e
    public void b(T t) {
        this.f18468b.b(t);
    }
}

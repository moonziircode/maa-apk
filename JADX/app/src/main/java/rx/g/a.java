package rx.g;

import java.util.concurrent.atomic.AtomicReference;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final rx.b.a f18471b = new rx.b.a() { // from class: rx.g.a.1
        @Override // rx.b.a
        public void c() {
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<rx.b.a> f18472a;

    public a() {
        this.f18472a = new AtomicReference<>();
    }

    private a(rx.b.a aVar) {
        this.f18472a = new AtomicReference<>(aVar);
    }

    public static a a(rx.b.a aVar) {
        return new a(aVar);
    }

    @Override // rx.j
    public boolean b() {
        return this.f18472a.get() == f18471b;
    }

    @Override // rx.j
    public void ag_() {
        rx.b.a andSet;
        rx.b.a aVar = this.f18472a.get();
        rx.b.a aVar2 = f18471b;
        if (aVar == aVar2 || (andSet = this.f18472a.getAndSet(aVar2)) == null || andSet == aVar2) {
            return;
        }
        andSet.c();
    }
}

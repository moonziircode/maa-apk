package rx.c.b;

import java.util.concurrent.atomic.AtomicBoolean;
import rx.a.b;
import rx.f;
import rx.i;

/* JADX INFO: loaded from: classes2.dex */
public final class a<T> extends AtomicBoolean implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i<? super T> f18361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f18362b;

    public a(i<? super T> iVar, T t) {
        this.f18361a = iVar;
        this.f18362b = t;
    }

    @Override // rx.f
    public void a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j != 0 && compareAndSet(false, true)) {
            i<? super T> iVar = this.f18361a;
            if (iVar.b()) {
                return;
            }
            T t = this.f18362b;
            try {
                iVar.b(t);
                if (iVar.b()) {
                    return;
                }
                iVar.ah_();
            } catch (Throwable th) {
                b.a(th, iVar, t);
            }
        }
    }
}

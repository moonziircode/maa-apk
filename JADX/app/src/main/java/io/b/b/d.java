package io.b.b;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class d<T> extends AtomicReference<T> implements b {
    protected abstract void a(T t);

    d(T t) {
        super(io.b.e.b.b.a((Object) t, "value is null"));
    }

    @Override // io.b.b.b
    public final void a() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }

    public final boolean b() {
        return get() == null;
    }
}

package io.b.e.g;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends a implements Callable<Void> {
    public g(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        this.f17207b = Thread.currentThread();
        try {
            this.f17206a.run();
            return null;
        } finally {
            lazySet(f17204c);
            this.f17207b = null;
        }
    }
}

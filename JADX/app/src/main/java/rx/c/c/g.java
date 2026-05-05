package rx.c.c;

import java.util.concurrent.ThreadFactory;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends rx.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadFactory f18404a;

    public g(ThreadFactory threadFactory) {
        this.f18404a = threadFactory;
    }

    @Override // rx.g
    public g.a createWorker() {
        return new h(this.f18404a);
    }
}

package io.b.e.g;

import io.b.j;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends io.b.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f17230c = new f("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f17231b;

    public d() {
        this(f17230c);
    }

    public d(ThreadFactory threadFactory) {
        this.f17231b = threadFactory;
    }

    @Override // io.b.j
    public j.b a() {
        return new e(this.f17231b);
    }
}

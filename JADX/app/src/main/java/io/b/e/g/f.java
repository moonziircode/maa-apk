package io.b.e.g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f17234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f17235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f17236c;

    public f(String str) {
        this(str, 5, false);
    }

    public f(String str, int i) {
        this(str, i, false);
    }

    public f(String str, int i, boolean z) {
        this.f17234a = str;
        this.f17235b = i;
        this.f17236c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f17234a + '-' + incrementAndGet();
        Thread aVar = this.f17236c ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f17235b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f17234a + "]";
    }

    static final class a extends Thread {
        a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }
}

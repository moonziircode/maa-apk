package com.google.android.gms.measurement.internal;

import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
final class et<V> extends FutureTask<V> implements Comparable<et<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f7772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ev f7773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    et(ev evVar, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.f7773b = evVar;
        com.google.android.gms.common.internal.q.a(str);
        long andIncrement = ev.f7780a.getAndIncrement();
        this.f7774c = andIncrement;
        this.f7775d = str;
        this.f7772a = z;
        if (andIncrement == Long.MAX_VALUE) {
            evVar.s.y_().K_().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        et etVar = (et) obj;
        boolean z = this.f7772a;
        if (z != etVar.f7772a) {
            return !z ? 1 : -1;
        }
        long j = this.f7774c;
        long j2 = etVar.f7774c;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.f7773b.s.y_().L_().a("Two tasks share the same index. index", Long.valueOf(this.f7774c));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
        this.f7773b.s.y_().K_().a(this.f7775d, th);
        if ((th instanceof er) && (defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler()) != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    et(ev evVar, Callable<V> callable, boolean z, String str) {
        super(callable);
        this.f7773b = evVar;
        com.google.android.gms.common.internal.q.a("Task exception on worker thread");
        long andIncrement = ev.f7780a.getAndIncrement();
        this.f7774c = andIncrement;
        this.f7775d = "Task exception on worker thread";
        this.f7772a = z;
        if (andIncrement == Long.MAX_VALUE) {
            evVar.s.y_().K_().a("Tasks index overflow");
        }
    }
}

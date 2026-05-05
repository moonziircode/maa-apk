package okhttp3;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: renamed from: okhttp3.p, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0019\u0010 \u001a\u00020\u001f2\n\u0010!\u001a\u00060\u001aR\u00020\u001bH\u0000¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001bH\u0000¢\u0006\u0002\b$J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b%J\u0016\u0010&\u001a\b\u0018\u00010\u001aR\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002J)\u0010)\u001a\u00020\u001f\"\u0004\b\u0000\u0010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H*0,2\u0006\u0010!\u001a\u0002H*H\u0002¢\u0006\u0002\u0010-J\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001bH\u0000¢\u0006\u0002\b.J\u0019\u0010)\u001a\u00020\u001f2\n\u0010!\u001a\u00060\u001aR\u00020\u001bH\u0000¢\u0006\u0002\b.J\b\u0010/\u001a\u000200H\u0002J\f\u00101\u001a\b\u0012\u0004\u0012\u00020302J\u0006\u00104\u001a\u00020\u0010J\f\u00105\u001a\b\u0012\u0004\u0012\u00020302J\u0006\u00106\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R&\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0018\u0010\u0018\u001a\f\u0012\b\u0012\u00060\u001aR\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001c\u001a\f\u0012\b\u0012\u00060\u001aR\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lokhttp3/Dispatcher;", BuildConfig.FLAVOR, "executorService", "Ljava/util/concurrent/ExecutorService;", "(Ljava/util/concurrent/ExecutorService;)V", "()V", "()Ljava/util/concurrent/ExecutorService;", "executorServiceOrNull", "<set-?>", "Ljava/lang/Runnable;", "idleCallback", "getIdleCallback", "()Ljava/lang/Runnable;", "setIdleCallback", "(Ljava/lang/Runnable;)V", "maxRequests", BuildConfig.FLAVOR, "getMaxRequests", "()I", "setMaxRequests", "(I)V", "maxRequestsPerHost", "getMaxRequestsPerHost", "setMaxRequestsPerHost", "readyAsyncCalls", "Ljava/util/ArrayDeque;", "Lokhttp3/internal/connection/RealCall$AsyncCall;", "Lokhttp3/internal/connection/RealCall;", "runningAsyncCalls", "runningSyncCalls", "cancelAll", BuildConfig.FLAVOR, "enqueue", "call", "enqueue$okhttp", "executed", "executed$okhttp", "-deprecated_executorService", "findExistingCallWithHost", "host", BuildConfig.FLAVOR, "finished", "T", "calls", "Ljava/util/Deque;", "(Ljava/util/Deque;Ljava/lang/Object;)V", "finished$okhttp", "promoteAndExecute", BuildConfig.FLAVOR, "queuedCalls", BuildConfig.FLAVOR, "Lokhttp3/Call;", "queuedCallsCount", "runningCalls", "runningCallsCount", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Dispatcher {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f18149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f18150d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18147a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18148b = 5;
    private final ArrayDeque<RealCall.a> e = new ArrayDeque<>();
    private final ArrayDeque<RealCall.a> f = new ArrayDeque<>();
    private final ArrayDeque<RealCall> g = new ArrayDeque<>();

    public final synchronized ExecutorService a() {
        ExecutorService executorService;
        if (this.f18150d == null) {
            this.f18150d = new ThreadPoolExecutor(0, Reader.READ_DONE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), okhttp3.internal.b.a(okhttp3.internal.b.g + " Dispatcher", false));
        }
        executorService = this.f18150d;
        kotlin.jvm.internal.j.a(executorService);
        return executorService;
    }

    public final void a(RealCall.a aVar) {
        RealCall.a aVarA;
        kotlin.jvm.internal.j.d(aVar, "call");
        synchronized (this) {
            this.e.add(aVar);
            if (!aVar.getF17868a().getR() && (aVarA = a(aVar.b())) != null) {
                aVar.a(aVarA);
            }
            kotlin.v vVar = kotlin.v.f17480a;
        }
        c();
    }

    private final RealCall.a a(String str) {
        for (RealCall.a aVar : this.f) {
            if (kotlin.jvm.internal.j.a((Object) aVar.b(), (Object) str)) {
                return aVar;
            }
        }
        for (RealCall.a aVar2 : this.e) {
            if (kotlin.jvm.internal.j.a((Object) aVar2.b(), (Object) str)) {
                return aVar2;
            }
        }
        return null;
    }

    public final synchronized void a(RealCall realCall) {
        kotlin.jvm.internal.j.d(realCall, "call");
        this.g.add(realCall);
    }

    public final void b(RealCall.a aVar) {
        kotlin.jvm.internal.j.d(aVar, "call");
        aVar.getF17869b().decrementAndGet();
        a(this.f, aVar);
    }

    public final void b(RealCall realCall) {
        kotlin.jvm.internal.j.d(realCall, "call");
        a(this.g, realCall);
    }

    private final <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f18149c;
            kotlin.v vVar = kotlin.v.f17480a;
        }
        if (c() || runnable == null) {
            return;
        }
        runnable.run();
    }

    public final synchronized int b() {
        return this.f.size() + this.g.size();
    }

    private final boolean c() {
        int i;
        boolean z;
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                Iterator<RealCall.a> it = this.e.iterator();
                kotlin.jvm.internal.j.b(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    RealCall.a next = it.next();
                    if (this.f.size() >= this.f18147a) {
                        break;
                    }
                    if (next.getF17869b().get() < this.f18148b) {
                        it.remove();
                        next.getF17869b().incrementAndGet();
                        kotlin.jvm.internal.j.b(next, "asyncCall");
                        arrayList.add(next);
                        this.f.add(next);
                    }
                }
                z = b() > 0;
                kotlin.v vVar = kotlin.v.f17480a;
            }
            int size = arrayList.size();
            for (i = 0; i < size; i++) {
                ((RealCall.a) arrayList.get(i)).a(a());
            }
            return z;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }
}

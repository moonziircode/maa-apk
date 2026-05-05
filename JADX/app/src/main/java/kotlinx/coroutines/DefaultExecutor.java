package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.coroutines.ap, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\r\u0010\u001e\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001fJ$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\b2\n\u0010#\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0014H\u0002J\b\u0010'\u001a\u00020\u001cH\u0016J\u000e\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0004R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "()V", "ACTIVE", BuildConfig.FLAVOR, "DEFAULT_KEEP_ALIVE", BuildConfig.FLAVOR, "FRESH", "KEEP_ALIVE_NANOS", "SHUTDOWN_ACK", "SHUTDOWN_REQ", "THREAD_NAME", BuildConfig.FLAVOR, "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "debugStatus", "isShutdownRequested", BuildConfig.FLAVOR, "()Z", "isThreadPresent", "isThreadPresent$kotlinx_coroutines_core", "thread", "getThread", "()Ljava/lang/Thread;", "acknowledgeShutdownIfNeeded", BuildConfig.FLAVOR, "createThreadSync", "ensureStarted", "ensureStarted$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "context", "Lkotlin/coroutines/CoroutineContext;", "notifyStartup", "run", "shutdown", "timeout", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {
    private static volatile Thread _thread;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DefaultExecutor f17508a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f17509d;
    private static volatile int debugStatus;

    static {
        Long l;
        DefaultExecutor defaultExecutor = new DefaultExecutor();
        f17508a = defaultExecutor;
        EventLoop.a(defaultExecutor, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f17509d = timeUnit.toNanos(l.longValue());
    }

    private DefaultExecutor() {
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    /* JADX INFO: renamed from: a */
    protected Thread getF17596a() {
        Thread thread = _thread;
        return thread != null ? thread : l();
    }

    private final boolean k() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zC;
        ThreadLocalEventLoop.f17589a.a(this);
        TimeSource timeSourceA = cj.a();
        if (timeSourceA != null) {
            timeSourceA.d();
        }
        try {
            if (!m()) {
                if (zC) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jB = b();
                if (jB == Long.MAX_VALUE) {
                    TimeSource timeSourceA2 = cj.a();
                    long jA = timeSourceA2 != null ? timeSourceA2.a() : System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = f17509d + jA;
                    }
                    long j2 = j - jA;
                    if (j2 <= 0) {
                        _thread = (Thread) null;
                        n();
                        TimeSource timeSourceA3 = cj.a();
                        if (timeSourceA3 != null) {
                            timeSourceA3.e();
                        }
                        if (c()) {
                            return;
                        }
                        getF17596a();
                        return;
                    }
                    jB = kotlin.ranges.d.b(jB, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jB > 0) {
                    if (k()) {
                        _thread = (Thread) null;
                        n();
                        TimeSource timeSourceA4 = cj.a();
                        if (timeSourceA4 != null) {
                            timeSourceA4.e();
                        }
                        if (c()) {
                            return;
                        }
                        getF17596a();
                        return;
                    }
                    TimeSource timeSourceA5 = cj.a();
                    if (timeSourceA5 != null) {
                        timeSourceA5.a(this, jB);
                    } else {
                        LockSupport.parkNanos(this, jB);
                    }
                }
            }
        } finally {
            _thread = (Thread) null;
            n();
            TimeSource timeSourceA6 = cj.a();
            if (timeSourceA6 != null) {
                timeSourceA6.e();
            }
            if (!c()) {
                getF17596a();
            }
        }
    }

    private final synchronized Thread l() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final synchronized boolean m() {
        if (k()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final synchronized void n() {
        if (k()) {
            debugStatus = 3;
            i();
            notifyAll();
        }
    }
}

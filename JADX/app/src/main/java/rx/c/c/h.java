package rx.c.c;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public class h extends g.a implements rx.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f18406d;
    private static volatile Object g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile boolean f18407a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f18408c;
    private static final Object h = new Object();
    private static final ConcurrentHashMap<ScheduledThreadPoolExecutor, ScheduledThreadPoolExecutor> e = new ConcurrentHashMap<>();
    private static final AtomicReference<ScheduledExecutorService> f = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18405b = Integer.getInteger("rx.scheduler.jdk6.purge-frequency-millis", com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS).intValue();

    static {
        boolean z = Boolean.getBoolean("rx.scheduler.jdk6.purge-force");
        int iA = rx.c.e.b.a();
        f18406d = !z && (iA == 0 || iA >= 21);
    }

    public static void a(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f;
            if (atomicReference.get() != null) {
                break;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new rx.c.e.c("RxSchedulerPurge-"));
            if (atomicReference.compareAndSet(null, scheduledExecutorServiceNewScheduledThreadPool)) {
                Runnable runnable = new Runnable() { // from class: rx.c.c.h.1
                    @Override // java.lang.Runnable
                    public void run() {
                        h.d();
                    }
                };
                int i = f18405b;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(runnable, i, i, TimeUnit.MILLISECONDS);
                break;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
        e.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    public static void a(ScheduledExecutorService scheduledExecutorService) {
        e.remove(scheduledExecutorService);
    }

    static void d() {
        try {
            Iterator<ScheduledThreadPoolExecutor> it = e.keySet().iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor next = it.next();
                if (!next.isShutdown()) {
                    next.purge();
                } else {
                    it.remove();
                }
            }
        } catch (Throwable th) {
            rx.a.b.a(th);
            rx.e.c.a(th);
        }
    }

    public static boolean b(ScheduledExecutorService scheduledExecutorService) {
        Method methodC;
        if (f18406d) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = g;
                Object obj2 = h;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodC = c(scheduledExecutorService);
                    if (methodC != null) {
                        obj2 = methodC;
                    }
                    g = obj2;
                } else {
                    methodC = (Method) obj;
                }
            } else {
                methodC = c(scheduledExecutorService);
            }
            if (methodC != null) {
                try {
                    methodC.invoke(scheduledExecutorService, true);
                    return true;
                } catch (IllegalAccessException e2) {
                    rx.e.c.a(e2);
                } catch (IllegalArgumentException e3) {
                    rx.e.c.a(e3);
                } catch (InvocationTargetException e4) {
                    rx.e.c.a(e4);
                }
            }
        }
        return false;
    }

    static Method c(ScheduledExecutorService scheduledExecutorService) {
        for (Method method : scheduledExecutorService.getClass().getMethods()) {
            if (method.getName().equals("setRemoveOnCancelPolicy")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Boolean.TYPE) {
                    return method;
                }
            }
        }
        return null;
    }

    public h(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!b(scheduledExecutorServiceNewScheduledThreadPool) && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            a((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f18408c = scheduledExecutorServiceNewScheduledThreadPool;
    }

    public rx.j a(rx.b.a aVar) {
        return a(aVar, 0L, null);
    }

    public rx.j a(rx.b.a aVar, long j, TimeUnit timeUnit) {
        if (this.f18407a) {
            return rx.g.d.a();
        }
        return b(aVar, j, timeUnit);
    }

    public i b(rx.b.a aVar, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        i iVar = new i(rx.e.c.a(aVar));
        if (j <= 0) {
            futureSchedule = this.f18408c.submit(iVar);
        } else {
            futureSchedule = this.f18408c.schedule(iVar, j, timeUnit);
        }
        iVar.a(futureSchedule);
        return iVar;
    }

    @Override // rx.j
    public void ag_() {
        this.f18407a = true;
        this.f18408c.shutdownNow();
        a(this.f18408c);
    }

    @Override // rx.j
    public boolean b() {
        return this.f18407a;
    }
}

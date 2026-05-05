package okhttp3.internal.concurrent;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.v;

/* JADX INFO: renamed from: okhttp3.internal.c.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 #2\u00020\u0001:\u0003\"#$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rH\u0002J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u001c\u001a\u00020\u0016J\u0015\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001fJ\u0006\u0010 \u001a\u00020\tJ\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner;", BuildConfig.FLAVOR, "backend", "Lokhttp3/internal/concurrent/TaskRunner$Backend;", "(Lokhttp3/internal/concurrent/TaskRunner$Backend;)V", "getBackend", "()Lokhttp3/internal/concurrent/TaskRunner$Backend;", "busyQueues", BuildConfig.FLAVOR, "Lokhttp3/internal/concurrent/TaskQueue;", "coordinatorWaiting", BuildConfig.FLAVOR, "coordinatorWakeUpAt", BuildConfig.FLAVOR, "nextQueueName", BuildConfig.FLAVOR, "readyQueues", "runnable", "Ljava/lang/Runnable;", "activeQueues", BuildConfig.FLAVOR, "afterRun", BuildConfig.FLAVOR, "task", "Lokhttp3/internal/concurrent/Task;", "delayNanos", "awaitTaskToRun", "beforeRun", "cancelAll", "kickCoordinator", "taskQueue", "kickCoordinator$okhttp", "newQueue", "runTask", "Backend", "Companion", "RealBackend", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class TaskRunner {
    private static final Logger j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17840d;
    private long e;
    private final List<TaskQueue> f;
    private final List<TaskQueue> g;
    private final Runnable h;
    private final a i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f17838b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TaskRunner f17837a = new TaskRunner(new c(okhttp3.internal.b.a(okhttp3.internal.b.g + " TaskRunner", true)));

    /* JADX INFO: renamed from: okhttp3.internal.c.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\tH&¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner$Backend;", BuildConfig.FLAVOR, "beforeTask", BuildConfig.FLAVOR, "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "coordinatorNotify", "coordinatorWait", "nanos", BuildConfig.FLAVOR, "execute", "runnable", "Ljava/lang/Runnable;", "nanoTime", "okhttp"}, k = 1, mv = {1, 4, 0})
    public interface a {
        long a();

        void a(Runnable runnable);

        void a(TaskRunner taskRunner);

        void a(TaskRunner taskRunner, long j);
    }

    public TaskRunner(a aVar) {
        j.d(aVar, "backend");
        this.i = aVar;
        this.f17839c = ModuleDescriptor.MODULE_VERSION;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new d();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: okhttp3.internal.c.d$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"okhttp3/internal/concurrent/TaskRunner$runnable$1", "Ljava/lang/Runnable;", "run", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Task taskA;
            while (true) {
                synchronized (TaskRunner.this) {
                    taskA = TaskRunner.this.a();
                }
                if (taskA == null) {
                    return;
                }
                TaskQueue f17826a = taskA.getF17826a();
                j.a(f17826a);
                long jA = -1;
                boolean zIsLoggable = TaskRunner.f17838b.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jA = f17826a.getE().getI().a();
                    okhttp3.internal.concurrent.b.b(taskA, f17826a, "starting");
                }
                try {
                    try {
                        TaskRunner.this.b(taskA);
                        v vVar = v.f17480a;
                        if (zIsLoggable) {
                            okhttp3.internal.concurrent.b.b(taskA, f17826a, "finished run in " + okhttp3.internal.concurrent.b.a(f17826a.getE().getI().a() - jA));
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        okhttp3.internal.concurrent.b.b(taskA, f17826a, "failed a run in " + okhttp3.internal.concurrent.b.a(f17826a.getE().getI().a() - jA));
                    }
                    throw th;
                }
            }
        }
    }

    public final TaskQueue b() {
        int i;
        synchronized (this) {
            i = this.f17839c;
            this.f17839c = i + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i);
        return new TaskQueue(this, sb.toString());
    }

    public final void c() {
        for (int size = this.f.size() - 1; size >= 0; size--) {
            this.f.get(size).g();
        }
        for (int size2 = this.g.size() - 1; size2 >= 0; size2--) {
            TaskQueue taskQueue = this.g.get(size2);
            taskQueue.g();
            if (taskQueue.c().isEmpty()) {
                this.g.remove(size2);
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.c.d$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\u0006\u0010\u0013\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner$RealBackend;", "Lokhttp3/internal/concurrent/TaskRunner$Backend;", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "(Ljava/util/concurrent/ThreadFactory;)V", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "beforeTask", BuildConfig.FLAVOR, "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "coordinatorNotify", "coordinatorWait", "nanos", BuildConfig.FLAVOR, "execute", "runnable", "Ljava/lang/Runnable;", "nanoTime", "shutdown", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f17841a;

        public c(ThreadFactory threadFactory) {
            j.d(threadFactory, "threadFactory");
            this.f17841a = new ThreadPoolExecutor(0, Reader.READ_DONE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public long a() {
            return System.nanoTime();
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public void a(TaskRunner taskRunner, long j) throws InterruptedException {
            j.d(taskRunner, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                taskRunner.wait(j2, (int) j3);
            }
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public void a(Runnable runnable) {
            j.d(runnable, "runnable");
            this.f17841a.execute(runnable);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public void a(TaskRunner taskRunner) {
            j.d(taskRunner, "taskRunner");
            taskRunner.notify();
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.c.d$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner$Companion;", BuildConfig.FLAVOR, "()V", "INSTANCE", "Lokhttp3/internal/concurrent/TaskRunner;", "logger", "Ljava/util/logging/Logger;", "getLogger", "()Ljava/util/logging/Logger;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }

        public final Logger a() {
            return TaskRunner.j;
        }
    }

    static {
        Logger logger = Logger.getLogger(TaskRunner.class.getName());
        j.b(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        j = logger;
    }

    public final void a(TaskQueue taskQueue) {
        j.d(taskQueue, "taskQueue");
        if (!okhttp3.internal.b.f || Thread.holdsLock(this)) {
            if (taskQueue.getF17831b() == null) {
                if (!taskQueue.c().isEmpty()) {
                    okhttp3.internal.b.a(this.g, taskQueue);
                } else {
                    this.g.remove(taskQueue);
                }
            }
            if (this.f17840d) {
                this.i.a(this);
                return;
            } else {
                this.i.a(this.h);
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    private final void a(Task task) {
        if (!okhttp3.internal.b.f || Thread.holdsLock(this)) {
            task.a(-1L);
            TaskQueue f17826a = task.getF17826a();
            j.a(f17826a);
            f17826a.c().remove(task);
            this.g.remove(f17826a);
            f17826a.a(task);
            this.f.add(f17826a);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Task task) {
        if (okhttp3.internal.b.f && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        j.b(threadCurrentThread2, "currentThread");
        String name = threadCurrentThread2.getName();
        threadCurrentThread2.setName(task.getF17828c());
        try {
            long jA = task.a();
            synchronized (this) {
                a(task, jA);
                v vVar = v.f17480a;
            }
            threadCurrentThread2.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                a(task, -1L);
                v vVar2 = v.f17480a;
                threadCurrentThread2.setName(name);
                throw th;
            }
        }
    }

    private final void a(Task task, long j2) {
        if (!okhttp3.internal.b.f || Thread.holdsLock(this)) {
            TaskQueue f17826a = task.getF17826a();
            j.a(f17826a);
            if (!(f17826a.getF17831b() == task)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            boolean f17833d = f17826a.getF17833d();
            f17826a.a(false);
            f17826a.a((Task) null);
            this.f.remove(f17826a);
            if (j2 != -1 && !f17833d && !f17826a.getF17830a()) {
                f17826a.a(task, j2, true);
            }
            if (!f17826a.c().isEmpty()) {
                this.g.add(f17826a);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final Task a() {
        boolean z;
        if (!okhttp3.internal.b.f || Thread.holdsLock(this)) {
            while (!this.g.isEmpty()) {
                long jA = this.i.a();
                long jMin = Long.MAX_VALUE;
                Task task = (Task) null;
                Iterator<TaskQueue> it = this.g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Task task2 = it.next().c().get(0);
                    long jMax = Math.max(0L, task2.getF17827b() - jA);
                    if (jMax > 0) {
                        jMin = Math.min(jMax, jMin);
                    } else {
                        if (task != null) {
                            z = true;
                            break;
                        }
                        task = task2;
                    }
                }
                if (task != null) {
                    a(task);
                    if (z || (!this.f17840d && (!this.g.isEmpty()))) {
                        this.i.a(this.h);
                    }
                    return task;
                }
                if (this.f17840d) {
                    if (jMin < this.e - jA) {
                        this.i.a(this);
                    }
                    return null;
                }
                this.f17840d = true;
                this.e = jA + jMin;
                try {
                    try {
                        this.i.a(this, jMin);
                    } catch (InterruptedException unused) {
                        c();
                    }
                } finally {
                    this.f17840d = false;
                }
            }
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }
}

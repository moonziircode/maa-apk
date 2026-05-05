package okhttp3.internal.concurrent;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.j;
import kotlin.v;
import okhttp3.internal.b;

/* JADX INFO: renamed from: okhttp3.internal.c.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00013B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010!\u001a\u00020\"J\r\u0010#\u001a\u00020\u000eH\u0000¢\u0006\u0002\b$J8\u0010%\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u000e2\u000e\b\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0*H\u0086\bø\u0001\u0000J\u0006\u0010+\u001a\u00020,J.\u0010-\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020'2\u000e\b\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00020'0*H\u0086\bø\u0001\u0000J\u0018\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020'J%\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\u0006\u00100\u001a\u00020\u000eH\u0000¢\u0006\u0002\b1J\u0006\u0010\u001c\u001a\u00020\"J\b\u00102\u001a\u00020\u0005H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"Lokhttp3/internal/concurrent/TaskQueue;", BuildConfig.FLAVOR, "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "name", BuildConfig.FLAVOR, "(Lokhttp3/internal/concurrent/TaskRunner;Ljava/lang/String;)V", "activeTask", "Lokhttp3/internal/concurrent/Task;", "getActiveTask$okhttp", "()Lokhttp3/internal/concurrent/Task;", "setActiveTask$okhttp", "(Lokhttp3/internal/concurrent/Task;)V", "cancelActiveTask", BuildConfig.FLAVOR, "getCancelActiveTask$okhttp", "()Z", "setCancelActiveTask$okhttp", "(Z)V", "futureTasks", BuildConfig.FLAVOR, "getFutureTasks$okhttp", "()Ljava/util/List;", "getName$okhttp", "()Ljava/lang/String;", "scheduledTasks", BuildConfig.FLAVOR, "getScheduledTasks", "shutdown", "getShutdown$okhttp", "setShutdown$okhttp", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "cancelAll", BuildConfig.FLAVOR, "cancelAllAndDecide", "cancelAllAndDecide$okhttp", "execute", "delayNanos", BuildConfig.FLAVOR, "cancelable", "block", "Lkotlin/Function0;", "idleLatch", "Ljava/util/concurrent/CountDownLatch;", "schedule", "task", "scheduleAndDecide", "recurrence", "scheduleAndDecide$okhttp", "toString", "AwaitIdleTask", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class TaskQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Task f17831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Task> f17832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17833d;
    private final TaskRunner e;
    private final String f;

    public TaskQueue(TaskRunner taskRunner, String str) {
        j.d(taskRunner, "taskRunner");
        j.d(str, "name");
        this.e = taskRunner;
        this.f = str;
        this.f17832c = new ArrayList();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TaskRunner getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF17830a() {
        return this.f17830a;
    }

    public final void a(Task task) {
        this.f17831b = task;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Task getF17831b() {
        return this.f17831b;
    }

    public final List<Task> c() {
        return this.f17832c;
    }

    public final void a(boolean z) {
        this.f17833d = z;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF17833d() {
        return this.f17833d;
    }

    public static /* synthetic */ void a(TaskQueue taskQueue, Task task, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        taskQueue.a(task, j);
    }

    public final void a(Task task, long j) {
        j.d(task, "task");
        synchronized (this.e) {
            if (this.f17830a) {
                if (task.getF17829d()) {
                    if (TaskRunner.f17838b.a().isLoggable(Level.FINE)) {
                        b.b(task, this, "schedule canceled (queue is shutdown)");
                    }
                    return;
                } else {
                    if (TaskRunner.f17838b.a().isLoggable(Level.FINE)) {
                        b.b(task, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
            }
            if (a(task, j, false)) {
                this.e.a(this);
            }
            v vVar = v.f17480a;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.c.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f17834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f17835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f17836c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0 function0, String str, boolean z, String str2, boolean z2) {
            super(str2, z2);
            this.f17834a = function0;
            this.f17835b = str;
            this.f17836c = z;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            this.f17834a.a();
            return -1L;
        }
    }

    public final boolean a(Task task, long j, boolean z) {
        String str;
        j.d(task, "task");
        task.a(this);
        long jA = this.e.getI().a();
        long j2 = jA + j;
        int iIndexOf = this.f17832c.indexOf(task);
        if (iIndexOf != -1) {
            if (task.getF17827b() > j2) {
                this.f17832c.remove(iIndexOf);
            } else {
                if (TaskRunner.f17838b.a().isLoggable(Level.FINE)) {
                    b.b(task, this, "already scheduled");
                }
                return false;
            }
        }
        task.a(j2);
        if (TaskRunner.f17838b.a().isLoggable(Level.FINE)) {
            if (z) {
                str = "run again after " + b.a(j2 - jA);
            } else {
                str = "scheduled after " + b.a(j2 - jA);
            }
            b.b(task, this, str);
        }
        Iterator<Task> it = this.f17832c.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (it.next().getF17827b() - jA > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f17832c.size();
        }
        this.f17832c.add(size, task);
        return size == 0;
    }

    public final boolean g() {
        Task task = this.f17831b;
        if (task != null) {
            j.a(task);
            if (task.getF17829d()) {
                this.f17833d = true;
            }
        }
        boolean z = false;
        for (int size = this.f17832c.size() - 1; size >= 0; size--) {
            if (this.f17832c.get(size).getF17829d()) {
                Task task2 = this.f17832c.get(size);
                if (TaskRunner.f17838b.a().isLoggable(Level.FINE)) {
                    b.b(task2, this, "canceled");
                }
                this.f17832c.remove(size);
                z = true;
            }
        }
        return z;
    }

    public String toString() {
        return this.f;
    }

    public final void e() {
        if (!b.f || !Thread.holdsLock(this)) {
            synchronized (this.e) {
                if (g()) {
                    this.e.a(this);
                }
                v vVar = v.f17480a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void f() {
        if (!b.f || !Thread.holdsLock(this)) {
            synchronized (this.e) {
                this.f17830a = true;
                if (g()) {
                    this.e.a(this);
                }
                v vVar = v.f17480a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }
}

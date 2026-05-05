package okhttp3.internal.concurrent;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: okhttp3.internal.c.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0019J\b\u0010\u001a\u001a\u00020\fH&J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/concurrent/Task;", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "cancelable", BuildConfig.FLAVOR, "(Ljava/lang/String;Z)V", "getCancelable", "()Z", "getName", "()Ljava/lang/String;", "nextExecuteNanoTime", BuildConfig.FLAVOR, "getNextExecuteNanoTime$okhttp", "()J", "setNextExecuteNanoTime$okhttp", "(J)V", "queue", "Lokhttp3/internal/concurrent/TaskQueue;", "getQueue$okhttp", "()Lokhttp3/internal/concurrent/TaskQueue;", "setQueue$okhttp", "(Lokhttp3/internal/concurrent/TaskQueue;)V", "initQueue", BuildConfig.FLAVOR, "initQueue$okhttp", "runOnce", "toString", "okhttp"}, k = 1, mv = {1, 4, 0})
public abstract class Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TaskQueue f17826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f17829d;

    public abstract long a();

    public Task(String str, boolean z) {
        j.d(str, "name");
        this.f17828c = str;
        this.f17829d = z;
        this.f17827b = -1L;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF17828c() {
        return this.f17828c;
    }

    public /* synthetic */ Task(String str, boolean z, int i, g gVar) {
        this(str, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getF17829d() {
        return this.f17829d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TaskQueue getF17826a() {
        return this.f17826a;
    }

    public final void a(long j) {
        this.f17827b = j;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getF17827b() {
        return this.f17827b;
    }

    public final void a(TaskQueue taskQueue) {
        j.d(taskQueue, "queue");
        TaskQueue taskQueue2 = this.f17826a;
        if (taskQueue2 == taskQueue) {
            return;
        }
        if (!(taskQueue2 == null)) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.f17826a = taskQueue;
    }

    public String toString() {
        return this.f17828c;
    }
}

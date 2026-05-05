package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.lang.ref.Reference;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.v;
import okhttp3.Address;
import okhttp3.Route;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: okhttp3.internal.d.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u000e\u0018\u0000 (2\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ.\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007J\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0012J\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0005J\u0018\u0010&\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u000e\u0010'\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0012R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lokhttp3/internal/connection/RealConnectionPool;", BuildConfig.FLAVOR, "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "maxIdleConnections", BuildConfig.FLAVOR, "keepAliveDuration", BuildConfig.FLAVOR, "timeUnit", "Ljava/util/concurrent/TimeUnit;", "(Lokhttp3/internal/concurrent/TaskRunner;IJLjava/util/concurrent/TimeUnit;)V", "cleanupQueue", "Lokhttp3/internal/concurrent/TaskQueue;", "cleanupTask", "okhttp3/internal/connection/RealConnectionPool$cleanupTask$1", "Lokhttp3/internal/connection/RealConnectionPool$cleanupTask$1;", "connections", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lokhttp3/internal/connection/RealConnection;", "keepAliveDurationNs", "callAcquirePooledConnection", BuildConfig.FLAVOR, "address", "Lokhttp3/Address;", "call", "Lokhttp3/internal/connection/RealCall;", "routes", BuildConfig.FLAVOR, "Lokhttp3/Route;", "requireMultiplexed", "cleanup", "now", "connectionBecameIdle", "connection", "connectionCount", "evictAll", BuildConfig.FLAVOR, "idleConnectionCount", "pruneAndGetAllocationCount", "put", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RealConnectionPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17879a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TaskQueue f17881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f17882d;
    private final ConcurrentLinkedQueue<RealConnection> e;
    private final int f;

    public RealConnectionPool(TaskRunner taskRunner, int i, long j, TimeUnit timeUnit) {
        j.d(taskRunner, "taskRunner");
        j.d(timeUnit, "timeUnit");
        this.f = i;
        this.f17880b = timeUnit.toNanos(j);
        this.f17881c = taskRunner.b();
        this.f17882d = new b(okhttp3.internal.b.g + " ConnectionPool");
        this.e = new ConcurrentLinkedQueue<>();
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j).toString());
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.h$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"okhttp3/internal/connection/RealConnectionPool$cleanupTask$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b extends Task {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            return RealConnectionPool.this.a(System.nanoTime());
        }
    }

    public final boolean a(Address address, RealCall realCall, List<Route> list, boolean z) {
        j.d(address, "address");
        j.d(realCall, "call");
        for (RealConnection realConnection : this.e) {
            j.b(realConnection, "connection");
            synchronized (realConnection) {
                if (z) {
                    if (!realConnection.f()) {
                    }
                    v vVar = v.f17480a;
                }
                if (realConnection.a(address, list)) {
                    realCall.b(realConnection);
                    return true;
                }
                v vVar2 = v.f17480a;
            }
        }
        return false;
    }

    public final long a(long j) {
        RealConnection realConnection = (RealConnection) null;
        int i = 0;
        long j2 = Long.MIN_VALUE;
        int i2 = 0;
        for (RealConnection realConnection2 : this.e) {
            j.b(realConnection2, "connection");
            synchronized (realConnection2) {
                if (a(realConnection2, j) > 0) {
                    Integer.valueOf(i2);
                    i2++;
                } else {
                    i++;
                    long r = j - realConnection2.getR();
                    if (r > j2) {
                        v vVar = v.f17480a;
                        realConnection = realConnection2;
                        j2 = r;
                    } else {
                        v vVar2 = v.f17480a;
                    }
                }
            }
        }
        long j3 = this.f17880b;
        if (j2 < j3 && i <= this.f) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 > 0) {
                return j3;
            }
            return -1L;
        }
        j.a(realConnection);
        synchronized (realConnection) {
            if (!realConnection.d().isEmpty()) {
                return 0L;
            }
            if (realConnection.getR() + j2 != j) {
                return 0L;
            }
            realConnection.a(true);
            this.e.remove(realConnection);
            okhttp3.internal.b.a(realConnection.l());
            if (this.e.isEmpty()) {
                this.f17881c.e();
            }
            return 0L;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.h$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/connection/RealConnectionPool$Companion;", BuildConfig.FLAVOR, "()V", "get", "Lokhttp3/internal/connection/RealConnectionPool;", "connectionPool", "Lokhttp3/ConnectionPool;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(RealConnection realConnection) {
        j.d(realConnection, "connection");
        if (!okhttp3.internal.b.f || Thread.holdsLock(realConnection)) {
            this.e.add(realConnection);
            TaskQueue.a(this.f17881c, this.f17882d, 0L, 2, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(realConnection);
        throw new AssertionError(sb.toString());
    }

    public final boolean b(RealConnection realConnection) {
        j.d(realConnection, "connection");
        if (!okhttp3.internal.b.f || Thread.holdsLock(realConnection)) {
            if (realConnection.getK() || this.f == 0) {
                realConnection.a(true);
                this.e.remove(realConnection);
                if (!this.e.isEmpty()) {
                    return true;
                }
                this.f17881c.e();
                return true;
            }
            TaskQueue.a(this.f17881c, this.f17882d, 0L, 2, null);
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(realConnection);
        throw new AssertionError(sb.toString());
    }

    private final int a(RealConnection realConnection, long j) {
        if (!okhttp3.internal.b.f || Thread.holdsLock(realConnection)) {
            List<Reference<RealCall>> listD = realConnection.d();
            int i = 0;
            while (i < listD.size()) {
                Reference<RealCall> reference = listD.get(i);
                if (reference.get() != null) {
                    i++;
                } else {
                    Objects.requireNonNull(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                    Platform.f18119b.a().a("A connection to " + realConnection.getT().getF17727a().getF17677a() + " was leaked. Did you forget to close a response body?", ((RealCall.b) reference).getF17871a());
                    listD.remove(i);
                    realConnection.a(true);
                    if (listD.isEmpty()) {
                        realConnection.a(j - this.f17880b);
                        return 0;
                    }
                }
            }
            return listD.size();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(realConnection);
        throw new AssertionError(sb.toString());
    }
}

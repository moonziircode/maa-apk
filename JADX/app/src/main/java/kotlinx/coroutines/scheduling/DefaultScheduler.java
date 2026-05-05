package kotlinx.coroutines.scheduling;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.ranges.d;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.w;
import kotlinx.coroutines.internal.y;

/* JADX INFO: renamed from: kotlinx.coroutines.b.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/scheduling/DefaultScheduler;", "Lkotlinx/coroutines/scheduling/ExperimentalCoroutineDispatcher;", "()V", "IO", "Lkotlinx/coroutines/CoroutineDispatcher;", "getIO", "()Lkotlinx/coroutines/CoroutineDispatcher;", "close", BuildConfig.FLAVOR, "toDebugString", BuildConfig.FLAVOR, "toString", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public final class DefaultScheduler extends ExperimentalCoroutineDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DefaultScheduler f17531a;
    private static final CoroutineDispatcher e;

    @Override // kotlinx.coroutines.scheduling.ExperimentalCoroutineDispatcher, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Default";
    }

    static {
        DefaultScheduler defaultScheduler = new DefaultScheduler();
        f17531a = defaultScheduler;
        e = new LimitingDispatcher(defaultScheduler, y.a("kotlinx.coroutines.io.parallelism", d.c(64, w.a()), 0, 0, 12, (Object) null), "Dispatchers.IO", 1);
    }

    private DefaultScheduler() {
        super(0, 0, null, 7, null);
    }

    public final CoroutineDispatcher a() {
        return e;
    }

    @Override // kotlinx.coroutines.scheduling.ExperimentalCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }
}

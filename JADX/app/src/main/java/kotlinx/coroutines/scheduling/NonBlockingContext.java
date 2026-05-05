package kotlinx.coroutines.scheduling;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.coroutines.b.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/scheduling/NonBlockingContext;", "Lkotlinx/coroutines/scheduling/TaskContext;", "()V", "taskMode", BuildConfig.FLAVOR, "getTaskMode", "()I", "afterTask", BuildConfig.FLAVOR, "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public final class NonBlockingContext implements TaskContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NonBlockingContext f17535a = new NonBlockingContext();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f17536b = 0;

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public void a() {
    }

    private NonBlockingContext() {
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public int b() {
        return f17536b;
    }
}

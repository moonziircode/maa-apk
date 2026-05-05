package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: renamed from: kotlinx.coroutines.ax, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/Dispatchers;", BuildConfig.FLAVOR, "()V", "Default", "Lkotlinx/coroutines/CoroutineDispatcher;", "getDefault$annotations", "getDefault", "()Lkotlinx/coroutines/CoroutineDispatcher;", "IO", "getIO$annotations", "getIO", "Main", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "getMain$annotations", "getMain", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "Unconfined", "getUnconfined$annotations", "getUnconfined", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public final class Dispatchers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dispatchers f17513a = new Dispatchers();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CoroutineDispatcher f17514b = ac.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CoroutineDispatcher f17515c = Unconfined.f17593a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final CoroutineDispatcher f17516d = DefaultScheduler.f17531a.a();

    private Dispatchers() {
    }

    public static final CoroutineDispatcher a() {
        return f17514b;
    }

    public static final MainCoroutineDispatcher b() {
        return MainDispatcherLoader.f17636a;
    }

    public static final CoroutineDispatcher c() {
        return f17516d;
    }
}

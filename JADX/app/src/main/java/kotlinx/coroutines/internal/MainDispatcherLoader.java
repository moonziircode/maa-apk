package kotlinx.coroutines.internal;

import com.karumi.dexter.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: renamed from: kotlinx.coroutines.internal.o, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/internal/MainDispatcherLoader;", BuildConfig.FLAVOR, "()V", "FAST_SERVICE_LOADER_ENABLED", BuildConfig.FLAVOR, "dispatcher", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "loadMainDispatcher", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public final class MainDispatcherLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MainCoroutineDispatcher f17636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MainDispatcherLoader f17637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f17638c;

    static {
        MainDispatcherLoader mainDispatcherLoader = new MainDispatcherLoader();
        f17637b = mainDispatcherLoader;
        f17638c = w.a("kotlinx.coroutines.fast.service.loader", true);
        f17636a = mainDispatcherLoader.a();
    }

    private MainDispatcherLoader() {
    }

    private final MainCoroutineDispatcher a() {
        Object next;
        MainCoroutineDispatcher mainCoroutineDispatcherA;
        try {
            List<MainDispatcherFactory> listA = f17638c ? FastServiceLoader.f17622a.a() : kotlin.sequences.g.b(kotlin.sequences.g.a(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator<T> it = listA.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((MainDispatcherFactory) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((MainDispatcherFactory) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            return (mainDispatcherFactory == null || (mainCoroutineDispatcherA = p.a(mainDispatcherFactory, listA)) == null) ? p.a(null, null, 3, null) : mainCoroutineDispatcherA;
        } catch (Throwable th) {
            return p.a(th, null, 2, null);
        }
    }
}

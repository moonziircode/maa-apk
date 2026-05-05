package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.coroutines.bx, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0005R\u0012\u0010\u0003\u001a\u00020\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/MainCoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "()V", "immediate", "getImmediate", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "toString", BuildConfig.FLAVOR, "toStringInternalImpl", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher {
    public abstract MainCoroutineDispatcher a();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String strB = b();
        if (strB != null) {
            return strB;
        }
        return ao.b(this) + '@' + ao.a(this);
    }

    protected final String b() {
        MainCoroutineDispatcher mainCoroutineDispatcherA;
        MainCoroutineDispatcher mainCoroutineDispatcherB = Dispatchers.b();
        MainCoroutineDispatcher mainCoroutineDispatcher = this;
        if (mainCoroutineDispatcher == mainCoroutineDispatcherB) {
            return "Dispatchers.Main";
        }
        try {
            mainCoroutineDispatcherA = mainCoroutineDispatcherB.a();
        } catch (UnsupportedOperationException unused) {
            mainCoroutineDispatcherA = null;
        }
        if (mainCoroutineDispatcher == mainCoroutineDispatcherA) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}

package androidx.lifecycle;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.cf;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"JOB_KEY", BuildConfig.FLAVOR, "viewModelScope", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/ViewModel;", "getViewModelScope", "(Landroidx/lifecycle/ViewModel;)Lkotlinx/coroutines/CoroutineScope;", "lifecycle-viewmodel-ktx_release"}, k = 2, mv = {1, 4, 1})
public final class af {
    public static final CoroutineScope a(ae aeVar) {
        kotlin.jvm.internal.j.d(aeVar, "$this$viewModelScope");
        CoroutineScope coroutineScope = (CoroutineScope) aeVar.b("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Object objA = aeVar.a("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", new CloseableCoroutineScope(cf.a(null, 1, null).plus(Dispatchers.b().getF17501a())));
        kotlin.jvm.internal.j.b(objA, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (CoroutineScope) objA;
    }
}

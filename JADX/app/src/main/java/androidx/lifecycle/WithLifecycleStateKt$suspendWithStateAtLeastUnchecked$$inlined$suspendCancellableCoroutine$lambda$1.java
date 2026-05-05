package androidx.lifecycle;

import androidx.lifecycle.i;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"androidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1", "Landroidx/lifecycle/LifecycleEventObserver;", "onStateChanged", BuildConfig.FLAVOR, "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 4, 1})
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1 implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CancellableContinuation f2663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f2664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ i.b f2665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Function0 f2666d;

    @Override // androidx.lifecycle.m
    public void a(p pVar, i.a aVar) {
        Object objE;
        kotlin.jvm.internal.j.d(pVar, "source");
        kotlin.jvm.internal.j.d(aVar, "event");
        if (aVar == i.a.c(this.f2665c)) {
            this.f2664b.b(this);
            CancellableContinuation cancellableContinuation = this.f2663a;
            Function0 function0 = this.f2666d;
            try {
                Result.a aVar2 = Result.f17473a;
                objE = Result.e(function0.a());
            } catch (Throwable th) {
                Result.a aVar3 = Result.f17473a;
                objE = Result.e(kotlin.p.a(th));
            }
            cancellableContinuation.b(objE);
            return;
        }
        if (aVar == i.a.ON_DESTROY) {
            this.f2664b.b(this);
            CancellableContinuation cancellableContinuation2 = this.f2663a;
            LifecycleDestroyedException lifecycleDestroyedException = new LifecycleDestroyedException();
            Result.a aVar4 = Result.f17473a;
            cancellableContinuation2.b(Result.e(kotlin.p.a((Throwable) lifecycleDestroyedException)));
        }
    }
}

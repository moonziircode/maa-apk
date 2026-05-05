package androidx.lifecycle;

import androidx.lifecycle.i;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.bs;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\rR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroidx/lifecycle/LifecycleEventObserver;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Landroidx/lifecycle/Lifecycle;Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getLifecycle$lifecycle_runtime_ktx_release", "()Landroidx/lifecycle/Lifecycle;", "onStateChanged", BuildConfig.FLAVOR, "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "register", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 4, 1})
public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f2640b;

    @Override // androidx.lifecycle.LifecycleCoroutineScope
    /* JADX INFO: renamed from: b, reason: from getter */
    public i getF2639a() {
        return this.f2639a;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getY() {
        return this.f2640b;
    }

    public LifecycleCoroutineScopeImpl(i iVar, CoroutineContext coroutineContext) {
        kotlin.jvm.internal.j.d(iVar, "lifecycle");
        kotlin.jvm.internal.j.d(coroutineContext, "coroutineContext");
        this.f2639a = iVar;
        this.f2640b = coroutineContext;
        if (getF2639a().a() == i.b.DESTROYED) {
            bs.a(getY(), null, 1, null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(b = "Lifecycle.kt", c = {}, d = "invokeSuspend", e = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2641a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f2643c;

        a(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
            return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
            kotlin.jvm.internal.j.d(continuation, "completion");
            a aVar = LifecycleCoroutineScopeImpl.this.new a(continuation);
            aVar.f2643c = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f2641a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.p.a(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f2643c;
            if (LifecycleCoroutineScopeImpl.this.getF2639a().a().compareTo(i.b.INITIALIZED) < 0) {
                bs.a(coroutineScope.getY(), null, 1, null);
            } else {
                LifecycleCoroutineScopeImpl.this.getF2639a().a(LifecycleCoroutineScopeImpl.this);
            }
            return kotlin.v.f17480a;
        }
    }

    public final void c() {
        kotlinx.coroutines.f.a(this, Dispatchers.b().getF17501a(), null, new a(null), 2, null);
    }

    @Override // androidx.lifecycle.m
    public void a(p pVar, i.a aVar) {
        kotlin.jvm.internal.j.d(pVar, "source");
        kotlin.jvm.internal.j.d(aVar, "event");
        if (getF2639a().a().compareTo(i.b.DESTROYED) <= 0) {
            getF2639a().b(this);
            bs.a(getY(), null, 1, null);
        }
    }
}

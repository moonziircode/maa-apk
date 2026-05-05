package kotlin.coroutines.b.internal;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: kotlin.c.b.a.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003J\b\u0010\r\u001a\u00020\u000eH\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "completion", "Lkotlin/coroutines/Continuation;", BuildConfig.FLAVOR, "(Lkotlin/coroutines/Continuation;)V", "_context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "intercepted", "releaseIntercepted", BuildConfig.FLAVOR, "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
public abstract class ContinuationImpl extends BaseContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Continuation<Object> f17353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f17354b;

    public ContinuationImpl(Continuation<Object> continuation, CoroutineContext coroutineContext) {
        super(continuation);
        this.f17354b = coroutineContext;
    }

    public ContinuationImpl(Continuation<Object> continuation) {
        this(continuation, continuation != null ? continuation.getF17658b() : null);
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: b */
    public CoroutineContext getF17658b() {
        CoroutineContext coroutineContext = this.f17354b;
        j.a(coroutineContext);
        return coroutineContext;
    }

    public final Continuation<Object> d_() {
        ContinuationImpl continuationImplA = this.f17353a;
        if (continuationImplA == null) {
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) getF17658b().get(ContinuationInterceptor.f17366b);
            if (continuationInterceptor == null || (continuationImplA = continuationInterceptor.a(this)) == null) {
                continuationImplA = this;
            }
            this.f17353a = continuationImplA;
        }
        return continuationImplA;
    }

    @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
    protected void a() {
        Continuation<?> continuation = this.f17353a;
        if (continuation != null && continuation != this) {
            CoroutineContext.b bVar = getF17658b().get(ContinuationInterceptor.f17366b);
            j.a(bVar);
            ((ContinuationInterceptor) bVar).b(continuation);
        }
        this.f17353a = CompletedContinuation.f17352a;
    }
}

package kotlin.coroutines;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: kotlin.c.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ(\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\bH&J\u0014\u0010\u000b\u001a\u00020\f2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0014\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/ContinuationInterceptor;", "Lkotlin/coroutines/CoroutineContext$Element;", "get", "E", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "interceptContinuation", "Lkotlin/coroutines/Continuation;", "T", "continuation", "minusKey", "Lkotlin/coroutines/CoroutineContext;", "releaseInterceptedContinuation", BuildConfig.FLAVOR, "Key", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
public interface ContinuationInterceptor extends CoroutineContext.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f17366b = b.f17367a;

    <T> Continuation<T> a(Continuation<? super T> continuation);

    void b(Continuation<?> continuation);

    /* JADX INFO: renamed from: kotlin.c.e$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/coroutines/ContinuationInterceptor$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlin/coroutines/ContinuationInterceptor;", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
    public static final class b implements CoroutineContext.c<ContinuationInterceptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f17367a = new b();

        private b() {
        }
    }

    /* JADX INFO: renamed from: kotlin.c.e$a */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class a {
        public static <E extends CoroutineContext.b> E a(ContinuationInterceptor continuationInterceptor, CoroutineContext.c<E> cVar) {
            j.d(cVar, "key");
            if (cVar instanceof AbstractCoroutineContextKey) {
                AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) cVar;
                if (!abstractCoroutineContextKey.a(continuationInterceptor.getKey())) {
                    return null;
                }
                E e = (E) abstractCoroutineContextKey.a(continuationInterceptor);
                if (e instanceof CoroutineContext.b) {
                    return e;
                }
                return null;
            }
            if (ContinuationInterceptor.f17366b != cVar) {
                return null;
            }
            Objects.requireNonNull(continuationInterceptor, "null cannot be cast to non-null type E");
            return continuationInterceptor;
        }

        public static CoroutineContext b(ContinuationInterceptor continuationInterceptor, CoroutineContext.c<?> cVar) {
            j.d(cVar, "key");
            if (cVar instanceof AbstractCoroutineContextKey) {
                AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) cVar;
                boolean zA = abstractCoroutineContextKey.a(continuationInterceptor.getKey());
                CoroutineContext coroutineContext = continuationInterceptor;
                if (zA) {
                    CoroutineContext.b bVarA = abstractCoroutineContextKey.a(continuationInterceptor);
                    coroutineContext = continuationInterceptor;
                    if (bVarA != null) {
                        coroutineContext = EmptyCoroutineContext.f17369a;
                    }
                }
                return coroutineContext;
            }
            CoroutineContext coroutineContext2 = continuationInterceptor;
            if (ContinuationInterceptor.f17366b == cVar) {
                coroutineContext2 = EmptyCoroutineContext.f17369a;
            }
            return coroutineContext2;
        }
    }
}

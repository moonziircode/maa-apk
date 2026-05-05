package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt"}, k = 4, mv = {1, 4, 0})
public final class br {
    public static final CompletableJob a(Job job) {
        return bs.a(job);
    }

    public static final void a(CoroutineContext coroutineContext, CancellationException cancellationException) {
        bs.a(coroutineContext, cancellationException);
    }

    public static final void b(CoroutineContext coroutineContext, CancellationException cancellationException) {
        bs.b(coroutineContext, cancellationException);
    }
}

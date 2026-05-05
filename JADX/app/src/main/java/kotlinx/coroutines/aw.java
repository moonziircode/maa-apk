package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0000\u001a.\u0010\u0011\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0000\u001a\u0010\u0010\u0015\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000fH\u0002\u001a\u0019\u0010\u0016\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0080\b\u001a'\u0010\u0019\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0080\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0018\u0010\b\u001a\u00020\t*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n\"\u0018\u0010\u000b\u001a\u00020\t*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n¨\u0006\u001e"}, d2 = {"MODE_ATOMIC", BuildConfig.FLAVOR, "MODE_CANCELLABLE", "getMODE_CANCELLABLE$annotations", "()V", "MODE_CANCELLABLE_REUSABLE", "MODE_UNDISPATCHED", "MODE_UNINITIALIZED", "isCancellableMode", BuildConfig.FLAVOR, "(I)Z", "isReusableMode", "dispatch", BuildConfig.FLAVOR, "T", "Lkotlinx/coroutines/DispatchedTask;", "mode", "resume", "delegate", "Lkotlin/coroutines/Continuation;", "undispatched", "resumeUnconfined", "resumeWithStackTrace", "exception", BuildConfig.FLAVOR, "runUnconfinedEventLoop", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "block", "Lkotlin/Function0;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 4, 0})
public final class aw {
    public static final boolean a(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean b(int i) {
        return i == 2;
    }

    public static final <T> void a(DispatchedTask<? super T> dispatchedTask, int i) {
        if (an.a()) {
            if (!(i != -1)) {
                throw new AssertionError();
            }
        }
        Continuation<? super T> continuationK = dispatchedTask.k();
        boolean z = i == 4;
        if (!z && (continuationK instanceof DispatchedContinuation) && a(i) == a(dispatchedTask.f17512a)) {
            CoroutineDispatcher coroutineDispatcher = ((DispatchedContinuation) continuationK).f17610d;
            CoroutineContext f17658b = continuationK.getF17658b();
            if (coroutineDispatcher.a(f17658b)) {
                coroutineDispatcher.a(f17658b, dispatchedTask);
                return;
            } else {
                a(dispatchedTask);
                return;
            }
        }
        a(dispatchedTask, continuationK, z);
    }

    public static final <T> void a(DispatchedTask<? super T> dispatchedTask, Continuation<? super T> continuation, boolean z) {
        Object objA;
        Object objG = dispatchedTask.g();
        Throwable thC = dispatchedTask.c(objG);
        if (thC != null) {
            Result.a aVar = Result.f17473a;
            objA = kotlin.p.a(thC);
        } else {
            Result.a aVar2 = Result.f17473a;
            objA = dispatchedTask.a(objG);
        }
        Object objE = Result.e(objA);
        if (z) {
            Objects.requireNonNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
            CoroutineContext f17658b = dispatchedContinuation.getF17658b();
            Object objA2 = kotlinx.coroutines.internal.z.a(f17658b, dispatchedContinuation.f17609c);
            try {
                dispatchedContinuation.e.b(objE);
                kotlin.v vVar = kotlin.v.f17480a;
                return;
            } finally {
                kotlinx.coroutines.internal.z.b(f17658b, objA2);
            }
        }
        continuation.b(objE);
    }

    private static final void a(DispatchedTask<?> dispatchedTask) {
        EventLoop eventLoopA = ThreadLocalEventLoop.f17589a.a();
        if (eventLoopA.f()) {
            eventLoopA.a(dispatchedTask);
            return;
        }
        eventLoopA.a(true);
        try {
            a(dispatchedTask, dispatchedTask.k(), true);
            do {
            } while (eventLoopA.e());
        } finally {
            try {
            } finally {
            }
        }
    }
}

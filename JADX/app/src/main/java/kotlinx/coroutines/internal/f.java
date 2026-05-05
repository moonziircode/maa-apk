package kotlinx.coroutines.internal;

import com.karumi.dexter.BuildConfig;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.an;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0006\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b\u001aU\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00152%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a\u0012\u0010\u001d\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00100\bH\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"REUSABLE_CLAIMED", "Lkotlinx/coroutines/internal/Symbol;", "getREUSABLE_CLAIMED$annotations", "()V", "UNDEFINED", "getUNDEFINED$annotations", "executeUnconfined", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/DispatchedContinuation;", "contState", BuildConfig.FLAVOR, "mode", BuildConfig.FLAVOR, "doYield", "block", "Lkotlin/Function0;", BuildConfig.FLAVOR, "resumeCancellableWith", "T", "Lkotlin/coroutines/Continuation;", "result", "Lkotlin/Result;", "onCancellation", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lkotlin/ParameterName;", "name", "cause", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "yieldUndispatched", "kotlinx-coroutines-core"}, k = 2, mv = {1, 4, 0})
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Symbol f17612b = new Symbol("UNDEFINED");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Symbol f17611a = new Symbol("REUSABLE_CLAIMED");

    public static /* synthetic */ void a(Continuation continuation, Object obj, Function1 function1, int i, Object obj2) {
        if ((i & 2) != 0) {
            function1 = (Function1) null;
        }
        a(continuation, obj, function1);
    }

    public static final <T> void a(Continuation<? super T> continuation, Object obj, Function1<? super Throwable, kotlin.v> function1) {
        boolean z;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation.b(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Object objA = kotlinx.coroutines.aa.a(obj, function1);
        if (dispatchedContinuation.f17610d.a(dispatchedContinuation.getF17658b())) {
            dispatchedContinuation.f17608b = objA;
            dispatchedContinuation.f17512a = 1;
            dispatchedContinuation.f17610d.a(dispatchedContinuation.getF17658b(), dispatchedContinuation);
            return;
        }
        an.a();
        EventLoop eventLoopA = ThreadLocalEventLoop.f17589a.a();
        if (eventLoopA.f()) {
            dispatchedContinuation.f17608b = objA;
            dispatchedContinuation.f17512a = 1;
            eventLoopA.a((DispatchedTask<?>) dispatchedContinuation);
            return;
        }
        DispatchedContinuation dispatchedContinuation2 = dispatchedContinuation;
        eventLoopA.a(true);
        try {
            Job job = (Job) dispatchedContinuation.getF17658b().get(Job.f17566b);
            if (job == null || job.e()) {
                z = false;
            } else {
                CancellationException cancellationExceptionM = job.m();
                dispatchedContinuation.a(objA, cancellationExceptionM);
                Result.a aVar = Result.f17473a;
                dispatchedContinuation.b(Result.e(kotlin.p.a((Throwable) cancellationExceptionM)));
                z = true;
            }
            if (!z) {
                CoroutineContext coroutineContextB = dispatchedContinuation.getF17658b();
                Object objA2 = z.a(coroutineContextB, dispatchedContinuation.f17609c);
                try {
                    dispatchedContinuation.e.b(obj);
                    kotlin.v vVar = kotlin.v.f17480a;
                    z.b(coroutineContextB, objA2);
                } catch (Throwable th) {
                    z.b(coroutineContextB, objA2);
                    throw th;
                }
            }
            while (eventLoopA.e()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}

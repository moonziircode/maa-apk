package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.CoroutineStackFrame;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskContext;

/* JADX INFO: renamed from: kotlinx.coroutines.av, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0002\b\u0014J\u001f\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\fJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u000eH ¢\u0006\u0002\b\u001eR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", BuildConfig.FLAVOR, "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelCompletedResult", BuildConfig.FLAVOR, "takenState", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "cancelCompletedResult$kotlinx_coroutines_core", "getExceptionalResult", "state", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "handleFatalException$kotlinx_coroutines_core", "run", "takeState", "takeState$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public abstract class DispatchedTask<T> extends Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17512a;

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T a(Object obj) {
        return obj;
    }

    public void a(Object obj, Throwable th) {
    }

    public abstract Object g();

    public abstract Continuation<T> k();

    public DispatchedTask(int i) {
        this.f17512a = i;
    }

    public Throwable c(Object obj) {
        if (!(obj instanceof CompletedExceptionally)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
        if (completedExceptionally != null) {
            return completedExceptionally.f17674a;
        }
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objE;
        Object objE2;
        CancellationException cancellationExceptionB;
        if (an.a()) {
            if (!(this.f17512a != -1)) {
                throw new AssertionError();
            }
        }
        TaskContext taskContext = this.g;
        Job job = null;
        Throwable th = (Throwable) null;
        try {
            Continuation<T> continuationK = k();
            if (continuationK == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
            }
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuationK;
            Continuation<T> continuation = dispatchedContinuation.e;
            CoroutineContext coroutineContextB = continuation.getF17658b();
            Object objG = g();
            Object objA = kotlinx.coroutines.internal.z.a(coroutineContextB, dispatchedContinuation.f17609c);
            try {
                Throwable thC = c(objG);
                if (thC == null && aw.a(this.f17512a)) {
                    job = (Job) coroutineContextB.get(Job.f17566b);
                }
                if (job != null && !job.e()) {
                    CancellationException cancellationExceptionM = job.m();
                    a(objG, cancellationExceptionM);
                    Result.a aVar = Result.f17473a;
                    if (an.c() && (continuation instanceof CoroutineStackFrame)) {
                        cancellationExceptionB = kotlinx.coroutines.internal.u.b(cancellationExceptionM, (CoroutineStackFrame) continuation);
                    } else {
                        cancellationExceptionB = cancellationExceptionM;
                    }
                    continuation.b(Result.e(kotlin.p.a(cancellationExceptionB)));
                } else if (thC != null) {
                    Result.a aVar2 = Result.f17473a;
                    continuation.b(Result.e(kotlin.p.a(thC)));
                } else {
                    T tA = a(objG);
                    Result.a aVar3 = Result.f17473a;
                    continuation.b(Result.e(tA));
                }
                kotlin.v vVar = kotlin.v.f17480a;
                try {
                    Result.a aVar4 = Result.f17473a;
                    DispatchedTask<T> dispatchedTask = this;
                    taskContext.a();
                    objE2 = Result.e(kotlin.v.f17480a);
                } catch (Throwable th2) {
                    Result.a aVar5 = Result.f17473a;
                    objE2 = Result.e(kotlin.p.a(th2));
                }
                a(th, Result.c(objE2));
            } finally {
                kotlinx.coroutines.internal.z.b(coroutineContextB, objA);
            }
        } catch (Throwable th3) {
            try {
                Result.a aVar6 = Result.f17473a;
                DispatchedTask<T> dispatchedTask2 = this;
                taskContext.a();
                objE = Result.e(kotlin.v.f17480a);
            } catch (Throwable th4) {
                Result.a aVar7 = Result.f17473a;
                objE = Result.e(kotlin.p.a(th4));
            }
            a(th3, Result.c(objE));
        }
    }

    public final void a(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            kotlin.a.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.j.a((Object) th);
        af.a(k().getF17658b(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }
}

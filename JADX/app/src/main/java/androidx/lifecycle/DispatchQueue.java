package androidx.lifecycle;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u0004H\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0007J\b\u0010\u0010\u001a\u00020\fH\u0007J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\tH\u0003J\b\u0010\u0012\u001a\u00020\fH\u0007J\b\u0010\u0013\u001a\u00020\fH\u0007J\b\u0010\u0014\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/DispatchQueue;", BuildConfig.FLAVOR, "()V", "finished", BuildConfig.FLAVOR, "isDraining", "paused", "queue", "Ljava/util/Queue;", "Ljava/lang/Runnable;", "canRun", "dispatchAndEnqueue", BuildConfig.FLAVOR, "context", "Lkotlin/coroutines/CoroutineContext;", "runnable", "drainQueue", "enqueue", "finish", "pause", "resume", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 4, 1})
public final class DispatchQueue {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2705c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2703a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<Runnable> f2706d = new ArrayDeque();

    public final void a() {
        this.f2703a = true;
    }

    public final void b() {
        if (this.f2703a) {
            if (!(!this.f2704b)) {
                throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
            }
            this.f2703a = false;
            d();
        }
    }

    public final void c() {
        this.f2704b = true;
        d();
    }

    public final void d() {
        if (this.f2705c) {
            return;
        }
        try {
            this.f2705c = true;
            while ((!this.f2706d.isEmpty()) && e()) {
                Runnable runnablePoll = this.f2706d.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                }
            }
        } finally {
            this.f2705c = false;
        }
    }

    public final boolean e() {
        return this.f2704b || !this.f2703a;
    }

    public final void a(CoroutineContext coroutineContext, Runnable runnable) {
        kotlin.jvm.internal.j.d(coroutineContext, "context");
        kotlin.jvm.internal.j.d(runnable, "runnable");
        MainCoroutineDispatcher mainCoroutineDispatcherA = Dispatchers.b().a();
        if (mainCoroutineDispatcherA.a(coroutineContext) || e()) {
            mainCoroutineDispatcherA.a(coroutineContext, new a(coroutineContext, runnable));
        } else {
            a(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run", "androidx/lifecycle/DispatchQueue$dispatchAndEnqueue$1$1"}, k = 3, mv = {1, 4, 1})
    static final class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f2708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Runnable f2709c;

        a(CoroutineContext coroutineContext, Runnable runnable) {
            this.f2708b = coroutineContext;
            this.f2709c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DispatchQueue.this.a(this.f2709c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Runnable runnable) {
        if (!this.f2706d.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables".toString());
        }
        d();
    }
}

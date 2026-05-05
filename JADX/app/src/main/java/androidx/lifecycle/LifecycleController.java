package androidx.lifecycle;

import androidx.lifecycle.i;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: androidx.lifecycle.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0007J\u0011\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0082\bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/LifecycleController;", BuildConfig.FLAVOR, "lifecycle", "Landroidx/lifecycle/Lifecycle;", "minState", "Landroidx/lifecycle/Lifecycle$State;", "dispatchQueue", "Landroidx/lifecycle/DispatchQueue;", "parentJob", "Lkotlinx/coroutines/Job;", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/DispatchQueue;Lkotlinx/coroutines/Job;)V", "observer", "Landroidx/lifecycle/LifecycleEventObserver;", "finish", BuildConfig.FLAVOR, "handleDestroy", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 4, 1})
public final class LifecycleController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f2717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f2718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i.b f2719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DispatchQueue f2720d;

    public LifecycleController(i iVar, i.b bVar, DispatchQueue dispatchQueue, final Job job) {
        kotlin.jvm.internal.j.d(iVar, "lifecycle");
        kotlin.jvm.internal.j.d(bVar, "minState");
        kotlin.jvm.internal.j.d(dispatchQueue, "dispatchQueue");
        kotlin.jvm.internal.j.d(job, "parentJob");
        this.f2718b = iVar;
        this.f2719c = bVar;
        this.f2720d = dispatchQueue;
        m mVar = new m() { // from class: androidx.lifecycle.LifecycleController$observer$1
            @Override // androidx.lifecycle.m
            public final void a(p pVar, i.a aVar) {
                kotlin.jvm.internal.j.d(pVar, "source");
                kotlin.jvm.internal.j.d(aVar, "<anonymous parameter 1>");
                i lifecycle = pVar.getLifecycle();
                kotlin.jvm.internal.j.b(lifecycle, "source.lifecycle");
                if (lifecycle.a() == i.b.DESTROYED) {
                    LifecycleController lifecycleController = this.f2637a;
                    Job.a.a(job, null, 1, null);
                    lifecycleController.a();
                } else {
                    i lifecycle2 = pVar.getLifecycle();
                    kotlin.jvm.internal.j.b(lifecycle2, "source.lifecycle");
                    if (lifecycle2.a().compareTo(this.f2637a.f2719c) < 0) {
                        this.f2637a.f2720d.a();
                    } else {
                        this.f2637a.f2720d.b();
                    }
                }
            }
        };
        this.f2717a = mVar;
        if (iVar.a() != i.b.DESTROYED) {
            iVar.a(mVar);
        } else {
            Job.a.a(job, null, 1, null);
            a();
        }
    }

    public final void a() {
        this.f2718b.b(this.f2717a);
        this.f2720d.c();
    }
}

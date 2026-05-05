package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.coroutines.bq, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0003R\u0014\u0010\u0006\u001a\u00020\u0007X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/JobImpl;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableJob;", "parent", "Lkotlinx/coroutines/Job;", "(Lkotlinx/coroutines/Job;)V", "handlesException", BuildConfig.FLAVOR, "getHandlesException$kotlinx_coroutines_core", "()Z", "onCancelComplete", "getOnCancelComplete$kotlinx_coroutines_core", "complete", "completeExceptionally", "exception", BuildConfig.FLAVOR, "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public class JobImpl extends JobSupport implements CompletableJob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f17569a;

    @Override // kotlinx.coroutines.JobSupport
    public boolean V_() {
        return true;
    }

    public JobImpl(Job job) {
        super(true);
        a(job);
        this.f17569a = c();
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: W_, reason: from getter */
    public boolean getF17569a() {
        return this.f17569a;
    }

    private final boolean c() {
        JobSupport jobSupport;
        ChildHandle childHandleP = p();
        if (!(childHandleP instanceof ChildHandleNode)) {
            childHandleP = null;
        }
        ChildHandleNode childHandleNode = (ChildHandleNode) childHandleP;
        if (childHandleNode != null && (jobSupport = (JobSupport) childHandleNode.f17570b) != null) {
            while (!jobSupport.getF17569a()) {
                ChildHandle childHandleP2 = jobSupport.p();
                if (!(childHandleP2 instanceof ChildHandleNode)) {
                    childHandleP2 = null;
                }
                ChildHandleNode childHandleNode2 = (ChildHandleNode) childHandleP2;
                if (childHandleNode2 == null || (jobSupport = (JobSupport) childHandleNode2.f17570b) == null) {
                }
            }
            return true;
        }
        return false;
    }
}

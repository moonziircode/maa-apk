package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.coroutines.bh, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/InactiveNodeList;", "Lkotlinx/coroutines/Incomplete;", "list", "Lkotlinx/coroutines/NodeList;", "(Lkotlinx/coroutines/NodeList;)V", "isActive", BuildConfig.FLAVOR, "()Z", "getList", "()Lkotlinx/coroutines/NodeList;", "toString", BuildConfig.FLAVOR, "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public final class InactiveNodeList implements Incomplete {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NodeList f17561a;

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: b */
    public boolean getF17546a() {
        return false;
    }

    public InactiveNodeList(NodeList nodeList) {
        this.f17561a = nodeList;
    }

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: X_, reason: from getter */
    public NodeList getF17561a() {
        return this.f17561a;
    }

    public String toString() {
        return an.b() ? getF17561a().a("New") : super.toString();
    }
}

package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cx, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/PaymentSetupViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "grandTotal", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getGrandTotal", "()Landroidx/lifecycle/MutableLiveData;", "subTotal", "getSubTotal", "taskList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "getTaskList", "setBill", BuildConfig.FLAVOR, "total", BuildConfig.FLAVOR, "setPromo", "promo", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "setTaskCodes", "tasks", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentSetupViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<Integer> f12455a = new w<>(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<Integer> f12456b = new w<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<List<MaaTask>> f12457c = new w<>();

    public final w<Integer> b() {
        return this.f12455a;
    }

    public final w<Integer> c() {
        return this.f12456b;
    }

    public final void a(MaaRedeemPromoDetail maaRedeemPromoDetail) {
        j.c(maaRedeemPromoDetail, "promo");
        Integer numA = this.f12455a.a();
        if (numA == null || j.a(numA.intValue(), 0) <= 0) {
            return;
        }
        this.f12456b.b(Integer.valueOf(numA.intValue() - ((int) maaRedeemPromoDetail.getTotalPromo())));
    }

    public final void a(double d2) {
        this.f12455a.b(Integer.valueOf((int) d2));
        this.f12456b.b(this.f12455a.a());
    }

    public final void a(List<MaaTask> list) {
        j.c(list, "tasks");
        this.f12457c.b(list);
    }
}

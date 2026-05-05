package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ar, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDropoffScanCariViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "errorInput", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorInput", "()Landroidx/lifecycle/MutableLiveData;", "errorMessage", "getErrorMessage", "inputtedText", "getInputtedText", "setWaybillInputValue", BuildConfig.FLAVOR, "waybill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffScanCariViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<String> f12170a = new w<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<String> f12171b = new w<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<String> f12172c = new w<>();

    public final w<String> b() {
        return this.f12170a;
    }

    public final w<String> c() {
        return this.f12171b;
    }

    public final w<String> e() {
        return this.f12172c;
    }

    public final void a(String str) {
        j.c(str, "waybill");
        this.f12171b.b(str);
    }
}

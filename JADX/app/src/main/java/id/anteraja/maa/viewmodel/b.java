package id.anteraja.maa.viewmodel;

import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaSummaryApi;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static void a(MaaHomeViewModel maaHomeViewModel, MaaSummaryApi maaSummaryApi) {
        maaHomeViewModel.f16780a = maaSummaryApi;
    }

    public static void a(MaaHomeViewModel maaHomeViewModel, MaaAgentApi maaAgentApi) {
        maaHomeViewModel.f16781b = maaAgentApi;
    }

    public static void a(MaaHomeViewModel maaHomeViewModel, MaaDropoffApi maaDropoffApi) {
        maaHomeViewModel.f16782c = maaDropoffApi;
    }

    public static void a(MaaHomeViewModel maaHomeViewModel, CommissionApi commissionApi) {
        maaHomeViewModel.f16783d = commissionApi;
    }
}

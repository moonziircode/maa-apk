package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaTaskApi;

/* JADX INFO: loaded from: classes2.dex */
public final class ah {
    public static void a(MaaCreateOrderViewModel maaCreateOrderViewModel, MaaDropoffApi maaDropoffApi) {
        maaCreateOrderViewModel.f12110a = maaDropoffApi;
    }

    public static void a(MaaCreateOrderViewModel maaCreateOrderViewModel, MaaTaskApi maaTaskApi) {
        maaCreateOrderViewModel.f12111b = maaTaskApi;
    }
}

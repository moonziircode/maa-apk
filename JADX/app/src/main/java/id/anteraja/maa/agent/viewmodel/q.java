package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaFileGwApi;

/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public static void a(DeliveryViewModel deliveryViewModel, MaaAgentApi maaAgentApi) {
        deliveryViewModel.f12611a = maaAgentApi;
    }

    public static void a(DeliveryViewModel deliveryViewModel, BusinessApi businessApi) {
        deliveryViewModel.f12612b = businessApi;
    }

    public static void a(DeliveryViewModel deliveryViewModel, MaaFileGwApi maaFileGwApi) {
        deliveryViewModel.f12613c = maaFileGwApi;
    }

    public static void a(DeliveryViewModel deliveryViewModel, MaaDropoffApi maaDropoffApi) {
        deliveryViewModel.f12614d = maaDropoffApi;
    }
}

package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.MaaAgentApi;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    public static void a(DeliveryMonitorViewModel deliveryMonitorViewModel, BusinessApi businessApi) {
        deliveryMonitorViewModel.f12599a = businessApi;
    }

    public static void a(DeliveryMonitorViewModel deliveryMonitorViewModel, MaaAgentApi maaAgentApi) {
        deliveryMonitorViewModel.f12600b = maaAgentApi;
    }
}

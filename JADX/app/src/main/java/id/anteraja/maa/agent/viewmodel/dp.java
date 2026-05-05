package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.DeliveryApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;

/* JADX INFO: loaded from: classes2.dex */
public final class dp {
    public static void a(TasklistViewModel tasklistViewModel, MaaDropoffApi maaDropoffApi) {
        tasklistViewModel.f12525a = maaDropoffApi;
    }

    public static void a(TasklistViewModel tasklistViewModel, BusinessApi businessApi) {
        tasklistViewModel.f12526b = businessApi;
    }

    public static void a(TasklistViewModel tasklistViewModel, DeliveryApi deliveryApi) {
        tasklistViewModel.f12527c = deliveryApi;
    }
}

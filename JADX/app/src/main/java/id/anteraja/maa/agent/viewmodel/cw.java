package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaPaymentApi;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    public static void a(PaymentMethodViewModel paymentMethodViewModel, MaaPaymentApi maaPaymentApi) {
        paymentMethodViewModel.f12446a = maaPaymentApi;
    }

    public static void a(PaymentMethodViewModel paymentMethodViewModel, MaaAgentApi maaAgentApi) {
        paymentMethodViewModel.f12447b = maaAgentApi;
    }
}

package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaPaymentApi;

/* JADX INFO: loaded from: classes2.dex */
public final class cu {
    public static void a(PaymentClaimViewModel paymentClaimViewModel, MaaPaymentApi maaPaymentApi) {
        paymentClaimViewModel.f12424a = maaPaymentApi;
    }

    public static void a(PaymentClaimViewModel paymentClaimViewModel, MaaAgentApi maaAgentApi) {
        paymentClaimViewModel.f12425b = maaAgentApi;
    }

    public static void a(PaymentClaimViewModel paymentClaimViewModel, MaaDropoffApi maaDropoffApi) {
        paymentClaimViewModel.f12426c = maaDropoffApi;
    }
}

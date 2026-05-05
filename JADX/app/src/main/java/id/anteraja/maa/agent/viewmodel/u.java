package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaTaskApi;

/* JADX INFO: loaded from: classes2.dex */
public final class u {
    public static void a(DropoffClaimViewModel dropoffClaimViewModel, MaaDropoffApi maaDropoffApi) {
        dropoffClaimViewModel.f12640a = maaDropoffApi;
    }

    public static void a(DropoffClaimViewModel dropoffClaimViewModel, MaaTaskApi maaTaskApi) {
        dropoffClaimViewModel.f12641b = maaTaskApi;
    }
}

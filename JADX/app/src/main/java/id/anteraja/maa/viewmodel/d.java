package id.anteraja.maa.viewmodel;

import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.network.MaaMainApi;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static void a(MaaMainHomeViewModel maaMainHomeViewModel, MaaAgentApi maaAgentApi) {
        maaMainHomeViewModel.f16803a = maaAgentApi;
    }

    public static void a(MaaMainHomeViewModel maaMainHomeViewModel, MaaMainApi maaMainApi) {
        maaMainHomeViewModel.f16804b = maaMainApi;
    }

    public static void a(MaaMainHomeViewModel maaMainHomeViewModel, MaaTaskApi maaTaskApi) {
        maaMainHomeViewModel.f16805c = maaTaskApi;
    }
}

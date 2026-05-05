package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.BackendService;
import id.anteraja.maa.agent.network.MaaCasApi;
import id.anteraja.maa.agent.network.MaaGatewayApi;

/* JADX INFO: loaded from: classes2.dex */
public final class bc {
    public static void a(MaaLoginViewModel maaLoginViewModel, BackendService backendService) {
        maaLoginViewModel.f12224a = backendService;
    }

    public static void a(MaaLoginViewModel maaLoginViewModel, MaaCasApi maaCasApi) {
        maaLoginViewModel.f12225b = maaCasApi;
    }

    public static void a(MaaLoginViewModel maaLoginViewModel, MaaGatewayApi maaGatewayApi) {
        maaLoginViewModel.f12226c = maaGatewayApi;
    }
}

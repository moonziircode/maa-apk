package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.MaaHistoryApi;
import id.anteraja.maa.agent.network.MaaTaskApi;

/* JADX INFO: loaded from: classes2.dex */
public final class z {
    public static void a(MaaAddressBookViewModel maaAddressBookViewModel, MaaHistoryApi maaHistoryApi) {
        maaAddressBookViewModel.f12683a = maaHistoryApi;
    }

    public static void a(MaaAddressBookViewModel maaAddressBookViewModel, MaaTaskApi maaTaskApi) {
        maaAddressBookViewModel.f12684b = maaTaskApi;
    }
}

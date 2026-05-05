package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.printer.MaaPrinterManager;

/* JADX INFO: loaded from: classes2.dex */
public final class at {
    public static void a(MaaDropoffScanViewModel maaDropoffScanViewModel, MaaDropoffApi maaDropoffApi) {
        maaDropoffScanViewModel.f12173a = maaDropoffApi;
    }

    public static void a(MaaDropoffScanViewModel maaDropoffScanViewModel, MaaPrinterManager maaPrinterManager) {
        maaDropoffScanViewModel.f12174b = maaPrinterManager;
    }
}

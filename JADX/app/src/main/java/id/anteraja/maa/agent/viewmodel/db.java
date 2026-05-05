package id.anteraja.maa.agent.viewmodel;

import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.printer.MaaPrinterManager;

/* JADX INFO: loaded from: classes2.dex */
public final class db {
    public static void a(PrintViewModel printViewModel, MaaDropoffApi maaDropoffApi) {
        printViewModel.f12467a = maaDropoffApi;
    }

    public static void a(PrintViewModel printViewModel, MaaPrinterManager maaPrinterManager) {
        printViewModel.f12468b = maaPrinterManager;
    }
}

package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.response.MaaGetLabelResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.printer.utils.MaaTemplateManager;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.printer.MaaPrinterManager;
import id.anteraja.printer.OnPrintingListener;
import io.b.d.d;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cc, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020,J\u0006\u00100\u001a\u00020\u0005J\u0006\u00101\u001a\u00020\u0005J\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\u000e\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u000206J\u0010\u00107\u001a\u00020,2\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010:\u001a\u00020,2\u0006\u0010;\u001a\u00020<H\u0002J\u0016\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u000fJ\u0016\u0010@\u001a\u00020,2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000fJ\u0006\u0010B\u001a\u00020,J\u000e\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020'R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0007R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007¨\u0006E"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "awb", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAwb", "()Landroidx/lifecycle/MutableLiveData;", "dimensionWeight", "getDimensionWeight", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMsg", "getErrorMsg", "isAwbChecked", BuildConfig.FLAVOR, "isProgressRunning", "isResiChecked", "isSuccess", "itemName", "getItemName", "labelResponse", "Lid/anteraja/maa/agent/model/LabelResponse;", "getLabelResponse", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "printerManager", "Lid/anteraja/printer/MaaPrinterManager;", "getPrinterManager", "()Lid/anteraja/printer/MaaPrinterManager;", "setPrinterManager", "(Lid/anteraja/printer/MaaPrinterManager;)V", "productCode", "getProductCode", "serah", "Lid/anteraja/maa/agent/model/MaaTask;", "getSerah", "startPrinting", "getStartPrinting", "addOnPrintingListener", BuildConfig.FLAVOR, "listener", "Lid/anteraja/printer/OnPrintingListener;", "getLabel", "getRecipientName", "getRecipientPhone", "getShipperName", "getShipperPhone", "isDimensiNull", "item", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "onGetLabelFailed", "e", BuildConfig.FLAVOR, "onGetLabelSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaGetLabelResponseBody;", "print", "printAwb", "printResi", "printSetup", "resi", "removeOnPrintingListener", "setSerah", "mSerah", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSerahInfoViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPrinterManager f12344b;
    private io.b.b.b j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<MaaTask> f12345c = new w<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12346d = new w<>();
    private final w<String> e = new w<>();
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<String> h = new w<>();
    private final w<Boolean> i = new w<>(false);
    private final w<LabelResponse> k = new w<>();
    private final w<Boolean> l = new w<>(false);
    private final w<Boolean> m = new w<>(false);
    private final w<Boolean> n = new w<>(false);
    private final w<Boolean> o = new w<>(false);

    public final w<String> b() {
        return this.f12346d;
    }

    public final w<String> c() {
        return this.e;
    }

    public final w<String> e() {
        return this.f;
    }

    public final w<String> f() {
        return this.g;
    }

    public final w<String> g() {
        return this.h;
    }

    public final w<Boolean> h() {
        return this.l;
    }

    public final w<Boolean> i() {
        return this.o;
    }

    public final void a(boolean z, boolean z2) throws UnsupportedEncodingException {
        this.m.b(Boolean.valueOf(z));
        this.n.b(Boolean.valueOf(z2));
        this.o.b(true);
        b(z, z2);
    }

    public final void b(boolean z, boolean z2) throws UnsupportedEncodingException {
        String orderSource;
        Double packingPrice;
        String taskCode;
        String taskCode2;
        if (id.anteraja.printer.b.a.b().length() == 0) {
            this.h.b("Anda belum memilih default printer");
            return;
        }
        MaaPrinterManager maaPrinterManager = this.f12344b;
        if (maaPrinterManager == null) {
            j.b("printerManager");
        }
        maaPrinterManager.a(id.anteraja.printer.b.a.b());
        MaaTask maaTaskA = this.f12345c.a();
        if (maaTaskA == null) {
            j.a();
        }
        if (j.a((Object) maaTaskA.getOrderSource(), (Object) "CORE")) {
            MaaTask maaTaskA2 = this.f12345c.a();
            if (maaTaskA2 == null) {
                j.a();
            }
            orderSource = maaTaskA2.getClientName();
        } else {
            MaaTask maaTaskA3 = this.f12345c.a();
            if (maaTaskA3 == null) {
                j.a();
            }
            orderSource = maaTaskA3.getOrderSource();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        LabelResponse labelResponseA = this.k.a();
        if (labelResponseA != null) {
            String str = BuildConfig.FLAVOR;
            if (z) {
                j.a((Object) labelResponseA, "dataLabel");
                MaaTask maaTaskA4 = this.f12345c.a();
                arrayList.addAll(new MaaTemplateManager(labelResponseA, (maaTaskA4 == null || (taskCode2 = maaTaskA4.getTaskCode()) == null) ? BuildConfig.FLAVOR : taskCode2, orderSource, null, 8, null).a());
            }
            if (z2) {
                MaaTask maaTaskA5 = this.f12345c.a();
                Double insurancePrice = null;
                if ((maaTaskA5 != null ? maaTaskA5.getPackingPrice() : null) == null) {
                    packingPrice = Double.valueOf(0.0d);
                } else {
                    MaaTask maaTaskA6 = this.f12345c.a();
                    packingPrice = maaTaskA6 != null ? maaTaskA6.getPackingPrice() : null;
                }
                MaaTask maaTaskA7 = this.f12345c.a();
                if ((maaTaskA7 != null ? maaTaskA7.getInsurancePrice() : null) == null) {
                    insurancePrice = Double.valueOf(0.0d);
                } else {
                    MaaTask maaTaskA8 = this.f12345c.a();
                    if (maaTaskA8 != null) {
                        insurancePrice = maaTaskA8.getInsurancePrice();
                    }
                }
                MaaTask maaTaskA9 = this.f12345c.a();
                if (maaTaskA9 == null) {
                    j.a();
                }
                double deliveryPrice = maaTaskA9.getDeliveryPrice();
                if (packingPrice == null) {
                    j.a();
                }
                double dDoubleValue = deliveryPrice + packingPrice.doubleValue();
                if (insurancePrice == null) {
                    j.a();
                }
                double dDoubleValue2 = dDoubleValue + insurancePrice.doubleValue();
                j.a((Object) labelResponseA, "dataLabel");
                MaaTask maaTaskA10 = this.f12345c.a();
                if (maaTaskA10 != null && (taskCode = maaTaskA10.getTaskCode()) != null) {
                    str = taskCode;
                }
                arrayList.addAll(new MaaTemplateManager(labelResponseA, str, orderSource, Integer.valueOf((int) dDoubleValue2)).b());
            }
        }
        MaaPrinterManager maaPrinterManager2 = this.f12344b;
        if (maaPrinterManager2 == null) {
            j.b("printerManager");
        }
        maaPrinterManager2.a(arrayList);
    }

    public final void a(MaaTask maaTask) {
        String string;
        j.c(maaTask, "mSerah");
        MaaDropoffItem maaDropoffItem = maaTask.getItems().get(0);
        j.a((Object) maaDropoffItem, "mSerah.items[0]");
        MaaDropoffItem maaDropoffItem2 = maaDropoffItem;
        this.f12345c.b(maaTask);
        this.f12346d.b(CommonLib.f16471b.a().getString(b.l.aq, maaTask.getWaybillNo()));
        this.e.b(CommonLib.f16471b.a().getString(b.l.aO, maaDropoffItem2.getItemName()));
        this.f.b(CommonLib.f16471b.a().getString(b.l.ba, maaTask.getProductCode()));
        w<String> wVar = this.g;
        if (a(maaDropoffItem2)) {
            string = CommonLib.f16471b.a().getString(b.l.at, String.valueOf(maaTask.getParcelTotalWeight()));
        } else {
            string = CommonLib.f16471b.a().getString(b.l.aF, String.valueOf(maaDropoffItem2.getLength()), String.valueOf(maaDropoffItem2.getWidth()), String.valueOf(maaDropoffItem2.getHeight()), String.valueOf(maaTask.getParcelTotalWeight()));
        }
        wVar.b(string);
    }

    public final boolean a(MaaDropoffItem maaDropoffItem) {
        j.c(maaDropoffItem, "item");
        return maaDropoffItem.getLength() == null || maaDropoffItem.getWidth() == null || maaDropoffItem.getHeight() == null;
    }

    public final String j() {
        MaaTask maaTaskA = this.f12345c.a();
        if (maaTaskA == null) {
            j.a();
        }
        return maaTaskA.getRecipientInfo().getName();
    }

    public final String k() {
        StringUtils stringUtils = StringUtils.f16651a;
        MaaTask maaTaskA = this.f12345c.a();
        if (maaTaskA == null) {
            j.a();
        }
        return stringUtils.e(maaTaskA.getRecipientInfo().getPhone());
    }

    public final String l() {
        MaaTask maaTaskA = this.f12345c.a();
        if (maaTaskA == null) {
            j.a();
        }
        return maaTaskA.getShipperInfo().getName();
    }

    public final String m() {
        StringUtils stringUtils = StringUtils.f16651a;
        MaaTask maaTaskA = this.f12345c.a();
        if (maaTaskA == null) {
            j.a();
        }
        return stringUtils.e(maaTaskA.getShipperInfo().getPhone());
    }

    public final void n() {
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.i.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12343a;
        if (maaDropoffApi == null) {
            j.b("orderApi");
        }
        MaaTask maaTaskA = this.f12345c.a();
        if (maaTaskA == null) {
            j.a();
        }
        String taskCode = maaTaskA.getTaskCode();
        if (taskCode == null) {
            j.a();
        }
        this.j = maaDropoffApi.b(taskCode, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cc$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaGetLabelResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<MaaGetLabelResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaGetLabelResponseBody maaGetLabelResponseBody) {
            MaaSerahInfoViewModel maaSerahInfoViewModel = MaaSerahInfoViewModel.this;
            j.a((Object) maaGetLabelResponseBody, "it");
            maaSerahInfoViewModel.a(maaGetLabelResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cc$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSerahInfoViewModel maaSerahInfoViewModel = MaaSerahInfoViewModel.this;
            j.a((Object) th, "it");
            maaSerahInfoViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaGetLabelResponseBody maaGetLabelResponseBody) {
        if (j.a((Object) maaGetLabelResponseBody.getInfo(), (Object) "OK")) {
            this.k.b(maaGetLabelResponseBody.getContent());
            this.i.b(false);
            this.l.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void a(OnPrintingListener onPrintingListener) {
        j.c(onPrintingListener, "listener");
        MaaPrinterManager maaPrinterManager = this.f12344b;
        if (maaPrinterManager == null) {
            j.b("printerManager");
        }
        maaPrinterManager.a(onPrintingListener);
    }

    public final void o() {
        MaaPrinterManager maaPrinterManager = this.f12344b;
        if (maaPrinterManager == null) {
            j.b("printerManager");
        }
        maaPrinterManager.a();
    }
}

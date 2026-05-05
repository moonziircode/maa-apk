package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.response.MaaCreateTaskResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.printer.utils.MaaTemplateManager;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.printer.MaaPrinterManager;
import id.anteraja.printer.OnPrintingListener;
import io.b.d.d;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.as, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\b\u0010,\u001a\u00020)H\u0014J\u0010\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020)2\u0006\u00101\u001a\u000202H\u0002J\u0006\u00103\u001a\u00020)J\u0016\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001eJ\u0006\u00106\u001a\u00020)J\u000e\u00107\u001a\u00020)2\u0006\u00108\u001a\u00020\u0004J\u000e\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0007J\u000e\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020\u000bJ\u000e\u0010=\u001a\u00020)2\u0006\u0010>\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDropoffScanViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentStaffId", BuildConfig.FLAVOR, "currentLabel", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/LabelResponse;", "getCurrentLabel", "()Landroidx/lifecycle/MutableLiveData;", "currentTask", "Lid/anteraja/maa/agent/model/MaaTask;", "getCurrentTask", "disposable", "Lio/reactivex/disposables/Disposable;", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errorInput", "getErrorInput", "errorMessage", "getErrorMessage", "errorMsg", "getErrorMsg", "inputedText", "getInputedText", "isProgressRunning", BuildConfig.FLAVOR, "isSuccess", "printerManager", "Lid/anteraja/printer/MaaPrinterManager;", "getPrinterManager", "()Lid/anteraja/printer/MaaPrinterManager;", "setPrinterManager", "(Lid/anteraja/printer/MaaPrinterManager;)V", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "addOnPrintingListener", BuildConfig.FLAVOR, "listener", "Lid/anteraja/printer/OnPrintingListener;", "onCleared", "onCompleteTaskFailed", "e", BuildConfig.FLAVOR, "onCompleteTaskSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "print", "printAwb", "printResi", "removeOnPrintingListener", "scanAWB", "awb", "setCurrentLabel", "label", "setCurrentTask", "task", "setWaybillInputValue", "waybill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffScanViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPrinterManager f12174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12176d;
    private final w<Boolean> e = new w<>(false);
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<LabelResponse> h = new w<>();
    private final w<MaaTask> i = new w<>();
    private final w<Boolean> j = new w<>(false);
    private final w<String> k = new w<>(BuildConfig.FLAVOR);
    private final w<String> l = new w<>();
    private final String m;

    public MaaDropoffScanViewModel() {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        this.m = maaUserA.getAgentStaffId();
    }

    public final w<Boolean> b() {
        return this.e;
    }

    public final w<String> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.g;
    }

    public final w<String> f() {
        return this.k;
    }

    public final w<String> g() {
        return this.l;
    }

    public final void a(boolean z, boolean z2) throws UnsupportedEncodingException {
        String orderSource;
        Double packingPrice;
        Double insurancePrice;
        String taskCode;
        String taskCode2;
        if (id.anteraja.printer.b.a.b().length() == 0) {
            this.g.b("Anda belum memilih default printer");
            return;
        }
        MaaPrinterManager maaPrinterManager = this.f12174b;
        if (maaPrinterManager == null) {
            j.b("printerManager");
        }
        maaPrinterManager.a(id.anteraja.printer.b.a.b());
        MaaTask maaTaskA = this.i.a();
        if (j.a((Object) (maaTaskA != null ? maaTaskA.getOrderSource() : null), (Object) "CORE")) {
            MaaTask maaTaskA2 = this.i.a();
            if (maaTaskA2 == null) {
                j.a();
            }
            orderSource = maaTaskA2.getClientName();
        } else {
            MaaTask maaTaskA3 = this.i.a();
            if (maaTaskA3 == null) {
                j.a();
            }
            orderSource = maaTaskA3.getOrderSource();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        LabelResponse labelResponseA = this.h.a();
        if (labelResponseA != null) {
            String str = BuildConfig.FLAVOR;
            if (z) {
                j.a((Object) labelResponseA, "dataLabel");
                MaaTask maaTaskA4 = this.i.a();
                arrayList.addAll(new MaaTemplateManager(labelResponseA, (maaTaskA4 == null || (taskCode2 = maaTaskA4.getTaskCode()) == null) ? BuildConfig.FLAVOR : taskCode2, orderSource, null, 8, null).a());
            }
            if (z2) {
                MaaTask maaTaskA5 = this.i.a();
                if ((maaTaskA5 != null ? maaTaskA5.getPackingPrice() : null) == null) {
                    packingPrice = Double.valueOf(0.0d);
                } else {
                    MaaTask maaTaskA6 = this.i.a();
                    packingPrice = maaTaskA6 != null ? maaTaskA6.getPackingPrice() : null;
                }
                MaaTask maaTaskA7 = this.i.a();
                if ((maaTaskA7 != null ? maaTaskA7.getInsurancePrice() : null) == null) {
                    insurancePrice = Double.valueOf(0.0d);
                } else {
                    MaaTask maaTaskA8 = this.i.a();
                    insurancePrice = maaTaskA8 != null ? maaTaskA8.getInsurancePrice() : null;
                }
                MaaTask maaTaskA9 = this.i.a();
                Double dValueOf = maaTaskA9 != null ? Double.valueOf(maaTaskA9.getDeliveryPrice()) : null;
                if (dValueOf == null) {
                    j.a();
                }
                double dDoubleValue = dValueOf.doubleValue();
                if (packingPrice == null) {
                    j.a();
                }
                double dDoubleValue2 = dDoubleValue + packingPrice.doubleValue();
                if (insurancePrice == null) {
                    j.a();
                }
                double dDoubleValue3 = dDoubleValue2 + insurancePrice.doubleValue();
                j.a((Object) labelResponseA, "dataLabel");
                MaaTask maaTaskA10 = this.i.a();
                if (maaTaskA10 != null && (taskCode = maaTaskA10.getTaskCode()) != null) {
                    str = taskCode;
                }
                arrayList.addAll(new MaaTemplateManager(labelResponseA, str, orderSource, Integer.valueOf((int) dDoubleValue3)).b());
            }
        }
        MaaPrinterManager maaPrinterManager2 = this.f12174b;
        if (maaPrinterManager2 == null) {
            j.b("printerManager");
        }
        maaPrinterManager2.a(arrayList);
    }

    public final void a(String str) {
        j.c(str, "waybill");
        this.k.b(str);
    }

    public final void a(LabelResponse labelResponse) {
        j.c(labelResponse, "label");
        this.h.b(labelResponse);
    }

    public final void a(MaaTask maaTask) {
        j.c(maaTask, "task");
        this.i.b(maaTask);
    }

    public final void c(String str) {
        j.c(str, "awb");
        Boolean boolA = this.j.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.j.b(true);
        LabelResponse labelResponseA = this.h.a();
        if (labelResponseA == null) {
            j.a();
        }
        Objects.requireNonNull(labelResponseA.getWaybill(), "null cannot be cast to non-null type kotlin.CharSequence");
        String str2 = str;
        if (!j.a((Object) n.b((CharSequence) r0).toString(), (Object) n.b((CharSequence) str2).toString())) {
            this.f.b("AWB tidak sesuai");
            this.j.b(false);
            return;
        }
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12173a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        io.b.b.b bVarA = maaDropoffApi.d(n.b((CharSequence) str2).toString(), this.m, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        this.f12176d = bVarA;
        io.b.b.a aVar = this.f12175c;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.as$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<MaaCreateTaskResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
            MaaDropoffScanViewModel maaDropoffScanViewModel = MaaDropoffScanViewModel.this;
            j.a((Object) maaCreateTaskResponseBody, "it");
            maaDropoffScanViewModel.a(maaCreateTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.as$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffScanViewModel maaDropoffScanViewModel = MaaDropoffScanViewModel.this;
            j.a((Object) th, "it");
            maaDropoffScanViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
        this.e.b(Boolean.valueOf(j.a((Object) maaCreateTaskResponseBody.getInfo(), (Object) "OK")));
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.g;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.j.b(false);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12175c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void a(OnPrintingListener onPrintingListener) {
        j.c(onPrintingListener, "listener");
        MaaPrinterManager maaPrinterManager = this.f12174b;
        if (maaPrinterManager == null) {
            j.b("printerManager");
        }
        maaPrinterManager.a(onPrintingListener);
    }

    public final void h() {
        MaaPrinterManager maaPrinterManager = this.f12174b;
        if (maaPrinterManager == null) {
            j.b("printerManager");
        }
        maaPrinterManager.a();
    }
}

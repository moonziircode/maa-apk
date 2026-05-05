package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.BulkyTask;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaRecipient;
import id.anteraja.maa.agent.model.MaaShipper;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.UpdateBulkyResponse;
import id.anteraja.maa.agent.model.request.UpdateBulkyTaskReqBody;
import id.anteraja.maa.agent.model.response.BulkyResponseBody;
import id.anteraja.maa.agent.model.response.CompleteBulkyResponse;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010N\u001a\u00020OJ\u0006\u0010P\u001a\u00020OJ\u0006\u0010Q\u001a\u00020OJ\u000e\u0010R\u001a\u00020O2\u0006\u0010S\u001a\u00020\u001eJ\u0006\u0010T\u001a\u00020\u0007J\u0006\u0010U\u001a\u00020\u0007J\u001e\u0010V\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004J\u0006\u0010Z\u001a\u00020\u0007J\u0010\u0010[\u001a\u00020O2\u0006\u0010\\\u001a\u00020]H\u0002J\u0010\u0010^\u001a\u00020O2\u0006\u0010_\u001a\u00020`H\u0002J\u000e\u0010a\u001a\u00020O2\u0006\u0010\\\u001a\u00020]J\u000e\u0010b\u001a\u00020O2\u0006\u0010_\u001a\u00020cJ\u000e\u0010d\u001a\u00020O2\u0006\u0010\\\u001a\u00020]J\u000e\u0010e\u001a\u00020O2\u0006\u0010_\u001a\u00020fJ\u0016\u0010g\u001a\u00020O2\u0006\u0010h\u001a\u00020@2\u0006\u0010S\u001a\u00020\u001eJ\u0016\u0010i\u001a\u00020O2\u0006\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020kJ\u0006\u0010m\u001a\u00020OJ\b\u0010n\u001a\u00020OH\u0002J\u0006\u0010o\u001a\u00020OR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\tR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\tR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\tR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\tR\u001a\u0010,\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\tR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\tR\u001a\u00105\u001a\u000206X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\tR\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\tR\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\tR'\u0010D\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020@0\u000bj\b\u0012\u0004\u0012\u00020@`\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\tR\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\tR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\tR\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\tR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\t¨\u0006p"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentDistrict", BuildConfig.FLAVOR, "allowUpdate", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAllowUpdate", "()Landroidx/lifecycle/MutableLiveData;", "bulkyList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/BulkyTask;", "Lkotlin/collections/ArrayList;", "claimInfo", "getClaimInfo", "setClaimInfo", "(Landroidx/lifecycle/MutableLiveData;)V", "completeStat", "getCompleteStat", "disposableGetTask", "Lio/reactivex/disposables/Disposable;", "disposableScan", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "editIndex", BuildConfig.FLAVOR, "getEditIndex", "errHeight", "getErrHeight", "errLength", "getErrLength", "errWeight", "getErrWeight", "errWidth", "getErrWidth", "errorMessage", "getErrorMessage", "height", "getHeight", "isProgressRunning", "()Z", "setProgressRunning", "(Z)V", "itemDetail", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "getItemDetail", "length", "getLength", "newRates", "Lid/anteraja/maa/agent/model/request/UpdateBulkyTaskReqBody;", "getNewRates", "()Lid/anteraja/maa/agent/model/request/UpdateBulkyTaskReqBody;", "setNewRates", "(Lid/anteraja/maa/agent/model/request/UpdateBulkyTaskReqBody;)V", "priceText", "getPriceText", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskDetail", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "getTaskDetail", "updateSuccess", "getUpdateSuccess", "validatedList", "getValidatedList", "wCharge", "getWCharge", "wVol", "getWVol", "weight", "getWeight", "width", "getWidth", "clearClaimInfo", BuildConfig.FLAVOR, "clearErrInfo", "completeBulky", "deleteTask", "position", "isDataValid", "isDimensionValid", "isNumberValid", "l", "w", "h", "isWeightValid", "onCompleteTaskFailed", "e", BuildConfig.FLAVOR, "onCompleteTaskSuccess", "response", "Lid/anteraja/maa/agent/model/response/BulkyResponseBody;", "onUpdateRatesFailed", "onUpdateRatesSuccess", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "onUpdateTaskFailed", "onUpdateTaskSuccess", "Lid/anteraja/maa/agent/model/UpdateBulkyResponse;", "setTaskDetail", "task", "setVolumetric", "weightCharge", BuildConfig.FLAVOR, "weightVol", "updateRates", "updateTaskList", "updateTaskRemote", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimBulkyViewModel extends MaaAgentViewModel {
    private final w<Boolean> A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12562d;
    private final w<ArrayList<TaskBulkyDetail>> e;
    private final ArrayList<BulkyTask> f;
    private final w<String> g;
    private final w<String> h;
    private final w<String> i;
    private final w<String> j;
    private final w<String> k;
    private final w<String> l;
    private final w<String> m;
    private final w<String> n;
    private final w<String> o;
    private final w<String> p;
    private final w<String> q;
    private final w<String> r;
    private w<String> s;
    private final w<TaskBulkyDetail> t;
    private final w<MaaDropoffItem> u;
    private final w<Integer> v;
    private UpdateBulkyTaskReqBody w;
    private final w<Boolean> x;
    private boolean y;
    private final w<Boolean> z;

    public ClaimBulkyViewModel() {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        this.f12562d = maaUserA.getAgentShopDistrict();
        this.e = new w<>(new ArrayList());
        this.f = new ArrayList<>();
        this.g = new w<>();
        this.h = new w<>();
        this.i = new w<>();
        this.j = new w<>();
        this.k = new w<>();
        this.l = new w<>();
        this.m = new w<>();
        this.n = new w<>();
        this.o = new w<>();
        this.p = new w<>();
        this.q = new w<>();
        this.r = new w<>();
        this.s = new w<>();
        w<TaskBulkyDetail> wVar = new w<>();
        this.t = wVar;
        w<MaaDropoffItem> wVar2 = new w<>();
        this.u = wVar2;
        this.v = new w<>();
        MaaDropoffItem maaDropoffItemA = wVar2.a();
        double weight = maaDropoffItemA != null ? maaDropoffItemA.getWeight() : 0.0d;
        TaskBulkyDetail taskBulkyDetailA = wVar.a();
        this.w = new UpdateBulkyTaskReqBody(weight, taskBulkyDetailA != null ? taskBulkyDetailA.getDlvPrice() : 0.0d);
        this.x = new w<>();
        this.z = new w<>(false);
        this.A = new w<>(false);
    }

    public final w<ArrayList<TaskBulkyDetail>> b() {
        return this.e;
    }

    public final w<String> c() {
        return this.g;
    }

    public final w<String> e() {
        return this.h;
    }

    public final w<String> f() {
        return this.i;
    }

    public final w<String> g() {
        return this.j;
    }

    public final w<String> h() {
        return this.k;
    }

    public final w<String> i() {
        return this.l;
    }

    public final w<String> j() {
        return this.m;
    }

    public final w<String> k() {
        return this.n;
    }

    public final w<String> l() {
        return this.o;
    }

    public final w<String> m() {
        return this.p;
    }

    public final w<String> n() {
        return this.q;
    }

    public final w<String> o() {
        return this.r;
    }

    public final w<String> p() {
        return this.s;
    }

    public final w<TaskBulkyDetail> q() {
        return this.t;
    }

    public final w<MaaDropoffItem> r() {
        return this.u;
    }

    public final w<Boolean> s() {
        return this.x;
    }

    public final w<Boolean> t() {
        return this.z;
    }

    public final w<Boolean> u() {
        return this.A;
    }

    public final void v() {
        if (this.y) {
            return;
        }
        this.y = true;
        ArrayList<TaskBulkyDetail> arrayListA = this.e.a();
        if (arrayListA != null) {
            this.f.clear();
            j.a((Object) arrayListA, "task");
            for (TaskBulkyDetail taskBulkyDetail : arrayListA) {
                ArrayList<BulkyTask> arrayList = this.f;
                String waybillNo = taskBulkyDetail.getWaybillNo();
                if (waybillNo == null) {
                    waybillNo = BuildConfig.FLAVOR;
                }
                arrayList.add(new BulkyTask(waybillNo, taskBulkyDetail.getClientCode()));
            }
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12559a;
            if (maaDropoffApi == null) {
                j.b("dropoffApi");
            }
            io.b.b.b bVarA = maaDropoffApi.d(this.f, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            this.f12561c = bVarA;
            io.b.b.a aVar = this.f12560b;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.e$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/BulkyResponseBody;", "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel$completeBulky$1$2"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<BulkyResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(BulkyResponseBody bulkyResponseBody) {
            ClaimBulkyViewModel claimBulkyViewModel = ClaimBulkyViewModel.this;
            j.a((Object) bulkyResponseBody, "it");
            claimBulkyViewModel.a(bulkyResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.e$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel$completeBulky$1$3"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            ClaimBulkyViewModel claimBulkyViewModel = ClaimBulkyViewModel.this;
            j.a((Object) th, "it");
            claimBulkyViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BulkyResponseBody bulkyResponseBody) {
        String str;
        boolean z;
        boolean z2;
        if (j.a((Object) bulkyResponseBody.getInfo(), (Object) "OK")) {
            this.x.b(Boolean.valueOf(bulkyResponseBody.getContent().getTotFailTask() == 0));
            Boolean boolA = this.x.a();
            if (boolA != null) {
                w<String> wVar = this.s;
                if (boolA.booleanValue()) {
                    str = "Berhasil klaim " + bulkyResponseBody.getContent().getTotSuccessTask() + " order,\nOrder sudah berada di Serah";
                } else {
                    ArrayList<CompleteBulkyResponse> orders = bulkyResponseBody.getContent().getOrders();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : orders) {
                        if (j.a((Object) ((CompleteBulkyResponse) obj).getStatus(), (Object) "FAILED")) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    ArrayList<TaskBulkyDetail> arrayList3 = new ArrayList<>();
                    ArrayList<TaskBulkyDetail> arrayListA = this.e.a();
                    if (arrayListA != null) {
                        int i = 0;
                        for (Object obj2 : arrayListA) {
                            int i2 = i + 1;
                            if (i < 0) {
                                kotlin.collections.j.b();
                            }
                            TaskBulkyDetail taskBulkyDetail = (TaskBulkyDetail) obj2;
                            ArrayList<CompleteBulkyResponse> arrayList4 = arrayList2;
                            if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                                z2 = false;
                            } else {
                                Iterator it = arrayList4.iterator();
                                while (it.hasNext()) {
                                    if (j.a((Object) ((CompleteBulkyResponse) it.next()).getWaybill(), (Object) taskBulkyDetail.getWaybillNo())) {
                                        z2 = true;
                                        break;
                                    }
                                }
                                z2 = false;
                            }
                            if (z2) {
                                String waybillNo = taskBulkyDetail.getWaybillNo();
                                String sourceOrderNo = taskBulkyDetail.getSourceOrderNo();
                                String productCode = taskBulkyDetail.getProductCode();
                                String clientCode = taskBulkyDetail.getClientCode();
                                double totWeight = taskBulkyDetail.getTotWeight();
                                double dlvPrice = taskBulkyDetail.getDlvPrice();
                                MaaShipper shipperInfo = taskBulkyDetail.getShipperInfo();
                                MaaRecipient recipientInfo = taskBulkyDetail.getRecipientInfo();
                                ArrayList<MaaDropoffItem> items = taskBulkyDetail.getItems();
                                for (CompleteBulkyResponse completeBulkyResponse : arrayList4) {
                                    if (j.a((Object) completeBulkyResponse.getWaybill(), (Object) taskBulkyDetail.getWaybillNo())) {
                                        arrayList3.add(new TaskBulkyDetail(waybillNo, sourceOrderNo, productCode, clientCode, totWeight, dlvPrice, shipperInfo, recipientInfo, items, completeBulkyResponse.getMessage()));
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            i = i2;
                        }
                    }
                    this.e.b(arrayList3);
                    ArrayList<BulkyTask> arrayList5 = this.f;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj3 : arrayList5) {
                        BulkyTask bulkyTask = (BulkyTask) obj3;
                        ArrayList arrayList7 = arrayList2;
                        if ((arrayList7 instanceof Collection) && arrayList7.isEmpty()) {
                            z = false;
                        } else {
                            Iterator it2 = arrayList7.iterator();
                            while (it2.hasNext()) {
                                if (j.a((Object) ((CompleteBulkyResponse) it2.next()).getWaybill(), (Object) bulkyTask.getWaybill())) {
                                    z = true;
                                    break;
                                }
                            }
                            z = false;
                        }
                        if (z) {
                            arrayList6.add(obj3);
                        }
                    }
                    this.f.clear();
                    this.f.addAll(arrayList6);
                    str = "Berhasil klaim " + bulkyResponseBody.getContent().getTotSuccessTask() + " order,\n " + bulkyResponseBody.getContent().getTotFailTask() + " order Gagal,\nSilahkan coba lagi";
                }
                wVar.b(str);
            }
        }
        this.y = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.r.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.r;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.y = false;
    }

    public final void w() {
        String districtCode;
        String productCode;
        String strA;
        String strA2;
        String strA3;
        MaaRecipient recipientInfo;
        if (this.y) {
            return;
        }
        this.y = true;
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12559a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        String str = this.f12562d;
        TaskBulkyDetail taskBulkyDetailA = this.t.a();
        if (taskBulkyDetailA == null || (recipientInfo = taskBulkyDetailA.getRecipientInfo()) == null || (districtCode = recipientInfo.getDistrictCode()) == null) {
            districtCode = BuildConfig.FLAVOR;
        }
        String strValueOf = String.valueOf(this.g.a());
        TaskBulkyDetail taskBulkyDetailA2 = this.t.a();
        if (taskBulkyDetailA2 == null || (productCode = taskBulkyDetailA2.getProductCode()) == null) {
            productCode = BuildConfig.FLAVOR;
        }
        String strA4 = this.i.a();
        if (strA4 == null) {
            j.a();
        }
        j.a((Object) strA4, "width.value!!");
        Double dValueOf = (new Regex("-?\\d+(\\.\\d+)?").a(strA4) && (strA = this.i.a()) != null) ? Double.valueOf(Double.parseDouble(strA)) : null;
        String strA5 = this.j.a();
        if (strA5 == null) {
            j.a();
        }
        j.a((Object) strA5, "height.value!!");
        Double dValueOf2 = (new Regex("-?\\d+(\\.\\d+)?").a(strA5) && (strA2 = this.j.a()) != null) ? Double.valueOf(Double.parseDouble(strA2)) : null;
        String strA6 = this.h.a();
        if (strA6 == null) {
            j.a();
        }
        j.a((Object) strA6, "length.value!!");
        Double dValueOf3 = (new Regex("-?\\d+(\\.\\d+)?").a(strA6) && (strA3 = this.h.a()) != null) ? Double.valueOf(Double.parseDouble(strA3)) : null;
        TaskBulkyDetail taskBulkyDetailA3 = this.t.a();
        io.b.b.b bVarA = maaDropoffApi.a(str, districtCode, strValueOf, productCode, null, dValueOf, dValueOf2, dValueOf3, taskBulkyDetailA3 != null ? taskBulkyDetailA3.getClientCode() : null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        j.a((Object) bVarA, "updateRate\n             …d(it) }\n                )");
        io.b.b.a aVar = this.f12560b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.e$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaTariffResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            ClaimBulkyViewModel claimBulkyViewModel = ClaimBulkyViewModel.this;
            j.a((Object) maaTariffResponseBody, "it");
            claimBulkyViewModel.a(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.e$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            ClaimBulkyViewModel claimBulkyViewModel = ClaimBulkyViewModel.this;
            j.a((Object) th, "it");
            claimBulkyViewModel.a(th);
        }
    }

    public final void a(MaaTariffResponseBody maaTariffResponseBody) {
        j.c(maaTariffResponseBody, "response");
        if (j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK")) {
            if (!maaTariffResponseBody.getContent().isEmpty()) {
                this.m.b(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(((MaaTariff) kotlin.collections.j.d((List) maaTariffResponseBody.getContent())).getDeliveryPrice()))));
                this.w = new UpdateBulkyTaskReqBody(((MaaTariff) kotlin.collections.j.d((List) maaTariffResponseBody.getContent())).getWeight(), ((MaaTariff) kotlin.collections.j.d((List) maaTariffResponseBody.getContent())).getDeliveryPrice());
                this.z.b(true);
            } else {
                this.r.b("Service Unavailable");
            }
        }
        this.y = false;
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.r.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.r;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.y = false;
    }

    public final void x() {
        String waybillNo;
        if (this.y) {
            return;
        }
        this.y = true;
        HashMap map = new HashMap();
        UpdateBulkyTaskReqBody updateBulkyTaskReqBody = new UpdateBulkyTaskReqBody(this.w.getParcelWeight(), this.w.getDlvPrice());
        MaaDropoffApi maaDropoffApi = this.f12559a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        TaskBulkyDetail taskBulkyDetailA = this.t.a();
        if (taskBulkyDetailA == null || (waybillNo = taskBulkyDetailA.getWaybillNo()) == null) {
            waybillNo = BuildConfig.FLAVOR;
        }
        io.b.b.b bVarA = maaDropoffApi.a(waybillNo, updateBulkyTaskReqBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        j.a((Object) bVarA, "updateTask\n             …d(it) }\n                )");
        io.b.b.a aVar = this.f12560b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.e$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/UpdateBulkyResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<UpdateBulkyResponse> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(UpdateBulkyResponse updateBulkyResponse) {
            ClaimBulkyViewModel claimBulkyViewModel = ClaimBulkyViewModel.this;
            j.a((Object) updateBulkyResponse, "it");
            claimBulkyViewModel.a(updateBulkyResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.e$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            ClaimBulkyViewModel claimBulkyViewModel = ClaimBulkyViewModel.this;
            j.a((Object) th, "it");
            claimBulkyViewModel.b(th);
        }
    }

    public final void a(UpdateBulkyResponse updateBulkyResponse) {
        ArrayList<MaaDropoffItem> items;
        j.c(updateBulkyResponse, "response");
        if (j.a((Object) updateBulkyResponse.getInfo(), (Object) "OK")) {
            String itemName = ((MaaDropoffItem) kotlin.collections.j.d((List) updateBulkyResponse.getContent().getItems())).getItemName();
            String itemDesc = ((MaaDropoffItem) kotlin.collections.j.d((List) updateBulkyResponse.getContent().getItems())).getItemDesc();
            String itemCategory = ((MaaDropoffItem) kotlin.collections.j.d((List) updateBulkyResponse.getContent().getItems())).getItemCategory();
            Integer declaredValue = ((MaaDropoffItem) kotlin.collections.j.d((List) updateBulkyResponse.getContent().getItems())).getDeclaredValue();
            double totWeight = updateBulkyResponse.getContent().getTotWeight();
            String strA = this.i.a();
            Double dB = strA != null ? kotlin.text.n.b(strA) : null;
            String strA2 = this.j.a();
            Double dB2 = strA2 != null ? kotlin.text.n.b(strA2) : null;
            String strA3 = this.h.a();
            MaaDropoffItem maaDropoffItem = new MaaDropoffItem(itemName, itemDesc, itemCategory, declaredValue, totWeight, dB, dB2, strA3 != null ? kotlin.text.n.b(strA3) : null, ((MaaDropoffItem) kotlin.collections.j.d((List) updateBulkyResponse.getContent().getItems())).getFragile());
            this.t.b(updateBulkyResponse.getContent());
            TaskBulkyDetail taskBulkyDetailA = this.t.a();
            if (taskBulkyDetailA != null && (items = taskBulkyDetailA.getItems()) != null) {
                items.set(0, maaDropoffItem);
            }
            w<TaskBulkyDetail> wVar = this.t;
            wVar.b(wVar.a());
            D();
        }
        this.y = false;
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.r.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.r;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.y = false;
    }

    private final void D() {
        TaskBulkyDetail taskBulkyDetailA;
        Integer numA = this.v.a();
        if (numA == null || (taskBulkyDetailA = this.t.a()) == null) {
            return;
        }
        ArrayList<TaskBulkyDetail> arrayListA = this.e.a();
        if (arrayListA != null) {
            j.a((Object) numA, "it");
            arrayListA.set(numA.intValue(), taskBulkyDetailA);
        }
        w<ArrayList<TaskBulkyDetail>> wVar = this.e;
        wVar.b(wVar.a());
        this.A.b(true);
    }

    public final void a(int i) {
        ArrayList<TaskBulkyDetail> arrayListA = this.e.a();
        if (arrayListA == null) {
            j.a();
        }
        if (arrayListA.size() > i) {
            ArrayList<TaskBulkyDetail> arrayListA2 = this.e.a();
            if (arrayListA2 == null) {
                j.a();
            }
            arrayListA2.remove(i);
            w<ArrayList<TaskBulkyDetail>> wVar = this.e;
            wVar.b(wVar.a());
        }
    }

    public final boolean a(String str, String str2, String str3) {
        j.c(str, "l");
        j.c(str2, "w");
        j.c(str3, "h");
        this.o.b((String) null);
        this.q.b((String) null);
        this.p.b((String) null);
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str)) {
            this.o.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str2)) {
            this.p.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (new Regex("-?\\d+(\\.\\d+)?").a(str3)) {
            return true;
        }
        this.q.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final boolean y() {
        this.n.b((String) null);
        String strA = this.g.a();
        if (!(strA == null || strA.length() == 0)) {
            return z();
        }
        this.n.b(CommonLib.f16471b.a().getString(b.l.N));
        this.r.b(CommonLib.f16471b.a().getString(b.l.N));
        return false;
    }

    public final boolean z() {
        this.n.b((String) null);
        String strA = this.g.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "weight.value!!");
        if (new Regex("-?\\d+(\\.\\d+)?").a(strA)) {
            return true;
        }
        this.n.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final boolean A() {
        this.o.b((String) null);
        this.q.b((String) null);
        this.p.b((String) null);
        String strA = this.h.a();
        if (!(strA == null || kotlin.text.n.a((CharSequence) strA))) {
            String strA2 = this.i.a();
            if (!(strA2 == null || kotlin.text.n.a((CharSequence) strA2))) {
                String strA3 = this.j.a();
                if (!(strA3 == null || kotlin.text.n.a((CharSequence) strA3))) {
                    String strA4 = this.h.a();
                    if (strA4 == null) {
                        j.a();
                    }
                    j.a((Object) strA4, "length.value!!");
                    if (!new Regex("-?\\d+(\\.\\d+)?").a(strA4)) {
                        this.o.b(CommonLib.f16471b.a().getString(b.l.ao));
                    } else {
                        String strA5 = this.i.a();
                        if (strA5 == null) {
                            j.a();
                        }
                        j.a((Object) strA5, "width.value!!");
                        if (!new Regex("-?\\d+(\\.\\d+)?").a(strA5)) {
                            this.p.b(CommonLib.f16471b.a().getString(b.l.ao));
                        } else {
                            String strA6 = this.j.a();
                            if (strA6 == null) {
                                j.a();
                            }
                            j.a((Object) strA6, "height.value!!");
                            if (new Regex("-?\\d+(\\.\\d+)?").a(strA6)) {
                                return true;
                            }
                            this.q.b(CommonLib.f16471b.a().getString(b.l.ao));
                        }
                    }
                    return false;
                }
            }
        }
        this.h.b(BuildConfig.FLAVOR);
        this.i.b(BuildConfig.FLAVOR);
        this.j.b(BuildConfig.FLAVOR);
        return true;
    }

    public final void a(double d2, double d3) {
        this.l.b(String.valueOf(d2));
        this.k.b(String.valueOf(d3));
    }

    public final void B() {
        this.r.b(BuildConfig.FLAVOR);
        this.o.b(BuildConfig.FLAVOR);
        this.p.b(BuildConfig.FLAVOR);
        this.q.b(BuildConfig.FLAVOR);
        this.n.b(BuildConfig.FLAVOR);
    }

    public final void C() {
        this.s.b(BuildConfig.FLAVOR);
    }
}

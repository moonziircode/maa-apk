package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.DropoffTasklist;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.SearchTasklist;
import id.anteraja.maa.agent.model.request.DeliveryTasklistReqBody;
import id.anteraja.maa.agent.model.request.UmaxDlvInfoReqBody;
import id.anteraja.maa.agent.model.response.DeliveryTasklistContent;
import id.anteraja.maa.agent.model.response.DeliveryTasklistResponseBody;
import id.anteraja.maa.agent.model.response.DeliveryTasklistUi;
import id.anteraja.maa.agent.model.response.SearchTasklistResp;
import id.anteraja.maa.agent.model.response.TasklistResponse;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.model.response.UmaxDlvResp;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.DeliveryApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.do, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010q\u001a\u00020rJ\u0006\u0010s\u001a\u00020rJ\u0006\u0010t\u001a\u00020rJ\u0006\u0010u\u001a\u00020rJ\u0006\u0010v\u001a\u00020rJ\u0006\u0010w\u001a\u00020\u0013J\u0006\u0010x\u001a\u00020\u0013J\u0006\u0010S\u001a\u00020\u0004J\u000e\u0010y\u001a\u00020r2\u0006\u0010z\u001a\u00020\u0013J\u000e\u0010{\u001a\u00020r2\u0006\u0010z\u001a\u00020\u0013J\u000e\u0010|\u001a\u00020r2\u0006\u0010z\u001a\u00020\u0013J\u0010\u0010}\u001a\u00020r2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0013\u0010\u0080\u0001\u001a\u00020r2\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0002J\u0012\u0010\u0083\u0001\u001a\u00020r2\u0007\u0010\u0084\u0001\u001a\u00020\u007fH\u0002J\u0013\u0010\u0085\u0001\u001a\u00020r2\b\u0010\u0081\u0001\u001a\u00030\u0086\u0001H\u0002J\u0012\u0010\u0087\u0001\u001a\u00020r2\u0007\u0010\u0084\u0001\u001a\u00020\u007fH\u0002J\u0013\u0010\u0088\u0001\u001a\u00020r2\b\u0010\u0081\u0001\u001a\u00030\u0086\u0001H\u0002J\u0012\u0010\u0089\u0001\u001a\u00020r2\u0007\u0010\u0084\u0001\u001a\u00020\u007fH\u0002J\u0013\u0010\u008a\u0001\u001a\u00020r2\b\u0010\u0081\u0001\u001a\u00030\u008b\u0001H\u0002J\u0011\u0010\u008c\u0001\u001a\u00020r2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0013\u0010\u008d\u0001\u001a\u00020r2\b\u0010\u0081\u0001\u001a\u00030\u008e\u0001H\u0002J\u0007\u0010\u008f\u0001\u001a\u00020rJ\u0007\u0010\u0090\u0001\u001a\u00020rJ\u0007\u0010\u0091\u0001\u001a\u00020rJ\u0007\u0010\u0092\u0001\u001a\u00020rJ\u0007\u0010\u0093\u0001\u001a\u00020rJ\u0010\u0010\u0094\u0001\u001a\u00020r2\u0007\u0010\u0095\u0001\u001a\u00020(J\u0019\u0010\u0096\u0001\u001a\u00020r2\u0007\u0010\u0097\u0001\u001a\u00020(2\u0007\u0010\u0098\u0001\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0015R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0015R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0015R\u0019\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0012¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0015R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020(0\u0012¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0015R*\u00102\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0006\u0012\u0004\u0018\u00010(03X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u00108\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0006\u0012\u0004\u0018\u00010(03X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020(0\u0012¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0015R\u0019\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0012¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0015R\u001d\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0@0\u0012¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0015R'\u0010C\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020E0Dj\b\u0012\u0004\u0012\u00020E`F0\u0012¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0015R\"\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0015\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0015R\u001a\u0010P\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0015R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020(0\u0012¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0015R'\u0010V\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020W0Dj\b\u0012\u0004\u0012\u00020W`F0\u0012¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u0015R'\u0010Y\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020Z0Dj\b\u0012\u0004\u0012\u00020Z`F0\u0012¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0015R\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0@0\u0012¢\u0006\b\n\u0000\u001a\u0004\b`\u0010\u0015R\u001a\u0010a\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0006\"\u0004\bc\u0010\u0010R\u001e\u0010d\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010i\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001d\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0@0\u0012¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u0015R'\u0010l\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020E0Dj\b\u0012\u0004\u0012\u00020E`F0\u0012¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u0015R\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020p0oX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0099\u0001"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "SIZE", BuildConfig.FLAVOR, "getSIZE", "()I", "businessApi", "Lid/anteraja/maa/agent/network/BusinessApi;", "getBusinessApi", "()Lid/anteraja/maa/agent/network/BusinessApi;", "setBusinessApi", "(Lid/anteraja/maa/agent/network/BusinessApi;)V", "currentPage", "getCurrentPage", "setCurrentPage", "(I)V", "dataNotFound", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getDataNotFound", "()Landroidx/lifecycle/MutableLiveData;", "deliveryApi", "Lid/anteraja/maa/agent/network/DeliveryApi;", "getDeliveryApi", "()Lid/anteraja/maa/agent/network/DeliveryApi;", "setDeliveryApi", "(Lid/anteraja/maa/agent/network/DeliveryApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "dlvPersonalInfo", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "getDlvPersonalInfo", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errDateFilter", BuildConfig.FLAVOR, "getErrDateFilter", "errorMessage", "getErrorMessage", "etDateFilter", "getEtDateFilter", "etSearch", "getEtSearch", "fEndDate", "getFEndDate", "fService", "Lkotlin/Pair;", "getFService", "()Lkotlin/Pair;", "setFService", "(Lkotlin/Pair;)V", "fSort", "getFSort", "setFSort", "fStartDate", "getFStartDate", "filterPayment", "getFilterPayment", "firstDlvTasks", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/DeliveryTasklistUi;", "getFirstDlvTasks", "firstList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getFirstList", "isDelayDropoff", "setDelayDropoff", "(Landroidx/lifecycle/MutableLiveData;)V", "isFirst", "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "paymentFilter", "getPaymentFilter", "searchResult", "Lid/anteraja/maa/agent/model/SearchTasklist;", "getSearchResult", "serviceOptions", "Lid/anteraja/maa/common/model/MaaService;", "getServiceOptions", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskList", "Lid/anteraja/maa/agent/model/DropoffTasklist;", "getTaskList", "tempPage", "getTempPage", "setTempPage", "unMaskPosition", "getUnMaskPosition", "()Ljava/lang/Integer;", "setUnMaskPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "updateDlvTasks", "getUpdateDlvTasks", "updateList", "getUpdateList", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "getDelivery", BuildConfig.FLAVOR, "getDeliveryMock", "getDeliveryReturn", "getDropoff", "getDropoffMock", "getIsLoading", "getIsUpdate", "getTertunda", "isDelay", "getTertundaMock", "getTitiPickup", "onGetDeliveryFailed", "t", BuildConfig.FLAVOR, "onGetDeliverySuccess", "response", "Lid/anteraja/maa/agent/model/response/DeliveryTasklistResponseBody;", "onGetListFailed", "e", "onGetListSuccess", "Lid/anteraja/maa/agent/model/response/TasklistResponse;", "onGetTertundaFailed", "onGetTertundaSuccess", "onSearchFailed", "onSearchSuccess", "Lid/anteraja/maa/agent/model/response/SearchTasklistResp;", "onUmaxFailed", "onUmaxSuccess", "Lid/anteraja/maa/agent/model/response/UmaxDlvResp;", "refreshTaskList", "resetPage", "resetPagination", "resetSearch", "resetTasklist", "searchTasklist", "key", "unMaskDlvInfo", "waybillNo", "position", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TasklistViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BusinessApi f12526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DeliveryApi f12527c;
    private io.b.b.b e;
    private Integer s;
    private int u;
    private int v;
    private boolean w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12528d = 10;
    private final w<String> f = new w<>();
    private final w<ArrayList<MaaTask>> g = new w<>();
    private final w<ArrayList<MaaTask>> h = new w<>();
    private final w<ArrayList<SearchTasklist>> i = new w<>(null);
    private final w<Integer> j = new w<>();
    private final w<String> k = new w<>("Semua");
    private final w<Boolean> l = new w<>(false);
    private final w<Boolean> m = new w<>(false);
    private final w<ArrayList<MaaService>> n = new w<>();
    private final w<List<DropoffTasklist>> o = new w<>();
    private final w<List<DeliveryTasklistUi>> p = new w<>();
    private final w<List<DeliveryTasklistUi>> q = new w<>();
    private final w<UmaxDlvDetails> r = new w<>();
    private boolean t = true;
    private final w<String> x = new w<>();
    private final w<String> y = new w<>(null);
    private Pair<String, String> z = new Pair<>(null, null);
    private Pair<String, String> A = new Pair<>(null, null);
    private final w<String> B = new w<>();
    private final w<String> C = new w<>();
    private final w<String> D = new w<>();
    private final LiveData<MaaUser> E = MaaUserRepository.f16690a.a().a();
    private w<Boolean> F = new w<>(null);
    private final w<String> G = new w<>(null);

    public final w<String> b() {
        return this.f;
    }

    public final w<ArrayList<SearchTasklist>> c() {
        return this.i;
    }

    public final w<Boolean> e() {
        return this.m;
    }

    public final w<List<DropoffTasklist>> f() {
        return this.o;
    }

    public final w<List<DeliveryTasklistUi>> g() {
        return this.p;
    }

    public final w<List<DeliveryTasklistUi>> h() {
        return this.q;
    }

    public final w<UmaxDlvDetails> i() {
        return this.r;
    }

    public final void a(Integer num) {
        this.s = num;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getS() {
        return this.s;
    }

    public final void a(int i2) {
        this.u = i2;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getU() {
        return this.u;
    }

    public final w<Boolean> l() {
        return this.F;
    }

    public final w<String> m() {
        return this.G;
    }

    public final void n() {
        this.u = 0;
        this.v = 0;
        this.m.b(false);
        this.t = true;
        this.w = false;
    }

    public final void o() {
        if (kotlin.jvm.internal.j.a((Object) this.m.a(), (Object) false) || this.m.a() == null) {
            this.m.b(true);
            DeliveryTasklistReqBody deliveryTasklistReqBody = new DeliveryTasklistReqBody(this.u, this.f12528d);
            new HashMap();
            DeliveryApi deliveryApi = this.f12527c;
            if (deliveryApi == null) {
                kotlin.jvm.internal.j.b("deliveryApi");
            }
            this.e = deliveryApi.b(deliveryTasklistReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DeliveryTasklistResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<DeliveryTasklistResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(DeliveryTasklistResponseBody deliveryTasklistResponseBody) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) deliveryTasklistResponseBody, "it");
            tasklistViewModel.a(deliveryTasklistResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            tasklistViewModel.a(th);
        }
    }

    public final void p() {
        if (kotlin.jvm.internal.j.a((Object) this.m.a(), (Object) false) || this.m.a() == null) {
            this.m.b(true);
            DeliveryTasklistReqBody deliveryTasklistReqBody = new DeliveryTasklistReqBody(this.u, this.f12528d);
            new HashMap();
            DeliveryApi deliveryApi = this.f12527c;
            if (deliveryApi == null) {
                kotlin.jvm.internal.j.b("deliveryApi");
            }
            this.e = deliveryApi.a(deliveryTasklistReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DeliveryTasklistResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<DeliveryTasklistResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(DeliveryTasklistResponseBody deliveryTasklistResponseBody) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) deliveryTasklistResponseBody, "it");
            tasklistViewModel.a(deliveryTasklistResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            tasklistViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DeliveryTasklistResponseBody deliveryTasklistResponseBody) {
        this.m.b(false);
        if (kotlin.jvm.internal.j.a((Object) deliveryTasklistResponseBody.getInfo(), (Object) "OK")) {
            if (deliveryTasklistResponseBody.getContent().size() == this.f12528d) {
                int i2 = this.u;
                this.w = i2 == this.v;
                this.u = i2 + 1;
                this.j.b(0);
            } else {
                this.j.b(Integer.valueOf(deliveryTasklistResponseBody.getContent().size()));
                int i3 = this.u;
                this.w = i3 == this.v;
                this.v = i3;
            }
            if (this.t) {
                this.t = false;
                w<List<DeliveryTasklistUi>> wVar = this.p;
                ArrayList<DeliveryTasklistContent> content = deliveryTasklistResponseBody.getContent();
                ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) content, 10));
                for (DeliveryTasklistContent deliveryTasklistContent : content) {
                    arrayList.add(new DeliveryTasklistUi(deliveryTasklistContent.getWaybillNo(), deliveryTasklistContent.getBookingId(), deliveryTasklistContent.getExpectDeliveryTm(), deliveryTasklistContent.getOrderClaimTm(), deliveryTasklistContent.getReceiverName(), deliveryTasklistContent.getReceiverPhone(), deliveryTasklistContent.getReceiverAddress(), deliveryTasklistContent.getCourierName(), null, null, false, 0L));
                }
                wVar.b(kotlin.collections.j.b((Collection) arrayList));
                return;
            }
            w<List<DeliveryTasklistUi>> wVar2 = this.q;
            ArrayList<DeliveryTasklistContent> content2 = deliveryTasklistResponseBody.getContent();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) content2, 10));
            for (DeliveryTasklistContent deliveryTasklistContent2 : content2) {
                arrayList2.add(new DeliveryTasklistUi(deliveryTasklistContent2.getWaybillNo(), deliveryTasklistContent2.getBookingId(), deliveryTasklistContent2.getExpectDeliveryTm(), deliveryTasklistContent2.getOrderClaimTm(), deliveryTasklistContent2.getReceiverName(), deliveryTasklistContent2.getReceiverPhone(), deliveryTasklistContent2.getReceiverAddress(), deliveryTasklistContent2.getCourierName(), null, null, false, 0L));
            }
            wVar2.b(kotlin.collections.j.b((Collection) arrayList2));
            return;
        }
        this.p.b(new ArrayList());
        this.u = 0;
        this.t = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        if (this.t) {
            this.p.b(new ArrayList());
            this.t = false;
        }
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.f;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.m.b(false);
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "key");
        if (kotlin.jvm.internal.j.a((Object) this.m.a(), (Object) false)) {
            this.m.b(true);
            HashMap map = new HashMap();
            BusinessApi businessApi = this.f12526b;
            if (businessApi == null) {
                kotlin.jvm.internal.j.b("businessApi");
            }
            this.e = businessApi.a(str, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new k(), new l());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/SearchTasklistResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements io.b.d.d<SearchTasklistResp> {
        k() {
        }

        @Override // io.b.d.d
        public final void a(SearchTasklistResp searchTasklistResp) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) searchTasklistResp, "it");
            tasklistViewModel.a(searchTasklistResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements io.b.d.d<Throwable> {
        l() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            tasklistViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(SearchTasklistResp searchTasklistResp) {
        ArrayList<SearchTasklist> arrayList;
        if (kotlin.jvm.internal.j.a((Object) searchTasklistResp.getInfo(), (Object) "OK")) {
            w<ArrayList<SearchTasklist>> wVar = this.i;
            if (searchTasklistResp.getContent().size() > 0) {
                arrayList = new ArrayList<>(searchTasklistResp.getContent());
            } else {
                arrayList = new ArrayList<>();
            }
            wVar.b(arrayList);
        }
        this.m.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.f;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(new ArrayList<>());
        this.m.b(false);
    }

    public final void a(boolean z) {
        if (kotlin.jvm.internal.j.a((Object) this.m.a(), (Object) false) || this.m.a() == null) {
            this.m.b(true);
            HashMap map = new HashMap();
            int i2 = z ? 90 : 0;
            MaaDropoffApi maaDropoffApi = this.f12525a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("dropoffApi");
            }
            this.e = maaDropoffApi.a(Integer.valueOf(i2), map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new g(), new h());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/TasklistResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<TasklistResponse> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(TasklistResponse tasklistResponse) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) tasklistResponse, "it");
            tasklistViewModel.a(tasklistResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<Throwable> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            tasklistViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(TasklistResponse tasklistResponse) {
        this.m.b(false);
        if (kotlin.jvm.internal.j.a((Object) tasklistResponse.getInfo(), (Object) "OK")) {
            this.o.b(kotlin.collections.j.b((Collection) tasklistResponse.getContent()));
        } else {
            this.o.b(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.f;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(new ArrayList<>());
        this.m.b(false);
    }

    public final void q() {
        if (kotlin.jvm.internal.j.a(this.m.a(), bool) || this.m.a() == null) {
            this.m.b(true);
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12525a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("dropoffApi");
            }
            Boolean boolA = this.F.a();
            this.e = maaDropoffApi.a((boolA != null ? boolA : false).booleanValue(), this.G.a(), map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/TasklistResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<TasklistResponse> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(TasklistResponse tasklistResponse) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) tasklistResponse, "it");
            tasklistViewModel.b(tasklistResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            tasklistViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(TasklistResponse tasklistResponse) {
        this.m.b(false);
        if (kotlin.jvm.internal.j.a((Object) tasklistResponse.getInfo(), (Object) "OK")) {
            this.o.b(kotlin.collections.j.b((Collection) tasklistResponse.getContent()));
            return;
        }
        this.o.b(new ArrayList());
        this.u = 0;
        this.t = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                this.f.b(((CommonResponse) objA).getInfo());
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            this.f.b(strA);
        }
        ArrayList<MaaTask> arrayListA = this.g.a();
        if (arrayListA == null || arrayListA.isEmpty()) {
            this.l.b(true);
        }
        this.m.b(false);
    }

    public final void b(boolean z) {
        if (kotlin.jvm.internal.j.a((Object) this.m.a(), (Object) false)) {
            this.m.b(true);
            HashMap map = new HashMap();
            BusinessApi businessApi = this.f12526b;
            if (businessApi == null) {
                kotlin.jvm.internal.j.b("businessApi");
            }
            this.e = businessApi.a(z, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new i(), new j());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/TasklistResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<TasklistResponse> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(TasklistResponse tasklistResponse) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) tasklistResponse, "it");
            tasklistViewModel.b(tasklistResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<Throwable> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            tasklistViewModel.d(th);
        }
    }

    public final void a(String str, int i2) {
        kotlin.jvm.internal.j.c(str, "waybillNo");
        if (kotlin.jvm.internal.j.a((Object) this.m.a(), (Object) false)) {
            this.m.b(true);
            this.s = Integer.valueOf(i2);
            try {
                MaaUser maaUserA = this.E.a();
                if (maaUserA == null) {
                    kotlin.jvm.internal.j.a();
                }
                UmaxDlvInfoReqBody umaxDlvInfoReqBody = new UmaxDlvInfoReqBody(maaUserA.getAgentStaffId(), kotlin.collections.j.d(str));
                BusinessApi businessApi = this.f12526b;
                if (businessApi == null) {
                    kotlin.jvm.internal.j.b("businessApi");
                }
                this.e = businessApi.a(umaxDlvInfoReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new m(), new n());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UmaxDlvResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements io.b.d.d<UmaxDlvResp> {
        m() {
        }

        @Override // io.b.d.d
        public final void a(UmaxDlvResp umaxDlvResp) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) umaxDlvResp, "it");
            tasklistViewModel.a(umaxDlvResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.do$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements io.b.d.d<Throwable> {
        n() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistViewModel tasklistViewModel = TasklistViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            tasklistViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(UmaxDlvResp umaxDlvResp) {
        if (kotlin.jvm.internal.j.a((Object) umaxDlvResp.getInfo(), (Object) "OK")) {
            this.r.b((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo()));
        }
        this.m.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.f;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.m.b(false);
    }

    public final boolean r() {
        Boolean boolA = this.m.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        return boolA.booleanValue();
    }

    public final int s() {
        Integer numA = this.j.a();
        if (numA == null) {
            kotlin.jvm.internal.j.a();
        }
        return numA.intValue();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getW() {
        return this.w;
    }
}

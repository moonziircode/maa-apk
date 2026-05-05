package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.request.MonitoringDlvReqBody;
import id.anteraja.maa.agent.model.request.UmaxDlvInfoReqBody;
import id.anteraja.maa.agent.model.response.AgentByParentContent;
import id.anteraja.maa.agent.model.response.AgentByParentResponse;
import id.anteraja.maa.agent.model.response.MonitorDlvTasklistUi;
import id.anteraja.maa.agent.model.response.MonitorDlvTasksContent;
import id.anteraja.maa.agent.model.response.MonitoringDeliveryResp;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.model.response.UmaxDlvResp;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.m, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 l2\u00020\u0001:\u0001lB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020NJ\u0006\u0010O\u001a\u00020.J\u0006\u0010P\u001a\u00020.J\u0006\u00108\u001a\u00020\u0017J\u0006\u0010Q\u001a\u00020NJ\u000e\u0010R\u001a\u00020N2\u0006\u0010S\u001a\u00020TJ\u000e\u0010U\u001a\u00020N2\u0006\u0010V\u001a\u00020WJ\u0010\u0010X\u001a\u00020N2\u0006\u0010S\u001a\u00020TH\u0002J\u0010\u0010Y\u001a\u00020N2\u0006\u0010V\u001a\u00020ZH\u0002J\u0010\u0010[\u001a\u00020N2\u0006\u0010S\u001a\u00020TH\u0002J\u0010\u0010\\\u001a\u00020N2\u0006\u0010V\u001a\u00020]H\u0002J\u0006\u0010^\u001a\u00020NJ=\u0010_\u001a\u00020N2\b\u0010`\u001a\u0004\u0018\u00010\"2\b\u0010a\u001a\u0004\u0018\u00010\"2\b\u0010b\u001a\u0004\u0018\u00010\u00172\b\u0010c\u001a\u0004\u0018\u00010\"2\b\u0010d\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u0010eJ\u0016\u0010f\u001a\u00020N2\u0006\u0010g\u001a\u00020\"2\u0006\u0010h\u001a\u00020.J\u0016\u0010i\u001a\u00020N2\u0006\u0010j\u001a\u00020\"2\u0006\u0010k\u001a\u00020\u0017R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR'\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000fR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000fR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000fR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000fR\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u000fR\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R \u00102\u001a\b\u0012\u0004\u0012\u00020.0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u00104R\u001a\u00105\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010/\"\u0004\b6\u00101R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000fR'\u00109\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\"0\u000bj\b\u0012\u0004\u0012\u00020\"`\r0\n¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u000fR'\u0010;\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010.0<0\n¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u000fR\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010@\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0019\"\u0004\bB\u0010\u001bR\u001a\u0010C\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0019\"\u0004\bE\u0010\u001bR\u001d\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0\n¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u000fR\u0013\u0010H\u001a\u0004\u0018\u00010I¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020I0MX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "agentByParent", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/AgentByParentContent;", "Lkotlin/collections/ArrayList;", "getAgentByParent", "()Landroidx/lifecycle/MutableLiveData;", "businessApi", "Lid/anteraja/maa/agent/network/BusinessApi;", "getBusinessApi", "()Lid/anteraja/maa/agent/network/BusinessApi;", "setBusinessApi", "(Lid/anteraja/maa/agent/network/BusinessApi;)V", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "disposable", "Lio/reactivex/disposables/Disposable;", "dlvPersonalInfo", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "getDlvPersonalInfo", "errMsg", BuildConfig.FLAVOR, "getErrMsg", "errorMessage", "getErrorMessage", "filter", "Lid/anteraja/maa/agent/model/request/MonitoringDlvReqBody;", "getFilter", "firstDlvTasks", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MonitorDlvTasklistUi;", "getFirstDlvTasks", "isFirst", BuildConfig.FLAVOR, "()Z", "setFirst", "(Z)V", "isProgressRunning", "setProgressRunning", "(Landroidx/lifecycle/MutableLiveData;)V", "isUpdate", "setUpdate", "lastSize", "getLastSize", "pinFilter", "getPinFilter", "scanState", "Lkotlin/Pair;", "getScanState", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tempPage", "getTempPage", "setTempPage", "unMaskPosition", "getUnMaskPosition", "setUnMaskPosition", "updateDlvTasks", "getUpdateDlvTasks", "user", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUser", "()Lid/anteraja/maa/db/service/model/MaaUser;", "userRepo", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "getIsLoading", "getIsUpdate", "getMonitoringDelivery", "onGetAgentFailed", "t", BuildConfig.FLAVOR, "onGetAgentSuccess", "response", "Lid/anteraja/maa/agent/model/response/AgentByParentResponse;", "onGetMonitoringDlvFailed", "onGetMonitoringDlvSuccess", "Lid/anteraja/maa/agent/model/response/MonitoringDeliveryResp;", "onUmaxFailed", "onUmaxSuccess", "Lid/anteraja/maa/agent/model/response/UmaxDlvResp;", "resetPagination", "setFilter", "state", "sort", "duration", "staffId", "staffName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "setScanState", "note", "flag", "unMaskDlvInfo", "waybillNo", "position", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryMonitorViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12598c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BusinessApi f12599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaAgentApi f12600b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12601d;
    private io.b.b.a e;
    private boolean s;
    private int u;
    private int v;
    private final MaaUser w;
    private final w<List<MonitorDlvTasklistUi>> f = new w<>();
    private final w<List<MonitorDlvTasklistUi>> g = new w<>();
    private w<Boolean> h = new w<>(false);
    private final w<String> i = new w<>();
    private final w<Pair<String, Boolean>> j = new w<>(new Pair(null, null));
    private final w<ArrayList<String>> k = new w<>(null);
    private final w<UmaxDlvDetails> l = new w<>();
    private final w<ArrayList<AgentByParentContent>> m = new w<>();
    private final w<Integer> n = new w<>();
    private final w<MonitoringDlvReqBody> o = new w<>();
    private final w<String> p = new w<>();
    private final LiveData<MaaUser> q = MaaUserRepository.f16690a.a().a();
    private int r = -1;
    private boolean t = true;

    public DeliveryMonitorViewModel() {
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        this.w = liveDataD != null ? liveDataD.a() : null;
    }

    public final w<List<MonitorDlvTasklistUi>> b() {
        return this.f;
    }

    public final w<List<MonitorDlvTasklistUi>> c() {
        return this.g;
    }

    public final w<Boolean> e() {
        return this.h;
    }

    public final w<ArrayList<String>> f() {
        return this.k;
    }

    public final w<UmaxDlvDetails> g() {
        return this.l;
    }

    public final w<ArrayList<AgentByParentContent>> h() {
        return this.m;
    }

    public final w<String> i() {
        return this.p;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getR() {
        return this.r;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.m$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void l() {
        String agentStaffId;
        try {
            HashMap map = new HashMap();
            HashMap map2 = map;
            MaaUser maaUser = this.w;
            if (maaUser == null || (agentStaffId = maaUser.getAgentStaffId()) == null) {
                agentStaffId = BuildConfig.FLAVOR;
            }
            map2.put("agentStaffId", agentStaffId);
            MaaAgentApi maaAgentApi = this.f12600b;
            if (maaAgentApi == null) {
                j.b("agentApi");
            }
            io.b.b.b bVarA = maaAgentApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
            this.f12601d = bVarA;
            io.b.b.a aVar = this.e;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.m$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/AgentByParentResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<AgentByParentResponse> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(AgentByParentResponse agentByParentResponse) {
            DeliveryMonitorViewModel deliveryMonitorViewModel = DeliveryMonitorViewModel.this;
            j.a((Object) agentByParentResponse, "it");
            deliveryMonitorViewModel.a(agentByParentResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.m$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryMonitorViewModel deliveryMonitorViewModel = DeliveryMonitorViewModel.this;
            j.a((Object) th, "it");
            deliveryMonitorViewModel.a(th);
        }
    }

    public final void a(AgentByParentResponse agentByParentResponse) {
        j.c(agentByParentResponse, "response");
        if (j.a((Object) agentByParentResponse.getInfo(), (Object) "OK")) {
            this.m.b(new ArrayList<>(agentByParentResponse.getContent()));
        }
    }

    public final void a(Throwable th) {
        j.c(th, "t");
        String strA = n.a(th);
        w<String> wVar = this.i;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        String strA2 = this.i.a();
        if (strA2 == null) {
            strA2 = "Try again later!";
        }
        a(strA2, false);
    }

    public final void m() {
        String agentStaffId;
        String status;
        String sort;
        Integer ageNumberOfDay;
        String agentStaffId2;
        if (j.a((Object) this.h.a(), (Object) false)) {
            this.h.b(true);
            HashMap map = new HashMap();
            HashMap map2 = map;
            MaaUser maaUser = this.w;
            if (maaUser == null || (agentStaffId = maaUser.getAgentStaffId()) == null) {
                agentStaffId = BuildConfig.FLAVOR;
            }
            map2.put("agentStaffId", agentStaffId);
            try {
                BusinessApi businessApi = this.f12599a;
                if (businessApi == null) {
                    j.b("businessApi");
                }
                HashMap map3 = map;
                MonitoringDlvReqBody monitoringDlvReqBodyA = this.o.a();
                String str = (monitoringDlvReqBodyA == null || (agentStaffId2 = monitoringDlvReqBodyA.getAgentStaffId()) == null) ? null : agentStaffId2;
                MonitoringDlvReqBody monitoringDlvReqBodyA2 = this.o.a();
                Integer num = (monitoringDlvReqBodyA2 == null || (ageNumberOfDay = monitoringDlvReqBodyA2.getAgeNumberOfDay()) == null) ? null : ageNumberOfDay;
                MonitoringDlvReqBody monitoringDlvReqBodyA3 = this.o.a();
                if (monitoringDlvReqBodyA3 == null || (status = monitoringDlvReqBodyA3.getStatus()) == null) {
                    status = "ALL";
                }
                String str2 = status;
                MonitoringDlvReqBody monitoringDlvReqBodyA4 = this.o.a();
                if (monitoringDlvReqBodyA4 == null || (sort = monitoringDlvReqBodyA4.getSort()) == null) {
                    sort = "DESC";
                }
                io.b.b.b bVarA = businessApi.a(map3, new MonitoringDlvReqBody(str, num, str2, sort, this.u, 10)).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
                this.f12601d = bVarA;
                io.b.b.a aVar = this.e;
                if (aVar != null) {
                    if (bVarA == null) {
                        j.a();
                    }
                    aVar.a(bVarA);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.m$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MonitoringDeliveryResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MonitoringDeliveryResp> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MonitoringDeliveryResp monitoringDeliveryResp) {
            DeliveryMonitorViewModel deliveryMonitorViewModel = DeliveryMonitorViewModel.this;
            j.a((Object) monitoringDeliveryResp, "it");
            deliveryMonitorViewModel.a(monitoringDeliveryResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.m$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryMonitorViewModel deliveryMonitorViewModel = DeliveryMonitorViewModel.this;
            j.a((Object) th, "it");
            deliveryMonitorViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MonitoringDeliveryResp monitoringDeliveryResp) {
        this.h.b(false);
        if (j.a((Object) monitoringDeliveryResp.getInfo(), (Object) "OK")) {
            if (monitoringDeliveryResp.getContent().size() == 10) {
                int i = this.u;
                this.s = i == this.v;
                this.u = i + 1;
                this.n.b(0);
            } else {
                this.n.b(Integer.valueOf(monitoringDeliveryResp.getContent().size()));
                int i2 = this.u;
                this.s = i2 == this.v;
                this.v = i2;
            }
            if (this.t) {
                this.t = false;
                w<List<MonitorDlvTasklistUi>> wVar = this.f;
                ArrayList<MonitorDlvTasksContent> content = monitoringDeliveryResp.getContent();
                ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) content, 10));
                for (MonitorDlvTasksContent monitorDlvTasksContent : content) {
                    String waybillNo = monitorDlvTasksContent.getWaybillNo();
                    String bookingId = monitorDlvTasksContent.getBookingId();
                    String expectDeliveryTm = monitorDlvTasksContent.getExpectDeliveryTm();
                    String orderClaimTm = monitorDlvTasksContent.getOrderClaimTm();
                    arrayList.add(new MonitorDlvTasklistUi(waybillNo, bookingId, expectDeliveryTm, orderClaimTm != null ? orderClaimTm : BuildConfig.FLAVOR, monitorDlvTasksContent.getReceiverName(), monitorDlvTasksContent.getReceiverPhone(), monitorDlvTasksContent.getReceiverAddress(), monitorDlvTasksContent.getCourierName(), monitorDlvTasksContent.getStatus(), null, null, false, 0L, 7680, null));
                }
                wVar.b(kotlin.collections.j.b((Collection) arrayList));
                return;
            }
            w<List<MonitorDlvTasklistUi>> wVar2 = this.g;
            ArrayList<MonitorDlvTasksContent> content2 = monitoringDeliveryResp.getContent();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) content2, 10));
            for (MonitorDlvTasksContent monitorDlvTasksContent2 : content2) {
                String waybillNo2 = monitorDlvTasksContent2.getWaybillNo();
                String bookingId2 = monitorDlvTasksContent2.getBookingId();
                String expectDeliveryTm2 = monitorDlvTasksContent2.getExpectDeliveryTm();
                String orderClaimTm2 = monitorDlvTasksContent2.getOrderClaimTm();
                arrayList2.add(new MonitorDlvTasklistUi(waybillNo2, bookingId2, expectDeliveryTm2, orderClaimTm2 != null ? orderClaimTm2 : BuildConfig.FLAVOR, monitorDlvTasksContent2.getReceiverName(), monitorDlvTasksContent2.getReceiverPhone(), monitorDlvTasksContent2.getReceiverAddress(), monitorDlvTasksContent2.getCourierName(), monitorDlvTasksContent2.getStatus(), null, null, false, 0L, 7680, null));
            }
            wVar2.b(kotlin.collections.j.b((Collection) arrayList2));
            return;
        }
        this.f.b(new ArrayList());
        this.u = 0;
        this.t = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.i;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        String strA2 = this.i.a();
        if (strA2 == null) {
            strA2 = "Try again later!";
        }
        a(strA2, false);
    }

    public final void a(String str, int i) {
        j.c(str, "waybillNo");
        if (j.a((Object) this.h.a(), (Object) false)) {
            this.h.b(true);
            this.r = i;
            try {
                MaaUser maaUserA = this.q.a();
                if (maaUserA == null) {
                    j.a();
                }
                UmaxDlvInfoReqBody umaxDlvInfoReqBody = new UmaxDlvInfoReqBody(maaUserA.getAgentStaffId(), kotlin.collections.j.d(str));
                BusinessApi businessApi = this.f12599a;
                if (businessApi == null) {
                    j.b("businessApi");
                }
                this.f12601d = businessApi.a(umaxDlvInfoReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.m$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UmaxDlvResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<UmaxDlvResp> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(UmaxDlvResp umaxDlvResp) {
            DeliveryMonitorViewModel deliveryMonitorViewModel = DeliveryMonitorViewModel.this;
            j.a((Object) umaxDlvResp, "it");
            deliveryMonitorViewModel.a(umaxDlvResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.m$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryMonitorViewModel deliveryMonitorViewModel = DeliveryMonitorViewModel.this;
            j.a((Object) th, "it");
            deliveryMonitorViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(UmaxDlvResp umaxDlvResp) {
        if (j.a((Object) umaxDlvResp.getInfo(), (Object) "OK")) {
            this.l.b((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo()));
        }
        this.h.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.p;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.h.b(false);
    }

    public final void a(String str, String str2, Integer num, String str3, String str4) {
        this.o.b(new MonitoringDlvReqBody(str3, num, str != null ? str : "ALL", str2 != null ? str2 : "DESC", 0, 10));
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1881067216) {
                if (iHashCode != -638534186) {
                    if (iHashCode == -373312384 && str.equals("OVERDUE")) {
                        arrayList.add("Sudah telat");
                    }
                } else if (str.equals("REMAINING")) {
                    arrayList.add("Sisa waktu");
                }
            } else if (str.equals("RETURN")) {
                arrayList.add("Perlu dikembalikan");
            }
        }
        if (str2 != null) {
            int iHashCode2 = str2.hashCode();
            if (iHashCode2 != 65105) {
                if (iHashCode2 == 2094737 && str2.equals("DESC")) {
                    arrayList.add("Dari terbaru");
                }
            } else if (str2.equals("ASC")) {
                arrayList.add("Dari terlama");
            }
        }
        if (num != null && num.intValue() == 1) {
            arrayList.add("1 hari terakhir");
        } else if (num != null && num.intValue() == 3) {
            arrayList.add("3 hari terakhir");
        } else if (num != null && num.intValue() == 5) {
            arrayList.add("5 hari terakhir");
        } else if (num != null && num.intValue() == 99) {
            arrayList.add("Lebih dari 5 hari terakhir");
        }
        arrayList.add(String.valueOf(str4));
        this.k.b(arrayList);
        q();
        m();
    }

    public final void a(String str, boolean z) {
        j.c(str, "note");
        this.j.b(new Pair<>(str, Boolean.valueOf(z)));
        this.h.b(false);
    }

    public final boolean n() {
        Boolean boolA = this.h.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    public final int o() {
        Integer numA = this.n.a();
        if (numA == null) {
            j.a();
        }
        return numA.intValue();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getS() {
        return this.s;
    }

    public final void q() {
        this.u = 0;
        this.v = 0;
        this.h.b(false);
        this.t = true;
        this.s = false;
    }
}

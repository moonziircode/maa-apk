package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.response.MaaHistoryFilterResponseBody;
import id.anteraja.maa.agent.model.response.MaaHistoryTaskResponseBody;
import id.anteraja.maa.agent.network.MaaHistoryApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.model.MaaPaymentMethod;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.az, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 n2\u00020\u0001:\u0001nB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010Y\u001a\u00020ZJ\u0006\u0010[\u001a\u00020ZJ\u0006\u0010\\\u001a\u00020ZJ\u0006\u0010]\u001a\u00020(J\u0006\u0010^\u001a\u00020(J\u0006\u00100\u001a\u00020\u0004J\u0010\u0010_\u001a\u00020Z2\u0006\u0010`\u001a\u00020aH\u0002J\u0010\u0010b\u001a\u00020Z2\u0006\u0010c\u001a\u00020dH\u0002J\u0010\u0010e\u001a\u00020Z2\u0006\u0010`\u001a\u00020aH\u0002J\u0010\u0010f\u001a\u00020Z2\u0006\u0010c\u001a\u00020gH\u0002J\u0010\u0010h\u001a\u00020Z2\u0006\u0010`\u001a\u00020aH\u0002J\u0010\u0010i\u001a\u00020Z2\u0006\u0010c\u001a\u00020gH\u0002J\u0006\u0010j\u001a\u00020ZJ\u000e\u0010k\u001a\u00020Z2\u0006\u0010l\u001a\u00020\u0011J\u000e\u0010m\u001a\u00020Z2\u0006\u0010l\u001a\u00020\u0011R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR'\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR'\u0010\u001f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r0\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000fR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000fR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000fR\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u000fR\u001a\u0010-\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u000fR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020(0\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u000fR\u001e\u00103\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R0\u00109\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020:0\u000bj\b\u0012\u0004\u0012\u00020:`\r0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u000f\"\u0004\b<\u0010=R'\u0010>\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r0\n¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u000fR\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u000fR0\u0010B\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020C0\u000bj\b\u0012\u0004\u0012\u00020C`\r0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u000f\"\u0004\bE\u0010=R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010H\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0006\"\u0004\bP\u0010\bR\u0019\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\u000fR\u0019\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\u000fR\u0019\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\u000fR'\u0010W\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r0\n¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u000f¨\u0006o"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "deliveryList", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getDeliveryList", "()Landroidx/lifecycle/MutableLiveData;", "errorMessage", BuildConfig.FLAVOR, "getErrorMessage", "etSearch", "getEtSearch", "filterEnd", "getFilterEnd", "filterMonth", "getFilterMonth", "filterPayment", "getFilterPayment", "filterService", "getFilterService", "filterStart", "getFilterStart", "firstDropoffList", "getFirstDropoffList", "icCloseVisibility", "getIcCloseVisibility", "icFilterVisibility", "getIcFilterVisibility", "icLoopVisibility", "getIcLoopVisibility", "isFirst", BuildConfig.FLAVOR, "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "onSearch", "getOnSearch", "orderApi", "Lid/anteraja/maa/agent/network/MaaHistoryApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaHistoryApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaHistoryApi;)V", "paymentOptions", "Lid/anteraja/maa/common/model/MaaPaymentMethod;", "getPaymentOptions", "setPaymentOptions", "(Landroidx/lifecycle/MutableLiveData;)V", "pickupList", "getPickupList", "searchVisibility", "getSearchVisibility", "serviceOptions", "Lid/anteraja/maa/common/model/MaaService;", "getServiceOptions", "setServiceOptions", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "tempPage", "getTempPage", "setTempPage", "totalFailedTask", "getTotalFailedTask", "totalSuccessTask", "getTotalSuccessTask", "totalWeight", "getTotalWeight", "updateDropoffList", "getUpdateDropoffList", "getDataHistory", BuildConfig.FLAVOR, "getFilterOptions", "getHistory", "getIsLoading", "getIsUpdate", "onGetFilterFailed", "e", BuildConfig.FLAVOR, "onGetFilterSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaHistoryFilterResponseBody;", "onGetHistoryFailed", "onGetHistorySuccess", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "onSearchHistoryFailed", "onSearchHistorySuccess", "refreshGetHistory", "refreshSearchHistory", "query", "searchHistory", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12216c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaHistoryApi f12217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12218b;
    private final io.b.b.a f;
    private int o;
    private boolean q;
    private int r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12219d = new w<>(false);
    private final w<Integer> e = new w<>(8);
    private final w<ArrayList<MaaTask>> g = new w<>(new ArrayList());
    private final w<ArrayList<MaaTask>> h = new w<>(new ArrayList());
    private final w<ArrayList<MaaTask>> i = new w<>();
    private final w<ArrayList<MaaTask>> j = new w<>();
    private final w<String> k = new w<>(BuildConfig.FLAVOR);
    private final w<String> l = new w<>();
    private final w<Boolean> m = new w<>(false);
    private final w<Integer> n = new w<>(0);
    private boolean p = true;
    private final w<Integer> s = new w<>(0);
    private final w<Integer> t = new w<>(8);
    private final w<Integer> u = new w<>(8);
    private final w<String> v = new w<>(null);
    private final w<String> w = new w<>(null);
    private final w<String> x = new w<>(null);
    private final w<String> y = new w<>(null);
    private final w<String> z = new w<>(null);
    private w<ArrayList<MaaService>> A = new w<>(new ArrayList());
    private w<ArrayList<MaaPaymentMethod>> B = new w<>(new ArrayList());
    private final w<String> C = new w<>("0");
    private final w<String> D = new w<>("0");
    private final w<String> E = new w<>("0");

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.az$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final w<Boolean> b() {
        return this.f12219d;
    }

    public final w<Integer> c() {
        return this.e;
    }

    public final w<ArrayList<MaaTask>> e() {
        return this.g;
    }

    public final w<ArrayList<MaaTask>> f() {
        return this.h;
    }

    public final w<ArrayList<MaaTask>> g() {
        return this.i;
    }

    public final w<ArrayList<MaaTask>> h() {
        return this.j;
    }

    public final w<String> i() {
        return this.k;
    }

    public final w<String> j() {
        return this.l;
    }

    public final w<Boolean> k() {
        return this.m;
    }

    public final w<Integer> l() {
        return this.s;
    }

    public final w<Integer> m() {
        return this.t;
    }

    public final w<Integer> n() {
        return this.u;
    }

    public final w<String> o() {
        return this.v;
    }

    public final w<String> p() {
        return this.w;
    }

    public final w<String> q() {
        return this.x;
    }

    public final w<String> r() {
        return this.y;
    }

    public final w<String> s() {
        return this.z;
    }

    public final w<ArrayList<MaaService>> t() {
        return this.A;
    }

    public final w<ArrayList<MaaPaymentMethod>> u() {
        return this.B;
    }

    public final w<String> v() {
        return this.C;
    }

    public final w<String> w() {
        return this.D;
    }

    public final w<String> x() {
        return this.E;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getQ() {
        return this.q;
    }

    public final boolean z() {
        Boolean boolA = this.m.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    public final int A() {
        Integer numA = this.n.a();
        if (numA == null) {
            j.a();
        }
        return numA.intValue();
    }

    public final void B() {
        String strA = this.k.a();
        if (strA == null || strA.length() == 0) {
            E();
            return;
        }
        String strA2 = this.k.a();
        if (strA2 == null) {
            j.a();
        }
        j.a((Object) strA2, "etSearch.value!!");
        c(strA2);
    }

    public final void C() {
        HashMap map = new HashMap();
        MaaTaskApi maaTaskApi = this.f12218b;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        io.b.b.b bVarA = maaTaskApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        j.a((Object) bVarA, "filter\n                .… onGetFilterFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.az$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaHistoryFilterResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaHistoryFilterResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaHistoryFilterResponseBody maaHistoryFilterResponseBody) {
            MaaHistoryViewModel maaHistoryViewModel = MaaHistoryViewModel.this;
            j.a((Object) maaHistoryFilterResponseBody, "it");
            maaHistoryViewModel.a(maaHistoryFilterResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.az$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHistoryViewModel maaHistoryViewModel = MaaHistoryViewModel.this;
            j.a((Object) th, "it");
            maaHistoryViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaHistoryFilterResponseBody maaHistoryFilterResponseBody) {
        this.B.b(maaHistoryFilterResponseBody.getContent().getPaymentMethod());
        this.A.b(maaHistoryFilterResponseBody.getContent().getServiceType());
    }

    public final void D() {
        this.o = 0;
        this.r = 0;
        this.m.b(false);
        this.p = true;
        this.q = false;
        this.g.b(new ArrayList<>());
        this.h.b(new ArrayList<>());
        E();
    }

    public final void E() {
        String agentStaffId;
        Boolean boolA = this.m.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.m.b(true);
        LiveData<Partner> liveDataA = PartnerRepository.f16694a.a().a();
        HashMap map = new HashMap();
        MaaHistoryApi maaHistoryApi = this.f12217a;
        if (maaHistoryApi == null) {
            j.b("orderApi");
        }
        Partner partnerA = liveDataA.a();
        if (partnerA == null || (agentStaffId = partnerA.getAgentStaffId()) == null) {
            agentStaffId = BuildConfig.FLAVOR;
        }
        io.b.b.b bVarA = maaHistoryApi.a(agentStaffId, "COMPLETED", String.valueOf(this.o), "10", BuildConfig.FLAVOR, BuildConfig.FLAVOR, this.y.a(), this.z.a(), this.w.a(), this.x.a(), map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "order\n                .o…onGetHistoryFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.az$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaHistoryTaskResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaHistoryTaskResponseBody maaHistoryTaskResponseBody) {
            MaaHistoryViewModel maaHistoryViewModel = MaaHistoryViewModel.this;
            j.a((Object) maaHistoryTaskResponseBody, "it");
            maaHistoryViewModel.a(maaHistoryTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.az$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHistoryViewModel maaHistoryViewModel = MaaHistoryViewModel.this;
            j.a((Object) th, "it");
            maaHistoryViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaHistoryTaskResponseBody maaHistoryTaskResponseBody) {
        this.m.b(false);
        if (j.a((Object) maaHistoryTaskResponseBody.getInfo(), (Object) "OK")) {
            if (maaHistoryTaskResponseBody.getContent().getTasks().size() == 10) {
                int i = this.o;
                this.q = i == this.r;
                this.o = i + 1;
                this.n.b(0);
            } else {
                this.n.b(Integer.valueOf(maaHistoryTaskResponseBody.getContent().getTasks().size()));
                int i2 = this.o;
                this.q = i2 == this.r;
                this.r = i2;
            }
            if (this.p) {
                this.p = false;
                w<ArrayList<MaaTask>> wVar = this.g;
                ArrayList<MaaTask> tasks = maaHistoryTaskResponseBody.getContent().getTasks();
                ArrayList arrayList = new ArrayList();
                for (Object obj : tasks) {
                    if (((MaaTask) obj).getTaskType().equals("DROPOFF")) {
                        arrayList.add(obj);
                    }
                }
                wVar.b((ArrayList<MaaTask>) arrayList);
            } else {
                w<ArrayList<MaaTask>> wVar2 = this.h;
                ArrayList<MaaTask> tasks2 = maaHistoryTaskResponseBody.getContent().getTasks();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : tasks2) {
                    if (((MaaTask) obj2).getTaskType().equals("DROPOFF")) {
                        arrayList2.add(obj2);
                    }
                }
                wVar2.b((ArrayList<MaaTask>) arrayList2);
            }
            this.C.b(String.valueOf(maaHistoryTaskResponseBody.getContent().getSummary().getTotalSuccessfullTask()));
            this.D.b(String.valueOf(maaHistoryTaskResponseBody.getContent().getSummary().getTotalFailedTask()));
            this.E.b(String.valueOf(maaHistoryTaskResponseBody.getContent().getSummary().getTotalWeight()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.l;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.m.b(false);
    }

    public final void a(String str) {
        j.c(str, "query");
        this.o = 0;
        this.r = 0;
        this.m.b(false);
        this.p = true;
        this.q = false;
        c(str);
    }

    public final void c(String str) {
        j.c(str, "query");
        Boolean boolA = this.m.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.m.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        new HashMap();
    }
}

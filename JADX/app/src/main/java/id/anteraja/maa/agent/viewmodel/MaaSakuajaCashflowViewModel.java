package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.request.MaaCommisionFilterRequestBody;
import id.anteraja.maa.agent.model.response.MaaCashInPlaceInfoResponseBody;
import id.anteraja.maa.agent.model.response.MaaCashflowDetails;
import id.anteraja.maa.agent.model.response.MaaCashflowResponseBody;
import id.anteraja.maa.agent.model.response.MaaSakuajaBalanceResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 f2\u00020\u0001:\u0001fB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010N\u001a\u00020OJ\u0006\u0010P\u001a\u00020OJ\u0006\u0010Q\u001a\u00020OJ\u0006\u0010R\u001a\u00020\u000bJ\u0006\u0010S\u001a\u00020\u001eJ\u0006\u0010T\u001a\u00020\u001eJ\u0006\u0010>\u001a\u00020\u0014J\u0006\u0010U\u001a\u00020OJ\u000e\u0010V\u001a\u00020O2\u0006\u0010W\u001a\u00020XJ\u000e\u0010Y\u001a\u00020O2\u0006\u0010Z\u001a\u00020[J\u000e\u0010\\\u001a\u00020O2\u0006\u0010W\u001a\u00020XJ\u000e\u0010]\u001a\u00020O2\u0006\u0010Z\u001a\u00020^J\u000e\u0010_\u001a\u00020O2\u0006\u0010W\u001a\u00020XJ\u000e\u0010`\u001a\u00020O2\u0006\u0010Z\u001a\u00020aJ\u0006\u0010b\u001a\u00020OJ\u0016\u0010c\u001a\u00020O2\u0006\u0010d\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\rR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\rR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\rR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\rR'\u0010*\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-0\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\rR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\rR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\rR\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040\n¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\rR\u001a\u00106\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0\n¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\rR\u001a\u0010;\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\rR\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\rR\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010C\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\rR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u0002040\n¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\rR\u0017\u0010J\u001a\b\u0012\u0004\u0012\u0002040\n¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\rR'\u0010L\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-0\n¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\r¨\u0006g"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSakuajaCashflowViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "agentStaffId", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAgentStaffId", "()Landroidx/lifecycle/MutableLiveData;", "cashInPlace", "getCashInPlace", "commisionFilter", "Lid/anteraja/maa/agent/model/request/MaaCommisionFilterRequestBody;", "getCommisionFilter", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "getErrorMessage", "filterDelivery", BuildConfig.FLAVOR, "getFilterDelivery", "filterDropoff", "getFilterDropoff", "filterEnd", "getFilterEnd", "filterPeriode", "getFilterPeriode", "filterPickup", "getFilterPickup", "filterStart", "getFilterStart", "firstCashflowList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "Lkotlin/collections/ArrayList;", "getFirstCashflowList", "icCloseVisibility", "getIcCloseVisibility", "icFilterVisibility", "getIcFilterVisibility", "initialCashInplace", BuildConfig.FLAVOR, "getInitialCashInplace", "isFirst", "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "sakuAjaBalance", "getSakuAjaBalance", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tempPage", "getTempPage", "setTempPage", "totalCommision", "getTotalCommision", "totalWeight", "getTotalWeight", "unformattedCashInPlace", "getUnformattedCashInPlace", "updateCashflowList", "getUpdateCashflowList", "clearFilter", BuildConfig.FLAVOR, "getCashInPlaceInfo", "getCashflow", "getFilterLabel", "getIsLoading", "getIsUpdate", "getSakuajaBalance", "onGetBalanceFailed", "e", BuildConfig.FLAVOR, "onGetBalanceSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "onGetCashInPlaceInfoFailed", "onGetCashInPlaceInfoSuccess", "Lid/anteraja/maa/agent/model/response/MaaCashInPlaceInfoResponseBody;", "onGetCashflowFailed", "onGetCashflowSuccess", "Lid/anteraja/maa/agent/model/response/MaaCashflowResponseBody;", "refreshCashflow", "setVisibility", "filterVisibility", "closeVisibility", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSakuajaCashflowViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12333b = new a(null);
    private final w<String> C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12334a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12336d;
    private int w;
    private boolean y;
    private int z;
    private final w<ArrayList<MaaCashflowDetails>> e = new w<>(new ArrayList());
    private final w<ArrayList<MaaCashflowDetails>> f = new w<>(new ArrayList());
    private final w<MaaCommisionFilterRequestBody> g = new w<>();
    private final w<String> h = new w<>();
    private final w<Boolean> i = new w<>(false);
    private final w<String> j = new w<>();
    private final w<String> k = new w<>();
    private final w<String> l = new w<>();
    private final w<Boolean> m = new w<>();
    private final w<Boolean> n = new w<>();
    private final w<Boolean> o = new w<>();
    private final w<String> p = new w<>();
    private final w<Double> q = new w<>();
    private final w<Double> r = new w<>();
    private final w<String> s = new w<>();
    private final w<String> t = new w<>("0");
    private final w<Double> u = new w<>();
    private final w<Integer> v = new w<>(0);
    private boolean x = true;
    private final w<Integer> A = new w<>(0);
    private final w<Integer> B = new w<>(8);

    public MaaSakuajaCashflowViewModel() {
        MaaUser maaUserA;
        String agentStaffId;
        w<String> wVar = new w<>();
        this.C = wVar;
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        wVar.b((liveDataD == null || (maaUserA = liveDataD.a()) == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) ? "50000706" : agentStaffId);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSakuajaCashflowViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final w<ArrayList<MaaCashflowDetails>> b() {
        return this.e;
    }

    public final w<ArrayList<MaaCashflowDetails>> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.h;
    }

    public final w<Boolean> f() {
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

    public final w<Boolean> j() {
        return this.m;
    }

    public final w<Boolean> k() {
        return this.n;
    }

    public final w<Boolean> l() {
        return this.o;
    }

    public final w<Double> m() {
        return this.r;
    }

    public final w<String> n() {
        return this.s;
    }

    public final w<String> o() {
        return this.t;
    }

    public final w<Double> p() {
        return this.u;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    public final w<Integer> r() {
        return this.A;
    }

    public final w<Integer> s() {
        return this.B;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getY() {
        return this.y;
    }

    public final boolean u() {
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    public final int v() {
        Integer numA = this.v.a();
        if (numA == null) {
            j.a();
        }
        return numA.intValue();
    }

    public final void w() {
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.i.b(true);
        HashMap map = new HashMap();
        new HashMap();
        MaaAgentApi maaAgentApi = this.f12334a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        String strA = this.C.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "agentStaffId.value!!");
        io.b.b.b bVarA = maaAgentApi.b(strA, BuildConfig.FLAVOR, this.w, 10, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "cashflow\n               …nGetCashflowFailed(it) })");
        io.b.b.a aVar = this.f12335c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCashflowResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaCashflowResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaCashflowResponseBody maaCashflowResponseBody) {
            MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = MaaSakuajaCashflowViewModel.this;
            j.a((Object) maaCashflowResponseBody, "it");
            maaSakuajaCashflowViewModel.a(maaCashflowResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = MaaSakuajaCashflowViewModel.this;
            j.a((Object) th, "it");
            maaSakuajaCashflowViewModel.a(th);
        }
    }

    public final void a(MaaCashflowResponseBody maaCashflowResponseBody) {
        j.c(maaCashflowResponseBody, "response");
        if (j.a((Object) maaCashflowResponseBody.getInfo(), (Object) "OK")) {
            this.i.b(false);
            if (maaCashflowResponseBody.getContent().getCashHistory().size() == 10) {
                int i = this.w;
                this.y = i == this.z;
                this.w = i + 1;
                this.v.b(0);
            } else {
                this.v.b(Integer.valueOf(maaCashflowResponseBody.getContent().getCashHistory().size()));
                int i2 = this.w;
                this.y = i2 == this.z;
                this.z = i2;
            }
            if (this.x) {
                this.x = false;
                this.e.b(maaCashflowResponseBody.getContent().getCashHistory());
            } else {
                this.f.b(maaCashflowResponseBody.getContent().getCashHistory());
            }
            this.r.b(Double.valueOf(maaCashflowResponseBody.getContent().getCashInPlace()));
            this.s.b(StringUtils.f16651a.d(String.valueOf((int) maaCashflowResponseBody.getContent().getCashInPlace())));
        } else {
            this.h.b(maaCashflowResponseBody.getInfo());
        }
        y();
        x();
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
        y();
    }

    public final void x() {
        new HashMap();
        new HashMap();
        MaaAgentApi maaAgentApi = this.f12334a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        String strA = this.C.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "agentStaffId.value!!");
        io.b.b.b bVarA = maaAgentApi.a(strA).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        j.a((Object) bVarA, "cashflow\n               …hInPlaceInfoFailed(it) })");
        io.b.b.a aVar = this.f12335c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCashInPlaceInfoResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaCashInPlaceInfoResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaCashInPlaceInfoResponseBody maaCashInPlaceInfoResponseBody) {
            MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = MaaSakuajaCashflowViewModel.this;
            j.a((Object) maaCashInPlaceInfoResponseBody, "it");
            maaSakuajaCashflowViewModel.a(maaCashInPlaceInfoResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = MaaSakuajaCashflowViewModel.this;
            j.a((Object) th, "it");
            maaSakuajaCashflowViewModel.b(th);
        }
    }

    public final void a(MaaCashInPlaceInfoResponseBody maaCashInPlaceInfoResponseBody) {
        j.c(maaCashInPlaceInfoResponseBody, "response");
        if (j.a((Object) maaCashInPlaceInfoResponseBody.getInfo(), (Object) "OK")) {
            this.u.b(Double.valueOf(maaCashInPlaceInfoResponseBody.getContent().getInitialCashInplace()));
        }
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    public final void y() {
        String agentStaffId;
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.i.b(true);
        HashMap map = new HashMap();
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) {
            agentStaffId = "50000706";
        }
        MaaAgentApi maaAgentApi = this.f12334a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        this.f12336d = maaAgentApi.d(agentStaffId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<MaaSakuajaBalanceResponseBody> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(MaaSakuajaBalanceResponseBody maaSakuajaBalanceResponseBody) {
            MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = MaaSakuajaCashflowViewModel.this;
            j.a((Object) maaSakuajaBalanceResponseBody, "it");
            maaSakuajaCashflowViewModel.a(maaSakuajaBalanceResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ca$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel = MaaSakuajaCashflowViewModel.this;
            j.a((Object) th, "it");
            maaSakuajaCashflowViewModel.c(th);
        }
    }

    public final void a(MaaSakuajaBalanceResponseBody maaSakuajaBalanceResponseBody) {
        j.c(maaSakuajaBalanceResponseBody, "response");
        if (j.a((Object) maaSakuajaBalanceResponseBody.getInfo(), (Object) "OK") && maaSakuajaBalanceResponseBody.getContent() != null) {
            this.t.b(StringUtils.f16651a.d(String.valueOf(maaSakuajaBalanceResponseBody.getContent().getBalance())));
        } else {
            this.t.b("0");
        }
        this.i.b(false);
    }

    public final void c(Throwable th) {
        j.c(th, "e");
        this.t.b("0");
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void z() {
        this.w = 0;
        this.z = 0;
        this.i.b(false);
        this.x = true;
        this.y = false;
        w();
    }

    public final void A() {
        this.l.b(BuildConfig.FLAVOR);
        this.j.b(BuildConfig.FLAVOR);
        this.k.b(BuildConfig.FLAVOR);
    }
}

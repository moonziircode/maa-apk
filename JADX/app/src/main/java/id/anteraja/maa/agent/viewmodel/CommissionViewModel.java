package id.anteraja.maa.agent.viewmodel;

import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.CommissionReport;
import id.anteraja.maa.agent.model.request.DailyCommReqBody;
import id.anteraja.maa.agent.model.request.SearchCmsnReqBody;
import id.anteraja.maa.agent.model.response.CmsnInfo;
import id.anteraja.maa.agent.model.response.CmsnValueDetails;
import id.anteraja.maa.agent.model.response.DailyCmsnResp;
import id.anteraja.maa.agent.model.response.SearchCmsnResp;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u0002012\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u000201J\u0006\u00104\u001a\u000201J\u0010\u00105\u001a\u0002012\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u0002012\u0006\u00109\u001a\u00020:H\u0002J\u000e\u0010;\u001a\u0002012\u0006\u0010<\u001a\u000207J\u000e\u0010=\u001a\u0002012\u0006\u00109\u001a\u00020>J\u000e\u0010?\u001a\u0002012\u0006\u0010<\u001a\u000207J\u000e\u0010@\u001a\u0002012\u0006\u00109\u001a\u00020AJ\u000e\u0010B\u001a\u0002012\u0006\u00102\u001a\u00020\u0005J\u000e\u0010C\u001a\u0002012\u0006\u0010D\u001a\u00020\u0005J\u0006\u0010E\u001a\u000201J\u0016\u0010F\u001a\u0002012\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005J\u0016\u0010I\u001a\u0002012\u0006\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0005R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R'\u0010(\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+0\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0007R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001c00X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "bsdFilter", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getBsdFilter", "()Landroidx/lifecycle/MutableLiveData;", "cmsnSummary", "Lid/anteraja/maa/agent/model/response/CmsnInfo;", "getCmsnSummary", "commissionApi", "Lid/anteraja/maa/agent/network/CommissionApi;", "getCommissionApi", "()Lid/anteraja/maa/agent/network/CommissionApi;", "setCommissionApi", "(Lid/anteraja/maa/agent/network/CommissionApi;)V", "displayFilter", "getDisplayFilter", "errMsg", "getErrMsg", "etEndDate", "getEtEndDate", "etStartDate", "getEtStartDate", "isProgressRunning", BuildConfig.FLAVOR, "maaUser", "Lid/anteraja/maa/db/service/model/MaaUser;", "getMaaUser", "reportEnd", "getReportEnd", "reportStart", "getReportStart", "reqEnd", "getReqEnd", "reqReportSent", "getReqReportSent", "reqStart", "getReqStart", "searchItem", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/CmsnValueDetails;", "Lkotlin/collections/ArrayList;", "getSearchItem", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "userRepo", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "value", "getDailyCmsn", "getUserInfo", "onGetDailyCmsnFailed", "t", BuildConfig.FLAVOR, "onGetDailyCmsnSuccess", "response", "Lid/anteraja/maa/agent/model/response/DailyCmsnResp;", "onSearchFailed", "e", "onSearchSuccess", "Lid/anteraja/maa/agent/model/response/SearchCmsnResp;", "onSendEmailFailed", "onSendEmailSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "refreshCashflow", "searchCommission", "awb", "sendEmail", "setCustomFilter", "dateType", "filterDate", "setFilterRequest", "start", "end", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CommissionViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CommissionApi f12569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<Boolean> f12571c = new w<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12572d = new w<>();
    private final w<String> e = new w<>(BuildConfig.FLAVOR);
    private final w<String> f = new w<>(BuildConfig.FLAVOR);
    private final w<String> g = new w<>(BuildConfig.FLAVOR);
    private final w<String> h = new w<>(BuildConfig.FLAVOR);
    private final w<String> i = new w<>(BuildConfig.FLAVOR);
    private final w<String> j = new w<>(BuildConfig.FLAVOR);
    private final w<String> k = new w<>(BuildConfig.FLAVOR);
    private final w<MaaUser> l = new w<>();
    private final w<String> m = new w<>();
    private final w<CmsnInfo> n = new w<>();
    private final w<ArrayList<CmsnValueDetails>> o = new w<>();
    private final w<Boolean> p = new w<>(false);
    private final LiveData<MaaUser> q = MaaUserRepository.f16690a.a().a();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.g$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f12575a = new c();

        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    public final w<Boolean> b() {
        return this.f12571c;
    }

    public final w<String> c() {
        return this.f12572d;
    }

    public final w<String> e() {
        return this.e;
    }

    public final w<String> f() {
        return this.f;
    }

    public final w<String> g() {
        return this.g;
    }

    public final w<String> h() {
        return this.h;
    }

    public final w<MaaUser> i() {
        return this.l;
    }

    public final w<String> j() {
        return this.m;
    }

    public final w<CmsnInfo> k() {
        return this.n;
    }

    public final w<ArrayList<CmsnValueDetails>> l() {
        return this.o;
    }

    public final w<Boolean> m() {
        return this.p;
    }

    public final void n() {
        w<MaaUser> wVar = this.l;
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        wVar.b(maaUserA);
    }

    public final void a(String str) {
        j.c(str, "value");
        this.e.b(str);
    }

    public final void a(String str, String str2) {
        j.c(str, "start");
        j.c(str2, "end");
        this.h.b(StringUtils.f16651a.b(str, "dd MMM yyyy", "yyyy-MM-dd"));
        this.i.b(StringUtils.f16651a.b(str2, "dd MMM yyyy", "yyyy-MM-dd"));
    }

    public final void b(String str, String str2) {
        j.c(str, "dateType");
        j.c(str2, "filterDate");
        if (j.a((Object) str, (Object) "start")) {
            this.f.b(str2);
        } else {
            this.g.b(str2);
        }
    }

    public final void c(String str) {
        j.c(str, "value");
        new Handler().postDelayed(c.f12575a, 1000L);
        this.e.b(str);
    }

    public final void o() {
        String agentNik;
        Boolean boolA = this.p.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.p.b(true);
        HashMap map = new HashMap();
        MaaUser maaUserA = this.q.a();
        String str = BuildConfig.FLAVOR;
        if (maaUserA == null || (agentNik = maaUserA.getAgentNik()) == null) {
            agentNik = BuildConfig.FLAVOR;
        }
        String strA = this.h.a();
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        String strA2 = this.i.a();
        if (strA2 != null) {
            str = strA2;
        }
        DailyCommReqBody dailyCommReqBody = new DailyCommReqBody(agentNik, strA, str);
        CommissionApi commissionApi = this.f12569a;
        if (commissionApi == null) {
            j.b("commissionApi");
        }
        io.b.b.b bVarA = commissionApi.a(dailyCommReqBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "request\n                …GetDailyCmsnFailed(it) })");
        io.b.b.a aVar = this.f12570b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.g$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DailyCmsnResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<DailyCmsnResp> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(DailyCmsnResp dailyCmsnResp) {
            CommissionViewModel commissionViewModel = CommissionViewModel.this;
            j.a((Object) dailyCmsnResp, "it");
            commissionViewModel.a(dailyCmsnResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.g$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            CommissionViewModel commissionViewModel = CommissionViewModel.this;
            j.a((Object) th, "it");
            commissionViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DailyCmsnResp dailyCmsnResp) {
        if (dailyCmsnResp.getStatus() == 200) {
            this.n.b(dailyCmsnResp.getContent());
        }
        this.p.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.m;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.p.b(false);
    }

    public final void p() {
        Boolean boolA = this.p.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.p.b(true);
        StringUtils stringUtils = StringUtils.f16651a;
        String strA = this.h.a();
        String str = BuildConfig.FLAVOR;
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        String strB = stringUtils.b(strA, "yyyy-MM-dd", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        StringUtils stringUtils2 = StringUtils.f16651a;
        String strA2 = this.i.a();
        if (strA2 != null) {
            str = strA2;
        }
        CommissionReport commissionReport = new CommissionReport("DISPLAY_OUT", null, strB, stringUtils2.b(str, "yyyy-MM-dd", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"), "commission_report");
        CommissionApi commissionApi = this.f12569a;
        if (commissionApi == null) {
            j.b("commissionApi");
        }
        io.b.b.b bVarA = commissionApi.a(commissionReport).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
        j.a((Object) bVarA, "commision\n              … onSendEmailFailed(it) })");
        io.b.b.a aVar = this.f12570b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.g$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<CommonResponse> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            CommissionViewModel commissionViewModel = CommissionViewModel.this;
            j.a((Object) commonResponse, "it");
            commissionViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.g$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            CommissionViewModel commissionViewModel = CommissionViewModel.this;
            j.a((Object) th, "it");
            commissionViewModel.a(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        j.c(commonResponse, "response");
        if (commonResponse.getStatus() == 200) {
            this.f12571c.b(true);
        }
        this.p.b(false);
        o();
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.m;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.f12571c.b(false);
        this.p.b(false);
    }

    public final void d(String str) {
        String agentNik;
        j.c(str, "awb");
        Boolean boolA = this.p.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.p.b(true);
        HashMap map = new HashMap();
        MaaUser maaUserA = this.q.a();
        if (maaUserA == null || (agentNik = maaUserA.getAgentNik()) == null) {
            agentNik = BuildConfig.FLAVOR;
        }
        SearchCmsnReqBody searchCmsnReqBody = new SearchCmsnReqBody(agentNik, str);
        CommissionApi commissionApi = this.f12569a;
        if (commissionApi == null) {
            j.b("commissionApi");
        }
        io.b.b.b bVarA = commissionApi.a(searchCmsnReqBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "commission\n             …  { onSearchFailed(it) })");
        io.b.b.a aVar = this.f12570b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.g$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/SearchCmsnResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<SearchCmsnResp> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(SearchCmsnResp searchCmsnResp) {
            CommissionViewModel commissionViewModel = CommissionViewModel.this;
            j.a((Object) searchCmsnResp, "it");
            commissionViewModel.a(searchCmsnResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.g$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            CommissionViewModel commissionViewModel = CommissionViewModel.this;
            j.a((Object) th, "it");
            commissionViewModel.b(th);
        }
    }

    public final void a(SearchCmsnResp searchCmsnResp) {
        j.c(searchCmsnResp, "response");
        if (searchCmsnResp.getStatus() == 200) {
            this.o.b(searchCmsnResp.getContent().getCmsnValue());
        }
        this.p.b(false);
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.m;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.f12571c.b(false);
        this.p.b(false);
    }
}

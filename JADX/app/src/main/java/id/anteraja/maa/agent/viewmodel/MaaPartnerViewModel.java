package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.response.DisplayOutCmsnResp;
import id.anteraja.maa.agent.model.response.MaaPartnerResponseBody;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.NonFirebaseNotifRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bh, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0010J\u0006\u0010>\u001a\u00020<J\u0006\u0010?\u001a\u00020<J\u0006\u0010@\u001a\u00020<J\u0006\u0010A\u001a\u00020<J\b\u0010B\u001a\u00020<H\u0014J\u000e\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020EJ\u000e\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020HJ\u0010\u0010I\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010J\u001a\u00020<2\u0006\u0010G\u001a\u00020KH\u0002J\u0010\u0010L\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010M\u001a\u00020<2\u0006\u0010G\u001a\u00020NH\u0002J\u0006\u0010O\u001a\u00020<J\u0006\u0010P\u001a\u00020<J\u000e\u0010Q\u001a\u00020<2\u0006\u0010R\u001a\u00020'R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR#\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\bR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\bR\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\bR\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u0005008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\bR\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\bR\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020)00¢\u0006\b\n\u0000\u001a\u0004\b:\u00102¨\u0006S"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_clearNotif", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "addressBookVisibility", "getAddressBookVisibility", "()Landroidx/lifecycle/MutableLiveData;", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "cmsnEnabled", BuildConfig.FLAVOR, "getCmsnEnabled", "commisionDate", BuildConfig.FLAVOR, "getCommisionDate", "commisionTotal", "getCommisionTotal", "commissionApi", "Lid/anteraja/maa/agent/network/CommissionApi;", "getCommissionApi", "()Lid/anteraja/maa/agent/network/CommissionApi;", "setCommissionApi", "(Lid/anteraja/maa/agent/network/CommissionApi;)V", "csNumber", "getCsNumber", "errorMessage", "getErrorMessage", "initial", "getInitial", "isLogoutTriggered", "Lkotlin/Pair;", "isProgressRunning", "mUserPreferenceRepository", "Lid/anteraja/maa/db/service/repository/UserPreferenceRepository;", "maaUser", "Lid/anteraja/maa/db/service/model/MaaUser;", "getMaaUser", "mouUrl", "getMouUrl", "nonFirebaseRepo", "Lid/anteraja/maa/db/service/repository/NonFirebaseNotifRepository;", "resetStatus", "Landroidx/lifecycle/LiveData;", "getResetStatus", "()Landroidx/lifecycle/LiveData;", "sopUrl", "getSopUrl", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "userName", "getUserName", "userRepo", "getUserRepo", "activateAddressBook", BuildConfig.FLAVOR, "state", "clearNotification", "getDisplayOutCmsn", "getPartnerData", "logout", "onCleared", "onGetCommisionFailed", "e", BuildConfig.FLAVOR, "onGetCommisionSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaPartnerResponseBody;", "onGetDisplayFailed", "onGetDisplaySuccess", "Lid/anteraja/maa/agent/model/response/DisplayOutCmsnResp;", "onLogoutFailed", "onLogoutSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "setPreferences", "setUserName", "setUserPreferenceRepository", "userPreferenceRepository", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPartnerViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CommissionApi f12249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private UserPreferenceRepository f12251d;
    private final LiveData<MaaUser> e = MaaUserRepository.f16690a.a().a();
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<String> h = new w<>();
    private final w<String> i = new w<>();
    private final w<Boolean> j = new w<>(false);
    private final w<Boolean> k = new w<>(false);
    private final w<Pair<Boolean, Boolean>> l = new w<>(new Pair(false, false));
    private final w<String> m = new w<>();
    private final w<String> n = new w<>();
    private final w<String> o = new w<>();
    private final w<String> p = new w<>();
    private final w<Integer> q = new w<>(8);
    private final w<MaaUser> r = new w<>();
    private final NonFirebaseNotifRepository s = new NonFirebaseNotifRepository();
    private final w<Integer> t = new w<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
    }

    public final LiveData<MaaUser> b() {
        return this.e;
    }

    public final w<String> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.g;
    }

    public final w<String> f() {
        return this.h;
    }

    public final w<Boolean> g() {
        return this.k;
    }

    public final w<Pair<Boolean, Boolean>> h() {
        return this.l;
    }

    public final w<String> i() {
        return this.m;
    }

    public final w<String> j() {
        return this.n;
    }

    public final w<String> k() {
        return this.o;
    }

    public final w<Integer> l() {
        return this.q;
    }

    public final LiveData<Integer> m() {
        return this.t;
    }

    public final void n() {
        MaaUser maaUserA = this.e.a();
        if (maaUserA == null) {
            j.a();
        }
        String agentId = maaUserA.getAgentId();
        HashMap map = new HashMap();
        CommissionApi commissionApi = this.f12249b;
        if (commissionApi == null) {
            j.b("commissionApi");
        }
        io.b.b.b bVarA = commissionApi.a(agentId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "submission\n            .…onGetDisplayFailed(it) })");
        io.b.b.a aVar = this.f12250c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bh$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DisplayOutCmsnResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<DisplayOutCmsnResp> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(DisplayOutCmsnResp displayOutCmsnResp) {
            MaaPartnerViewModel maaPartnerViewModel = MaaPartnerViewModel.this;
            j.a((Object) displayOutCmsnResp, "it");
            maaPartnerViewModel.a(displayOutCmsnResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bh$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaPartnerViewModel maaPartnerViewModel = MaaPartnerViewModel.this;
            j.a((Object) th, "it");
            maaPartnerViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DisplayOutCmsnResp displayOutCmsnResp) {
        if (j.a((Object) displayOutCmsnResp.getInfo(), (Object) "OK")) {
            this.k.b(Boolean.valueOf(displayOutCmsnResp.getContent().getToggleDisplayOut()));
        }
    }

    public final void o() {
        Boolean boolA = this.j.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.j.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        HashMap map = new HashMap();
        MaaAgentApi maaAgentApi = this.f12248a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaUserA.getAgentStaffId(), map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        j.a((Object) bVarA, "commision\n              …GetCommisionFailed(it) })");
        io.b.b.a aVar = this.f12250c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bh$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPartnerResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaPartnerResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaPartnerResponseBody maaPartnerResponseBody) {
            MaaPartnerViewModel maaPartnerViewModel = MaaPartnerViewModel.this;
            j.a((Object) maaPartnerResponseBody, "it");
            maaPartnerViewModel.a(maaPartnerResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bh$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaPartnerViewModel maaPartnerViewModel = MaaPartnerViewModel.this;
            j.a((Object) th, "it");
            maaPartnerViewModel.a(th);
        }
    }

    public final void a(MaaPartnerResponseBody maaPartnerResponseBody) {
        j.c(maaPartnerResponseBody, "response");
        if (j.a((Object) maaPartnerResponseBody.getInfo(), (Object) "OK")) {
            this.n.b(StringUtils.f16651a.a(StringUtils.f16651a.a(maaPartnerResponseBody.getContent().getCurrentDate(), "yyyy-MM-dd'T'HH:mm:ss.SSSZ", (Locale) null).getTime(), "dd MMMM yyyy"));
            this.o.b(StringUtils.f16651a.d(String.valueOf(maaPartnerResponseBody.getContent().getTotalComission())));
        } else {
            this.i.b(maaPartnerResponseBody.getInfo());
        }
        this.j.b(false);
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        this.i.b(th.getMessage());
        this.j.b(false);
    }

    public final void p() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        map2.put("agent_staff_id", maaUserA.getAgentStaffId());
        MaaAgentApi maaAgentApi = this.f12248a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(map2, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        j.a((Object) bVarA, "logout\n            .obse…  { onLogoutFailed(it) })");
        io.b.b.a aVar = this.f12250c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bh$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<CommonResponse> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaPartnerViewModel maaPartnerViewModel = MaaPartnerViewModel.this;
            j.a((Object) commonResponse, "it");
            maaPartnerViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bh$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaPartnerViewModel maaPartnerViewModel = MaaPartnerViewModel.this;
            j.a((Object) th, "it");
            maaPartnerViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.l.b(new Pair<>(true, true));
        } else {
            this.l.b(new Pair<>(true, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        this.l.b(new Pair<>(true, false));
    }

    public final void q() {
        MaaUser maaUserA;
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        if (liveDataD == null || (maaUserA = liveDataD.a()) == null) {
            return;
        }
        j.a((Object) maaUserA, "it");
        this.m.b(maaUserA.getName() + '!');
    }

    public final void a(boolean z) {
        if (z) {
            this.q.b(0);
        }
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12250c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void a(UserPreferenceRepository userPreferenceRepository) {
        j.c(userPreferenceRepository, "userPreferenceRepository");
        this.f12251d = userPreferenceRepository;
        r();
    }

    public final void r() {
        UserPreferenceRepository userPreferenceRepository = this.f12251d;
        if (userPreferenceRepository == null) {
            j.b("mUserPreferenceRepository");
        }
        userPreferenceRepository.a("acaDbVersion");
        this.f.b(com.d.a.a.a.a("CS_NUMBER", "02150603333"));
        this.g.b(com.d.a.a.a.a("SOP_URL", "https://anteraja.id"));
        this.h.b(com.d.a.a.a.a("MOU_URL", "https://anteraja.id"));
    }
}

package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.request.MaaVerifyOtpRequestBody;
import id.anteraja.maa.agent.model.response.MaaOtpResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.n;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bf, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\rJ\b\u0010#\u001a\u00020!H\u0014J\b\u0010$\u001a\u00020!H\u0002J\b\u0010%\u001a\u00020!H\u0002J\u0006\u0010&\u001a\u00020!J\u0010\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020!2\u0006\u0010+\u001a\u00020,H\u0002J\u000e\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00020\rJ\u000e\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020\rJ\u0006\u00102\u001a\u00020!J\u000e\u00103\u001a\u00020!2\u0006\u00104\u001a\u000205R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR&\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00170\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000fR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaOtpViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "errorOtp", "getErrorOtp", "isOtpSuccess", BuildConfig.FLAVOR, "isOtpSuccess$agent_release", "isProgressRunning", "isTimerStarted", "Lkotlin/Pair;", "isTimerStarted$agent_release", "nia", "phone", "showMessage", "getShowMessage", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "token", "getOtp", BuildConfig.FLAVOR, "getToken", "onCleared", "onProgressFinish", "onProgressStart", "onResendClicked", "onRetrieveFailed", "e", BuildConfig.FLAVOR, "onRetrieveOtpSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaOtpResponseBody;", "onRetrieveVerifyOtpForgotSuccess", "setNia", "mNia", "setPhone", "num", "startTimer", "verifyOtpForgot", "user", "Lid/anteraja/maa/agent/model/request/MaaVerifyOtpRequestBody;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaOtpViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12243d;
    private final w<Pair<Boolean, Boolean>> e;
    private final w<String> f;
    private final w<String> g;
    private final w<String> h;
    private final w<String> i;
    private final w<Boolean> j;
    private final w<String> k;
    private final w<String> l;

    public MaaOtpViewModel() {
        w<Boolean> wVar = new w<>();
        this.f12243d = wVar;
        w<Pair<Boolean, Boolean>> wVar2 = new w<>();
        this.e = wVar2;
        w<String> wVar3 = new w<>();
        this.f = wVar3;
        w<String> wVar4 = new w<>();
        this.g = wVar4;
        w<String> wVar5 = new w<>();
        this.h = wVar5;
        w<String> wVar6 = new w<>();
        this.i = wVar6;
        w<Boolean> wVar7 = new w<>();
        this.j = wVar7;
        this.k = new w<>();
        this.l = new w<>();
        wVar.b(false);
        wVar2.b(new Pair<>(false, false));
        wVar3.b(BuildConfig.FLAVOR);
        wVar6.b(BuildConfig.FLAVOR);
        wVar4.b(BuildConfig.FLAVOR);
        wVar5.b(BuildConfig.FLAVOR);
        wVar7.b(false);
    }

    public final w<Pair<Boolean, Boolean>> b() {
        return this.e;
    }

    public final w<String> c() {
        return this.i;
    }

    public final w<Boolean> e() {
        return this.j;
    }

    public final w<String> f() {
        return this.l;
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12241b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void a(String str) {
        j.c(str, "num");
        this.f.b(str);
    }

    public final void c(String str) {
        j.c(str, "mNia");
        this.g.b(str);
    }

    public final String g() {
        String strA = this.h.a();
        if (strA == null) {
            j.a();
        }
        return strA;
    }

    public final void h() {
        this.e.b(new Pair<>(false, true));
        i();
    }

    public final void i() {
        k();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = map;
        String strA = this.g.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "nia.value!!");
        map3.put("nia", strA);
        MaaAgentApi maaAgentApi = this.f12240a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(map3, map2).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        this.f12242c = bVarA;
        io.b.b.a aVar = this.f12241b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bf$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaOtpResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaOtpResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaOtpResponseBody maaOtpResponseBody) {
            MaaOtpViewModel maaOtpViewModel = MaaOtpViewModel.this;
            j.a((Object) maaOtpResponseBody, "it");
            maaOtpViewModel.a(maaOtpResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bf$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaOtpViewModel maaOtpViewModel = MaaOtpViewModel.this;
            j.a((Object) th, "it");
            maaOtpViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaOtpResponseBody maaOtpResponseBody) {
        if (j.a((Object) maaOtpResponseBody.getInfo(), (Object) "OK")) {
            w<Pair<Boolean, Boolean>> wVar = this.e;
            Pair<Boolean, Boolean> pairA = this.e.a();
            if (pairA == null) {
                j.a();
            }
            wVar.b(new Pair<>(true, pairA.b()));
        } else {
            this.i.b(maaOtpResponseBody.getInfo());
        }
        l();
    }

    public final void a(MaaVerifyOtpRequestBody maaVerifyOtpRequestBody) {
        j.c(maaVerifyOtpRequestBody, "user");
        k();
        HashMap map = new HashMap();
        MaaAgentApi maaAgentApi = this.f12240a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaVerifyOtpRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        this.f12242c = bVarA;
        io.b.b.a aVar = this.f12241b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bf$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaOtpResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaOtpResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaOtpResponseBody maaOtpResponseBody) {
            MaaOtpViewModel maaOtpViewModel = MaaOtpViewModel.this;
            j.a((Object) maaOtpResponseBody, "it");
            maaOtpViewModel.b(maaOtpResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bf$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaOtpViewModel maaOtpViewModel = MaaOtpViewModel.this;
            j.a((Object) th, "it");
            maaOtpViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaOtpResponseBody maaOtpResponseBody) {
        l();
        if (j.a((Object) maaOtpResponseBody.getInfo(), (Object) "OK")) {
            this.h.b(maaOtpResponseBody.getContent().getToken());
            this.j.b(true);
        } else {
            this.i.b(CommonLib.f16471b.a().getString(b.l.V));
        }
    }

    private final void k() {
        this.f12243d.b(true);
        this.i.b(BuildConfig.FLAVOR);
    }

    private final void l() {
        this.f12243d.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.l;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        l();
    }

    public final void j() {
        w<Pair<Boolean, Boolean>> wVar = this.e;
        Pair<Boolean, Boolean> pairA = this.e.a();
        if (pairA == null) {
            j.a();
        }
        wVar.b(new Pair<>(true, pairA.b()));
    }
}

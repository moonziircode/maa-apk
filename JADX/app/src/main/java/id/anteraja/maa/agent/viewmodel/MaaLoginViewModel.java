package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.network.BackendService;
import id.anteraja.maa.agent.network.MaaCasApi;
import id.anteraja.maa.agent.network.MaaGatewayApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.DeviceUtil;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.model.Profile;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.coroutines.intrinsics.b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.bs;
import kotlinx.coroutines.cf;
import kotlinx.coroutines.f;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bb, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010;\u001a\u00020 H\u0002J\b\u0010<\u001a\u00020=H\u0014J\u0006\u0010>\u001a\u00020=J\u0006\u0010?\u001a\u00020=R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030\u000f¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0012R\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002060\u000f¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0012R \u00108\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0012\"\u0004\b:\u0010)¨\u0006@"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaLoginViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "casApi", "Lid/anteraja/maa/agent/network/MaaCasApi;", "getCasApi", "()Lid/anteraja/maa/agent/network/MaaCasApi;", "setCasApi", "(Lid/anteraja/maa/agent/network/MaaCasApi;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "errInfo", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrInfo", "()Landroidx/lifecycle/MutableLiveData;", "errorAuth", "getErrorAuth", "errorPassword", "getErrorPassword", "errorUsername", "getErrorUsername", "gatewayApi", "Lid/anteraja/maa/agent/network/MaaGatewayApi;", "getGatewayApi", "()Lid/anteraja/maa/agent/network/MaaGatewayApi;", "setGatewayApi", "(Lid/anteraja/maa/agent/network/MaaGatewayApi;)V", "isProgressRunning", BuildConfig.FLAVOR, "job", "Lkotlinx/coroutines/CompletableJob;", "partnerRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/Partner;", "password", "getPassword", "setPassword", "(Landroidx/lifecycle/MutableLiveData;)V", "service", "Lid/anteraja/maa/agent/network/BackendService;", "getService", "()Lid/anteraja/maa/agent/network/BackendService;", "setService", "(Lid/anteraja/maa/agent/network/BackendService;)V", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "userOutlet", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUserOutlet", "userRekan", "Lid/anteraja/maa/db/service/model/Profile;", "getUserRekan", "username", "getUsername", "setUsername", "isValid", "onCleared", BuildConfig.FLAVOR, "onLoginClicked", "setupAccountPref", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaLoginViewModel extends MaaAgentViewModel implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BackendService f12224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaCasApi f12225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaGatewayApi f12226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.a f12227d;
    private CompletableJob e = cf.a(null, 1, null);
    private final CoroutineContext f = Dispatchers.b().plus(this.e);
    private w<String> g = new w<>();
    private w<String> h = new w<>();
    private final w<String> i;
    private final w<String> j;
    private final w<String> k;
    private final w<String> l;
    private final w<MaaUser> m;
    private final w<Profile> n;
    private final LiveData<Partner> o;
    private final w<Boolean> p;

    public MaaLoginViewModel() {
        w<String> wVar = new w<>();
        this.i = wVar;
        w<String> wVar2 = new w<>();
        this.j = wVar2;
        this.k = new w<>();
        this.l = new w<>();
        this.m = new w<>();
        this.n = new w<>();
        this.o = PartnerRepository.f16694a.a().a();
        w<Boolean> wVar3 = new w<>();
        this.p = wVar3;
        wVar3.b(false);
        wVar.b((String) null);
        wVar2.b((String) null);
    }

    public final BackendService b() {
        BackendService backendService = this.f12224a;
        if (backendService == null) {
            j.b("service");
        }
        return backendService;
    }

    public final MaaCasApi c() {
        MaaCasApi maaCasApi = this.f12225b;
        if (maaCasApi == null) {
            j.b("casApi");
        }
        return maaCasApi;
    }

    public final MaaGatewayApi e() {
        MaaGatewayApi maaGatewayApi = this.f12226c;
        if (maaGatewayApi == null) {
            j.b("gatewayApi");
        }
        return maaGatewayApi;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF() {
        return this.f;
    }

    public final w<String> f() {
        return this.g;
    }

    public final w<String> g() {
        return this.h;
    }

    public final w<String> h() {
        return this.i;
    }

    public final w<String> i() {
        return this.j;
    }

    public final w<String> j() {
        return this.k;
    }

    public final w<MaaUser> k() {
        return this.m;
    }

    public final w<Profile> l() {
        return this.n;
    }

    public final w<Boolean> m() {
        return this.p;
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12227d;
        if (aVar != null) {
            aVar.c();
        }
        bs.b(getF(), null, 1, null);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bb$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaLoginViewModel.kt", c = {R.styleable.AppCompatTheme_panelMenuListWidth}, d = "invokeSuspend", e = "id.anteraja.maa.agent.viewmodel.MaaLoginViewModel$onLoginClicked$1")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f12229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f12230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f12231d;
        Object e;
        Object f;
        Object g;
        Object h;
        Object i;
        int j;
        private CoroutineScope l;

        a(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            a aVar = MaaLoginViewModel.this.new a(continuation);
            aVar.l = (CoroutineScope) obj;
            return aVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            Object objA = b.a();
            int i = this.j;
            if (i == 0) {
                p.a(obj);
                CoroutineScope coroutineScope = this.l;
                MaaLoginUserUtil maaLoginUserUtil = new MaaLoginUserUtil();
                String string = MaaAgentLib.f11181c.b().getString("pushToken", BuildConfig.FLAVOR);
                String f16522d = DeviceUtil.f16520b.a().getF16522d();
                String e = DeviceUtil.f16520b.a().getE();
                String f = DeviceUtil.f16520b.a().getF();
                String g = DeviceUtil.f16520b.a().getG();
                String h = DeviceUtil.f16520b.a().getH();
                String i2 = DeviceUtil.f16520b.a().getI();
                BackendService backendServiceB = MaaLoginViewModel.this.b();
                MaaCasApi maaCasApiC = MaaLoginViewModel.this.c();
                MaaGatewayApi maaGatewayApiE = MaaLoginViewModel.this.e();
                String strA = MaaLoginViewModel.this.f().a();
                if (strA == null) {
                    j.a();
                }
                j.a((Object) strA, "username.value!!");
                String str = strA;
                String strA2 = MaaLoginViewModel.this.g().a();
                if (strA2 == null) {
                    j.a();
                }
                j.a((Object) strA2, "password.value!!");
                String str2 = strA2;
                w<MaaUser> wVarK = MaaLoginViewModel.this.k();
                w<Profile> wVarL = MaaLoginViewModel.this.l();
                w<Boolean> wVarM = MaaLoginViewModel.this.m();
                w<String> wVarH = MaaLoginViewModel.this.h();
                w<String> wVarI = MaaLoginViewModel.this.i();
                w<String> wVarJ = MaaLoginViewModel.this.j();
                String str3 = string != null ? string : BuildConfig.FLAVOR;
                this.f12228a = coroutineScope;
                this.f12229b = maaLoginUserUtil;
                this.f12230c = string;
                this.f12231d = f16522d;
                this.e = e;
                this.f = f;
                this.g = g;
                this.h = h;
                this.i = i2;
                this.j = 1;
                if (maaLoginUserUtil.a(backendServiceB, maaCasApiC, maaGatewayApiE, str, str2, wVarK, wVarL, wVarM, wVarH, wVarI, wVarJ, f16522d, e, f, g, h, i2, str3, this) == objA) {
                    return objA;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            return v.f17480a;
        }
    }

    public final void n() {
        if (p()) {
            f.a(this, null, null, new a(null), 3, null);
        }
    }

    private final boolean p() {
        this.i.b((String) null);
        this.j.b((String) null);
        String strA = this.g.a();
        if (strA == null || strA.length() == 0) {
            this.i.b(CommonLib.f16471b.a().getString(b.l.I));
            return false;
        }
        String strA2 = this.g.a();
        if ((strA2 != null ? strA2.length() : 0) < 8) {
            this.i.b(CommonLib.f16471b.a().getString(b.l.an));
            return false;
        }
        String strA3 = this.h.a();
        if (strA3 == null || strA3.length() == 0) {
            this.j.b(CommonLib.f16471b.a().getString(b.l.I));
            return false;
        }
        String strA4 = this.h.a();
        if ((strA4 != null ? strA4.length() : 0) >= 5) {
            return true;
        }
        this.j.b(CommonLib.f16471b.a().getString(b.l.W));
        return false;
    }

    public final void o() {
        String code;
        MaaLoginUserUtil maaLoginUserUtil = new MaaLoginUserUtil();
        Partner partnerA = this.o.a();
        if (partnerA == null || (code = partnerA.getCode()) == null) {
            code = "REKAN_OUTLET";
        }
        maaLoginUserUtil.a(code);
    }
}

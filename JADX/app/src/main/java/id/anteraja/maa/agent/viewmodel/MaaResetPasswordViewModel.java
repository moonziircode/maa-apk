package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.MaaForgotPasswordRequestBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.n;
import io.b.d.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.by, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020#H\u0014J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020#J\u000e\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u000bJ\u000e\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020\u000bR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\r¨\u00061"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaResetPasswordViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "confirmPass", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getConfirmPass", "()Landroidx/lifecycle/MutableLiveData;", "disposable", "Lio/reactivex/disposables/Disposable;", "errorConfirmPass", "getErrorConfirmPass", "errorMessage", "getErrorMessage", "errorNewPass", "getErrorNewPass", "isForgotPasswordSuccess", BuildConfig.FLAVOR, "isProgressRunning", "newPass", "getNewPass", "nia", "getNia", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "token", "getToken", "isValid", "onCleared", BuildConfig.FLAVOR, "onProgressFinish", "onProgressStart", "onRetrieveFailed", "e", BuildConfig.FLAVOR, "onRetrieveForgotPasswordSuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "onSaveClicked", "setNia", "num", "setToken", "mToken", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaResetPasswordViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12317d;
    private final w<String> e;
    private final w<String> f;
    private final w<String> g;
    private final w<String> h;
    private final w<String> i;
    private final w<Boolean> j;
    private final w<String> k;
    private final w<Boolean> l;

    public MaaResetPasswordViewModel() {
        w<String> wVar = new w<>();
        this.f12317d = wVar;
        w<String> wVar2 = new w<>();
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
        w<Boolean> wVar8 = new w<>();
        this.l = wVar8;
        wVar.b(BuildConfig.FLAVOR);
        wVar2.b(BuildConfig.FLAVOR);
        wVar3.b(BuildConfig.FLAVOR);
        wVar4.b(BuildConfig.FLAVOR);
        wVar5.b((String) null);
        wVar6.b((String) null);
        wVar7.b(false);
        wVar8.b(false);
    }

    public final w<String> b() {
        return this.f;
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

    public final w<Boolean> g() {
        return this.j;
    }

    public final w<String> h() {
        return this.k;
    }

    public final w<Boolean> i() {
        return this.l;
    }

    public final void a(String str) {
        j.c(str, "num");
        this.f12317d.b(str);
    }

    public final void c(String str) {
        j.c(str, "mToken");
        this.e.b(str);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12315b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void j() {
        if (k()) {
            l();
            HashMap map = new HashMap();
            String strA = this.f12317d.a();
            if (strA == null) {
                j.a();
            }
            j.a((Object) strA, "nia.value!!");
            String str = strA;
            String strA2 = this.f.a();
            if (strA2 == null) {
                j.a();
            }
            j.a((Object) strA2, "newPass.value!!");
            String str2 = strA2;
            String strA3 = this.e.a();
            if (strA3 == null) {
                j.a();
            }
            j.a((Object) strA3, "token.value!!");
            MaaForgotPasswordRequestBody maaForgotPasswordRequestBody = new MaaForgotPasswordRequestBody(str, str2, strA3);
            MaaAgentApi maaAgentApi = this.f12314a;
            if (maaAgentApi == null) {
                j.b("agentApi");
            }
            io.b.b.b bVarA = maaAgentApi.a(maaForgotPasswordRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            this.f12316c = bVarA;
            io.b.b.a aVar = this.f12315b;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.by$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<CommonResponse> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaResetPasswordViewModel maaResetPasswordViewModel = MaaResetPasswordViewModel.this;
            j.a((Object) commonResponse, "it");
            maaResetPasswordViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.by$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaResetPasswordViewModel maaResetPasswordViewModel = MaaResetPasswordViewModel.this;
            j.a((Object) th, "it");
            maaResetPasswordViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.l.b(true);
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.k;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        m();
    }

    private final boolean k() {
        this.h.b((String) null);
        this.i.b((String) null);
        String strA = this.f.a();
        if (strA != null) {
            if (strA.length() == 0) {
                this.h.b(CommonLib.f16471b.a().getString(b.l.I));
                return false;
            }
        }
        String strA2 = this.g.a();
        if (strA2 != null) {
            if (strA2.length() == 0) {
                this.i.b(CommonLib.f16471b.a().getString(b.l.I));
                return false;
            }
        }
        if (!(!j.a((Object) this.f.a(), (Object) this.g.a()))) {
            return true;
        }
        this.i.b(CommonLib.f16471b.a().getString(b.l.R));
        return false;
    }

    private final void l() {
        this.j.b(true);
    }

    private final void m() {
        this.j.b(false);
    }
}

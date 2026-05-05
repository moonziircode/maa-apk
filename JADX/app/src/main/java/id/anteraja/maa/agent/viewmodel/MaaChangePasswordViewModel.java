package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.MaaChangePasswordRequestBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import io.b.d.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ac, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010*\u001a\u00020\u0019H\u0002J\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u00020,H\u0014J\b\u0010.\u001a\u00020,H\u0002J\b\u0010/\u001a\u00020,H\u0002J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020,2\u0006\u00104\u001a\u000205H\u0002J\u001e\u00106\u001a\u00020,2\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000bJ\u0006\u0010:\u001a\u00020,R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\rR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\r¨\u0006;"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "confirmPass", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getConfirmPass", "()Landroidx/lifecycle/MutableLiveData;", "disposable", "Lio/reactivex/disposables/Disposable;", "errorConfirmPass", "getErrorConfirmPass", "errorMessage", "getErrorMessage", "errorNewPass", "getErrorNewPass", "errorOldPass", "getErrorOldPass", "isChangePassSuccess", BuildConfig.FLAVOR, "isProgressRunning", "newPass", "getNewPass", "oldPass", "getOldPass", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "user", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUser", "()Landroidx/lifecycle/LiveData;", "userRepoInstance", "Lid/anteraja/maa/db/service/repository/MaaUserRepository;", "username", "getUsername", "isValid", "onChangePasswordClicked", BuildConfig.FLAVOR, "onCleared", "onProgressFinish", "onProgressStart", "onRetrieveFailed", "e", BuildConfig.FLAVOR, "onRetrieveSuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "setNewPassWord", "oldPassword", "newPassword", "newPasswordConfirm", "updateChangePassStat", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaChangePasswordViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12099d;
    private final w<String> e;
    private final w<String> f;
    private final w<String> g;
    private final w<String> h;
    private final w<String> i;
    private final w<String> j;
    private final w<String> k;
    private final w<Boolean> l;
    private final w<Boolean> m;
    private final MaaUserRepository n;
    private final LiveData<MaaUser> o;

    public MaaChangePasswordViewModel() {
        w<String> wVar = new w<>();
        this.f12099d = wVar;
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
        w<String> wVar7 = new w<>();
        this.j = wVar7;
        this.k = new w<>();
        w<Boolean> wVar8 = new w<>();
        this.l = wVar8;
        w<Boolean> wVar9 = new w<>();
        this.m = wVar9;
        this.n = MaaUserRepository.f16690a.a();
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.o = liveDataA;
        MaaUser maaUserA = liveDataA.a();
        wVar.b(maaUserA != null ? maaUserA.getUserId() : null);
        wVar2.b(BuildConfig.FLAVOR);
        wVar3.b(BuildConfig.FLAVOR);
        wVar4.b(BuildConfig.FLAVOR);
        wVar5.b((String) null);
        wVar6.b((String) null);
        wVar7.b((String) null);
        wVar8.b(false);
        wVar9.b(false);
    }

    public final w<String> b() {
        return this.f12099d;
    }

    public final w<String> c() {
        return this.e;
    }

    public final w<String> e() {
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

    public final w<Boolean> k() {
        return this.l;
    }

    public final w<Boolean> l() {
        return this.m;
    }

    public final LiveData<MaaUser> m() {
        return this.o;
    }

    public final void n() {
        this.n.a("true");
    }

    public final void o() {
        if (p()) {
            q();
            HashMap map = new HashMap();
            String strA = this.f12099d.a();
            if (strA == null) {
                j.a();
            }
            j.a((Object) strA, "username.value!!");
            String str = strA;
            String strA2 = this.e.a();
            if (strA2 == null) {
                j.a();
            }
            j.a((Object) strA2, "oldPass.value!!");
            String str2 = strA2;
            String strA3 = this.f.a();
            if (strA3 == null) {
                j.a();
            }
            j.a((Object) strA3, "newPass.value!!");
            MaaChangePasswordRequestBody maaChangePasswordRequestBody = new MaaChangePasswordRequestBody(str, str2, strA3);
            MaaAgentApi maaAgentApi = this.f12096a;
            if (maaAgentApi == null) {
                j.b("agentApi");
            }
            io.b.b.b bVarA = maaAgentApi.a(maaChangePasswordRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            this.f12098c = bVarA;
            io.b.b.a aVar = this.f12097b;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ac$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<CommonResponse> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaChangePasswordViewModel maaChangePasswordViewModel = MaaChangePasswordViewModel.this;
            j.a((Object) commonResponse, "it");
            maaChangePasswordViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ac$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaChangePasswordViewModel maaChangePasswordViewModel = MaaChangePasswordViewModel.this;
            j.a((Object) th, "it");
            maaChangePasswordViewModel.a(th);
        }
    }

    private final boolean p() {
        this.h.b((String) null);
        this.i.b((String) null);
        this.j.b((String) null);
        String strA = this.e.a();
        if (strA == null || strA.length() == 0) {
            this.h.b(CommonLib.f16471b.a().getString(b.l.I));
            return false;
        }
        String strA2 = this.e.a();
        if ((strA2 != null ? strA2.length() : 0) < 5) {
            this.h.b(CommonLib.f16471b.a().getString(b.l.W));
            return false;
        }
        String strA3 = this.f.a();
        if (strA3 == null || strA3.length() == 0) {
            this.i.b(CommonLib.f16471b.a().getString(b.l.I));
            return false;
        }
        String strA4 = this.f.a();
        if ((strA4 != null ? strA4.length() : 0) < 5) {
            this.i.b(CommonLib.f16471b.a().getString(b.l.W));
            return false;
        }
        String strA5 = this.g.a();
        if (strA5 == null || strA5.length() == 0) {
            this.j.b(CommonLib.f16471b.a().getString(b.l.I));
            return false;
        }
        String strA6 = this.g.a();
        if ((strA6 != null ? strA6.length() : 0) < 5) {
            this.j.b(CommonLib.f16471b.a().getString(b.l.W));
            return false;
        }
        if (!(!j.a((Object) this.f.a(), (Object) this.g.a()))) {
            return true;
        }
        this.j.b(CommonLib.f16471b.a().getString(b.l.R));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (commonResponse.getStatus() == 200) {
            this.m.b(true);
        } else if (commonResponse.getStatus() == -4) {
            this.h.b(CommonLib.f16471b.a().getString(b.l.S));
        } else if (commonResponse.getStatus() == -22) {
            this.i.b(CommonLib.f16471b.a().getString(b.l.Q));
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.k;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        r();
    }

    private final void q() {
        this.l.b(true);
    }

    private final void r() {
        this.l.b(false);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12097b;
        if (aVar != null) {
            aVar.c();
        }
    }
}

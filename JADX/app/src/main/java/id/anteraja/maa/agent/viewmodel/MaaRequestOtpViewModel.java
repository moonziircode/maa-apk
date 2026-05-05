package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.response.MaaOtpResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.n;
import io.b.d.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bw, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001a\u001a\u00020\rJ\u0006\u0010\u001b\u001a\u00020\rJ\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020\u001eR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaRequestOtpViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "errorNia", "getErrorNia", "isNiaValid", BuildConfig.FLAVOR, "isProgressRunning", "mNia", "getMNia", "starredEmail", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "getNia", "getStarredEmail", "isValid", "onCleared", BuildConfig.FLAVOR, "onProgressFinish", "onProgressStart", "onRetrieveFailed", "e", BuildConfig.FLAVOR, "onRetrieveOtpSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaOtpResponseBody;", "onSendClicked", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRequestOtpViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12311d;
    private final w<String> e;
    private final w<String> f;
    private final w<String> g;
    private final w<Boolean> h;
    private final w<Boolean> i;

    public MaaRequestOtpViewModel() {
        w<String> wVar = new w<>();
        this.f12311d = wVar;
        this.e = new w<>();
        w<String> wVar2 = new w<>();
        this.f = wVar2;
        w<String> wVar3 = new w<>();
        this.g = wVar3;
        w<Boolean> wVar4 = new w<>();
        this.h = wVar4;
        w<Boolean> wVar5 = new w<>();
        this.i = wVar5;
        wVar4.b(false);
        wVar2.b(BuildConfig.FLAVOR);
        wVar3.b(BuildConfig.FLAVOR);
        wVar.b((String) null);
        wVar5.b(false);
    }

    public final w<String> b() {
        return this.f12311d;
    }

    public final w<String> c() {
        return this.f;
    }

    public final w<Boolean> e() {
        return this.h;
    }

    public final w<Boolean> f() {
        return this.i;
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12309b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void g() {
        if (j()) {
            k();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = map;
            String strA = this.f.a();
            if (strA == null) {
                j.a();
            }
            j.a((Object) strA, "mNia.value!!");
            map3.put("nia", strA);
            MaaAgentApi maaAgentApi = this.f12308a;
            if (maaAgentApi == null) {
                j.b("agentApi");
            }
            io.b.b.b bVarA = maaAgentApi.a(map3, map2).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            this.f12310c = bVarA;
            io.b.b.a aVar = this.f12309b;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bw$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaOtpResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<MaaOtpResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaOtpResponseBody maaOtpResponseBody) {
            MaaRequestOtpViewModel maaRequestOtpViewModel = MaaRequestOtpViewModel.this;
            j.a((Object) maaOtpResponseBody, "it");
            maaRequestOtpViewModel.a(maaOtpResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bw$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaRequestOtpViewModel maaRequestOtpViewModel = MaaRequestOtpViewModel.this;
            j.a((Object) th, "it");
            maaRequestOtpViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaOtpResponseBody maaOtpResponseBody) {
        if (j.a((Object) maaOtpResponseBody.getInfo(), (Object) "OK")) {
            this.g.b(maaOtpResponseBody.getContent().getEmail());
            this.i.b(true);
        } else {
            this.f12311d.b(maaOtpResponseBody.getInfo());
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.e;
        String str = strA;
        if (str == null || str.length() == 0) {
            if (th == null) {
                throw new TypeCastException("null cannot be cast to non-null type retrofit2.HttpException");
            }
            strA = ((h) th).c().a() == 404 ? "User tidak ditemukan" : th.getMessage();
        }
        wVar.b(strA);
        l();
    }

    private final boolean j() {
        this.f12311d.b((String) null);
        String strA = this.f.a();
        if (!(strA == null || strA.length() == 0)) {
            return true;
        }
        this.f12311d.b(CommonLib.f16471b.a().getString(b.l.I));
        return false;
    }

    private final void k() {
        this.h.b(true);
    }

    private final void l() {
        this.h.b(false);
    }

    public final String h() {
        String strA = this.f.a();
        if (strA == null) {
            j.a();
        }
        return strA;
    }

    public final String i() {
        String strA = this.g.a();
        if (strA == null) {
            j.a();
        }
        return strA;
    }
}

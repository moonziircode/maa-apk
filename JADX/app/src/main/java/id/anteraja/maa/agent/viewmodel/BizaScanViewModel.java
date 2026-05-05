package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import c.h;
import com.google.gson.f;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.BizaQrCode;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.response.BizaClientInfoResponseBody;
import id.anteraja.maa.agent.model.response.PlatformInfo;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.common.utils.n;
import io.b.d.d;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/BizaScanViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_failedMsg", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "get_failedMsg", "()Landroidx/lifecycle/MutableLiveData;", "_isLoading", BuildConfig.FLAVOR, "get_isLoading", "_platformInfo", "Lid/anteraja/maa/agent/model/response/PlatformInfo;", "get_platformInfo", "failedMsg", "Landroidx/lifecycle/LiveData;", "getFailedMsg", "()Landroidx/lifecycle/LiveData;", "isLoading", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "platformInfo", "getPlatformInfo", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "onScanClientInfoFailed", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "onScanClientInfoSuccess", "response", "Lid/anteraja/maa/agent/model/response/BizaClientInfoResponseBody;", "scanClientInfo", "code", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BizaScanViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.b.b.a f12085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<PlatformInfo> f12086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LiveData<PlatformInfo> f12087d;
    private final w<Boolean> e;
    private final LiveData<Boolean> f;
    private final w<String> g;
    private final LiveData<String> h;

    public BizaScanViewModel() {
        w<PlatformInfo> wVar = new w<>();
        this.f12086c = wVar;
        this.f12087d = wVar;
        w<Boolean> wVar2 = new w<>(false);
        this.e = wVar2;
        this.f = wVar2;
        w<String> wVar3 = new w<>();
        this.g = wVar3;
        this.h = wVar3;
    }

    public final LiveData<PlatformInfo> b() {
        return this.f12087d;
    }

    public final w<String> c() {
        return this.g;
    }

    public final LiveData<String> e() {
        return this.h;
    }

    public final void a(String str) {
        j.c(str, "code");
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.e.b(true);
        BizaQrCode bizaQrCode = new BizaQrCode(str);
        MaaDropoffApi maaDropoffApi = this.f12084a;
        if (maaDropoffApi == null) {
            j.b("orderApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(bizaQrCode).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        io.b.b.a aVar = this.f12085b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/BizaClientInfoResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<BizaClientInfoResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(BizaClientInfoResponseBody bizaClientInfoResponseBody) {
            BizaScanViewModel bizaScanViewModel = BizaScanViewModel.this;
            j.a((Object) bizaClientInfoResponseBody, "it");
            bizaScanViewModel.a(bizaClientInfoResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            BizaScanViewModel bizaScanViewModel = BizaScanViewModel.this;
            j.a((Object) th, "it");
            bizaScanViewModel.a(th);
        }
    }

    public final void a(BizaClientInfoResponseBody bizaClientInfoResponseBody) {
        j.c(bizaClientInfoResponseBody, "response");
        if (j.a((Object) bizaClientInfoResponseBody.getInfo(), (Object) "200")) {
            this.f12086c.b(bizaClientInfoResponseBody.getContent());
        }
        this.e.b(false);
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.g.b(commonResponse.getInfo());
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            w<String> wVar = this.g;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.e.b(false);
    }
}

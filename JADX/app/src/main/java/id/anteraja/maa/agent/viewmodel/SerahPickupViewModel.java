package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import com.google.gson.f;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.HandOverRiderReq;
import id.anteraja.maa.agent.model.request.ValidateRiderReq;
import id.anteraja.maa.agent.model.response.ValidateRiderResp;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.common.utils.n;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.dg, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00102\u001a\u000203J\u0010\u00104\u001a\u0002032\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u0002032\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010:\u001a\u0002032\u0006\u00105\u001a\u000206H\u0002J\u0010\u0010;\u001a\u0002032\u0006\u00108\u001a\u00020<H\u0002J\u000e\u0010=\u001a\u0002032\u0006\u0010>\u001a\u00020\rR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u001bR'\u0010\u001c\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001d0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u001a\u0010/\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+¨\u0006?"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/SerahPickupViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "businessApi", "Lid/anteraja/maa/agent/network/BusinessApi;", "getBusinessApi", "()Lid/anteraja/maa/agent/network/BusinessApi;", "setBusinessApi", "(Lid/anteraja/maa/agent/network/BusinessApi;)V", "disposableGetTask", "Lio/reactivex/disposables/Disposable;", "errMsg", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrMsg", "()Landroidx/lifecycle/MutableLiveData;", "handOverReqBody", "Lid/anteraja/maa/agent/model/request/HandOverRiderReq;", "getHandOverReqBody", "()Lid/anteraja/maa/agent/model/request/HandOverRiderReq;", "setHandOverReqBody", "(Lid/anteraja/maa/agent/model/request/HandOverRiderReq;)V", "handOverSuccess", BuildConfig.FLAVOR, "getHandOverSuccess", "isLoading", "setLoading", "(Landroidx/lifecycle/MutableLiveData;)V", "scanState", "Lkotlin/Pair;", "getScanState", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskNo", "getTaskNo", "()Ljava/lang/String;", "setTaskNo", "(Ljava/lang/String;)V", "totalDropoff", BuildConfig.FLAVOR, "getTotalDropoff", "()I", "setTotalDropoff", "(I)V", "totalHandOver", "getTotalHandOver", "setTotalHandOver", "totalPickup", "getTotalPickup", "setTotalPickup", "doHandOver", BuildConfig.FLAVOR, "onHandOverFailed", "e", BuildConfig.FLAVOR, "onHandOverSuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "onValidateRiderFailed", "onValidateRiderSuccess", "Lid/anteraja/maa/agent/model/response/ValidateRiderResp;", "validateRider", "code", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SerahPickupViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BusinessApi f12495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.b f12496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Pair<String, Boolean>> f12498d = new w<>(new Pair(null, null));
    private final w<String> e = new w<>(null);
    private final w<Boolean> f = new w<>();
    private w<Boolean> g = new w<>(false);
    private int h;
    private int i;
    private int j;
    private HandOverRiderReq k;
    private String l;

    public final w<Pair<String, Boolean>> b() {
        return this.f12498d;
    }

    public final w<Boolean> c() {
        return this.g;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    public final void a(String str) {
        j.c(str, "code");
        this.l = str;
        if (j.a((Object) this.g.a(), (Object) false)) {
            this.g.b(true);
            HashMap map = new HashMap();
            ValidateRiderReq validateRiderReq = new ValidateRiderReq(str);
            BusinessApi businessApi = this.f12495a;
            if (businessApi == null) {
                j.b("businessApi");
            }
            io.b.b.b bVarA = businessApi.a(validateRiderReq, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
            this.f12496b = bVarA;
            io.b.b.a aVar = this.f12497c;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dg$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/ValidateRiderResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<ValidateRiderResp> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(ValidateRiderResp validateRiderResp) {
            SerahPickupViewModel serahPickupViewModel = SerahPickupViewModel.this;
            j.a((Object) validateRiderResp, "it");
            serahPickupViewModel.a(validateRiderResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dg$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            SerahPickupViewModel serahPickupViewModel = SerahPickupViewModel.this;
            j.a((Object) th, "it");
            serahPickupViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ValidateRiderResp validateRiderResp) {
        if (validateRiderResp.getStatus() == 200) {
            this.h = validateRiderResp.getContent().getTotalDropOffAwb();
            this.i = validateRiderResp.getContent().getTotalTitipPickupAwb();
            int totalDropOffAwb = validateRiderResp.getContent().getTotalDropOffAwb() + validateRiderResp.getContent().getTotalTitipPickupAwb();
            this.j = totalDropOffAwb;
            if (totalDropOffAwb > 0) {
                this.f12498d.b(new Pair<>(null, true));
                String str = this.l;
                if (str != null) {
                    this.k = new HandOverRiderReq(str, validateRiderResp.getContent().getListTitipPickupAwb(), validateRiderResp.getContent().getListDropOffAwb(), validateRiderResp.getContent().getExtInfo());
                }
            } else {
                this.f12498d.b(new Pair<>("Belum ada paket tersedia", false));
            }
        }
        this.g.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String message;
        String strA = n.a(th);
        boolean z = true;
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
                w<Pair<String, Boolean>> wVar = this.f12498d;
                String info = commonResponse.getInfo();
                if (info != null && info.length() != 0) {
                    z = false;
                }
                if (!z) {
                    message = commonResponse.getInfo();
                } else {
                    message = th.getMessage();
                }
                wVar.b(new Pair<>(message, false));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            w<Pair<String, Boolean>> wVar2 = this.f12498d;
            String str = strA;
            if (str != null && str.length() != 0) {
                z = false;
            }
            if (z) {
                strA = th.getMessage();
            }
            wVar2.b(new Pair<>(strA, false));
        }
        this.g.b(false);
    }

    public final void h() {
        if (j.a((Object) this.g.a(), (Object) false)) {
            this.g.b(true);
            HashMap map = new HashMap();
            HandOverRiderReq handOverRiderReq = this.k;
            if (handOverRiderReq != null) {
                BusinessApi businessApi = this.f12495a;
                if (businessApi == null) {
                    j.b("businessApi");
                }
                io.b.b.b bVarA = businessApi.a(handOverRiderReq, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(map), new b(map));
                this.f12496b = bVarA;
                io.b.b.a aVar = this.f12497c;
                if (aVar != null) {
                    if (bVarA == null) {
                        j.a();
                    }
                    aVar.a(bVarA);
                }
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dg$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/SerahPickupViewModel$doHandOver$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<CommonResponse> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12500b;

        a(HashMap map) {
            this.f12500b = map;
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            SerahPickupViewModel serahPickupViewModel = SerahPickupViewModel.this;
            j.a((Object) commonResponse, "it");
            serahPickupViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dg$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/SerahPickupViewModel$doHandOver$1$2"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12502b;

        b(HashMap map) {
            this.f12502b = map;
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            SerahPickupViewModel serahPickupViewModel = SerahPickupViewModel.this;
            j.a((Object) th, "it");
            serahPickupViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (commonResponse.getStatus() == 200) {
            this.f12498d.b(new Pair<>(null, true));
        }
        this.g.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        w<Pair<String, Boolean>> wVar = this.f12498d;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(new Pair<>(strA, false));
        this.g.b(false);
    }
}

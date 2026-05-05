package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import c.m;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.request.ClaimDeliveryReqBody;
import id.anteraja.maa.agent.model.request.DeliveryItem;
import id.anteraja.maa.agent.model.request.ValidateDeliveryReq;
import id.anteraja.maa.agent.model.response.ClaimDeliveryResp;
import id.anteraja.maa.agent.model.response.ValidateDeliveryResp;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010-\u001a\u00020.J\u0010\u0010/\u001a\u00020.2\u0006\u00100\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020.2\u0006\u00103\u001a\u000204H\u0002J\u0006\u00105\u001a\u00020.J\u0010\u00106\u001a\u00020\r2\u0006\u00107\u001a\u000208H\u0002J\u0010\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\rH\u0002J\b\u0010;\u001a\u00020.H\u0014J\u0010\u0010<\u001a\u00020.2\u0006\u00100\u001a\u000201H\u0002J\u0010\u0010=\u001a\u00020.2\u0006\u00103\u001a\u00020>H\u0002J\u0016\u0010?\u001a\u00020.2\u0006\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0011J\u000e\u0010B\u001a\u00020.2\u0006\u0010:\u001a\u00020\rR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R'\u0010\u0019\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001a0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000fR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000fR\u001a\u0010#\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R'\u0010(\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+0\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u000f¨\u0006C"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "businessApi", "Lid/anteraja/maa/agent/network/BusinessApi;", "getBusinessApi", "()Lid/anteraja/maa/agent/network/BusinessApi;", "setBusinessApi", "(Lid/anteraja/maa/agent/network/BusinessApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "errMsg", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrMsg", "()Landroidx/lifecycle/MutableLiveData;", "finalState", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "getFinalState", "isProgressRunning", "isSearchRunning", "nia", "getNia", "()Ljava/lang/String;", "scanState", "Lkotlin/Pair;", "getScanState", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "sumAwb", BuildConfig.FLAVOR, "getSumAwb", "totalFailed", "getTotalFailed", "totalSuccess", "getTotalSuccess", "()I", "setTotalSuccess", "(I)V", "validTasks", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/ValidateDeliveryReq;", "Lkotlin/collections/ArrayList;", "getValidTasks", "claimDelivery", BuildConfig.FLAVOR, "claimDeliveryFailed", "t", BuildConfig.FLAVOR, "claimDeliverySuccess", "response", "Lid/anteraja/maa/agent/model/response/ClaimDeliveryResp;", "clrMsg", "extractInfoFromHttpException", "exception", "Lretrofit2/HttpException;", "isOrderDuplicate", "code", "onCleared", "onValidateFailed", "onValidateSuccess", "Lid/anteraja/maa/agent/model/response/ValidateDeliveryResp;", "setScanState", "note", "flag", "validateDelivery", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryClaimViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BusinessApi f12590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12593d = new w<>(false);
    private final w<Boolean> e = new w<>(false);
    private final w<Pair<String, Boolean>> f = new w<>(new Pair(null, null));
    private final w<ArrayList<ValidateDeliveryReq>> g = new w<>(new ArrayList());
    private final w<String> h = new w<>(null);
    private final w<Integer> i = new w<>(0);
    private final String j;
    private final w<Boolean> k;
    private int l;
    private final w<Integer> m;

    public DeliveryClaimViewModel() {
        String userId;
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        this.j = (maaUserA == null || (userId = maaUserA.getUserId()) == null) ? BuildConfig.FLAVOR : userId;
        this.k = new w<>(false);
        this.m = new w<>();
    }

    public final w<Boolean> b() {
        return this.e;
    }

    public final w<Pair<String, Boolean>> c() {
        return this.f;
    }

    public final w<ArrayList<ValidateDeliveryReq>> e() {
        return this.g;
    }

    public final w<Integer> f() {
        return this.i;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    public final w<Boolean> h() {
        return this.k;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getL() {
        return this.l;
    }

    public final void a(String str) {
        j.c(str, "code");
        String str2 = str;
        if (str2.length() == 0) {
            return;
        }
        this.f12593d.b(true);
        this.f.b(new Pair<>(null, null));
        String strA = new Regex("\\s").a(str2, BuildConfig.FLAVOR);
        ValidateDeliveryReq validateDeliveryReq = new ValidateDeliveryReq(strA, strA);
        BusinessApi businessApi = this.f12590a;
        if (businessApi == null) {
            j.b("businessApi");
        }
        io.b.b.b bVarA = businessApi.a(validateDeliveryReq).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        this.f12592c = bVarA;
        io.b.b.a aVar = this.f12591b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.k$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/ValidateDeliveryResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<ValidateDeliveryResp> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(ValidateDeliveryResp validateDeliveryResp) {
            DeliveryClaimViewModel deliveryClaimViewModel = DeliveryClaimViewModel.this;
            j.a((Object) validateDeliveryResp, "it");
            deliveryClaimViewModel.a(validateDeliveryResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.k$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryClaimViewModel deliveryClaimViewModel = DeliveryClaimViewModel.this;
            j.a((Object) th, "it");
            deliveryClaimViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ValidateDeliveryResp validateDeliveryResp) {
        if (validateDeliveryResp.getStatus() == 200) {
            ArrayList<ValidateDeliveryReq> arrayListA = this.g.a();
            if (arrayListA != null && arrayListA.isEmpty()) {
                ArrayList<ValidateDeliveryReq> arrayListA2 = this.g.a();
                if (arrayListA2 != null) {
                    arrayListA2.add(validateDeliveryResp.getContent());
                }
                a("Berhasil di scan", true);
            } else if (!c(validateDeliveryResp.getContent().getWaybillNo())) {
                ArrayList<ValidateDeliveryReq> arrayListA3 = this.g.a();
                if (arrayListA3 != null) {
                    arrayListA3.add(validateDeliveryResp.getContent());
                }
                a("Berhasil di scan", true);
            } else {
                a("Order sudah ada di daftar", false);
            }
            w<ArrayList<ValidateDeliveryReq>> wVar = this.g;
            wVar.b(wVar.a());
            w<Integer> wVar2 = this.i;
            ArrayList<ValidateDeliveryReq> arrayListA4 = this.g.a();
            wVar2.b(arrayListA4 != null ? Integer.valueOf(arrayListA4.size()) : null);
            return;
        }
        a(validateDeliveryResp.getInfo(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        String str = strA;
        if (str == null || str.length() == 0) {
            if (th instanceof h) {
                strA = a((h) th);
            } else {
                strA = th.getMessage();
            }
        }
        this.h.b(strA);
        String strA2 = this.h.a();
        if (strA2 == null) {
            strA2 = "Invalid Code, try again later";
        }
        a(strA2, false);
    }

    private final String a(h hVar) {
        List<String> listA;
        ResponseBody responseBodyF;
        try {
            m<?> mVarC = hVar.c();
            String str = null;
            String strG = (mVarC == null || (responseBodyF = mVarC.f()) == null) ? null : responseBodyF.g();
            String str2 = strG;
            if (!(str2 == null || str2.length() == 0)) {
                MatchResult matchResultA = Regex.a(new Regex("\"info\":\\s*\"([^\"]*)\""), strG, 0, 2, null);
                if (matchResultA != null && (listA = matchResultA.a()) != null) {
                    str = listA.get(1);
                }
                String str3 = str;
                if (!(str3 == null || str3.length() == 0)) {
                    return str;
                }
                return hVar.a() + ' ' + hVar.b();
            }
            return hVar.a() + ' ' + hVar.b();
        } catch (Exception unused) {
            return hVar.a() + ' ' + hVar.b();
        }
    }

    public final void j() {
        List listB;
        if (this.g.a() == null || !(!r0.isEmpty())) {
            return;
        }
        this.e.b(true);
        ArrayList<ValidateDeliveryReq> arrayListA = this.g.a();
        if (arrayListA != null) {
            ArrayList<ValidateDeliveryReq> arrayList = arrayListA;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new DeliveryItem(((ValidateDeliveryReq) it.next()).getWaybillNo()));
            }
            listB = kotlin.collections.j.b((Collection) arrayList2);
        } else {
            listB = null;
        }
        if (listB != null) {
            ClaimDeliveryReqBody claimDeliveryReqBody = new ClaimDeliveryReqBody((ArrayList) listB);
            BusinessApi businessApi = this.f12590a;
            if (businessApi == null) {
                j.b("businessApi");
            }
            io.b.b.b bVarA = businessApi.a(claimDeliveryReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            this.f12592c = bVarA;
            io.b.b.a aVar = this.f12591b;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.request.DeliveryItem> /* = java.util.ArrayList<id.anteraja.maa.agent.model.request.DeliveryItem> */");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.k$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/ClaimDeliveryResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<ClaimDeliveryResp> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(ClaimDeliveryResp claimDeliveryResp) {
            DeliveryClaimViewModel deliveryClaimViewModel = DeliveryClaimViewModel.this;
            j.a((Object) claimDeliveryResp, "it");
            deliveryClaimViewModel.a(claimDeliveryResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.k$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryClaimViewModel deliveryClaimViewModel = DeliveryClaimViewModel.this;
            j.a((Object) th, "it");
            deliveryClaimViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ClaimDeliveryResp claimDeliveryResp) {
        this.l = claimDeliveryResp.getContent().getTotalSuccessTask();
        this.k.b(Boolean.valueOf(claimDeliveryResp.getContent().getTotalTask() == claimDeliveryResp.getContent().getTotalSuccessTask()));
        this.e.b(false);
        if (j.a((Object) this.k.a(), (Object) false)) {
            this.h.b(claimDeliveryResp.getInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.e.b(false);
        String strA2 = this.h.a();
        if (strA2 == null) {
            strA2 = "Request failed, try again later";
        }
        a(strA2, false);
    }

    public final void a(String str, boolean z) {
        j.c(str, "note");
        this.f.b(new Pair<>(str, Boolean.valueOf(z)));
        this.f12593d.b(false);
    }

    public final void k() {
        this.f.b(new Pair<>(null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean c(java.lang.String r5) {
        /*
            r4 = this;
            androidx.lifecycle.w<java.util.ArrayList<id.anteraja.maa.agent.model.request.ValidateDeliveryReq>> r0 = r4.g
            java.lang.Object r0 = r0.a()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L38
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L1c
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L1c
            goto L38
        L1c:
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L38
            java.lang.Object r3 = r0.next()
            id.anteraja.maa.agent.model.request.ValidateDeliveryReq r3 = (id.anteraja.maa.agent.model.request.ValidateDeliveryReq) r3
            java.lang.String r3 = r3.getWaybillNo()
            boolean r3 = kotlin.jvm.internal.j.a(r3, r5)
            if (r3 == 0) goto L20
            r0 = 1
            goto L39
        L38:
            r0 = 0
        L39:
            if (r0 != r1) goto L3c
            goto L77
        L3c:
            androidx.lifecycle.w<java.util.ArrayList<id.anteraja.maa.agent.model.request.ValidateDeliveryReq>> r0 = r4.g
            java.lang.Object r0 = r0.a()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L72
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L56
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L56
            goto L72
        L56:
            java.util.Iterator r0 = r0.iterator()
        L5a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L72
            java.lang.Object r3 = r0.next()
            id.anteraja.maa.agent.model.request.ValidateDeliveryReq r3 = (id.anteraja.maa.agent.model.request.ValidateDeliveryReq) r3
            java.lang.String r3 = r3.getBookingId()
            boolean r3 = kotlin.jvm.internal.j.a(r3, r5)
            if (r3 == 0) goto L5a
            r5 = 1
            goto L73
        L72:
            r5 = 0
        L73:
            if (r5 != r1) goto L76
            goto L77
        L76:
            r1 = 0
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.DeliveryClaimViewModel.c(java.lang.String):boolean");
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12591b;
        if (aVar != null) {
            aVar.a();
        }
    }
}

package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import com.google.gson.f;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.ClaimBulkyResponse;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.response.ClaimBulkyResponseBody;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.common.utils.n;
import io.b.d.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.dc, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\fJ\u000e\u00101\u001a\u00020\u001c2\u0006\u00102\u001a\u000203J\u0010\u00104\u001a\u00020.2\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020.2\u0006\u00102\u001a\u000203H\u0002J\u0006\u00108\u001a\u00020.J\u0006\u00109\u001a\u00020.R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u001fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010&\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(0'j\b\u0012\u0004\u0012\u00020(`)0\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0014R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/ScanClaimBulkyViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "duplicateAwb", BuildConfig.FLAVOR, "getDuplicateAwb", "()Ljava/lang/String;", "setDuplicateAwb", "(Ljava/lang/String;)V", "errDuplicateAwb", "Landroidx/lifecycle/MutableLiveData;", "getErrDuplicateAwb", "()Landroidx/lifecycle/MutableLiveData;", "errorInput", "getErrorInput", "errorMessage", "getErrorMessage", "inputText", "getInputText", "isProgressRunning", BuildConfig.FLAVOR, "isRetrySuccess", "limitOrder", BuildConfig.FLAVOR, "getLimitOrder", "()I", "retrySearchCount", "getRetrySearchCount", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "validatedList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "Lkotlin/collections/ArrayList;", "getValidatedList", "viewLoading", "getViewLoading", "clearInfo", BuildConfig.FLAVOR, "isOrderValid", "code", "isReqSuccess", "response", "Lid/anteraja/maa/agent/model/ClaimBulkyResponse;", "onValidateFailed", "e", BuildConfig.FLAVOR, "onValidateSuccess", "retrySearch", "validateOrder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ScanClaimBulkyViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12483a;
    private io.b.b.a k;
    private io.b.b.b l;
    private String n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<Boolean> f12484b = new w<>(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<Integer> f12485c = new w<>(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12486d = new w<>();
    private final w<ArrayList<TaskBulkyDetail>> e = new w<>(new ArrayList());
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<String> h = new w<>();
    private final w<String> i = new w<>();
    private final w<Integer> j = new w<>(8);
    private final int m = 14;

    public final w<Boolean> b() {
        return this.f12484b;
    }

    public final w<ArrayList<TaskBulkyDetail>> c() {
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

    public final w<Integer> h() {
        return this.j;
    }

    public final void i() {
        ArrayList<TaskBulkyDetail> arrayListA;
        Boolean boolA = this.f12484b.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue() || (arrayListA = this.e.a()) == null) {
            return;
        }
        if (arrayListA.size() <= this.m) {
            this.f12484b.b(true);
            w<Integer> wVar = this.f12485c;
            Integer numA = wVar.a();
            wVar.b(numA != null ? Integer.valueOf(numA.intValue() + 1) : null);
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12483a;
            if (maaDropoffApi == null) {
                j.b("dropoffApi");
            }
            String strA = this.f.a();
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            io.b.b.b bVarA = maaDropoffApi.a(strA, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            this.l = bVarA;
            io.b.b.a aVar = this.k;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
                return;
            }
            return;
        }
        this.g.b("Maksimal order");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dc$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/ClaimBulkyResponse;", "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/ScanClaimBulkyViewModel$validateOrder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<ClaimBulkyResponse> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(ClaimBulkyResponse claimBulkyResponse) throws InterruptedException {
            ScanClaimBulkyViewModel scanClaimBulkyViewModel = ScanClaimBulkyViewModel.this;
            j.a((Object) claimBulkyResponse, "it");
            scanClaimBulkyViewModel.b(claimBulkyResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dc$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/ScanClaimBulkyViewModel$validateOrder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            ScanClaimBulkyViewModel scanClaimBulkyViewModel = ScanClaimBulkyViewModel.this;
            j.a((Object) th, "it");
            scanClaimBulkyViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(id.anteraja.maa.agent.model.ClaimBulkyResponse r7) throws java.lang.InterruptedException {
        /*
            r6 = this;
            java.lang.String r0 = r7.getInfo()
            java.lang.String r1 = "OK"
            boolean r0 = kotlin.jvm.internal.j.a(r0, r1)
            if (r0 == 0) goto Lb5
            id.anteraja.maa.agent.model.response.ClaimBulkyResponseBody r0 = r7.getContent()
            r1 = 0
            if (r0 == 0) goto La4
            androidx.lifecycle.w<java.lang.Integer> r2 = r6.f12485c
            java.lang.Object r2 = r2.a()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L1e
            goto L22
        L1e:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
        L22:
            int r2 = r2.intValue()
            int r2 = kotlin.jvm.internal.j.a(r2, r1)
            r3 = 1
            if (r2 <= 0) goto L3f
            androidx.lifecycle.w<java.lang.Boolean> r2 = r6.f12486d
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            r2.b(r4)
            androidx.lifecycle.w<java.lang.Integer> r2 = r6.f12485c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r2.b(r4)
        L3f:
            androidx.lifecycle.w<java.util.ArrayList<id.anteraja.maa.agent.model.response.TaskBulkyDetail>> r2 = r6.e
            java.lang.Object r2 = r2.a()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto La0
            boolean r7 = r6.a(r7)
            if (r7 == 0) goto L9d
            java.lang.String r7 = "it"
            kotlin.jvm.internal.j.a(r2, r7)
            r7 = r2
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r4 = r7 instanceof java.util.Collection
            if (r4 == 0) goto L65
            r4 = r7
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L65
            goto L88
        L65:
            java.util.Iterator r7 = r7.iterator()
        L69:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L88
            java.lang.Object r4 = r7.next()
            id.anteraja.maa.agent.model.response.TaskBulkyDetail r4 = (id.anteraja.maa.agent.model.response.TaskBulkyDetail) r4
            java.lang.String r4 = r4.getWaybillNo()
            id.anteraja.maa.agent.model.response.TaskBulkyDetail r5 = r0.getOrder()
            java.lang.String r5 = r5.getWaybillNo()
            boolean r4 = kotlin.jvm.internal.j.a(r4, r5)
            if (r4 == 0) goto L69
            r3 = 0
        L88:
            if (r3 == 0) goto L9d
            id.anteraja.maa.agent.model.response.TaskBulkyDetail r7 = r0.getOrder()
            r2.add(r7)
            androidx.lifecycle.w<java.util.ArrayList<id.anteraja.maa.agent.model.response.TaskBulkyDetail>> r7 = r6.e
            r7.b(r2)
            androidx.lifecycle.w<java.lang.String> r7 = r6.f
            java.lang.String r0 = ""
            r7.b(r0)
        L9d:
            kotlin.v r7 = kotlin.v.f17480a
            goto La1
        La0:
            r7 = 0
        La1:
            if (r7 == 0) goto La4
            goto Lac
        La4:
            r7 = r6
            id.anteraja.maa.agent.f.dc r7 = (id.anteraja.maa.agent.viewmodel.ScanClaimBulkyViewModel) r7
            r7.j()
            kotlin.v r7 = kotlin.v.f17480a
        Lac:
            androidx.lifecycle.w<java.lang.Boolean> r7 = r6.f12484b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r7.b(r0)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.ScanClaimBulkyViewModel.b(id.anteraja.maa.agent.model.ClaimBulkyResponse):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String message;
        Object objA;
        String strA = n.a(th);
        w<String> wVar = this.g;
        if (strA == null) {
            if (th instanceof h) {
                try {
                    ResponseBody responseBodyF = ((h) th).c().f();
                    if (responseBodyF == null) {
                        j.a();
                    }
                    objA = new f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                } catch (IOException unused) {
                    message = "Failed Convert json to CommonResponse";
                }
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    message = commonResponse.getInfo();
                } else {
                    message = th.getMessage();
                }
                strA = message;
            } else {
                strA = th.getMessage();
            }
        }
        wVar.b(strA);
        this.f12486d.b(false);
        this.f12485c.b(0);
        this.f12484b.b(false);
    }

    public final void j() throws InterruptedException {
        Thread.sleep(500L);
        Integer numA = this.f12485c.a();
        if (numA == null) {
            numA = 0;
        }
        if (j.a(3, numA.intValue()) >= 0) {
            this.f12484b.b(false);
            i();
        } else {
            this.f12486d.b(false);
            this.f12485c.b(0);
            this.f12484b.b(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "code"
            kotlin.jvm.internal.j.c(r7, r0)
            androidx.lifecycle.w<java.util.ArrayList<id.anteraja.maa.agent.model.response.TaskBulkyDetail>> r0 = r6.e
            java.lang.Object r0 = r0.a()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L7a
            java.lang.String r2 = "it"
            kotlin.jvm.internal.j.a(r0, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            r3 = 1
            if (r2 == 0) goto L27
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L27
        L25:
            r4 = 1
            goto L42
        L27:
            java.util.Iterator r4 = r0.iterator()
        L2b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L25
            java.lang.Object r5 = r4.next()
            id.anteraja.maa.agent.model.response.TaskBulkyDetail r5 = (id.anteraja.maa.agent.model.response.TaskBulkyDetail) r5
            java.lang.String r5 = r5.getWaybillNo()
            boolean r5 = kotlin.jvm.internal.j.a(r5, r7)
            if (r5 == 0) goto L2b
            r4 = 0
        L42:
            if (r4 == 0) goto L6f
            if (r2 == 0) goto L51
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L51
        L4f:
            r0 = 1
            goto L6c
        L51:
            java.util.Iterator r0 = r0.iterator()
        L55:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4f
            java.lang.Object r2 = r0.next()
            id.anteraja.maa.agent.model.response.TaskBulkyDetail r2 = (id.anteraja.maa.agent.model.response.TaskBulkyDetail) r2
            java.lang.String r2 = r2.getSourceOrderNo()
            boolean r2 = kotlin.jvm.internal.j.a(r2, r7)
            if (r2 == 0) goto L55
            r0 = 0
        L6c:
            if (r0 == 0) goto L6f
            r1 = 1
        L6f:
            if (r1 != 0) goto L7a
            r6.n = r7
            androidx.lifecycle.w<java.lang.String> r7 = r6.g
            java.lang.String r0 = "Order sudah terdaftar"
            r7.b(r0)
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.ScanClaimBulkyViewModel.a(java.lang.String):boolean");
    }

    public final boolean a(ClaimBulkyResponse claimBulkyResponse) {
        j.c(claimBulkyResponse, "response");
        ClaimBulkyResponseBody content = claimBulkyResponse.getContent();
        String status = content != null ? content.getStatus() : null;
        if (status != null && status.hashCode() == 1676810734 && status.equals("VALIDATED")) {
            return true;
        }
        w<String> wVar = this.g;
        ClaimBulkyResponseBody content2 = claimBulkyResponse.getContent();
        wVar.b(content2 != null ? content2.getError() : null);
        this.f.b(BuildConfig.FLAVOR);
        return false;
    }

    public final void k() {
        this.g.b(BuildConfig.FLAVOR);
        this.h.b(BuildConfig.FLAVOR);
        this.f.b(BuildConfig.FLAVOR);
    }
}

package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.agent.model.response.MaaItemDetails;
import id.anteraja.maa.agent.model.response.MaaTrackingResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cp, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u000e\u0018\u0000 ^2\u00020\u0001:\u0001^B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0005J\u0006\u0010N\u001a\u00020LJ\u0010\u0010O\u001a\u00020L2\u0006\u0010P\u001a\u00020QH\u0002J\u0010\u0010R\u001a\u00020L2\u0006\u0010S\u001a\u00020\u0014H\u0002J\u0010\u0010T\u001a\u00020L2\u0006\u0010P\u001a\u00020QH\u0002J\u0010\u0010U\u001a\u00020L2\u0006\u0010S\u001a\u00020\u0014H\u0002J\u0006\u0010V\u001a\u00020LJ\u0010\u0010W\u001a\u00020L2\u0006\u0010X\u001a\u00020\u0014H\u0002J\u000e\u0010Y\u001a\u00020L2\u0006\u0010Z\u001a\u00020\u0005J\u0010\u0010[\u001a\u00020L2\u0006\u0010X\u001a\u00020\u0014H\u0002J\u000e\u0010\\\u001a\u00020L2\u0006\u0010]\u001a\u00020\u0014R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R'\u0010\u0018\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u001a\u0010\u001f\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u001a\u0010$\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010>\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\r\"\u0004\bF\u0010\u000fR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0007R'\u0010I\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b0\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0007¨\u0006_"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaTrackingViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "awbInfo", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAwbInfo", "()Landroidx/lifecycle/MutableLiveData;", "awbKey", "getAwbKey", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "dataFound", BuildConfig.FLAVOR, "getDataFound", "dummyTrackingDetails", "Lid/anteraja/maa/agent/model/response/MaaTrackingResponseBody;", "getDummyTrackingDetails", "errorMessage", "getErrorMessage", "firstTrackingList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "Lkotlin/collections/ArrayList;", "getFirstTrackingList", "isAddressDetailsVisible", "isDataFound", "isFirst", "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "itemType", "getItemType", "itemWeight", "getItemWeight", "lastSize", "getLastSize", "notFound", "getNotFound", "orderStatus", "getOrderStatus", "recipientAddress", "getRecipientAddress", "recipientName", "getRecipientName", "searchVis", "getSearchVis", "senderAddress", "getSenderAddress", "senderName", "getSenderName", "serviceType", "getServiceType", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "tempPage", "getTempPage", "setTempPage", "trackingDetails", "getTrackingDetails", "updateTrackingList", "getUpdateTrackingList", "getAddressDetails", BuildConfig.FLAVOR, "phoneNumber", "getTrackingList", "onGetAddressFailed", "e", BuildConfig.FLAVOR, "onGetAddressSuccess", "response", "onGetTrackingFailed", "onGetTrackingSuccess", "resetPage", "setTrackingAddressInfo", "info", "setTrackingAwb", "awb", "setTrackingInfo", "setTrackingList", "firstTrackList", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTrackingViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12408b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12409a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.b.b.a f12410c;
    private int u;
    private boolean w;
    private int x;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<ArrayList<MaaHistoryTracking>> f12411d = new w<>();
    private final w<MaaTrackingResponseBody> e = new w<>();
    private final w<MaaTrackingResponseBody> f = new w<>();
    private final w<ArrayList<MaaHistoryTracking>> g = new w<>();
    private final w<String> h = new w<>();
    private final w<String> i = new w<>();
    private final w<String> j = new w<>();
    private final w<String> k = new w<>();
    private final w<String> l = new w<>();
    private final w<String> m = new w<>();
    private final w<String> n = new w<>();
    private final w<String> o = new w<>();
    private final w<String> p = new w<>();
    private final w<String> q = new w<>();
    private final w<String> r = new w<>();
    private final w<Boolean> s = new w<>(false);
    private final w<Integer> t = new w<>(0);
    private boolean v = true;
    private final w<Integer> y = new w<>(0);
    private final w<Integer> z = new w<>(0);
    private final w<Boolean> A = new w<>(null);
    private final w<Integer> B = new w<>(8);
    private final w<Integer> C = new w<>(8);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cp$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaTrackingViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final w<ArrayList<MaaHistoryTracking>> b() {
        return this.f12411d;
    }

    public final w<String> c() {
        return this.h;
    }

    public final w<String> e() {
        return this.i;
    }

    public final w<String> f() {
        return this.j;
    }

    public final w<String> g() {
        return this.k;
    }

    public final w<String> h() {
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

    public final w<String> l() {
        return this.p;
    }

    public final w<String> m() {
        return this.q;
    }

    public final w<String> n() {
        return this.r;
    }

    public final w<Integer> o() {
        return this.y;
    }

    public final w<Integer> p() {
        return this.z;
    }

    public final w<Boolean> q() {
        return this.A;
    }

    public final w<Integer> r() {
        return this.B;
    }

    public final void a(String str) {
        j.c(str, "phoneNumber");
        Boolean boolA = this.s.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.s.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12409a;
        if (maaDropoffApi == null) {
            j.b("taskApi");
        }
        String strA = this.i.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "awbKey.value!!");
        io.b.b.b bVarA = maaDropoffApi.a(strA, agentStaffId, str, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        j.a((Object) bVarA, "order\n                .o…onGetAddressFailed(it) })");
        io.b.b.a aVar = this.f12410c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cp$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTrackingResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaTrackingResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaTrackingResponseBody maaTrackingResponseBody) {
            MaaTrackingViewModel maaTrackingViewModel = MaaTrackingViewModel.this;
            j.a((Object) maaTrackingResponseBody, "it");
            maaTrackingViewModel.b(maaTrackingResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cp$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaTrackingViewModel maaTrackingViewModel = MaaTrackingViewModel.this;
            j.a((Object) th, "it");
            maaTrackingViewModel.b(th);
        }
    }

    public final void s() {
        Boolean boolA = this.s.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.s.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12409a;
        if (maaDropoffApi == null) {
            j.b("taskApi");
        }
        String strA = this.i.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "awbKey.value!!");
        io.b.b.b bVarA = maaDropoffApi.f(strA, agentStaffId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "order\n                .o…nGetTrackingFailed(it) })");
        io.b.b.a aVar = this.f12410c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cp$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTrackingResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaTrackingResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaTrackingResponseBody maaTrackingResponseBody) {
            MaaTrackingViewModel maaTrackingViewModel = MaaTrackingViewModel.this;
            j.a((Object) maaTrackingResponseBody, "it");
            maaTrackingViewModel.a(maaTrackingResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cp$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaTrackingViewModel maaTrackingViewModel = MaaTrackingViewModel.this;
            j.a((Object) th, "it");
            maaTrackingViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTrackingResponseBody maaTrackingResponseBody) {
        if (j.a((Object) maaTrackingResponseBody.getInfo(), (Object) "OK") && maaTrackingResponseBody.getContent() != null) {
            if (maaTrackingResponseBody.getContent().getHistory().size() == 10) {
                int i = this.u;
                this.w = i == this.x;
                this.u = i + 1;
                this.t.b(0);
            } else {
                this.t.b(Integer.valueOf(maaTrackingResponseBody.getContent().getHistory().size()));
                int i2 = this.u;
                this.w = i2 == this.x;
                this.x = i2;
            }
            if (this.v) {
                this.v = false;
                this.f12411d.b(maaTrackingResponseBody.getContent().getHistory());
            } else {
                this.g.b(maaTrackingResponseBody.getContent().getHistory());
            }
            c(maaTrackingResponseBody);
            String shipperAddress = maaTrackingResponseBody.getContent().getShipperAddress();
            if (!(shipperAddress == null || shipperAddress.length() == 0)) {
                d(maaTrackingResponseBody);
            }
            this.A.b(true);
        } else {
            this.h.b(CommonLib.f16471b.a().getString(b.l.aC));
            this.A.b(false);
        }
        this.s.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.s.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaTrackingResponseBody maaTrackingResponseBody) {
        boolean z = true;
        if (j.a((Object) maaTrackingResponseBody.getInfo(), (Object) "OK")) {
            if (maaTrackingResponseBody.getContent().getHistory().size() == 10) {
                int i = this.u;
                this.w = i == this.x;
                this.u = i + 1;
                this.t.b(0);
            } else {
                this.t.b(Integer.valueOf(maaTrackingResponseBody.getContent().getHistory().size()));
                int i2 = this.u;
                this.w = i2 == this.x;
                this.x = i2;
            }
            if (this.v) {
                this.v = false;
                this.f12411d.b(maaTrackingResponseBody.getContent().getHistory());
            } else {
                this.g.b(maaTrackingResponseBody.getContent().getHistory());
            }
        }
        c(maaTrackingResponseBody);
        String shipperAddress = maaTrackingResponseBody.getContent().getShipperAddress();
        if (shipperAddress != null && shipperAddress.length() != 0) {
            z = false;
        }
        if (!z) {
            d(maaTrackingResponseBody);
        } else {
            this.h.b("Nomor penerima tidak sesuai");
        }
        this.s.b(false);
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
        this.s.b(false);
    }

    public final void t() {
        this.u = 0;
        this.x = 0;
        this.s.b(false);
        this.v = true;
        this.w = false;
    }

    public final void c(String str) {
        j.c(str, "awb");
        this.i.b(str);
        if (str.length() == 0) {
            return;
        }
        s();
        this.z.b(8);
    }

    private final void c(MaaTrackingResponseBody maaTrackingResponseBody) {
        this.j.b(maaTrackingResponseBody.getContent().getStatus());
        this.k.b(maaTrackingResponseBody.getContent().getWaybill());
        this.l.b(maaTrackingResponseBody.getContent().getShipperName());
        this.n.b(maaTrackingResponseBody.getContent().getRecName());
        this.p.b(((MaaItemDetails) kotlin.collections.j.d((List) maaTrackingResponseBody.getContent().getItems())).getCategory());
        this.q.b(maaTrackingResponseBody.getContent().getServiceCode());
        this.r.b(String.valueOf(maaTrackingResponseBody.getContent().getWeight()));
    }

    private final void d(MaaTrackingResponseBody maaTrackingResponseBody) {
        this.m.b(maaTrackingResponseBody.getContent().getShipperAddress());
        this.o.b(maaTrackingResponseBody.getContent().getRecAddress());
        this.y.b(8);
    }
}

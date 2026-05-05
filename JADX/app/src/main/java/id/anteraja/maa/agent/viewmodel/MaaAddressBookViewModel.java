package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.AddressContent;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.DeleteAddressReq;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.MaaAddressRespBody;
import id.anteraja.maa.agent.network.MaaHistoryApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.y, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010_\u001a\u00020`J\u0006\u0010a\u001a\u00020`J\u0006\u0010b\u001a\u00020`J\u0006\u0010c\u001a\u00020`J\u0006\u0010d\u001a\u00020`J\u0006\u0010e\u001a\u00020`J\u0006\u0010f\u001a\u00020\u0012J\u0006\u0010g\u001a\u00020\u0012J\u0006\u00106\u001a\u00020\tJ\u0010\u0010h\u001a\u00020`2\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010k\u001a\u00020`2\u0006\u0010l\u001a\u00020mH\u0002J\u0010\u0010n\u001a\u00020`2\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010o\u001a\u00020`2\u0006\u0010l\u001a\u00020mH\u0002J\u0010\u0010p\u001a\u00020`2\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010q\u001a\u00020`2\u0006\u0010l\u001a\u00020mH\u0002J\u0010\u0010r\u001a\u00020`2\u0006\u0010s\u001a\u00020jH\u0002J\u0010\u0010t\u001a\u00020`2\u0006\u0010l\u001a\u00020uH\u0002J\u0006\u0010v\u001a\u00020`J\u0006\u0010w\u001a\u00020`J\u0006\u0010x\u001a\u00020`J\u000e\u0010y\u001a\u00020`2\u0006\u0010z\u001a\u00020\tJ\u0006\u0010{\u001a\u00020`J\u0006\u0010|\u001a\u00020`J\u0006\u0010}\u001a\u00020`J\u0006\u0010~\u001a\u00020`J\u0006\u0010\u007f\u001a\u00020`J\u0010\u0010\u0080\u0001\u001a\u00020`2\u0007\u0010\u0081\u0001\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R'\u0010\u001a\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R'\u0010\u001f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007R'\u0010!\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u001a\u0010#\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u001a\u0010,\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010$\"\u0004\b-\u0010&R\u001a\u0010.\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R\u001a\u00100\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R\u001a\u00109\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00102\"\u0004\b;\u00104R\u001e\u0010<\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u001a\u0010F\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u000b\"\u0004\bH\u0010\rR\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0007R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010M\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001a\u0010S\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u000b\"\u0004\bU\u0010\rR\u001a\u0010V\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u000b\"\u0004\bX\u0010\rR'\u0010Y\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u0007R'\u0010[\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0007R'\u0010]\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0007¨\u0006\u0083\u0001"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "consigneeMapAddress", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getConsigneeMapAddress", "()Landroidx/lifecycle/MutableLiveData;", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "currentPageRec", "getCurrentPageRec", "setCurrentPageRec", "editAddressDone", BuildConfig.FLAVOR, "getEditAddressDone", "errorMessage", "getErrorMessage", "etSearch", "getEtSearch", "etSearchRec", "getEtSearchRec", "firstAddressList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaAddress;", "Lkotlin/collections/ArrayList;", "getFirstAddressList", "firstRecAddressList", "getFirstRecAddressList", "firstShipperAddressList", "getFirstShipperAddressList", "isFirst", "()Z", "setFirst", "(Z)V", "isFirstRec", "setFirstRec", "isProgressRunning", "isProgressRunningRec", "isProgressRunningShipper", "isUpdate", "setUpdate", "isUpdateRec", "setUpdateRec", "labelTitle", "getLabelTitle", "()Ljava/lang/String;", "setLabelTitle", "(Ljava/lang/String;)V", "lastSize", "getLastSize", "lastSizeRec", "getLastSizeRec", "mAddressType", "getMAddressType", "setMAddressType", "orderApi", "Lid/anteraja/maa/agent/network/MaaHistoryApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaHistoryApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaHistoryApi;)V", "removeAddressDone", "getRemoveAddressDone", "reqServiceDone", "getReqServiceDone", "selectedId", "getSelectedId", "setSelectedId", "shipperMapAddress", "getShipperMapAddress", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "tempPage", "getTempPage", "setTempPage", "tempPageRec", "getTempPageRec", "setTempPageRec", "updateAddressList", "getUpdateAddressList", "updateRecAddressList", "getUpdateRecAddressList", "updateShipperAddressList", "getUpdateShipperAddressList", "clearRecSearch", BuildConfig.FLAVOR, "clearSearchPick", "clearSearchShipper", "getAddress", "getAddressRecipient", "getAddressShipper", "getIsLoading", "getIsUpdate", "onGetAddressFailed", "e", BuildConfig.FLAVOR, "onGetAddressSuccess", "response", "Lid/anteraja/maa/agent/model/MaaAddressRespBody;", "onGetRecAddressFailed", "onGetRecAddressSuccess", "onGetShipperAddressFailed", "onGetShipperAddressSuccess", "onRemoveAddressFailed", "it", "onRemoveAddressSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "refreshGetAddress", "refreshRecipientAddress", "refreshShipperAddress", "removeAddress", "id", "resetEditAddress", "resetRemoveAddress", "searchAddressRec", "searchAddressShipper", "searchPickAddress", "setAddressType", "type", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAddressBookViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12682c = new a(null);
    private boolean A;
    private int B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaHistoryApi f12683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12684b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f12685d;
    private int t;
    private boolean v;
    private int w;
    private int y;
    private final w<ArrayList<MaaAddress>> e = new w<>(new ArrayList());
    private final w<ArrayList<MaaAddress>> f = new w<>(new ArrayList());
    private final w<ArrayList<MaaAddress>> g = new w<>(new ArrayList());
    private final w<ArrayList<MaaAddress>> h = new w<>(new ArrayList());
    private final w<ArrayList<MaaAddress>> i = new w<>(new ArrayList());
    private final w<ArrayList<MaaAddress>> j = new w<>(new ArrayList());
    private final w<String> k = new w<>();
    private final w<String> l = new w<>();
    private final w<String> m = new w<>(BuildConfig.FLAVOR);
    private final w<String> n = new w<>(BuildConfig.FLAVOR);
    private final w<String> o = new w<>();
    private final w<Boolean> p = new w<>(false);
    private final w<Boolean> q = new w<>(false);
    private final w<Boolean> r = new w<>(false);
    private final w<Integer> s = new w<>(0);
    private boolean u = true;
    private final w<Integer> x = new w<>(0);
    private boolean z = true;
    private final w<Boolean> C = new w<>();
    private int D = -1;
    private String E = "SHIPPER";
    private String F = "Detail Pengirim";
    private final w<Boolean> G = new w<>(false);
    private final w<Boolean> H = new w<>(false);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final w<ArrayList<MaaAddress>> b() {
        return this.e;
    }

    public final w<ArrayList<MaaAddress>> c() {
        return this.f;
    }

    public final w<ArrayList<MaaAddress>> e() {
        return this.g;
    }

    public final w<ArrayList<MaaAddress>> f() {
        return this.h;
    }

    public final w<ArrayList<MaaAddress>> g() {
        return this.i;
    }

    public final w<ArrayList<MaaAddress>> h() {
        return this.j;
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

    public final w<Boolean> l() {
        return this.p;
    }

    public final w<Boolean> m() {
        return this.q;
    }

    public final w<Boolean> n() {
        return this.r;
    }

    public final void a(int i2) {
        this.D = i2;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getD() {
        return this.D;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getE() {
        return this.E;
    }

    public final void a(String str) {
        j.c(str, "<set-?>");
        this.F = str;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getF() {
        return this.F;
    }

    public final w<Boolean> r() {
        return this.G;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getV() {
        return this.v;
    }

    public final boolean t() {
        Boolean boolA = this.p.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    public final int u() {
        Integer numA = this.s.a();
        if (numA == null) {
            j.a();
        }
        return numA.intValue();
    }

    public final void c(String str) {
        j.c(str, "type");
        this.E = str;
    }

    public final void v() {
        this.t = 0;
        this.w = 0;
        this.q.b(false);
        this.u = true;
        this.v = false;
        this.g.b(new ArrayList<>());
        this.h.b(new ArrayList<>());
        H();
        this.D = -1;
    }

    public final void w() {
        this.y = 0;
        this.B = 0;
        this.r.b(false);
        this.z = true;
        this.A = false;
        this.i.b(new ArrayList<>());
        this.j.b(new ArrayList<>());
        I();
        this.D = -1;
    }

    public final void x() {
        this.t = 0;
        this.w = 0;
        this.p.b(false);
        this.u = true;
        this.v = false;
        this.e.b(new ArrayList<>());
        this.f.b(new ArrayList<>());
        G();
        this.D = -1;
    }

    public final void y() {
        this.t = 0;
        this.w = 0;
        this.p.b(false);
        this.u = true;
        this.v = false;
        G();
    }

    public final void z() {
        this.t = 0;
        this.w = 0;
        this.p.b(false);
        this.u = true;
        this.v = false;
        H();
    }

    public final void A() {
        this.y = 0;
        this.B = 0;
        this.r.b(false);
        this.z = true;
        this.A = false;
        I();
    }

    public final void B() {
        this.n.b(BuildConfig.FLAVOR);
        A();
    }

    public final void C() {
        this.m.b(BuildConfig.FLAVOR);
        z();
    }

    public final void D() {
        this.m.b(BuildConfig.FLAVOR);
        y();
    }

    public final void E() {
        this.G.b(false);
    }

    public final void F() {
        this.H.b(false);
    }

    public final void b(int i2) {
        Boolean boolA = this.p.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.p.b(true);
        HashMap map = new HashMap();
        DeleteAddressReq deleteAddressReq = new DeleteAddressReq(i2);
        MaaTaskApi maaTaskApi = this.f12684b;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        io.b.b.b bVarA = maaTaskApi.a(deleteAddressReq, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new h(), new i());
        j.a((Object) bVarA, "order\n                .o…emoveAddressFailed(it) })");
        io.b.b.a aVar = this.f12685d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<CommonResponse> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) commonResponse, "it");
            maaAddressBookViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<Throwable> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddressBookViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        v();
        w();
        this.G.b(true);
        this.p.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        v();
        w();
        this.p.b(false);
    }

    public final void G() {
        String agentStaffId;
        Boolean boolA = this.p.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.p.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        HashMap map = new HashMap();
        if (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) {
            agentStaffId = BuildConfig.FLAVOR;
        }
        map.put("agent_staff_id", agentStaffId);
        MaaTaskApi maaTaskApi = this.f12684b;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        String str = this.E;
        String strValueOf = String.valueOf(this.t);
        String strA = this.m.a();
        io.b.b.b bVarA = maaTaskApi.a(str, strValueOf, "10", strA != null ? strA : BuildConfig.FLAVOR, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        j.a((Object) bVarA, "order\n                .o…onGetAddressFailed(it) })");
        io.b.b.a aVar = this.f12685d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaAddressRespBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaAddressRespBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaAddressRespBody maaAddressRespBody) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) maaAddressRespBody, "it");
            maaAddressBookViewModel.a(maaAddressRespBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddressBookViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaAddressRespBody maaAddressRespBody) {
        ArrayList<MaaAddress> addressBook;
        ArrayList<MaaAddress> arrayList;
        ArrayList<MaaAddress> arrayList2;
        ArrayList<MaaAddress> addressBook2;
        int iValueOf = 0;
        this.p.b(false);
        if (j.a((Object) maaAddressRespBody.getInfo(), (Object) "OK")) {
            AddressContent content = maaAddressRespBody.getContent();
            if (((content == null || (addressBook2 = content.getAddressBook()) == null) ? 0 : addressBook2.size()) == 10) {
                int i2 = this.t;
                this.v = i2 == this.w;
                this.t = i2 + 1;
                this.s.b(0);
            } else {
                w<Integer> wVar = this.s;
                AddressContent content2 = maaAddressRespBody.getContent();
                if (content2 != null && (addressBook = content2.getAddressBook()) != null) {
                    iValueOf = Integer.valueOf(addressBook.size());
                }
                wVar.b(iValueOf);
                int i3 = this.t;
                this.v = i3 == this.w;
                this.w = i3;
            }
            if (this.u) {
                this.u = false;
                w<ArrayList<MaaAddress>> wVar2 = this.e;
                AddressContent content3 = maaAddressRespBody.getContent();
                if (content3 == null || (arrayList2 = content3.getAddressBook()) == null) {
                    arrayList2 = new ArrayList<>();
                }
                wVar2.b(arrayList2);
                return;
            }
            w<ArrayList<MaaAddress>> wVar3 = this.f;
            AddressContent content4 = maaAddressRespBody.getContent();
            if (content4 == null || (arrayList = content4.getAddressBook()) == null) {
                arrayList = new ArrayList<>();
            }
            wVar3.b(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.o;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.p.b(false);
    }

    public final void H() {
        Boolean boolA = this.q.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.q.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        HashMap map = new HashMap();
        map.put("agent_staff_id", maaUserA.getAgentStaffId());
        MaaTaskApi maaTaskApi = this.f12684b;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        String strValueOf = String.valueOf(this.t);
        String strA = this.m.a();
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        io.b.b.b bVarA = maaTaskApi.a("SHIPPER", strValueOf, "10", strA, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
        j.a((Object) bVarA, "shipperAdd\n             …ipperAddressFailed(it) })");
        io.b.b.a aVar = this.f12685d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaAddressRespBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<MaaAddressRespBody> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(MaaAddressRespBody maaAddressRespBody) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) maaAddressRespBody, "it");
            maaAddressBookViewModel.b(maaAddressRespBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddressBookViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaAddressRespBody maaAddressRespBody) {
        ArrayList<MaaAddress> addressBook;
        ArrayList<MaaAddress> arrayList;
        ArrayList<MaaAddress> arrayList2;
        ArrayList<MaaAddress> addressBook2;
        int iValueOf = 0;
        this.q.b(false);
        if (j.a((Object) maaAddressRespBody.getInfo(), (Object) "OK")) {
            AddressContent content = maaAddressRespBody.getContent();
            if (((content == null || (addressBook2 = content.getAddressBook()) == null) ? 0 : addressBook2.size()) == 10) {
                int i2 = this.t;
                this.v = i2 == this.w;
                this.t = i2 + 1;
                this.s.b(0);
            } else {
                w<Integer> wVar = this.s;
                AddressContent content2 = maaAddressRespBody.getContent();
                if (content2 != null && (addressBook = content2.getAddressBook()) != null) {
                    iValueOf = Integer.valueOf(addressBook.size());
                }
                wVar.b(iValueOf);
                int i3 = this.t;
                this.v = i3 == this.w;
                this.w = i3;
            }
            if (this.u) {
                this.u = false;
                w<ArrayList<MaaAddress>> wVar2 = this.g;
                AddressContent content3 = maaAddressRespBody.getContent();
                if (content3 == null || (arrayList2 = content3.getAddressBook()) == null) {
                    arrayList2 = new ArrayList<>();
                }
                wVar2.b(arrayList2);
                return;
            }
            w<ArrayList<MaaAddress>> wVar3 = this.h;
            AddressContent content4 = maaAddressRespBody.getContent();
            if (content4 == null || (arrayList = content4.getAddressBook()) == null) {
                arrayList = new ArrayList<>();
            }
            wVar3.b(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.o;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.q.b(false);
    }

    public final void I() {
        Boolean boolA = this.r.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.r.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        HashMap map = new HashMap();
        map.put("agent_staff_id", maaUserA.getAgentStaffId());
        MaaTaskApi maaTaskApi = this.f12684b;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        String strValueOf = String.valueOf(this.t);
        String strA = this.n.a();
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        io.b.b.b bVarA = maaTaskApi.a("RECEIVER", strValueOf, "10", strA, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "recAddress\n             …etRecAddressFailed(it) })");
        io.b.b.a aVar = this.f12685d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaAddressRespBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaAddressRespBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaAddressRespBody maaAddressRespBody) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) maaAddressRespBody, "it");
            maaAddressBookViewModel.c(maaAddressRespBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.y$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddressBookViewModel maaAddressBookViewModel = MaaAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddressBookViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(MaaAddressRespBody maaAddressRespBody) {
        ArrayList<MaaAddress> addressBook;
        ArrayList<MaaAddress> arrayList;
        ArrayList<MaaAddress> arrayList2;
        ArrayList<MaaAddress> addressBook2;
        int iValueOf = 0;
        this.r.b(false);
        if (j.a((Object) maaAddressRespBody.getInfo(), (Object) "OK")) {
            AddressContent content = maaAddressRespBody.getContent();
            if (((content == null || (addressBook2 = content.getAddressBook()) == null) ? 0 : addressBook2.size()) == 10) {
                int i2 = this.y;
                this.A = i2 == this.B;
                this.y = i2 + 1;
                this.x.b(0);
            } else {
                w<Integer> wVar = this.x;
                AddressContent content2 = maaAddressRespBody.getContent();
                if (content2 != null && (addressBook = content2.getAddressBook()) != null) {
                    iValueOf = Integer.valueOf(addressBook.size());
                }
                wVar.b(iValueOf);
                int i3 = this.y;
                this.A = i3 == this.B;
                this.B = i3;
            }
            if (this.z) {
                this.z = false;
                w<ArrayList<MaaAddress>> wVar2 = this.i;
                AddressContent content3 = maaAddressRespBody.getContent();
                if (content3 == null || (arrayList2 = content3.getAddressBook()) == null) {
                    arrayList2 = new ArrayList<>();
                }
                wVar2.b(arrayList2);
                return;
            }
            w<ArrayList<MaaAddress>> wVar3 = this.j;
            AddressContent content4 = maaAddressRespBody.getContent();
            if (content4 == null || (arrayList = content4.getAddressBook()) == null) {
                arrayList = new ArrayList<>();
            }
            wVar3.b(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.o;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.r.b(false);
    }
}

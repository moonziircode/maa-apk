package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTaskList;
import id.anteraja.maa.agent.model.response.MaaTaskListResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cn, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 [2\u00020\u0001:\u0001[B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010F\u001a\u00020GJ\u0006\u0010H\u001a\u00020 J\u0006\u0010I\u001a\u00020 J\u0006\u0010(\u001a\u00020\u0004J\u0006\u0010J\u001a\u00020GJ\b\u0010K\u001a\u00020GH\u0014J\u0010\u0010L\u001a\u00020G2\u0006\u0010M\u001a\u00020NH\u0002J\u0010\u0010O\u001a\u00020G2\u0006\u0010P\u001a\u00020QH\u0002J\u001e\u0010R\u001a\u00020G2\u0016\u0010S\u001a\u0012\u0012\u0004\u0012\u0002000\u0017j\b\u0012\u0004\u0012\u000200`\u0019J\u0006\u0010T\u001a\u00020GJ\u0006\u0010U\u001a\u00020GJ\u0006\u0010V\u001a\u00020GJ\u0016\u0010W\u001a\u00020G2\u0006\u0010X\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020\u0004J\u0006\u0010Z\u001a\u00020GR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R'\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00190\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0013R\u001a\u0010%\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0013R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020 0\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0013R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0013R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0013R'\u0010/\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002000\u0017j\b\u0012\u0004\u0012\u000200`\u00190\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0013R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0013R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00106\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0006\"\u0004\b>\u0010\bR\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020 0\u0010¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0013R'\u0010A\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00190\u0010¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0013R\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "etSearch", "getEtSearch", "firstTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTaskList;", "Lkotlin/collections/ArrayList;", "getFirstTaskList", "icCloseVisibility", "getIcCloseVisibility", "icLoopVisibility", "getIcLoopVisibility", "isFirst", BuildConfig.FLAVOR, "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "onSearch", "getOnSearch", "orderType", "getOrderType", "searchVisibility", "getSearchVisibility", "serviceOptions", "Lid/anteraja/maa/common/model/MaaService;", "getServiceOptions", "subType", "getSubType", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "tempPage", "getTempPage", "setTempPage", "titipPickupEnabled", "getTitipPickupEnabled", "updateTaskList", "getUpdateTaskList", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "clearList", BuildConfig.FLAVOR, "getIsLoading", "getIsUpdate", "getTaskList", "onCleared", "onGetTaskListFailed", "e", BuildConfig.FLAVOR, "onGetTaskListSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaTaskListResponseBody;", "populateServices", "services", "refreshTaskList", "resetSearch", "searchTaskList", "setFragmentFlags", "mOrderType", "mSubType", "setMenuType", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTaskListViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12400c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12402b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f12403d;
    private int k;
    private boolean m;
    private int n;
    private final w<ArrayList<MaaTaskList>> e = new w<>();
    private final w<ArrayList<MaaTaskList>> f = new w<>();
    private final w<String> g = new w<>();
    private final w<ArrayList<MaaService>> h = new w<>();
    private final w<Boolean> i = new w<>(false);
    private final w<Integer> j = new w<>(0);
    private boolean l = true;
    private final w<String> o = new w<>(null);
    private final w<Boolean> p = new w<>(false);
    private final w<Integer> q = new w<>(0);
    private final w<Integer> r = new w<>(8);
    private final w<Integer> s = new w<>(8);
    private final w<Boolean> t = new w<>(null);
    private final LiveData<MaaUser> u = MaaUserRepository.f16690a.a().a();
    private final w<String> v = new w<>("Dropoff");
    private final w<Integer> w = new w<>(0);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cn$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final w<ArrayList<MaaTaskList>> b() {
        return this.e;
    }

    public final w<ArrayList<MaaTaskList>> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.g;
    }

    public final w<ArrayList<MaaService>> f() {
        return this.h;
    }

    public final w<Boolean> g() {
        return this.i;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getL() {
        return this.l;
    }

    public final w<String> i() {
        return this.o;
    }

    public final w<Integer> j() {
        return this.q;
    }

    public final w<Boolean> k() {
        return this.t;
    }

    public final w<String> l() {
        return this.v;
    }

    public final w<Integer> m() {
        return this.w;
    }

    public final void a(String str, int i) {
        j.c(str, "mOrderType");
        this.v.b(str);
        this.w.b(Integer.valueOf(i));
    }

    public final void n() {
        String mitraTitipPickupEnabled;
        w<Boolean> wVar = this.t;
        MaaUser maaUserA = this.u.a();
        wVar.b(Boolean.valueOf((maaUserA == null || (mitraTitipPickupEnabled = maaUserA.getMitraTitipPickupEnabled()) == null) ? false : Boolean.parseBoolean(mitraTitipPickupEnabled)));
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getM() {
        return this.m;
    }

    public final boolean p() {
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    public final int q() {
        Integer numA = this.j.a();
        if (numA == null) {
            j.a();
        }
        return numA.intValue();
    }

    public final void r() {
        this.k = 0;
        this.n = 0;
        this.i.b(false);
        this.l = true;
        this.m = false;
        u();
    }

    public final void s() {
        this.k = 0;
        this.n = 0;
        this.i.b(false);
        this.l = true;
        this.m = false;
    }

    public final void t() {
        this.o.b((String) null);
    }

    public final void a(ArrayList<MaaService> arrayList) {
        j.c(arrayList, "services");
        this.h.b(arrayList);
    }

    public final void u() {
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.i.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12401a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(true, "ACTIVE", this.o.a(), String.valueOf(this.k), "10", (Map<String, String>) map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        j.a((Object) bVarA, "order\n                .o…nGetTaskListFailed(it) })");
        io.b.b.a aVar = this.f12403d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cn$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTaskListResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaTaskListResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaTaskListResponseBody maaTaskListResponseBody) {
            MaaTaskListViewModel maaTaskListViewModel = MaaTaskListViewModel.this;
            j.a((Object) maaTaskListResponseBody, "it");
            maaTaskListViewModel.a(maaTaskListResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cn$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaTaskListViewModel maaTaskListViewModel = MaaTaskListViewModel.this;
            j.a((Object) th, "it");
            maaTaskListViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTaskListResponseBody maaTaskListResponseBody) {
        this.i.b(false);
        if (j.a((Object) maaTaskListResponseBody.getInfo(), (Object) "OK")) {
            if (maaTaskListResponseBody.getContent().size() == 10) {
                int i = this.k;
                this.m = i == this.n;
                this.k = i + 1;
                this.j.b(0);
            } else {
                this.j.b(Integer.valueOf(maaTaskListResponseBody.getContent().size()));
                int i2 = this.k;
                this.m = i2 == this.n;
                this.n = i2;
            }
            if (this.l) {
                this.l = false;
                this.e.b(maaTaskListResponseBody.getContent());
            } else {
                this.f.b(maaTaskListResponseBody.getContent());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.g;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void v() {
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.i.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12401a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(true, "ACTIVE", this.o.a(), String.valueOf(this.k), "10", (Map<String, String>) map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "order\n                .o…nGetTaskListFailed(it) })");
        io.b.b.a aVar = this.f12403d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cn$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTaskListResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaTaskListResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaTaskListResponseBody maaTaskListResponseBody) {
            MaaTaskListViewModel maaTaskListViewModel = MaaTaskListViewModel.this;
            j.a((Object) maaTaskListResponseBody, "it");
            maaTaskListViewModel.a(maaTaskListResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cn$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaTaskListViewModel maaTaskListViewModel = MaaTaskListViewModel.this;
            j.a((Object) th, "it");
            maaTaskListViewModel.a(th);
        }
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12403d;
        if (aVar != null) {
            aVar.c();
        }
    }
}

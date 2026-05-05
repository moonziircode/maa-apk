package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.response.MaaHistoryTaskResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ce, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 >2\u00020\u0001:\u0001>B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00100\u001a\u000201J\u0006\u00102\u001a\u00020\u001eJ\u0006\u00103\u001a\u00020\u001eJ\u0006\u0010&\u001a\u00020\u0004J\u0006\u00104\u001a\u000201J\u0006\u0010/\u001a\u000201J\b\u00105\u001a\u000201H\u0014J\u0010\u00106\u001a\u0002012\u0006\u00107\u001a\u000208H\u0002J\u0010\u00109\u001a\u0002012\u0006\u0010:\u001a\u00020;H\u0002J\u0006\u0010<\u001a\u000201J\u0006\u0010=\u001a\u000201R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R'\u0010\u0018\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u001a\u0010#\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0015R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0015R'\u0010.\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0015¨\u0006?"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSerahViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "disposable", "Lio/reactivex/disposables/Disposable;", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "etSearch", "getEtSearch", "firstSerahList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getFirstSerahList", "isFirst", BuildConfig.FLAVOR, "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tempPage", "getTempPage", "setTempPage", "totalItem", "getTotalItem", "updateSerahList", "getUpdateSerahList", "clearList", BuildConfig.FLAVOR, "getIsLoading", "getIsUpdate", "getSerahList", "onCleared", "onGetSerahListFailed", "e", BuildConfig.FLAVOR, "onGetSerahListSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "resetSearch", "searchSerahList", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSerahViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12349b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12350a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12352d;
    private final w<ArrayList<MaaTask>> e;
    private final w<ArrayList<MaaTask>> f;
    private final w<Integer> g;
    private final w<String> h;
    private final w<String> i;
    private final w<Boolean> j;
    private final w<String> k;
    private boolean l;
    private int m;
    private int n;
    private boolean o;

    public MaaSerahViewModel() {
        w<ArrayList<MaaTask>> wVar = new w<>();
        this.e = wVar;
        w<ArrayList<MaaTask>> wVar2 = new w<>();
        this.f = wVar2;
        w<Integer> wVar3 = new w<>();
        this.g = wVar3;
        w<String> wVar4 = new w<>();
        this.h = wVar4;
        this.i = new w<>();
        this.j = new w<>(false);
        this.k = new w<>(null);
        wVar.b(new ArrayList<>());
        wVar2.b(new ArrayList<>());
        wVar3.b(0);
        wVar4.b(CommonLib.f16471b.a().getString(b.l.aQ, 0));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ce$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSerahViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final w<ArrayList<MaaTask>> b() {
        return this.e;
    }

    public final w<ArrayList<MaaTask>> c() {
        return this.f;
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

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getL() {
        return this.l;
    }

    public final boolean j() {
        Boolean boolA = this.j.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    public final int l() {
        Integer numA = this.g.a();
        if (numA == null) {
            j.a();
        }
        return numA.intValue();
    }

    public final void m() {
        this.m = 0;
        this.n = 0;
        this.l = true;
        this.o = false;
        n();
    }

    public final void n() {
        if (j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12350a;
            if (maaDropoffApi == null) {
                j.b("dropoffApi");
            }
            int i = this.m;
            this.f12352d = MaaDropoffApi.a.a(maaDropoffApi, null, null, this.k.a(), i, 10, map, 3, null).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ce$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaHistoryTaskResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaHistoryTaskResponseBody maaHistoryTaskResponseBody) {
            MaaSerahViewModel maaSerahViewModel = MaaSerahViewModel.this;
            j.a((Object) maaHistoryTaskResponseBody, "it");
            maaSerahViewModel.a(maaHistoryTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ce$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSerahViewModel maaSerahViewModel = MaaSerahViewModel.this;
            j.a((Object) th, "it");
            maaSerahViewModel.a(th);
        }
    }

    public final void o() {
        this.m = 0;
        this.n = 0;
        this.l = true;
        this.o = false;
    }

    public final void p() {
        this.k.b((String) null);
    }

    public final void q() {
        if (j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            o();
            MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
            if (maaUserA == null) {
                j.a();
            }
            maaUserA.getAgentStaffId();
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12350a;
            if (maaDropoffApi == null) {
                j.b("dropoffApi");
            }
            int i = this.m;
            this.f12352d = MaaDropoffApi.a.a(maaDropoffApi, null, null, this.k.a(), i, 10, map, 3, null).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ce$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaHistoryTaskResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaHistoryTaskResponseBody maaHistoryTaskResponseBody) {
            MaaSerahViewModel maaSerahViewModel = MaaSerahViewModel.this;
            j.a((Object) maaHistoryTaskResponseBody, "it");
            maaSerahViewModel.a(maaHistoryTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ce$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSerahViewModel maaSerahViewModel = MaaSerahViewModel.this;
            j.a((Object) th, "it");
            maaSerahViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaHistoryTaskResponseBody maaHistoryTaskResponseBody) {
        this.j.b(false);
        if (j.a((Object) maaHistoryTaskResponseBody.getInfo(), (Object) "OK")) {
            this.h.b(CommonLib.f16471b.a().getString(b.l.aQ, Integer.valueOf(maaHistoryTaskResponseBody.getContent().getTotal())));
            if (maaHistoryTaskResponseBody.getContent().getTasks().size() == 10) {
                int i = this.m;
                this.o = i == this.n;
                this.m = i + 1;
                this.g.b(0);
            } else {
                this.g.b(Integer.valueOf(maaHistoryTaskResponseBody.getContent().getTasks().size()));
                int i2 = this.m;
                this.o = i2 == this.n;
                this.n = i2;
            }
            if (this.l) {
                this.l = false;
                this.e.b(maaHistoryTaskResponseBody.getContent().getTasks());
                return;
            } else {
                this.f.b(maaHistoryTaskResponseBody.getContent().getTasks());
                return;
            }
        }
        this.e.b(new ArrayList<>());
        this.m = 0;
        this.l = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        this.e.b(new ArrayList<>());
        this.m = 0;
        boolean z = true;
        this.l = true;
        String strA = n.a(th);
        w<String> wVar = this.i;
        String str = strA;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.j.b(false);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12351c;
        if (aVar != null) {
            aVar.c();
        }
    }
}

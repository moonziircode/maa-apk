package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.request.TitipHandOverReq;
import id.anteraja.maa.agent.model.request.TitipPickupAwbReqBody;
import id.anteraja.maa.agent.model.response.PickupAwb;
import id.anteraja.maa.agent.model.response.TitipAwbStatus;
import id.anteraja.maa.agent.model.response.TitipHandOverResp;
import id.anteraja.maa.agent.model.response.TitipPickupAwbResp;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.dq, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00107\u001a\u000208J\u0006\u00109\u001a\u000208J\u0006\u0010&\u001a\u000208J\u0006\u00106\u001a\u000208J\u000e\u0010:\u001a\u0002082\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u0002082\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u0002082\u0006\u0010;\u001a\u00020<J\u000e\u0010A\u001a\u0002082\u0006\u0010>\u001a\u00020BJ\u000e\u0010C\u001a\u0002082\u0006\u0010D\u001a\u00020\rJ\u0016\u0010E\u001a\u0002082\u0006\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u0011J.\u0010H\u001a\u0002082\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\u0016\u0010K\u001a\u0012\u0012\u0004\u0012\u0002050$j\b\u0012\u0004\u0012\u000205`%R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R'\u0010 \u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00110!0\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000fR'\u0010#\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0$j\b\u0012\u0004\u0012\u00020\r`%0\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000fR\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000fR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u000fR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000fR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020*0\f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u000fR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020*0\f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u000fR'\u00104\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002050$j\b\u0012\u0004\u0012\u000205`%0\f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u000f¨\u0006L"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "businessApi", "Lid/anteraja/maa/agent/network/BusinessApi;", "getBusinessApi", "()Lid/anteraja/maa/agent/network/BusinessApi;", "setBusinessApi", "(Lid/anteraja/maa/agent/network/BusinessApi;)V", "disposableGetTask", "Lio/reactivex/disposables/Disposable;", "errMsg", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrMsg", "()Landroidx/lifecycle/MutableLiveData;", "isGetUnscannedTask", BuildConfig.FLAVOR, "isProgressRunning", "nik", "getNik", "()Ljava/lang/String;", "setNik", "(Ljava/lang/String;)V", "repo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "getRepo", "()Landroidx/lifecycle/LiveData;", "satriaName", "getSatriaName", "setSatriaName", "scanState", "Lkotlin/Pair;", "getScanState", "scannedTasks", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getScannedTasks", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "totAwb", BuildConfig.FLAVOR, "getTotAwb", "totalFailed", "getTotalFailed", "totalScanned", "getTotalScanned", "totalSuccess", "getTotalSuccess", "totalUnscanned", "getTotalUnscanned", "unScannedTasks", "Lid/anteraja/maa/agent/model/response/PickupAwb;", "getUnScannedTasks", "clearErrMsg", BuildConfig.FLAVOR, "doHandOver", "onDoHandOverFailed", "e", BuildConfig.FLAVOR, "onDoHandOverSuccess", "response", "Lid/anteraja/maa/agent/model/response/TitipHandOverResp;", "onGetAwbFailed", "onGetAwbSuccess", "Lid/anteraja/maa/agent/model/response/TitipPickupAwbResp;", "scanAwb", "code", "setScanState", "note", "flag", "setUnscannedTasks", "nikSatria", "name", "tasks", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TitipPickupViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BusinessApi f12543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.b f12544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f12546d = BuildConfig.FLAVOR;
    private String e = "-";
    private final w<Integer> f = new w<>(null);
    private final w<Integer> g = new w<>(null);
    private final w<Integer> h = new w<>(0);
    private final w<Integer> i = new w<>(null);
    private final w<ArrayList<String>> j = new w<>(new ArrayList());
    private final w<ArrayList<PickupAwb>> k = new w<>(new ArrayList());
    private final w<Integer> l = new w<>();
    private final w<Pair<String, Boolean>> m = new w<>(new Pair(null, null));
    private final w<Boolean> n = new w<>(false);
    private final w<Boolean> o = new w<>(false);
    private final w<String> p = new w<>(null);
    private final LiveData<MaaUser> q = MaaUserRepository.f16690a.a().a();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dq$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/PickupAwb;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function1<PickupAwb, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12551a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(1);
            this.f12551a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(PickupAwb pickupAwb) {
            return Boolean.valueOf(a2(pickupAwb));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(PickupAwb pickupAwb) {
            j.c(pickupAwb, "it");
            return j.a((Object) pickupAwb.getWaybillNo(), (Object) this.f12551a);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dq$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/PickupAwb;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function1<PickupAwb, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12552a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str) {
            super(1);
            this.f12552a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(PickupAwb pickupAwb) {
            return Boolean.valueOf(a2(pickupAwb));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(PickupAwb pickupAwb) {
            j.c(pickupAwb, "it");
            return j.a((Object) pickupAwb.getBookingId(), (Object) this.f12552a);
        }
    }

    public final void a(String str) {
        j.c(str, "<set-?>");
        this.f12546d = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF12546d() {
        return this.f12546d;
    }

    public final w<Integer> c() {
        return this.f;
    }

    public final w<Integer> e() {
        return this.g;
    }

    public final w<Integer> f() {
        return this.h;
    }

    public final w<Integer> g() {
        return this.i;
    }

    public final w<ArrayList<String>> h() {
        return this.j;
    }

    public final w<ArrayList<PickupAwb>> i() {
        return this.k;
    }

    public final w<Integer> j() {
        return this.l;
    }

    public final w<Pair<String, Boolean>> k() {
        return this.m;
    }

    public final w<Boolean> l() {
        return this.n;
    }

    public final w<Boolean> m() {
        return this.o;
    }

    public final w<String> n() {
        return this.p;
    }

    public final void o() {
        this.p.b((String) null);
    }

    public final void p() {
        w<Integer> wVar = this.f;
        ArrayList<String> arrayListA = this.j.a();
        wVar.b(Integer.valueOf(arrayListA != null ? arrayListA.size() : 0));
    }

    public final void q() {
        Boolean boolA = this.n.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        ArrayList<PickupAwb> arrayListA = this.k.a();
        if (arrayListA == null || arrayListA.isEmpty()) {
            this.n.b(true);
            HashMap map = new HashMap();
            TitipPickupAwbReqBody titipPickupAwbReqBody = new TitipPickupAwbReqBody(this.f12546d);
            BusinessApi businessApi = this.f12543a;
            if (businessApi == null) {
                j.b("businessApi");
            }
            io.b.b.b bVarA = businessApi.a(titipPickupAwbReqBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
            this.f12544b = bVarA;
            io.b.b.a aVar = this.f12545c;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dq$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/TitipPickupAwbResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<TitipPickupAwbResp> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(TitipPickupAwbResp titipPickupAwbResp) {
            TitipPickupViewModel titipPickupViewModel = TitipPickupViewModel.this;
            j.a((Object) titipPickupAwbResp, "it");
            titipPickupViewModel.a(titipPickupAwbResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dq$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TitipPickupViewModel titipPickupViewModel = TitipPickupViewModel.this;
            j.a((Object) th, "it");
            titipPickupViewModel.a(th);
        }
    }

    public final void a(TitipPickupAwbResp titipPickupAwbResp) {
        ArrayList<PickupAwb> arrayListA;
        j.c(titipPickupAwbResp, "response");
        this.n.b(false);
        if (titipPickupAwbResp.getStatus() == 200 && (!titipPickupAwbResp.getContent().getAirWaybills().isEmpty()) && (arrayListA = this.k.a()) != null) {
            arrayListA.addAll(titipPickupAwbResp.getContent().getAirWaybills());
        }
        w<ArrayList<PickupAwb>> wVar = this.k;
        wVar.b(wVar.a());
        w<Integer> wVar2 = this.g;
        ArrayList<PickupAwb> arrayListA2 = this.k.a();
        wVar2.b(arrayListA2 != null ? Integer.valueOf(arrayListA2.size()) : null);
        w<Integer> wVar3 = this.h;
        Integer numA = this.f.a();
        if (numA == null) {
            numA = num;
        }
        int iIntValue = numA.intValue();
        Integer numA2 = this.g.a();
        wVar3.b(Integer.valueOf(iIntValue + (numA2 != null ? numA2 : 0).intValue()));
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.p;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.n.b(false);
    }

    public final void r() {
        String agentId;
        ArrayList arrayList;
        String agentStaffId;
        Boolean boolA = this.o.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.o.b(true);
        HashMap map = new HashMap();
        MaaUser maaUserA = this.q.a();
        String str = BuildConfig.FLAVOR;
        if (maaUserA == null || (agentId = maaUserA.getAgentId()) == null) {
            agentId = BuildConfig.FLAVOR;
        }
        MaaUser maaUserA2 = this.q.a();
        if (maaUserA2 != null && (agentStaffId = maaUserA2.getAgentStaffId()) != null) {
            str = agentStaffId;
        }
        String str2 = this.f12546d;
        ArrayList<String> arrayListA = this.j.a();
        if (arrayListA == null || (arrayList = kotlin.collections.j.c((Iterable) arrayListA)) == null) {
            arrayList = new ArrayList();
        }
        TitipHandOverReq titipHandOverReq = new TitipHandOverReq(agentId, str, str2, arrayList);
        BusinessApi businessApi = this.f12543a;
        if (businessApi == null) {
            j.b("businessApi");
        }
        io.b.b.b bVarA = businessApi.a(titipHandOverReq, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        this.f12544b = bVarA;
        io.b.b.a aVar = this.f12545c;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dq$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/TitipHandOverResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<TitipHandOverResp> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(TitipHandOverResp titipHandOverResp) {
            TitipPickupViewModel titipPickupViewModel = TitipPickupViewModel.this;
            j.a((Object) titipHandOverResp, "it");
            titipPickupViewModel.a(titipHandOverResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dq$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TitipPickupViewModel titipPickupViewModel = TitipPickupViewModel.this;
            j.a((Object) th, "it");
            titipPickupViewModel.b(th);
        }
    }

    public final void a(TitipHandOverResp titipHandOverResp) {
        ArrayList arrayList;
        j.c(titipHandOverResp, "response");
        this.o.b(false);
        if (titipHandOverResp.getStatus() == 200) {
            this.i.b(Integer.valueOf(titipHandOverResp.getContent().getTotalSuccessAwb()));
            w<ArrayList<PickupAwb>> wVar = this.k;
            List<TitipAwbStatus> failedAirWaybills = titipHandOverResp.getContent().getFailedAirWaybills();
            if (failedAirWaybills == null) {
                arrayList = new ArrayList();
            } else {
                List<TitipAwbStatus> list = failedAirWaybills;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) list, 10));
                for (TitipAwbStatus titipAwbStatus : list) {
                    arrayList2.add(new PickupAwb(titipAwbStatus.getWaybillNo(), BuildConfig.FLAVOR, titipAwbStatus.getStatus(), titipAwbStatus.getErrorMessage()));
                }
                arrayList = arrayList2;
            }
            wVar.b(new ArrayList<>(arrayList));
            this.l.b(Integer.valueOf(titipHandOverResp.getContent().getTotalFailedAwb()));
            return;
        }
        this.p.b(titipHandOverResp.getInfo());
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.p;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.o.b(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.TitipPickupViewModel.c(java.lang.String):void");
    }

    public final void a(String str, boolean z) {
        j.c(str, "note");
        this.m.b(new Pair<>(str, Boolean.valueOf(z)));
    }
}

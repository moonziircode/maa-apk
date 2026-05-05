package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaCommision;
import id.anteraja.maa.agent.model.MaaRentPlaceCommision;
import id.anteraja.maa.agent.model.request.MaaCommisionFilterRequestBody;
import id.anteraja.maa.agent.model.response.MaaCommisionDetailResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ae, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 _2\u00020\u0001:\u0001_B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010J\u001a\u00020KJ\u0006\u0010L\u001a\u00020KJ\u0006\u0010M\u001a\u00020KJ\u0006\u0010N\u001a\u00020KJ\u0006\u0010O\u001a\u00020KJ\u0006\u0010P\u001a\u00020\u0015J\u0006\u0010Q\u001a\u00020\u0018J\u0006\u0010R\u001a\u00020\u0018J\u0006\u00105\u001a\u00020\u000fJ\u000e\u0010S\u001a\u00020K2\u0006\u0010T\u001a\u00020UJ\u000e\u0010V\u001a\u00020K2\u0006\u0010T\u001a\u00020UJ\u000e\u0010W\u001a\u00020K2\u0006\u0010X\u001a\u00020YJ\u000e\u0010Z\u001a\u00020K2\u0006\u0010X\u001a\u00020YJ\u0006\u0010[\u001a\u00020KJ\u0016\u0010\\\u001a\u00020K2\u0006\u0010]\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020\u000fR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\rR'\u0010$\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'0\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\rR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\rR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\rR\u001a\u0010-\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\rR\u001a\u00102\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\rR\u001e\u00106\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\rR\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010@\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0011\"\u0004\bB\u0010\u0013R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\rR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\n¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\rR'\u0010H\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'0\n¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\r¨\u0006`"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaCommisionViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "commisionApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getCommisionApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setCommisionApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "commisionFilter", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/request/MaaCommisionFilterRequestBody;", "getCommisionFilter", "()Landroidx/lifecycle/MutableLiveData;", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "errorMessage", BuildConfig.FLAVOR, "getErrorMessage", "filterDelivery", BuildConfig.FLAVOR, "getFilterDelivery", "filterDropoff", "getFilterDropoff", "filterEnd", "getFilterEnd", "filterPeriode", "getFilterPeriode", "filterPickup", "getFilterPickup", "filterStart", "getFilterStart", "firstCommisionList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaCommision;", "Lkotlin/collections/ArrayList;", "getFirstCommisionList", "icCloseVisibility", "getIcCloseVisibility", "icFilterVisibility", "getIcFilterVisibility", "isFirst", "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "maaTaskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getMaaTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setMaaTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "parcelCount", "getParcelCount", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tempPage", "getTempPage", "setTempPage", "totalCommision", "getTotalCommision", "totalWeight", BuildConfig.FLAVOR, "getTotalWeight", "updateCommisionList", "getUpdateCommisionList", "clearCommision", BuildConfig.FLAVOR, "clearFilter", "getCommision", "getCommisionFiltered", "getDataCommision", "getFilterLabel", "getIsLoading", "getIsUpdate", "onGetCommisionFailed", "e", BuildConfig.FLAVOR, "onGetCommisionFilteredFailed", "onGetCommisionFilteredSuccess", "detailResponse", "Lid/anteraja/maa/agent/model/response/MaaCommisionDetailResponseBody;", "onGetCommisionSuccess", "resetPagination", "setVisibility", "filterVisibility", "closeVisibility", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCommisionViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12102c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12104b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.a f12105d;
    private int t;
    private boolean v;
    private int w;
    private final w<ArrayList<MaaCommision>> e = new w<>(new ArrayList());
    private final w<ArrayList<MaaCommision>> f = new w<>(new ArrayList());
    private final w<MaaCommisionFilterRequestBody> g = new w<>();
    private final w<String> h = new w<>();
    private final w<Boolean> i = new w<>(false);
    private final w<String> j = new w<>();
    private final w<String> k = new w<>();
    private final w<String> l = new w<>();
    private final w<Boolean> m = new w<>();
    private final w<Boolean> n = new w<>();
    private final w<Boolean> o = new w<>();
    private final w<String> p = new w<>();
    private final w<Double> q = new w<>();
    private final w<Integer> r = new w<>();
    private final w<Integer> s = new w<>(0);
    private boolean u = true;
    private final w<Integer> x = new w<>(0);
    private final w<Integer> y = new w<>(8);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ae$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaCommisionViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final w<ArrayList<MaaCommision>> b() {
        return this.e;
    }

    public final w<ArrayList<MaaCommision>> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.h;
    }

    public final w<Boolean> f() {
        return this.i;
    }

    public final w<String> g() {
        return this.j;
    }

    public final w<String> h() {
        return this.k;
    }

    public final w<String> i() {
        return this.l;
    }

    public final w<Boolean> j() {
        return this.m;
    }

    public final w<Boolean> k() {
        return this.n;
    }

    public final w<Boolean> l() {
        return this.o;
    }

    public final w<String> m() {
        return this.p;
    }

    public final w<Double> n() {
        return this.q;
    }

    public final w<Integer> o() {
        return this.r;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getU() {
        return this.u;
    }

    public final w<Integer> q() {
        return this.x;
    }

    public final w<Integer> r() {
        return this.y;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getV() {
        return this.v;
    }

    public final boolean t() {
        Boolean boolA = this.i.a();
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

    public final void v() {
        String strA = this.j.a();
        if (!(strA == null || strA.length() == 0)) {
            String strA2 = this.k.a();
            if (!(strA2 == null || strA2.length() == 0)) {
                x();
                return;
            }
        }
        w();
    }

    public final void w() {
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
        HashMap map2 = new HashMap();
        map2.put("id", maaUserA.getAgentStaffId());
        MaaAgentApi maaAgentApi = this.f12103a;
        if (maaAgentApi == null) {
            j.b("commisionApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(map2, this.t, 10, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        j.a((Object) bVarA, "commision\n              …GetCommisionFailed(it) })");
        io.b.b.a aVar = this.f12105d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ae$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCommisionDetailResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaCommisionDetailResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaCommisionDetailResponseBody maaCommisionDetailResponseBody) {
            MaaCommisionViewModel maaCommisionViewModel = MaaCommisionViewModel.this;
            j.a((Object) maaCommisionDetailResponseBody, "it");
            maaCommisionViewModel.a(maaCommisionDetailResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ae$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCommisionViewModel maaCommisionViewModel = MaaCommisionViewModel.this;
            j.a((Object) th, "it");
            maaCommisionViewModel.a(th);
        }
    }

    public final void a(MaaCommisionDetailResponseBody maaCommisionDetailResponseBody) {
        j.c(maaCommisionDetailResponseBody, "detailResponse");
        if (j.a((Object) maaCommisionDetailResponseBody.getInfo(), (Object) "OK")) {
            this.i.b(false);
            ArrayList<MaaCommision> arrayList = new ArrayList<>();
            if (this.u) {
                ArrayList<MaaRentPlaceCommision> orderRentPlace = maaCommisionDetailResponseBody.getContent().getOrderRentPlace();
                if (!(orderRentPlace == null || orderRentPlace.isEmpty())) {
                    ArrayList<MaaRentPlaceCommision> orderRentPlace2 = maaCommisionDetailResponseBody.getContent().getOrderRentPlace();
                    if (orderRentPlace2 == null) {
                        j.a();
                    }
                    double value = ((MaaRentPlaceCommision) kotlin.collections.j.d((List) orderRentPlace2)).getValue();
                    ArrayList<MaaRentPlaceCommision> orderRentPlace3 = maaCommisionDetailResponseBody.getContent().getOrderRentPlace();
                    if (orderRentPlace3 == null) {
                        j.a();
                    }
                    arrayList = kotlin.collections.j.d(new MaaCommision(value, "RENT_PLACE_COMMISSION", BuildConfig.FLAVOR, null, ((MaaRentPlaceCommision) kotlin.collections.j.d((List) orderRentPlace3)).getRentMonth(), BuildConfig.FLAVOR));
                }
            }
            ArrayList<MaaCommision> order = maaCommisionDetailResponseBody.getContent().getOrder();
            if (!(order == null || order.isEmpty())) {
                ArrayList<MaaCommision> order2 = maaCommisionDetailResponseBody.getContent().getOrder();
                if (order2 == null) {
                    j.a();
                }
                arrayList.addAll(order2);
            }
            ArrayList<MaaCommision> order3 = maaCommisionDetailResponseBody.getContent().getOrder();
            if (order3 != null && order3.size() == 10) {
                int i = this.t;
                this.v = i == this.w;
                this.t = i + 1;
                this.s.b(0);
            } else {
                w<Integer> wVar = this.s;
                ArrayList<MaaCommision> order4 = maaCommisionDetailResponseBody.getContent().getOrder();
                wVar.b(order4 != null ? Integer.valueOf(order4.size()) : null);
                int i2 = this.t;
                this.v = i2 == this.w;
                this.w = i2;
            }
            if (this.u) {
                this.u = false;
                this.e.b(arrayList);
            } else {
                this.f.b(arrayList);
            }
            this.p.b(StringUtils.f16651a.d(String.valueOf((int) maaCommisionDetailResponseBody.getContent().getTotalComission())));
            this.q.b(Double.valueOf(maaCommisionDetailResponseBody.getContent().getTotal()));
            this.r.b(Integer.valueOf(maaCommisionDetailResponseBody.getContent().getTotalParcel()));
            a(0, 8);
            return;
        }
        this.h.b(maaCommisionDetailResponseBody.getInfo());
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void x() {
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
        w<MaaCommisionFilterRequestBody> wVar = this.g;
        String agentStaffId = maaUserA.getAgentStaffId();
        String strA = this.j.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "filterStart.value!!");
        String str = strA;
        String strA2 = this.k.a();
        if (strA2 == null) {
            j.a();
        }
        j.a((Object) strA2, "filterEnd.value!!");
        String str2 = strA2;
        Boolean boolA2 = this.m.a();
        if (boolA2 == null) {
            j.a();
        }
        j.a((Object) boolA2, "filterDropoff.value!!");
        boolean zBooleanValue = boolA2.booleanValue();
        Boolean boolA3 = this.n.a();
        if (boolA3 == null) {
            j.a();
        }
        j.a((Object) boolA3, "filterPickup.value!!");
        boolean zBooleanValue2 = boolA3.booleanValue();
        Boolean boolA4 = this.o.a();
        if (boolA4 == null) {
            j.a();
        }
        j.a((Object) boolA4, "filterDelivery.value!!");
        wVar.b(new MaaCommisionFilterRequestBody(agentStaffId, str, str2, zBooleanValue, zBooleanValue2, boolA4.booleanValue()));
        MaaTaskApi maaTaskApi = this.f12104b;
        if (maaTaskApi == null) {
            j.b("maaTaskApi");
        }
        MaaCommisionFilterRequestBody maaCommisionFilterRequestBodyA = this.g.a();
        if (maaCommisionFilterRequestBodyA == null) {
            j.a();
        }
        j.a((Object) maaCommisionFilterRequestBodyA, "commisionFilter.value!!");
        io.b.b.b bVarA = maaTaskApi.a(maaCommisionFilterRequestBodyA, this.t, 10, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "commision\n              …sionFilteredFailed(it) })");
        io.b.b.a aVar = this.f12105d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ae$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCommisionDetailResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaCommisionDetailResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaCommisionDetailResponseBody maaCommisionDetailResponseBody) {
            MaaCommisionViewModel maaCommisionViewModel = MaaCommisionViewModel.this;
            j.a((Object) maaCommisionDetailResponseBody, "it");
            maaCommisionViewModel.b(maaCommisionDetailResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ae$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCommisionViewModel maaCommisionViewModel = MaaCommisionViewModel.this;
            j.a((Object) th, "it");
            maaCommisionViewModel.b(th);
        }
    }

    public final void b(MaaCommisionDetailResponseBody maaCommisionDetailResponseBody) {
        j.c(maaCommisionDetailResponseBody, "detailResponse");
        if (j.a((Object) maaCommisionDetailResponseBody.getInfo(), (Object) "OK")) {
            this.i.b(false);
            ArrayList<MaaCommision> arrayList = new ArrayList<>();
            if (this.u) {
                ArrayList<MaaRentPlaceCommision> orderRentPlace = maaCommisionDetailResponseBody.getContent().getOrderRentPlace();
                if (!(orderRentPlace == null || orderRentPlace.isEmpty())) {
                    ArrayList<MaaRentPlaceCommision> orderRentPlace2 = maaCommisionDetailResponseBody.getContent().getOrderRentPlace();
                    if (orderRentPlace2 == null) {
                        j.a();
                    }
                    for (MaaRentPlaceCommision maaRentPlaceCommision : orderRentPlace2) {
                        arrayList.add(new MaaCommision(maaRentPlaceCommision.getValue(), "RENT_PLACE_COMMISSION", BuildConfig.FLAVOR, null, maaRentPlaceCommision.getRentMonth(), BuildConfig.FLAVOR));
                    }
                }
            }
            ArrayList<MaaCommision> order = maaCommisionDetailResponseBody.getContent().getOrder();
            if (!(order == null || order.isEmpty())) {
                ArrayList<MaaCommision> order2 = maaCommisionDetailResponseBody.getContent().getOrder();
                if (order2 == null) {
                    j.a();
                }
                arrayList.addAll(order2);
            }
            ArrayList<MaaCommision> order3 = maaCommisionDetailResponseBody.getContent().getOrder();
            if (order3 != null && order3.size() == 10) {
                int i = this.t;
                this.v = i == this.w;
                this.t = i + 1;
                this.s.b(0);
            } else {
                w<Integer> wVar = this.s;
                ArrayList<MaaCommision> order4 = maaCommisionDetailResponseBody.getContent().getOrder();
                wVar.b(order4 != null ? Integer.valueOf(order4.size()) : null);
                int i2 = this.t;
                this.v = i2 == this.w;
                this.w = i2;
            }
            if (this.u) {
                this.u = false;
                this.e.b(arrayList);
            } else {
                this.f.b(arrayList);
            }
            this.p.b(StringUtils.f16651a.d(String.valueOf((int) maaCommisionDetailResponseBody.getContent().getTotalComission())));
            this.q.b(Double.valueOf(maaCommisionDetailResponseBody.getContent().getTotal()));
            this.r.b(Integer.valueOf(maaCommisionDetailResponseBody.getContent().getTotalParcel()));
            a(0, 8);
            a(8, 0);
            return;
        }
        this.h.b(maaCommisionDetailResponseBody.getInfo());
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.h;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void a(int i, int i2) {
        this.x.b(Integer.valueOf(i));
        this.y.b(Integer.valueOf(i2));
    }

    public final void y() {
        this.t = 0;
        this.w = 0;
        this.i.b(false);
        this.u = true;
        this.v = false;
        v();
    }

    public final void z() {
        this.l.b(BuildConfig.FLAVOR);
        this.j.b(BuildConfig.FLAVOR);
        this.k.b(BuildConfig.FLAVOR);
    }
}

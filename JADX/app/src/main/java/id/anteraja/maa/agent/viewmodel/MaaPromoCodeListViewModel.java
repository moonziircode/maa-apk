package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaPromoCode;
import id.anteraja.maa.agent.model.MaaPromoCodeResponseBody;
import id.anteraja.maa.agent.model.MaaPromoCodeUi;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.request.MaaRedeemPromoRequestBody;
import id.anteraja.maa.agent.model.request.TaskDetail;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoResponseBody;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bq, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u0004J\u0006\u0010B\u001a\u00020\u0016J\u0006\u0010C\u001a\u00020\u0016J\u0006\u00102\u001a\u00020?J\u000e\u0010D\u001a\u00020?2\u0006\u0010E\u001a\u00020FJ\u000e\u0010G\u001a\u00020?2\u0006\u0010H\u001a\u00020IJ\u0010\u0010J\u001a\u00020?2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010K\u001a\u00020?2\u0006\u0010H\u001a\u00020LH\u0002J\u000e\u0010M\u001a\u00020?2\u0006\u0010N\u001a\u00020FJ\u000e\u0010O\u001a\u00020?2\u0006\u0010H\u001a\u00020IJ\u001c\u00106\u001a\u00020?2\u0006\u0010A\u001a\u00020\u00042\f\u0010P\u001a\b\u0012\u0004\u0012\u00020!0 J\u000e\u0010Q\u001a\u00020?2\u0006\u0010R\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020?J\u001c\u0010\u0007\u001a\u00020?2\u0006\u0010A\u001a\u00020\u00042\f\u0010P\u001a\b\u0012\u0004\u0012\u00020!0 J\u000e\u0010S\u001a\u00020?2\u0006\u0010T\u001a\u00020\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\rR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\rR\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R'\u0010.\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002000/j\b\u0012\u0004\u0012\u000200`10\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\rR'\u00103\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002040/j\b\u0012\u0004\u0012\u000204`10\n¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\rR\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002070\n¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\rR\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010;\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0010\"\u0004\b=\u0010\u0012¨\u0006U"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "activePromo", BuildConfig.FLAVOR, "getActivePromo", "()Ljava/lang/String;", "setActivePromo", "(Ljava/lang/String;)V", "clearShow", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getClearShow", "()Landroidx/lifecycle/MutableLiveData;", "currentPage", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "errMsg", "getErrMsg", "isFirst", BuildConfig.FLAVOR, "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "mTask", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "getMTask", "()Ljava/util/List;", "setMTask", "(Ljava/util/List;)V", "noDataFound", "getNoDataFound", "paymentApi", "Lid/anteraja/maa/agent/network/MaaPaymentApi;", "getPaymentApi", "()Lid/anteraja/maa/agent/network/MaaPaymentApi;", "setPaymentApi", "(Lid/anteraja/maa/agent/network/MaaPaymentApi;)V", "promoCodeList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "Lkotlin/collections/ArrayList;", "getPromoCodeList", "promoCodeListUi", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "getPromoCodeListUi", "redeemPromo", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "getRedeemPromo", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tempPage", "getTempPage", "setTempPage", "clearMsg", BuildConfig.FLAVOR, "clearPromo", "code", "getIsLoading", "getIsUpdate", "onGetListFailed", "e", BuildConfig.FLAVOR, "onGetListSuccess", "response", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "onRedeemPromoFailed", "onRedeemPromoSuccess", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "onSearchPromoFailed", "throwable", "onSearchPromoSuccess", "tasks", "searchPromo", "promo", "showClearBtn", "visibility", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPromoCodeListViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaPaymentApi f12277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.b.b.a f12278b;
    private String k;
    private List<MaaTask> l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<ArrayList<MaaPromoCode>> f12279c = new w<>(new ArrayList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<ArrayList<MaaPromoCodeUi>> f12280d = new w<>(new ArrayList());
    private final w<Boolean> e = new w<>(false);
    private final w<Integer> f = new w<>(0);
    private boolean g = true;
    private final w<Integer> h = new w<>(8);
    private final w<Integer> i = new w<>(8);
    private final w<String> j = new w<>();
    private final w<MaaRedeemPromoDetail> m = new w<>();

    public final w<ArrayList<MaaPromoCode>> b() {
        return this.f12279c;
    }

    public final w<ArrayList<MaaPromoCodeUi>> c() {
        return this.f12280d;
    }

    public final w<Integer> e() {
        return this.h;
    }

    public final w<Integer> f() {
        return this.i;
    }

    public final w<String> g() {
        return this.j;
    }

    public final w<MaaRedeemPromoDetail> h() {
        return this.m;
    }

    public final boolean i() {
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    public final void a(String str, List<MaaTask> list) {
        j.c(str, "code");
        j.c(list, "tasks");
        this.k = str;
        this.l = list;
    }

    public final void j() {
        this.j.b((String) null);
    }

    public final void k() {
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.e.b(true);
        HashMap map = new HashMap();
        MaaPaymentApi maaPaymentApi = this.f12277a;
        if (maaPaymentApi == null) {
            j.b("paymentApi");
        }
        io.b.b.b bVarA = maaPaymentApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "order\n                .o… { onGetListFailed(it) })");
        io.b.b.a aVar = this.f12278b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bq$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaPromoCodeResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModel = MaaPromoCodeListViewModel.this;
            j.a((Object) maaPromoCodeResponseBody, "it");
            maaPromoCodeListViewModel.a(maaPromoCodeResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bq$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModel = MaaPromoCodeListViewModel.this;
            j.a((Object) th, "it");
            maaPromoCodeListViewModel.a(th);
        }
    }

    public final void a(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
        j.c(maaPromoCodeResponseBody, "response");
        if (j.a((Object) maaPromoCodeResponseBody.getInfo(), (Object) "OK")) {
            this.i.b(8);
            ArrayList<MaaPromoCode> arrayListA = this.f12279c.a();
            if (arrayListA != null) {
                arrayListA.clear();
            }
            ArrayList<MaaPromoCode> arrayListA2 = this.f12279c.a();
            if (arrayListA2 == null) {
                j.a();
            }
            arrayListA2.addAll(maaPromoCodeResponseBody.getContent());
            w<ArrayList<MaaPromoCode>> wVar = this.f12279c;
            wVar.b(wVar.a());
        }
        this.e.b(false);
        String str = this.k;
        if (!(str == null || n.a((CharSequence) str))) {
            String str2 = this.k;
            if (str2 == null) {
                j.a();
            }
            List<MaaTask> list = this.l;
            if (list == null) {
                j.a();
            }
            b(str2, list);
            return;
        }
        l();
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.j.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            w<String> wVar = this.j;
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            wVar.b(strA);
        }
        this.i.b(0);
        this.e.b(false);
    }

    public final void b(String str, List<MaaTask> list) {
        j.c(str, "code");
        j.c(list, "tasks");
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.e.b(true);
        HashMap map = new HashMap();
        List<MaaTask> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            String taskCode = ((MaaTask) it.next()).getTaskCode();
            if (taskCode == null) {
                taskCode = BuildConfig.FLAVOR;
            }
            arrayList.add(new TaskDetail(taskCode, null, null, null));
        }
        MaaRedeemPromoRequestBody maaRedeemPromoRequestBody = new MaaRedeemPromoRequestBody(str, arrayList);
        MaaPaymentApi maaPaymentApi = this.f12277a;
        if (maaPaymentApi == null) {
            j.b("paymentApi");
        }
        io.b.b.b bVarA = maaPaymentApi.a(maaRedeemPromoRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        j.a((Object) bVarA, "order\n                .o…nRedeemPromoFailed(it) })");
        io.b.b.a aVar = this.f12278b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bq$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaRedeemPromoResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaRedeemPromoResponseBody maaRedeemPromoResponseBody) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModel = MaaPromoCodeListViewModel.this;
            j.a((Object) maaRedeemPromoResponseBody, "it");
            maaPromoCodeListViewModel.a(maaRedeemPromoResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bq$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModel = MaaPromoCodeListViewModel.this;
            j.a((Object) th, "it");
            maaPromoCodeListViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaRedeemPromoResponseBody maaRedeemPromoResponseBody) {
        if (j.a((Object) maaRedeemPromoResponseBody.getInfo(), (Object) "OK") && maaRedeemPromoResponseBody.getContent().getTotalPromo() > 0) {
            this.m.b(maaRedeemPromoResponseBody.getContent());
            this.k = (String) null;
            this.l = (List) null;
            l();
        }
        this.e.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.Throwable r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getMessage()
            r1 = 0
            if (r0 == 0) goto L2b
            java.lang.String r0 = r6.getMessage()
            if (r0 != 0) goto L10
            kotlin.jvm.internal.j.a()
        L10:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r2 = "400"
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 2
            r4 = 0
            boolean r0 = kotlin.text.n.c(r0, r2, r1, r3, r4)
            if (r0 == 0) goto L2b
            androidx.lifecycle.w<java.lang.String> r6 = r5.j
            java.lang.String r0 = "Promo tidak tersedia"
            r6.b(r0)
            androidx.lifecycle.w<id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail> r6 = r5.m
            r6.b(r4)
            goto L4a
        L2b:
            java.lang.String r0 = id.anteraja.maa.common.utils.n.a(r6)
            androidx.lifecycle.w<java.lang.String> r2 = r5.j
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            if (r3 == 0) goto L3f
            int r3 = r3.length()
            if (r3 != 0) goto L3d
            goto L3f
        L3d:
            r3 = 0
            goto L40
        L3f:
            r3 = 1
        L40:
            if (r3 != 0) goto L43
            goto L47
        L43:
            java.lang.String r0 = r6.getMessage()
        L47:
            r2.b(r0)
        L4a:
            androidx.lifecycle.w<java.lang.Boolean> r6 = r5.e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r6.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaPromoCodeListViewModel.c(java.lang.Throwable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[Catch: Exception -> 0x00e6, TryCatch #0 {Exception -> 0x00e6, blocks: (B:5:0x000d, B:7:0x0018, B:8:0x002b, B:10:0x0031, B:14:0x0046, B:16:0x0059, B:18:0x005f, B:19:0x0073, B:23:0x0085, B:25:0x0095, B:26:0x009d, B:28:0x00a3, B:30:0x00ab, B:31:0x00ae, B:33:0x00be, B:37:0x00c9, B:38:0x00cc, B:39:0x00d6, B:41:0x00e0, B:22:0x007e), top: B:47:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaPromoCodeListViewModel.l():void");
    }

    public final void a(String str) {
        j.c(str, "code");
        Pair pair = new Pair(null, null);
        ArrayList<MaaPromoCodeUi> arrayListA = this.f12280d.a();
        if (arrayListA != null) {
            int i = 0;
            for (Object obj : arrayListA) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.j.b();
                }
                MaaPromoCodeUi maaPromoCodeUi = (MaaPromoCodeUi) obj;
                maaPromoCodeUi.setActive(j.a((Object) maaPromoCodeUi.getCode(), (Object) str) ? false : maaPromoCodeUi.getIsActive());
                if (j.a((Object) maaPromoCodeUi.getCode(), (Object) str)) {
                    pair = new Pair(Integer.valueOf(i), maaPromoCodeUi);
                }
                i = i2;
            }
        }
        try {
            Integer num = (Integer) pair.a();
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList<MaaPromoCodeUi> arrayListA2 = this.f12280d.a();
                if (arrayListA2 != null) {
                    arrayListA2.remove(iIntValue);
                }
                ArrayList arrayListA3 = this.f12280d.a();
                if (arrayListA3 != null) {
                    Object objB = pair.b();
                    if (objB == null) {
                        j.a();
                    }
                    arrayListA3.add(0, objB);
                }
                w<ArrayList<MaaPromoCodeUi>> wVar = this.f12280d;
                wVar.b(wVar.a());
            }
        } catch (Exception e2) {
            d.a.a.a(BuildConfig.FLAVOR).c(e2.getMessage(), new Object[0]);
        }
        this.m.b((MaaRedeemPromoDetail) null);
    }

    public final void c(String str) {
        j.c(str, "promo");
        HashMap map = new HashMap();
        MaaPaymentApi maaPaymentApi = this.f12277a;
        if (maaPaymentApi == null) {
            j.b("paymentApi");
        }
        io.b.b.b bVarA = maaPaymentApi.a(str, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        j.a((Object) bVarA, "request\n            .obs…nSearchPromoFailed(it) })");
        io.b.b.a aVar = this.f12278b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bq$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<MaaPromoCodeResponseBody> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModel = MaaPromoCodeListViewModel.this;
            j.a((Object) maaPromoCodeResponseBody, "it");
            maaPromoCodeListViewModel.b(maaPromoCodeResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bq$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModel = MaaPromoCodeListViewModel.this;
            j.a((Object) th, "it");
            maaPromoCodeListViewModel.b(th);
        }
    }

    public final void b(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
        j.c(maaPromoCodeResponseBody, "response");
        if (j.a((Object) maaPromoCodeResponseBody.getInfo(), (Object) "OK")) {
            this.f12279c.b(maaPromoCodeResponseBody.getContent());
        }
    }

    public final void b(Throwable th) {
        j.c(th, "throwable");
        d.a.a.a("onGetListFailed").a(th.getMessage(), new Object[0]);
    }

    public final void a(int i) {
        this.h.b(Integer.valueOf(i));
    }
}

package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaPromoCode;
import id.anteraja.maa.agent.model.MaaPromoCodeResponseBody;
import id.anteraja.maa.agent.model.MaaPromoCodeUi;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.model.SenderRecipientPayment;
import id.anteraja.maa.agent.model.request.MaaPaymentRequestBody;
import id.anteraja.maa.agent.model.request.MaaRedeemPromoRequestBody;
import id.anteraja.maa.agent.model.request.TaskDetail;
import id.anteraja.maa.agent.model.response.MaaPaymentResponseBody;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoResponseBody;
import id.anteraja.maa.agent.model.response.PaymentResp;
import id.anteraja.maa.agent.model.response.PaymentTaskDetailData;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import kotlin.v;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.dm, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0005J\u0006\u0010*\u001a\u00020=J\u000e\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020BJ\u000e\u0010C\u001a\u00020=2\u0006\u0010D\u001a\u00020EJ\u0010\u0010F\u001a\u00020=2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010G\u001a\u00020=2\u0006\u0010D\u001a\u00020HH\u0002J\u0010\u0010I\u001a\u00020=2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010J\u001a\u00020=2\u0006\u0010D\u001a\u00020KH\u0002J\u000e\u00100\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0005J)\u0010L\u001a\u00020=2\b\u0010M\u001a\u0004\u0018\u00010\u001b2\b\u0010N\u001a\u0004\u0018\u00010\u00052\b\u0010O\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010PJ\u0006\u0010Q\u001a\u00020=J\u000e\u0010R\u001a\u00020=2\u0006\u0010S\u001a\u00020$J\u0006\u0010T\u001a\u00020=J\u000e\u0010U\u001a\u00020=2\u0006\u0010\u0013\u001a\u000208J\u0006\u0010V\u001a\u00020=R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R'\u0010&\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(0'j\b\u0012\u0004\u0012\u00020(`)0\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R'\u0010+\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020,0'j\b\u0012\u0004\u0012\u00020,`)0\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R'\u0010.\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020,0'j\b\u0012\u0004\u0012\u00020,`)0\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002010\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0007R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007¨\u0006W"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/TasklistPaymentViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "errMsg", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrMsg", "()Landroidx/lifecycle/MutableLiveData;", "grandTotal", BuildConfig.FLAVOR, "getGrandTotal", "()D", "setGrandTotal", "(D)V", "isPaymentSuccess", BuildConfig.FLAVOR, "isProgressRunning", "isRedeemRunning", "isRedeemSuccess", "mTask", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "getMTask", "()Ljava/util/List;", "setMTask", "(Ljava/util/List;)V", "noDataFound", BuildConfig.FLAVOR, "getNoDataFound", "paymentApi", "Lid/anteraja/maa/agent/network/MaaPaymentApi;", "getPaymentApi", "()Lid/anteraja/maa/agent/network/MaaPaymentApi;", "setPaymentApi", "(Lid/anteraja/maa/agent/network/MaaPaymentApi;)V", "paymentType", "Lid/anteraja/maa/agent/model/PaymentMethod;", "getPaymentType", "promoCodeList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "Lkotlin/collections/ArrayList;", "getPromoCodeList", "promoCodeListUi", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "getPromoCodeListUi", "promoListUi", "getPromoListUi", "redeemPromo", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "getRedeemPromo", "selectedPromo", "getSelectedPromo", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "task", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;", "getTask", "urlQris", "getUrlQris", "clearMsg", BuildConfig.FLAVOR, "clearPromo", "code", "onGetListFailed", "e", BuildConfig.FLAVOR, "onGetListSuccess", "response", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "onRedeemPromoFailed", "onRedeemPromoSuccess", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "onRequestPaymentFailed", "onRequestPaymentSuccess", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "requestPayment", "cashReceived", "operatorName", "ovoNumber", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "setActivePromo", "setPayment", "payment", "setSelectedPromo", "setTask", "setTotalBill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TasklistPaymentViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaPaymentApi f12515a;
    private double l;
    private final io.b.b.a q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<PaymentTaskDetailData> f12516b = new w<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<PaymentMethod> f12517c = new w<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<ArrayList<MaaPromoCodeUi>> f12518d = new w<>(new ArrayList());
    private final w<ArrayList<MaaPromoCodeUi>> e = new w<>(null);
    private final w<MaaRedeemPromoDetail> f = new w<>();
    private final w<Boolean> g = new w<>(null);
    private final w<MaaRedeemPromoDetail> h = new w<>();
    private final w<Boolean> i = new w<>(null);
    private final w<Boolean> j = new w<>(null);
    private final w<String> k = new w<>();
    private final w<Boolean> m = new w<>(false);
    private final w<Integer> n = new w<>(8);
    private final w<ArrayList<MaaPromoCode>> o = new w<>(new ArrayList());
    private final w<String> p = new w<>();

    public final w<PaymentTaskDetailData> b() {
        return this.f12516b;
    }

    public final w<PaymentMethod> c() {
        return this.f12517c;
    }

    public final w<ArrayList<MaaPromoCodeUi>> e() {
        return this.e;
    }

    public final w<MaaRedeemPromoDetail> f() {
        return this.f;
    }

    public final w<Boolean> g() {
        return this.g;
    }

    public final w<MaaRedeemPromoDetail> h() {
        return this.h;
    }

    public final w<Boolean> i() {
        return this.i;
    }

    public final w<Boolean> j() {
        return this.j;
    }

    public final w<String> k() {
        return this.k;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final double getL() {
        return this.l;
    }

    public final w<Boolean> m() {
        return this.m;
    }

    public final w<String> n() {
        return this.p;
    }

    public final void o() {
        this.p.b((String) null);
    }

    public final void a(PaymentTaskDetailData paymentTaskDetailData) {
        j.c(paymentTaskDetailData, "mTask");
        this.f12516b.b(paymentTaskDetailData);
    }

    public final void a(PaymentMethod paymentMethod) {
        j.c(paymentMethod, "payment");
        this.f12517c.b(paymentMethod);
    }

    public final void p() {
        Double deliveryPrice;
        PaymentTaskDetailData paymentTaskDetailDataA = this.f12516b.a();
        double dDoubleValue = (paymentTaskDetailDataA == null || (deliveryPrice = paymentTaskDetailDataA.getDeliveryPrice()) == null) ? 0.0d : deliveryPrice.doubleValue();
        MaaRedeemPromoDetail maaRedeemPromoDetailA = this.f.a();
        this.l = dDoubleValue - (maaRedeemPromoDetailA != null ? maaRedeemPromoDetailA.getTotalPromo() : 0.0d);
    }

    public final void q() {
        this.f.b(this.h.a());
        p();
    }

    public final void a(String str) {
        j.c(str, "code");
        Pair pair = new Pair(null, null);
        ArrayList<MaaPromoCodeUi> arrayListA = this.e.a();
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
                ArrayList<MaaPromoCodeUi> arrayListA2 = this.e.a();
                if (arrayListA2 != null) {
                    arrayListA2.remove(iIntValue);
                }
                ArrayList arrayListA3 = this.e.a();
                if (arrayListA3 != null) {
                    Object objB = pair.b();
                    if (objB == null) {
                        j.a();
                    }
                    arrayListA3.add(0, objB);
                }
                w<ArrayList<MaaPromoCodeUi>> wVar = this.e;
                wVar.b(wVar.a());
            }
        } catch (Exception e2) {
            d.a.a.a(BuildConfig.FLAVOR).c(e2.getMessage(), new Object[0]);
        }
        this.f.b((MaaRedeemPromoDetail) null);
        this.h.b((MaaRedeemPromoDetail) null);
        p();
    }

    public final void r() {
        if (j.a((Object) this.m.a(), (Object) false) || this.m.a() == null) {
            this.m.b(true);
            HashMap map = new HashMap();
            MaaPaymentApi maaPaymentApi = this.f12515a;
            if (maaPaymentApi == null) {
                j.b("paymentApi");
            }
            io.b.b.b bVarA = maaPaymentApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            j.a((Object) bVarA, "order\n                .o… { onGetListFailed(it) })");
            io.b.b.a aVar = this.q;
            if (aVar != null) {
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dm$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaPromoCodeResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
            TasklistPaymentViewModel tasklistPaymentViewModel = TasklistPaymentViewModel.this;
            j.a((Object) maaPromoCodeResponseBody, "it");
            tasklistPaymentViewModel.a(maaPromoCodeResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dm$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistPaymentViewModel tasklistPaymentViewModel = TasklistPaymentViewModel.this;
            j.a((Object) th, "it");
            tasklistPaymentViewModel.a(th);
        }
    }

    public final void a(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
        j.c(maaPromoCodeResponseBody, "response");
        if (j.a((Object) maaPromoCodeResponseBody.getInfo(), (Object) "OK") && (!maaPromoCodeResponseBody.getContent().isEmpty())) {
            ArrayList arrayList = new ArrayList();
            String str = null;
            Pair pair = new Pair(null, null);
            ArrayList<MaaPromoCode> content = maaPromoCodeResponseBody.getContent();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) content, 10));
            int i = 0;
            for (Object obj : content) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.j.b();
                }
                MaaPromoCode maaPromoCode = (MaaPromoCode) obj;
                String title = maaPromoCode.getTitle();
                String description = maaPromoCode.getDescription();
                String code = maaPromoCode.getCode();
                String validTo = maaPromoCode.getValidTo();
                MaaRedeemPromoDetail maaRedeemPromoDetailA = this.f.a();
                arrayList.add(new MaaPromoCodeUi(title, description, code, validTo, Boolean.valueOf(j.a((Object) (maaRedeemPromoDetailA != null ? maaRedeemPromoDetailA.getPromoCode() : str), (Object) maaPromoCode.getCode()))));
                Integer numValueOf = Integer.valueOf(i);
                String title2 = maaPromoCode.getTitle();
                String description2 = maaPromoCode.getDescription();
                String code2 = maaPromoCode.getCode();
                String validTo2 = maaPromoCode.getValidTo();
                MaaRedeemPromoDetail maaRedeemPromoDetailA2 = this.f.a();
                Pair pair2 = new Pair(numValueOf, new MaaPromoCodeUi(title2, description2, code2, validTo2, Boolean.valueOf(j.a((Object) (maaRedeemPromoDetailA2 != null ? maaRedeemPromoDetailA2.getPromoCode() : null), (Object) maaPromoCode.getCode()))));
                arrayList2.add(v.f17480a);
                pair = pair2;
                i = i2;
                str = null;
            }
            MaaRedeemPromoDetail maaRedeemPromoDetailA3 = this.f.a();
            String promoCode = maaRedeemPromoDetailA3 != null ? maaRedeemPromoDetailA3.getPromoCode() : null;
            if (!(promoCode == null || n.a((CharSequence) promoCode))) {
                try {
                    Integer num = (Integer) pair.a();
                    if (num != null) {
                        arrayList.remove(num.intValue());
                        Object objB = pair.b();
                        if (objB == null) {
                            j.a();
                        }
                        arrayList.add(0, objB);
                    }
                } catch (Exception e2) {
                    d.a.a.a(BuildConfig.FLAVOR).c(e2.getMessage(), new Object[0]);
                }
            }
            this.e.b((ArrayList<MaaPromoCodeUi>) arrayList);
        }
        this.m.b(false);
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
                    this.p.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            w<String> wVar = this.p;
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            wVar.b(strA);
        }
        this.m.b(false);
    }

    public final void c(String str) {
        String taskCode;
        j.c(str, "code");
        if (j.a((Object) this.j.a(), (Object) false) || this.j.a() == null) {
            this.j.b(true);
            HashMap map = new HashMap();
            TaskDetail[] taskDetailArr = new TaskDetail[1];
            PaymentTaskDetailData paymentTaskDetailDataA = this.f12516b.a();
            if (paymentTaskDetailDataA == null || (taskCode = paymentTaskDetailDataA.getTaskCode()) == null) {
                taskCode = BuildConfig.FLAVOR;
            }
            taskDetailArr[0] = new TaskDetail(taskCode, null, null, null);
            MaaRedeemPromoRequestBody maaRedeemPromoRequestBody = new MaaRedeemPromoRequestBody(str, kotlin.collections.j.d(taskDetailArr));
            MaaPaymentApi maaPaymentApi = this.f12515a;
            if (maaPaymentApi == null) {
                j.b("paymentApi");
            }
            io.b.b.b bVarA = maaPaymentApi.a(maaRedeemPromoRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
            j.a((Object) bVarA, "order\n                .o…nRedeemPromoFailed(it) })");
            io.b.b.a aVar = this.q;
            if (aVar != null) {
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dm$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaRedeemPromoResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaRedeemPromoResponseBody maaRedeemPromoResponseBody) {
            TasklistPaymentViewModel tasklistPaymentViewModel = TasklistPaymentViewModel.this;
            j.a((Object) maaRedeemPromoResponseBody, "it");
            tasklistPaymentViewModel.a(maaRedeemPromoResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dm$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistPaymentViewModel tasklistPaymentViewModel = TasklistPaymentViewModel.this;
            j.a((Object) th, "it");
            tasklistPaymentViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaRedeemPromoResponseBody maaRedeemPromoResponseBody) {
        if (j.a((Object) maaRedeemPromoResponseBody.getInfo(), (Object) "OK") && maaRedeemPromoResponseBody.getContent() != null) {
            this.h.b(maaRedeemPromoResponseBody.getContent());
            this.i.b(true);
            p();
            Pair pair = new Pair(null, null);
            ArrayList<MaaPromoCodeUi> arrayListA = this.e.a();
            if (arrayListA != null) {
                int i = 0;
                for (Object obj : arrayListA) {
                    int i2 = i + 1;
                    if (i < 0) {
                        kotlin.collections.j.b();
                    }
                    MaaPromoCodeUi maaPromoCodeUi = (MaaPromoCodeUi) obj;
                    maaPromoCodeUi.setActive(Boolean.valueOf(j.a((Object) maaPromoCodeUi.getCode(), (Object) maaRedeemPromoResponseBody.getContent().getPromoCode())));
                    if (j.a((Object) maaPromoCodeUi.getCode(), (Object) maaRedeemPromoResponseBody.getContent().getPromoCode())) {
                        pair = new Pair(Integer.valueOf(i), maaPromoCodeUi);
                    }
                    i = i2;
                }
            }
            try {
                Integer num = (Integer) pair.a();
                if (num != null) {
                    int iIntValue = num.intValue();
                    ArrayList<MaaPromoCodeUi> arrayListA2 = this.e.a();
                    if (arrayListA2 != null) {
                        arrayListA2.remove(iIntValue);
                    }
                    ArrayList arrayListA3 = this.e.a();
                    if (arrayListA3 != null) {
                        Object objB = pair.b();
                        if (objB == null) {
                            j.a();
                        }
                        arrayListA3.add(0, objB);
                    }
                    w<ArrayList<MaaPromoCodeUi>> wVar = this.e;
                    wVar.b(wVar.a());
                }
            } catch (Exception e2) {
                d.a.a.a(BuildConfig.FLAVOR).c(e2.getMessage(), new Object[0]);
            }
        }
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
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
                this.p.b(((CommonResponse) objA).getInfo());
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            String strA = id.anteraja.maa.common.utils.n.a(th);
            w<String> wVar = this.p;
            String str = strA;
            if (str == null || str.length() == 0) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.j.b(false);
    }

    public final void a(Integer num, String str, String str2) {
        String taskCode;
        String phone;
        if (j.a((Object) this.m.a(), (Object) false) || this.m.a() == null) {
            this.m.b(true);
            TaskDetail[] taskDetailArr = new TaskDetail[1];
            PaymentTaskDetailData paymentTaskDetailDataA = this.f12516b.a();
            if (paymentTaskDetailDataA == null || (taskCode = paymentTaskDetailDataA.getTaskCode()) == null) {
                taskCode = BuildConfig.FLAVOR;
            }
            taskDetailArr[0] = new TaskDetail(taskCode, null, null, null);
            ArrayList arrayListD = kotlin.collections.j.d(taskDetailArr);
            String paymentCode = (String) null;
            PaymentMethod paymentMethodA = this.f12517c.a();
            if (paymentMethodA != null) {
                if (n.a(paymentMethodA.getPaymentCode(), "001", true)) {
                    paymentCode = paymentMethodA.getPaymentCode();
                    phone = str2;
                } else {
                    paymentCode = paymentMethodA.getPaymentCode();
                    PaymentTaskDetailData paymentTaskDetailDataA2 = this.f12516b.a();
                    SenderRecipientPayment shipperInfo = paymentTaskDetailDataA2 != null ? paymentTaskDetailDataA2.getShipperInfo() : null;
                    if (shipperInfo == null) {
                        j.a();
                    }
                    phone = shipperInfo.getPhone();
                }
            } else {
                PaymentTaskDetailData paymentTaskDetailDataA3 = this.f12516b.a();
                SenderRecipientPayment shipperInfo2 = paymentTaskDetailDataA3 != null ? paymentTaskDetailDataA3.getShipperInfo() : null;
                if (shipperInfo2 == null) {
                    j.a();
                }
                phone = shipperInfo2.getPhone();
            }
            String str3 = paymentCode;
            String str4 = phone;
            MaaRedeemPromoDetail maaRedeemPromoDetailA = this.f.a();
            MaaPaymentRequestBody maaPaymentRequestBody = new MaaPaymentRequestBody(maaRedeemPromoDetailA != null ? maaRedeemPromoDetailA.getPromoCode() : null, arrayListD, num, str, str3, str4);
            HashMap map = new HashMap();
            MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
            String agentStaffId = maaUserA != null ? maaUserA.getAgentStaffId() : null;
            if (agentStaffId != null) {
                MaaPaymentApi maaPaymentApi = this.f12515a;
                if (maaPaymentApi == null) {
                    j.b("paymentApi");
                }
                io.b.b.b bVarA = maaPaymentApi.a(agentStaffId, maaPaymentRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
                j.a((Object) bVarA, "order\n                  …questPaymentFailed(it) })");
                io.b.b.a aVar = this.q;
                if (aVar != null) {
                    aVar.a(bVarA);
                }
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dm$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<MaaPaymentResponseBody> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(MaaPaymentResponseBody maaPaymentResponseBody) {
            TasklistPaymentViewModel tasklistPaymentViewModel = TasklistPaymentViewModel.this;
            j.a((Object) maaPaymentResponseBody, "it");
            tasklistPaymentViewModel.a(maaPaymentResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dm$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TasklistPaymentViewModel tasklistPaymentViewModel = TasklistPaymentViewModel.this;
            j.a((Object) th, "it");
            tasklistPaymentViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaPaymentResponseBody maaPaymentResponseBody) {
        String paymentUrl;
        if (j.a((Object) maaPaymentResponseBody.getInfo(), (Object) "OK") || maaPaymentResponseBody.getStatus() == 200) {
            PaymentResp content = maaPaymentResponseBody.getContent();
            if (content != null && (paymentUrl = content.getPaymentUrl()) != null) {
                this.k.b(paymentUrl);
            }
            this.g.b(true);
            this.f.b((MaaRedeemPromoDetail) null);
            this.m.b(false);
            return;
        }
        this.p.b(maaPaymentResponseBody.getInfo());
        this.m.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) MaaPaymentResponseBody.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.response.MaaPaymentResponseBody");
                }
                this.p.b(((MaaPaymentResponseBody) objA).getInfo());
            } catch (Exception e2) {
                e2.printStackTrace();
                w<String> wVar = this.p;
                if (strA == null) {
                    strA = th.getMessage();
                }
                wVar.b(strA);
            }
        } else {
            w<String> wVar2 = this.p;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar2.b(strA);
        }
        this.m.b(false);
    }
}

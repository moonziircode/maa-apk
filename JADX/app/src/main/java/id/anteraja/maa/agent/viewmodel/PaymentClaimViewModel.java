package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.ExtInfo;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaPromoCode;
import id.anteraja.maa.agent.model.MaaPromoCodeResponseBody;
import id.anteraja.maa.agent.model.MaaPromoCodeUi;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.model.RemarksData;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.model.request.MaaPaymentRequestBody;
import id.anteraja.maa.agent.model.request.MaaRedeemPromoRequestBody;
import id.anteraja.maa.agent.model.request.TaskDetail;
import id.anteraja.maa.agent.model.response.MaaCreateTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaPaymentMethods;
import id.anteraja.maa.agent.model.response.MaaPaymentMethodsResponseBody;
import id.anteraja.maa.agent.model.response.MaaPaymentResponseBody;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoResponseBody;
import id.anteraja.maa.agent.model.response.MaaSakuajaBalanceResponseBody;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.model.response.PaymentResp;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020CJ\u000e\u0010T\u001a\u00020O2\u0006\u0010U\u001a\u00020\u0005J.\u0010V\u001a\u00020O2\u0006\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020CJ\u0006\u0010W\u001a\u00020OJ\u0006\u0010X\u001a\u00020OJ\u000e\u0010Y\u001a\u00020O2\u0006\u0010Z\u001a\u00020[J\u000e\u0010\\\u001a\u00020O2\u0006\u0010]\u001a\u00020^J\u000e\u0010_\u001a\u00020O2\u0006\u0010Z\u001a\u00020[J.\u0010`\u001a\u00020O2\u0006\u0010]\u001a\u00020a2\u0006\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001cJ\u000e\u0010b\u001a\u00020O2\u0006\u0010Z\u001a\u00020[J\u000e\u0010c\u001a\u00020O2\u0006\u0010]\u001a\u00020dJ\u0010\u0010e\u001a\u00020O2\u0006\u0010Z\u001a\u00020[H\u0002J\u0010\u0010f\u001a\u00020O2\u0006\u0010g\u001a\u00020hH\u0002J\u0010\u0010i\u001a\u00020O2\u0006\u0010Z\u001a\u00020[H\u0002J\u0010\u0010j\u001a\u00020O2\u0006\u0010]\u001a\u00020kH\u0002J\u0010\u0010l\u001a\u00020O2\u0006\u0010Z\u001a\u00020[H\u0002J\u0010\u0010m\u001a\u00020O2\u0006\u0010]\u001a\u00020nH\u0002J\u000e\u00109\u001a\u00020O2\u0006\u0010U\u001a\u00020\u0005J)\u0010o\u001a\u00020O2\b\u0010p\u001a\u0004\u0018\u00010=2\b\u0010q\u001a\u0004\u0018\u00010\u00052\b\u0010r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010sJ\u0006\u0010t\u001a\u00020OJ\u000e\u0010u\u001a\u00020O2\u0006\u0010v\u001a\u000200J\u0006\u0010w\u001a\u00020OJ\u000e\u0010x\u001a\u00020O2\u0006\u0010y\u001a\u00020CJ\u0006\u0010z\u001a\u00020OR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0007R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001d\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002000\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R+\u00104\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000206\u0018\u000105j\n\u0012\u0004\u0012\u000206\u0018\u0001`70\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020:0\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0007R\"\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010HR\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0007R\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006{"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "activePayment", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getActivePayment", "()Landroidx/lifecycle/MutableLiveData;", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "agentStaffId", "disposable", "Lio/reactivex/disposables/Disposable;", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errMsg", "getErrMsg", "failPaymentMsg", "getFailPaymentMsg", "grandTotal", BuildConfig.FLAVOR, "getGrandTotal", "()D", "setGrandTotal", "(D)V", "isEditRunning", BuildConfig.FLAVOR, "isEditSuccess", "isPaymentSuccess", "isProgressRunning", "isRedeemRunning", "isRedeemSuccess", "paymentApi", "Lid/anteraja/maa/agent/network/MaaPaymentApi;", "getPaymentApi", "()Lid/anteraja/maa/agent/network/MaaPaymentApi;", "setPaymentApi", "(Lid/anteraja/maa/agent/network/MaaPaymentApi;)V", "paymentList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/PaymentMethod;", "getPaymentList", "paymentType", "getPaymentType", "promoListUi", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "Lkotlin/collections/ArrayList;", "getPromoListUi", "redeemPromo", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "getRedeemPromo", "saldoSakuAja", BuildConfig.FLAVOR, "selectedPromo", "getSelectedPromo", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "task", "Lid/anteraja/maa/agent/model/MaaTask;", "getTask", "updatePrice", "getUpdatePrice", "setUpdatePrice", "(Landroidx/lifecycle/MutableLiveData;)V", "urlQris", "getUrlQris", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "checkRates", BuildConfig.FLAVOR, "weight", "width", "height", "length", "clearPromo", "code", "editAcaTask", "getPromoCodeList", "getSakuBalanceAndPaymentMethods", "onCheckRatesFailed", "e", BuildConfig.FLAVOR, "onCheckRatesSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "onEditFailed", "onEditSuccess", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "onGetListFailed", "onGetListSuccess", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "onGetPaymentMethodFailed", "onGetPaymentMethodSuccess", "responseBody", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "onRedeemPromoFailed", "onRedeemPromoSuccess", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "onRequestPaymentFailed", "onRequestPaymentSuccess", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "requestPayment", "cashReceived", "operatorName", "ovoNumber", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "resetPromoScreen", "setPayment", "payment", "setSelectedPromo", "setTask", "mTask", "setTotalBill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentClaimViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaPaymentApi f12424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaAgentApi f12425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaDropoffApi f12426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f12427d;
    private io.b.b.b e;
    private int p;
    private double q;
    private final String z;
    private final LiveData<MaaUser> f = MaaUserRepository.f16690a.a().a();
    private final w<MaaTask> g = new w<>();
    private final w<ArrayList<MaaPromoCodeUi>> h = new w<>(null);
    private final w<String> i = new w<>(null);
    private final w<MaaRedeemPromoDetail> j = new w<>();
    private final w<MaaRedeemPromoDetail> k = new w<>();
    private final w<String> l = new w<>();
    private final w<List<PaymentMethod>> m = new w<>(new ArrayList());
    private final w<String> n = new w<>();
    private final w<String> o = new w<>(null);
    private w<Double> r = new w<>(null);
    private final w<Boolean> s = new w<>(null);
    private final w<Boolean> t = new w<>(null);
    private final w<Boolean> u = new w<>(null);
    private final w<Boolean> v = new w<>(null);
    private final w<Boolean> w = new w<>(null);
    private final w<Boolean> x = new w<>(null);
    private final w<PaymentMethod> y = new w<>();

    public PaymentClaimViewModel() {
        String agentStaffId;
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        this.z = (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) ? BuildConfig.FLAVOR : agentStaffId;
    }

    public final w<MaaTask> b() {
        return this.g;
    }

    public final w<ArrayList<MaaPromoCodeUi>> c() {
        return this.h;
    }

    public final w<String> e() {
        return this.i;
    }

    public final w<MaaRedeemPromoDetail> f() {
        return this.j;
    }

    public final w<MaaRedeemPromoDetail> g() {
        return this.k;
    }

    public final w<List<PaymentMethod>> h() {
        return this.m;
    }

    public final w<String> i() {
        return this.n;
    }

    public final w<String> j() {
        return this.o;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final double getQ() {
        return this.q;
    }

    public final w<Double> l() {
        return this.r;
    }

    public final w<Boolean> m() {
        return this.s;
    }

    public final w<Boolean> n() {
        return this.t;
    }

    public final w<Boolean> o() {
        return this.u;
    }

    public final w<Boolean> p() {
        return this.v;
    }

    public final w<Boolean> q() {
        return this.w;
    }

    public final w<Boolean> r() {
        return this.x;
    }

    public final w<PaymentMethod> s() {
        return this.y;
    }

    public final void t() {
        this.j.b(this.k.a());
        v();
    }

    public final void u() {
        if (this.j.a() != null || this.k.a() == null) {
            return;
        }
        ArrayList<MaaPromoCodeUi> arrayListA = this.h.a();
        if (arrayListA != null) {
            int i2 = 0;
            for (Object obj : arrayListA) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.j.b();
                }
                ((MaaPromoCodeUi) obj).setActive(false);
                i2 = i3;
            }
        }
        this.k.b((MaaRedeemPromoDetail) null);
        w<ArrayList<MaaPromoCodeUi>> wVar = this.h;
        wVar.b(wVar.a());
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "code");
        new Pair(null, null);
        ArrayList<MaaPromoCodeUi> arrayListA = this.h.a();
        if (arrayListA != null) {
            int i2 = 0;
            for (Object obj : arrayListA) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.j.b();
                }
                MaaPromoCodeUi maaPromoCodeUi = (MaaPromoCodeUi) obj;
                maaPromoCodeUi.setActive(kotlin.jvm.internal.j.a((Object) maaPromoCodeUi.getCode(), (Object) str) ? false : maaPromoCodeUi.getIsActive());
                if (kotlin.jvm.internal.j.a((Object) maaPromoCodeUi.getCode(), (Object) str)) {
                    new Pair(Integer.valueOf(i2), maaPromoCodeUi);
                }
                i2 = i3;
            }
        }
        w<ArrayList<MaaPromoCodeUi>> wVar = this.h;
        wVar.b(wVar.a());
        this.j.b((MaaRedeemPromoDetail) null);
        this.k.b((MaaRedeemPromoDetail) null);
        v();
    }

    public final void a(MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "mTask");
        this.g.b(maaTask);
    }

    public final void a(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.j.c(paymentMethod, "payment");
        this.y.b(paymentMethod);
    }

    public final void v() {
        MaaTask maaTaskA = this.g.a();
        double deliveryPrice = maaTaskA != null ? maaTaskA.getDeliveryPrice() : 0.0d;
        MaaRedeemPromoDetail maaRedeemPromoDetailA = this.j.a();
        this.q = deliveryPrice - (maaRedeemPromoDetailA != null ? maaRedeemPromoDetailA.getTotalPromo() : 0.0d);
    }

    public final void w() {
        if (kotlin.jvm.internal.j.a((Object) this.u.a(), (Object) false) || this.u.a() == null) {
            this.u.b(true);
            HashMap map = new HashMap();
            MaaPaymentApi maaPaymentApi = this.f12424a;
            if (maaPaymentApi == null) {
                kotlin.jvm.internal.j.b("paymentApi");
            }
            io.b.b.b bVarA = maaPaymentApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
            kotlin.jvm.internal.j.a((Object) bVarA, "order\n                .o… { onGetListFailed(it) })");
            io.b.b.a aVar = this.f12427d;
            if (aVar != null) {
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<MaaPromoCodeResponseBody> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaPromoCodeResponseBody, "it");
            paymentClaimViewModel.a(maaPromoCodeResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            paymentClaimViewModel.a(th);
        }
    }

    public final void a(MaaPromoCodeResponseBody maaPromoCodeResponseBody) {
        kotlin.jvm.internal.j.c(maaPromoCodeResponseBody, "response");
        if (kotlin.jvm.internal.j.a((Object) maaPromoCodeResponseBody.getInfo(), (Object) "OK") && (!maaPromoCodeResponseBody.getContent().isEmpty())) {
            ArrayList<MaaPromoCode> content = maaPromoCodeResponseBody.getContent();
            ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) content, 10));
            for (MaaPromoCode maaPromoCode : content) {
                String title = maaPromoCode.getTitle();
                String description = maaPromoCode.getDescription();
                String code = maaPromoCode.getCode();
                String validTo = maaPromoCode.getValidTo();
                MaaRedeemPromoDetail maaRedeemPromoDetailA = this.j.a();
                arrayList.add(new MaaPromoCodeUi(title, description, code, validTo, Boolean.valueOf(kotlin.jvm.internal.j.a((Object) (maaRedeemPromoDetailA != null ? maaRedeemPromoDetailA.getPromoCode() : null), (Object) maaPromoCode.getCode()))));
            }
            w<ArrayList<MaaPromoCodeUi>> wVar = this.h;
            List listB = kotlin.collections.j.b((Collection) arrayList);
            if (listB == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.MaaPromoCodeUi> /* = java.util.ArrayList<id.anteraja.maa.agent.model.MaaPromoCodeUi> */");
            }
            wVar.b((ArrayList<MaaPromoCodeUi>) listB);
        }
        this.u.b(false);
    }

    public final void a(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.i.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            w<String> wVar = this.i;
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            wVar.b(strA);
        }
        this.u.b(false);
    }

    public final void x() {
        String agentStaffId;
        if (kotlin.jvm.internal.j.a((Object) this.u.a(), (Object) false) || this.u.a() == null) {
            this.u.b(true);
            HashMap map = new HashMap();
            MaaUser maaUserA = this.f.a();
            if (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) {
                agentStaffId = BuildConfig.FLAVOR;
            }
            MaaAgentApi maaAgentApi = this.f12425b;
            if (maaAgentApi == null) {
                kotlin.jvm.internal.j.b("agentApi");
            }
            HashMap map2 = map;
            io.b.g<MaaSakuajaBalanceResponseBody> gVarD = maaAgentApi.d(agentStaffId, map2);
            MaaPaymentApi maaPaymentApi = this.f12424a;
            if (maaPaymentApi == null) {
                kotlin.jvm.internal.j.b("paymentApi");
            }
            io.b.b.b bVarA = gVarD.b(new g()).a(new h()).a(new i(maaPaymentApi.b(map2))).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new j(), new k());
            io.b.b.a aVar = this.f12427d;
            if (aVar != null) {
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "response", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<MaaSakuajaBalanceResponseBody> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(MaaSakuajaBalanceResponseBody maaSakuajaBalanceResponseBody) {
            if (kotlin.jvm.internal.j.a((Object) maaSakuajaBalanceResponseBody.getInfo(), (Object) "OK")) {
                PaymentClaimViewModel.this.p = maaSakuajaBalanceResponseBody.getContent().getBalance();
            } else {
                PaymentClaimViewModel.this.e().b("Gagal mendapatkan info saldo SakuAja");
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<Throwable> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            String strA = id.anteraja.maa.common.utils.n.a(th);
            w<String> wVarE = PaymentClaimViewModel.this.e();
            String str = strA;
            if (str == null || str.length() == 0) {
                strA = th.getMessage();
            }
            wVarE.b(strA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "it", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "apply"}, k = 3, mv = {1, 1, 15})
    static final class i<T, R> implements io.b.d.e<T, io.b.h<? extends R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.b.g f12439a;

        i(io.b.g gVar) {
            this.f12439a = gVar;
        }

        @Override // io.b.d.e
        public final io.b.g<MaaPaymentMethodsResponseBody> a(MaaSakuajaBalanceResponseBody maaSakuajaBalanceResponseBody) {
            kotlin.jvm.internal.j.c(maaSakuajaBalanceResponseBody, "it");
            return this.f12439a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<MaaPaymentMethodsResponseBody> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(MaaPaymentMethodsResponseBody maaPaymentMethodsResponseBody) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaPaymentMethodsResponseBody, "it");
            paymentClaimViewModel.a(maaPaymentMethodsResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements io.b.d.d<Throwable> {
        k() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            paymentClaimViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaPaymentMethodsResponseBody maaPaymentMethodsResponseBody) {
        List<PaymentMethod> listA;
        if (kotlin.jvm.internal.j.a((Object) maaPaymentMethodsResponseBody.getInfo(), (Object) "OK")) {
            w<List<PaymentMethod>> wVar = this.m;
            MaaPaymentMethods content = maaPaymentMethodsResponseBody.getContent();
            wVar.b(content != null ? content.getPaymentMethodList() : null);
            List<PaymentMethod> listA2 = this.m.a();
            if (listA2 != null) {
                int i2 = 0;
                for (Object obj : listA2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.j.b();
                    }
                    if (kotlin.jvm.internal.j.a((Object) ((PaymentMethod) obj).getPaymentCode(), (Object) "004") && (listA = this.m.a()) != null) {
                        kotlin.jvm.internal.j.a((Object) listA, "data");
                        List<PaymentMethod> list = listA;
                        ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list, 10));
                        for (PaymentMethod paymentMethod : list) {
                            arrayList.add(paymentMethod.copy((511 & 1) != 0 ? paymentMethod.paymentMethod : null, (511 & 2) != 0 ? paymentMethod.paymentCode : null, (511 & 4) != 0 ? paymentMethod.pmGroup : null, (511 & 8) != 0 ? paymentMethod.pmSort : null, (511 & 16) != 0 ? paymentMethod.pmPathImage : null, (511 & 32) != 0 ? paymentMethod.requiredPhone : null, (511 & 64) != 0 ? paymentMethod.editablePhone : false, (511 & 128) != 0 ? paymentMethod.saldo : 0, (511 & 256) != 0 ? paymentMethod.transLimit : 0L));
                        }
                        ArrayList arrayList2 = arrayList;
                        ((PaymentMethod) arrayList2.get(i2)).setSaldo(this.p);
                        this.m.b(arrayList2);
                    }
                    i2 = i3;
                }
            }
        }
        this.u.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.lang.Throwable r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getMessage()
            r1 = 0
            if (r0 == 0) goto L26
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
            if (r0 == 0) goto L26
            androidx.lifecycle.w<java.lang.String> r6 = r5.i
            java.lang.String r0 = "List Payment Method gagal dimuat"
            r6.b(r0)
            goto L45
        L26:
            java.lang.String r0 = id.anteraja.maa.common.utils.n.a(r6)
            androidx.lifecycle.w<java.lang.String> r2 = r5.i
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            if (r3 == 0) goto L3a
            int r3 = r3.length()
            if (r3 != 0) goto L38
            goto L3a
        L38:
            r3 = 0
            goto L3b
        L3a:
            r3 = 1
        L3b:
            if (r3 != 0) goto L3e
            goto L42
        L3e:
            java.lang.String r0 = r6.getMessage()
        L42:
            r2.b(r0)
        L45:
            androidx.lifecycle.w<java.lang.Boolean> r6 = r5.u
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r6.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.PaymentClaimViewModel.d(java.lang.Throwable):void");
    }

    public final void a(Integer num, String str, String str2) {
        String taskCode;
        String phone;
        if (kotlin.jvm.internal.j.a((Object) this.u.a(), (Object) false)) {
            this.u.b(true);
            TaskDetail[] taskDetailArr = new TaskDetail[1];
            MaaTask maaTaskA = this.g.a();
            if (maaTaskA == null || (taskCode = maaTaskA.getTaskCode()) == null) {
                taskCode = BuildConfig.FLAVOR;
            }
            taskDetailArr[0] = new TaskDetail(taskCode, null, null, null);
            ArrayList arrayListD = kotlin.collections.j.d(taskDetailArr);
            String paymentCode = (String) null;
            PaymentMethod paymentMethodA = this.y.a();
            if (paymentMethodA != null) {
                if (kotlin.text.n.a(paymentMethodA.getPaymentCode(), "001", true)) {
                    paymentCode = paymentMethodA.getPaymentCode();
                    phone = str2;
                } else {
                    paymentCode = paymentMethodA.getPaymentCode();
                    MaaTask maaTaskA2 = this.g.a();
                    SenderRecipient shipperInfo = maaTaskA2 != null ? maaTaskA2.getShipperInfo() : null;
                    if (shipperInfo == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    phone = shipperInfo.getPhone();
                }
            } else {
                MaaTask maaTaskA3 = this.g.a();
                SenderRecipient shipperInfo2 = maaTaskA3 != null ? maaTaskA3.getShipperInfo() : null;
                if (shipperInfo2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                phone = shipperInfo2.getPhone();
            }
            String str3 = paymentCode;
            String str4 = phone;
            MaaRedeemPromoDetail maaRedeemPromoDetailA = this.j.a();
            MaaPaymentRequestBody maaPaymentRequestBody = new MaaPaymentRequestBody(maaRedeemPromoDetailA != null ? maaRedeemPromoDetailA.getPromoCode() : null, arrayListD, num, str, str3, str4);
            HashMap map = new HashMap();
            MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
            String agentStaffId = maaUserA != null ? maaUserA.getAgentStaffId() : null;
            if (agentStaffId != null) {
                MaaPaymentApi maaPaymentApi = this.f12424a;
                if (maaPaymentApi == null) {
                    kotlin.jvm.internal.j.b("paymentApi");
                }
                io.b.b.b bVarA = maaPaymentApi.a(agentStaffId, maaPaymentRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new n(), new o());
                kotlin.jvm.internal.j.a((Object) bVarA, "order\n                  …questPaymentFailed(it) })");
                io.b.b.a aVar = this.f12427d;
                if (aVar != null) {
                    aVar.a(bVarA);
                }
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements io.b.d.d<MaaPaymentResponseBody> {
        n() {
        }

        @Override // io.b.d.d
        public final void a(MaaPaymentResponseBody maaPaymentResponseBody) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaPaymentResponseBody, "it");
            paymentClaimViewModel.a(maaPaymentResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements io.b.d.d<Throwable> {
        o() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            paymentClaimViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaPaymentResponseBody maaPaymentResponseBody) {
        String paymentUrl;
        if (kotlin.jvm.internal.j.a((Object) maaPaymentResponseBody.getInfo(), (Object) "OK") || maaPaymentResponseBody.getStatus() == 200) {
            PaymentResp content = maaPaymentResponseBody.getContent();
            if (content != null && (paymentUrl = content.getPaymentUrl()) != null) {
                this.n.b(paymentUrl);
            } else {
                this.i.b("Qris URL is empty");
            }
            this.s.b(true);
            this.j.b((MaaRedeemPromoDetail) null);
            this.u.b(false);
            return;
        }
        this.o.b(maaPaymentResponseBody.getInfo());
        this.u.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) MaaPaymentResponseBody.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.response.MaaPaymentResponseBody");
                }
                this.o.b(((MaaPaymentResponseBody) objA).getInfo());
            } catch (Exception e2) {
                e2.printStackTrace();
                this.i.b(strA != null ? strA : th.getMessage());
            }
        } else {
            this.i.b(strA != null ? strA : th.getMessage());
        }
        w<String> wVar = this.i;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.u.b(false);
    }

    public final void c(String str) {
        String taskCode;
        kotlin.jvm.internal.j.c(str, "code");
        if (kotlin.jvm.internal.j.a((Object) this.v.a(), (Object) false) || this.v.a() == null) {
            this.v.b(true);
            HashMap map = new HashMap();
            TaskDetail[] taskDetailArr = new TaskDetail[1];
            MaaTask maaTaskA = this.g.a();
            if (maaTaskA == null || (taskCode = maaTaskA.getTaskCode()) == null) {
                taskCode = BuildConfig.FLAVOR;
            }
            taskDetailArr[0] = new TaskDetail(taskCode, null, null, null);
            MaaRedeemPromoRequestBody maaRedeemPromoRequestBody = new MaaRedeemPromoRequestBody(str, kotlin.collections.j.d(taskDetailArr));
            MaaPaymentApi maaPaymentApi = this.f12424a;
            if (maaPaymentApi == null) {
                kotlin.jvm.internal.j.b("paymentApi");
            }
            io.b.b.b bVarA = maaPaymentApi.a(maaRedeemPromoRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new l(), new m());
            kotlin.jvm.internal.j.a((Object) bVarA, "order\n                .o…nRedeemPromoFailed(it) })");
            io.b.b.a aVar = this.f12427d;
            if (aVar != null) {
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements io.b.d.d<MaaRedeemPromoResponseBody> {
        l() {
        }

        @Override // io.b.d.d
        public final void a(MaaRedeemPromoResponseBody maaRedeemPromoResponseBody) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaRedeemPromoResponseBody, "it");
            paymentClaimViewModel.a(maaRedeemPromoResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements io.b.d.d<Throwable> {
        m() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            paymentClaimViewModel.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaRedeemPromoResponseBody maaRedeemPromoResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaRedeemPromoResponseBody.getInfo(), (Object) "OK") && maaRedeemPromoResponseBody.getContent() != null) {
            this.k.b(maaRedeemPromoResponseBody.getContent());
            this.w.b(true);
            v();
            Pair pair = new Pair(null, null);
            ArrayList<MaaPromoCodeUi> arrayListA = this.h.a();
            if (arrayListA != null) {
                int i2 = 0;
                for (Object obj : arrayListA) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.j.b();
                    }
                    MaaPromoCodeUi maaPromoCodeUi = (MaaPromoCodeUi) obj;
                    maaPromoCodeUi.setActive(Boolean.valueOf(kotlin.jvm.internal.j.a((Object) maaPromoCodeUi.getCode(), (Object) maaRedeemPromoResponseBody.getContent().getPromoCode())));
                    if (kotlin.jvm.internal.j.a((Object) maaPromoCodeUi.getCode(), (Object) maaRedeemPromoResponseBody.getContent().getPromoCode())) {
                        pair = new Pair(Integer.valueOf(i2), maaPromoCodeUi);
                    }
                    i2 = i3;
                }
            }
            try {
                Integer num = (Integer) pair.a();
                if (num != null) {
                    int iIntValue = num.intValue();
                    ArrayList<MaaPromoCodeUi> arrayListA2 = this.h.a();
                    if (arrayListA2 != null) {
                        arrayListA2.remove(iIntValue);
                    }
                    ArrayList arrayListA3 = this.h.a();
                    if (arrayListA3 != null) {
                        Object objB = pair.b();
                        if (objB == null) {
                            kotlin.jvm.internal.j.a();
                        }
                        arrayListA3.add(0, objB);
                    }
                    w<ArrayList<MaaPromoCodeUi>> wVar = this.h;
                    wVar.b(wVar.a());
                }
            } catch (Exception e2) {
                d.a.a.a(BuildConfig.FLAVOR).c(e2.getMessage(), new Object[0]);
            }
        }
        this.v.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                this.i.b(((CommonResponse) objA).getInfo());
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            String strA = id.anteraja.maa.common.utils.n.a(th);
            w<String> wVar = this.i;
            String str = strA;
            if (str == null || str.length() == 0) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.v.b(false);
    }

    public final void a(double d2, double d3, double d4, double d5, MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "task");
        if (kotlin.jvm.internal.j.a((Object) this.u.a(), (Object) false) || this.u.a() == null) {
            this.u.b(true);
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12426c;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("dropoffApi");
            }
            io.b.b.b bVarA = maaDropoffApi.a(maaTask.getShipperInfo().getDistrictCode(), maaTask.getRecipientInfo().getDistrictCode(), String.valueOf(d2), maaTask.getProductCode(), String.valueOf(maaTask.getTaskCode()), Double.valueOf(d3), Double.valueOf(d4), Double.valueOf(d5), null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
            this.e = bVarA;
            io.b.b.a aVar = this.f12427d;
            if (aVar != null) {
                if (bVarA == null) {
                    kotlin.jvm.internal.j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaTariffResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            paymentClaimViewModel.a(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            paymentClaimViewModel.b(th);
        }
    }

    public final void a(MaaTariffResponseBody maaTariffResponseBody) {
        kotlin.jvm.internal.j.c(maaTariffResponseBody, "response");
        if (maaTariffResponseBody.getStatus() == 0) {
            this.u.b(false);
            if (!maaTariffResponseBody.getContent().isEmpty()) {
                this.r.b(Double.valueOf(((MaaTariff) kotlin.collections.j.d((List) maaTariffResponseBody.getContent())).getDeliveryPrice()));
            } else {
                this.i.b(maaTariffResponseBody.getInfo());
            }
        }
    }

    public final void b(Throwable th) {
        String info;
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    w<String> wVar = this.i;
                    if (commonResponse.getInfo().length() > 46) {
                        StringBuilder sb = new StringBuilder();
                        String info2 = commonResponse.getInfo();
                        if (info2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = info2.substring(0, 46);
                        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("…");
                        info = sb.toString();
                    } else {
                        info = commonResponse.getInfo();
                    }
                    wVar.b(info);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else if (strA == null) {
            th.getMessage();
        }
        this.u.b(false);
    }

    public final void b(double d2, double d3, double d4, double d5, MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "task");
        if (kotlin.jvm.internal.j.a((Object) this.x.a(), (Object) false) || this.x.a() == null) {
            boolean z = true;
            this.x.b(true);
            HashMap map = new HashMap();
            MaaDropoffItem maaDropoffItem = new MaaDropoffItem(((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemName(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemDesc(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemCategory(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getDeclaredValue(), d2, Double.valueOf(d3), Double.valueOf(d4), Double.valueOf(d5), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getFragile());
            String productCode = maaTask.getProductCode();
            Double dA = this.r.a();
            if (dA == null) {
                dA = Double.valueOf(maaTask.getDeliveryPrice());
            }
            MaaCreateTaskRequestBody maaCreateTaskRequestBody = new MaaCreateTaskRequestBody(productCode, dA.doubleValue(), d2, this.z, maaTask.getShipperInfo(), maaTask.getRecipientInfo(), kotlin.collections.j.d(maaDropoffItem), null, null, null, null, null, null, null, null, 32640, null);
            String taskCode = maaTask.getTaskCode();
            if (taskCode != null && !kotlin.text.n.a((CharSequence) taskCode)) {
                z = false;
            }
            if (!z) {
                MaaDropoffApi maaDropoffApi = this.f12426c;
                if (maaDropoffApi == null) {
                    kotlin.jvm.internal.j.b("dropoffApi");
                }
                String taskCode2 = maaTask.getTaskCode();
                if (taskCode2 == null) {
                    taskCode2 = BuildConfig.FLAVOR;
                }
                io.b.g<MaaCreateTaskResponseBody> gVarB = maaDropoffApi.b(taskCode2, maaCreateTaskRequestBody, map);
                d.a.a.a(">>>EditAca").c("pass", new Object[0]);
                io.b.b.b bVarA = gVarB.a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(d2, d3, d4, d5), new d());
                kotlin.jvm.internal.j.a((Object) bVarA, "updateTask\n             …) }\n                    )");
                io.b.b.a aVar = this.f12427d;
                if (aVar != null) {
                    aVar.a(bVarA);
                    return;
                }
                return;
            }
            this.i.b("taskcode is null");
            this.x.b(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaCreateTaskResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f12431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ double f12432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ double f12433d;
        final /* synthetic */ double e;

        c(double d2, double d3, double d4, double d5) {
            this.f12431b = d2;
            this.f12432c = d3;
            this.f12433d = d4;
            this.e = d5;
        }

        @Override // io.b.d.d
        public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaCreateTaskResponseBody, "it");
            paymentClaimViewModel.a(maaCreateTaskResponseBody, this.f12431b, this.f12432c, this.f12433d, this.e);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ct$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentClaimViewModel paymentClaimViewModel = PaymentClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            paymentClaimViewModel.c(th);
        }
    }

    public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody, double d2, double d3, double d4, double d5) {
        int declaredValue;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        String flightNumber;
        String packing;
        String insuranceItemCategory;
        Boolean useInsurance;
        String updatedAt;
        String createdAt;
        ArrayList<MaaDropoffItem> items;
        MaaDropoffItem maaDropoffItem;
        ArrayList<MaaDropoffItem> items2;
        MaaDropoffItem maaDropoffItem2;
        ArrayList<MaaDropoffItem> items3;
        MaaDropoffItem maaDropoffItem3;
        String itemCategory;
        ArrayList<MaaDropoffItem> items4;
        MaaDropoffItem maaDropoffItem4;
        String itemDesc;
        ArrayList<MaaDropoffItem> items5;
        MaaDropoffItem maaDropoffItem5;
        String itemName;
        String agentStaffId;
        String taskStatus;
        String paymentStatus;
        String taskType;
        String productCode;
        String note;
        String productCode2;
        String waybillNo;
        String clientName;
        String clientCode;
        String orderSource;
        kotlin.jvm.internal.j.c(maaCreateTaskResponseBody, "response");
        if (maaCreateTaskResponseBody.getStatus() == 0) {
            w<MaaTask> wVar = this.g;
            MaaTask maaTaskA = wVar.a();
            String taskCode = maaTaskA != null ? maaTaskA.getTaskCode() : null;
            MaaTask maaTaskA2 = this.g.a();
            String sourceOrderNo = maaTaskA2 != null ? maaTaskA2.getSourceOrderNo() : null;
            MaaTask maaTaskA3 = this.g.a();
            String invoiceNo = maaTaskA3 != null ? maaTaskA3.getInvoiceNo() : null;
            MaaTask maaTaskA4 = this.g.a();
            String sysSource = maaTaskA4 != null ? maaTaskA4.getSysSource() : null;
            MaaTask maaTaskA5 = this.g.a();
            String str = (maaTaskA5 == null || (orderSource = maaTaskA5.getOrderSource()) == null) ? BuildConfig.FLAVOR : orderSource;
            MaaTask maaTaskA6 = this.g.a();
            String str2 = (maaTaskA6 == null || (clientCode = maaTaskA6.getClientCode()) == null) ? BuildConfig.FLAVOR : clientCode;
            MaaTask maaTaskA7 = this.g.a();
            String str3 = (maaTaskA7 == null || (clientName = maaTaskA7.getClientName()) == null) ? BuildConfig.FLAVOR : clientName;
            MaaTask maaTaskA8 = this.g.a();
            String str4 = (maaTaskA8 == null || (waybillNo = maaTaskA8.getWaybillNo()) == null) ? BuildConfig.FLAVOR : waybillNo;
            MaaTask maaTaskA9 = this.g.a();
            String str5 = (maaTaskA9 == null || (productCode2 = maaTaskA9.getProductCode()) == null) ? BuildConfig.FLAVOR : productCode2;
            Double dA = this.r.a();
            if (dA == null) {
                dA = Double.valueOf(0.0d);
            }
            double dDoubleValue = dA.doubleValue();
            MaaTask maaTaskA10 = this.g.a();
            double parcelTotalWeight = maaTaskA10 != null ? maaTaskA10.getParcelTotalWeight() : 0.0d;
            MaaTask maaTaskA11 = this.g.a();
            String str6 = (maaTaskA11 == null || (note = maaTaskA11.getNote()) == null) ? BuildConfig.FLAVOR : note;
            MaaTask maaTaskA12 = this.g.a();
            Integer remarkCode = maaTaskA12 != null ? maaTaskA12.getRemarkCode() : null;
            MaaTask maaTaskA13 = this.g.a();
            String str7 = (maaTaskA13 == null || (productCode = maaTaskA13.getProductCode()) == null) ? BuildConfig.FLAVOR : productCode;
            MaaTask maaTaskA14 = this.g.a();
            RemarksData remarkData = maaTaskA14 != null ? maaTaskA14.getRemarkData() : null;
            MaaTask maaTaskA15 = this.g.a();
            String str8 = (maaTaskA15 == null || (taskType = maaTaskA15.getTaskType()) == null) ? BuildConfig.FLAVOR : taskType;
            MaaTask maaTaskA16 = this.g.a();
            String str9 = (maaTaskA16 == null || (paymentStatus = maaTaskA16.getPaymentStatus()) == null) ? BuildConfig.FLAVOR : paymentStatus;
            MaaTask maaTaskA17 = this.g.a();
            String str10 = (maaTaskA17 == null || (taskStatus = maaTaskA17.getTaskStatus()) == null) ? BuildConfig.FLAVOR : taskStatus;
            MaaTask maaTaskA18 = this.g.a();
            String agentId = maaTaskA18 != null ? maaTaskA18.getAgentId() : null;
            MaaTask maaTaskA19 = this.g.a();
            String str11 = (maaTaskA19 == null || (agentStaffId = maaTaskA19.getAgentStaffId()) == null) ? BuildConfig.FLAVOR : agentStaffId;
            MaaTask maaTaskA20 = this.g.a();
            if (maaTaskA20 == null) {
                kotlin.jvm.internal.j.a();
            }
            SenderRecipient shipperInfo = maaTaskA20.getShipperInfo();
            MaaTask maaTaskA21 = this.g.a();
            if (maaTaskA21 == null) {
                kotlin.jvm.internal.j.a();
            }
            SenderRecipient recipientInfo = maaTaskA21.getRecipientInfo();
            MaaDropoffItem[] maaDropoffItemArr = new MaaDropoffItem[1];
            MaaTask maaTaskA22 = this.g.a();
            String str12 = (maaTaskA22 == null || (items5 = maaTaskA22.getItems()) == null || (maaDropoffItem5 = (MaaDropoffItem) kotlin.collections.j.d((List) items5)) == null || (itemName = maaDropoffItem5.getItemName()) == null) ? BuildConfig.FLAVOR : itemName;
            MaaTask maaTaskA23 = this.g.a();
            String str13 = (maaTaskA23 == null || (items4 = maaTaskA23.getItems()) == null || (maaDropoffItem4 = (MaaDropoffItem) kotlin.collections.j.d((List) items4)) == null || (itemDesc = maaDropoffItem4.getItemDesc()) == null) ? BuildConfig.FLAVOR : itemDesc;
            MaaTask maaTaskA24 = this.g.a();
            String str14 = (maaTaskA24 == null || (items3 = maaTaskA24.getItems()) == null || (maaDropoffItem3 = (MaaDropoffItem) kotlin.collections.j.d((List) items3)) == null || (itemCategory = maaDropoffItem3.getItemCategory()) == null) ? BuildConfig.FLAVOR : itemCategory;
            MaaTask maaTaskA25 = this.g.a();
            if (maaTaskA25 == null || (items2 = maaTaskA25.getItems()) == null || (maaDropoffItem2 = (MaaDropoffItem) kotlin.collections.j.d((List) items2)) == null || (declaredValue = maaDropoffItem2.getDeclaredValue()) == null) {
                declaredValue = 0;
            }
            Integer num = declaredValue;
            Double dValueOf4 = Double.valueOf(d3);
            Double dValueOf5 = Double.valueOf(d4);
            Double dValueOf6 = Double.valueOf(d5);
            MaaTask maaTaskA26 = this.g.a();
            maaDropoffItemArr[0] = new MaaDropoffItem(str12, str13, str14, num, d2, dValueOf4, dValueOf5, dValueOf6, (maaTaskA26 == null || (items = maaTaskA26.getItems()) == null || (maaDropoffItem = (MaaDropoffItem) kotlin.collections.j.d((List) items)) == null) ? false : maaDropoffItem.getFragile());
            ArrayList arrayListD = kotlin.collections.j.d(maaDropoffItemArr);
            MaaTask maaTaskA27 = this.g.a();
            String str15 = (maaTaskA27 == null || (createdAt = maaTaskA27.getCreatedAt()) == null) ? BuildConfig.FLAVOR : createdAt;
            MaaTask maaTaskA28 = this.g.a();
            String str16 = (maaTaskA28 == null || (updatedAt = maaTaskA28.getUpdatedAt()) == null) ? BuildConfig.FLAVOR : updatedAt;
            MaaTask maaTaskA29 = this.g.a();
            Boolean bool = (maaTaskA29 == null || (useInsurance = maaTaskA29.getUseInsurance()) == null) ? false : useInsurance;
            MaaTask maaTaskA30 = this.g.a();
            String str17 = (maaTaskA30 == null || (insuranceItemCategory = maaTaskA30.getInsuranceItemCategory()) == null) ? BuildConfig.FLAVOR : insuranceItemCategory;
            MaaTask maaTaskA31 = this.g.a();
            if (maaTaskA31 == null || (dValueOf = maaTaskA31.getItemValue()) == null) {
                dValueOf = Double.valueOf(0.0d);
            }
            Double d6 = dValueOf;
            MaaTask maaTaskA32 = this.g.a();
            if (maaTaskA32 == null || (dValueOf2 = maaTaskA32.getInsurancePrice()) == null) {
                dValueOf2 = Double.valueOf(0.0d);
            }
            Double d7 = dValueOf2;
            MaaTask maaTaskA33 = this.g.a();
            String str18 = (maaTaskA33 == null || (packing = maaTaskA33.getPacking()) == null) ? BuildConfig.FLAVOR : packing;
            MaaTask maaTaskA34 = this.g.a();
            if (maaTaskA34 == null || (dValueOf3 = maaTaskA34.getPackingPrice()) == null) {
                dValueOf3 = Double.valueOf(0.0d);
            }
            Double d8 = dValueOf3;
            MaaTask maaTaskA35 = this.g.a();
            String str19 = (maaTaskA35 == null || (flightNumber = maaTaskA35.getFlightNumber()) == null) ? BuildConfig.FLAVOR : flightNumber;
            MaaTask maaTaskA36 = this.g.a();
            if (maaTaskA36 == null) {
                kotlin.jvm.internal.j.a();
            }
            ExtInfo extInfo = maaTaskA36.getExtInfo();
            MaaTask maaTaskA37 = this.g.a();
            if (maaTaskA37 == null) {
                kotlin.jvm.internal.j.a();
            }
            wVar.b(new MaaTask(taskCode, sourceOrderNo, invoiceNo, sysSource, str, str2, str3, str4, str5, dDoubleValue, parcelTotalWeight, str6, remarkCode, str7, remarkData, str8, str9, str10, agentId, str11, shipperInfo, recipientInfo, arrayListD, str15, str16, bool, str17, d6, d7, str18, d8, str19, extInfo, maaTaskA37.getPayment()));
            this.r.b((Double) null);
        } else {
            this.i.b(maaCreateTaskResponseBody.getInfo());
        }
        this.x.b(false);
        this.t.b(true);
    }

    public final void c(Throwable th) {
        String info;
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    if (commonResponse.getInfo().length() > 46) {
                        StringBuilder sb = new StringBuilder();
                        String info2 = commonResponse.getInfo();
                        if (info2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = info2.substring(0, 46);
                        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("…");
                        info = sb.toString();
                    } else {
                        info = commonResponse.getInfo();
                    }
                    this.i.b(info);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            this.i.b(strA);
        }
        this.u.b(false);
    }
}

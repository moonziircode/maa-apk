package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bj, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010A\u001a\u00020]J\u0006\u0010^\u001a\u00020]J\u0006\u0010_\u001a\u00020(J\u0006\u0010`\u001a\u00020(J\u0010\u0010a\u001a\u00020]2\u0006\u0010b\u001a\u00020cH\u0002J\u0010\u0010d\u001a\u00020]2\u0006\u0010e\u001a\u00020fH\u0002J\u0010\u0010g\u001a\u00020]2\u0006\u0010b\u001a\u00020cH\u0002J\u0010\u0010h\u001a\u00020]2\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010k\u001a\u00020]2\u0006\u0010b\u001a\u00020cH\u0002J\u0010\u0010l\u001a\u00020]2\u0006\u0010e\u001a\u00020mH\u0002J\u0010\u0010n\u001a\u00020]2\u0006\u0010b\u001a\u00020cH\u0002J\u0010\u0010o\u001a\u00020]2\u0006\u0010e\u001a\u00020pH\u0002J\u0006\u0010q\u001a\u00020]J\u0006\u0010r\u001a\u00020]J\u0006\u0010s\u001a\u00020]J\u0010\u0010t\u001a\u00020]2\b\u0010u\u001a\u0004\u0018\u00010\u0005J\u000e\u0010v\u001a\u00020]2\u0006\u0010u\u001a\u00020\u0005J\u0006\u0010w\u001a\u00020]J\u0006\u0010x\u001a\u00020]J\u0006\u0010y\u001a\u00020]J\u0006\u0010z\u001a\u00020]J\u000e\u0010{\u001a\u00020]2\u0006\u0010|\u001a\u00020\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u001f\u0010#\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0012R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0012R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0012R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0012R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0012R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0012R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0012R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0012R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0012R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020(0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0012R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0012R\u001d\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000205040\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0012R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0012R\u001e\u00109\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001d\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@040\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0012R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0012R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0012R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0012R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0012R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0012R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0012R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0012R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020@0\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0012R\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0012R\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0012R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0012R\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006}"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaPaymentRevampViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "activePromoCode", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "basePrice", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "basePriceDelivery", "basePriceUi", "getBasePriceUi", "()Landroidx/lifecycle/MutableLiveData;", "btnClearVisible", BuildConfig.FLAVOR, "getBtnClearVisible", "cashEnabled", "getCashEnabled", "()Ljava/lang/String;", "cashReceived", "getCashReceived", "clrInputPromo", "getClrInputPromo", "errOperatorName", "getErrOperatorName", "errorMessage", "getErrorMessage", "etOvoNumber", "getEtOvoNumber", "grantTotal", "getGrantTotal", "grantTotalFormatted", "getGrantTotalFormatted", "isEnabledBayarSekarang", BuildConfig.FLAVOR, "isEnabledRequestPembayaranButton", "isFailed", "isFailedErrorMessage", "isGetPaymentMethodRunning", "isGetSakuAjaSaldoSuccess", "isPaymentSuccess", "isProgressRunning", "isRedeemRunning", "isSuccessRequestPayment", "isWaitingPayment", "listPaymentTask", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "getListPaymentTask", "operatorName", "getOperatorName", "paymentApi", "Lid/anteraja/maa/agent/network/MaaPaymentApi;", "getPaymentApi", "()Lid/anteraja/maa/agent/network/MaaPaymentApi;", "setPaymentApi", "(Lid/anteraja/maa/agent/network/MaaPaymentApi;)V", "paymentMethodList", "Lid/anteraja/maa/agent/model/PaymentMethod;", "getPaymentMethodList", "paymentMethodVisibility", "getPaymentMethodVisibility", "paymentType", "getPaymentType", "promoCode", "getPromoCode", "promoCodeLabel", "getPromoCodeLabel", "promoVisibility", "getPromoVisibility", "reminderVisibility", "getReminderVisibility", "saldoSakuAja", "getSaldoSakuAja", "selectedPaymentMethod", "getSelectedPaymentMethod", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "totalPromo", "getTotalPromo", "totalPromoFormatted", "getTotalPromoFormatted", "urlQris", "getUrlQris", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", BuildConfig.FLAVOR, "getSakuajaBalance", "isBizaOrder", "isPromoValid", "onGetBalanceFailed", "e", BuildConfig.FLAVOR, "onGetBalanceSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "onGetPaymentMethodFailed", "onGetPaymentMethodSuccess", "responseBody", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "onRedeemPromoFailed", "onRedeemPromoSuccess", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "onRequestPaymentFailed", "onRequestPaymentSuccess", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "populateInvoicePayment", "redeemPromo", "removePromo", "requestPayment", "type", "requestPaymentBiza", "setTotalBill", "setTotalBillPromo", "setupUIOvoPayment", "setupUiPaymentMethod", "showClearBtn", "visibility", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPaymentRevampViewModel extends MaaAgentViewModel {
    private final w<Boolean> A;
    private final w<Boolean> B;
    private final w<Boolean> C;
    private final w<String> D;
    private final w<Boolean> E;
    private final w<String> F;
    private final w<String> G;
    private final w<String> H;
    private final w<Boolean> I;
    private final w<List<PaymentMethod>> J;
    private final w<PaymentMethod> K;
    private final w<Boolean> L;
    private final w<Boolean> M;
    private final w<String> N;
    private final w<Boolean> O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaPaymentApi f12258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaAgentApi f12259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LiveData<MaaUser> f12260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12261d;
    private final w<String> e;
    private final w<Double> f;
    private final w<Double> g;
    private final w<List<MaaTask>> h;
    private final w<String> i;
    private final w<Integer> j;
    private final w<String> k;
    private final w<Integer> l;
    private final w<Double> m;
    private final w<String> n;
    private final w<Double> o;
    private final w<String> p;
    private final w<Integer> q;
    private final w<String> r;
    private final w<String> s;
    private final w<Integer> t;
    private final String u;
    private final w<Boolean> v;
    private final w<String> w;
    private final w<Boolean> x;
    private final w<Integer> y;
    private final w<Integer> z;

    public MaaPaymentRevampViewModel() {
        String cashEnabled;
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.f12260c = liveDataA;
        this.f12261d = new w<>();
        this.e = new w<>();
        Double dValueOf = Double.valueOf(0.0d);
        this.f = new w<>(dValueOf);
        this.g = new w<>(dValueOf);
        this.h = new w<>(new ArrayList());
        this.i = new w<>();
        this.j = new w<>(8);
        this.k = new w<>();
        this.l = new w<>(8);
        this.m = new w<>(dValueOf);
        this.n = new w<>();
        this.o = new w<>(dValueOf);
        this.p = new w<>();
        this.q = new w<>(8);
        this.r = new w<>();
        this.s = new w<>();
        this.t = new w<>();
        if (liveDataA.a() != null) {
            MaaUser maaUserA = liveDataA.a();
            if (maaUserA == null) {
                j.a();
            }
            cashEnabled = maaUserA.getCashEnabled();
        } else {
            cashEnabled = "false";
        }
        this.u = cashEnabled;
        this.v = new w<>(false);
        this.w = new w<>(BuildConfig.FLAVOR);
        this.x = new w<>(false);
        this.y = new w<>(0);
        this.z = new w<>(8);
        this.A = new w<>(false);
        this.B = new w<>(false);
        this.C = new w<>(false);
        this.D = new w<>();
        this.E = new w<>(false);
        this.F = new w<>();
        this.G = new w<>(null);
        this.H = new w<>(BuildConfig.FLAVOR);
        this.I = new w<>(false);
        this.J = new w<>(new ArrayList());
        this.K = new w<>(null);
        this.L = new w<>(false);
        this.M = new w<>(false);
        this.N = new w<>("0");
        this.O = new w<>(false);
    }

    public final w<String> b() {
        return this.e;
    }

    public final w<String> c() {
        return this.k;
    }

    public final w<Integer> e() {
        return this.l;
    }

    public final w<String> f() {
        return this.n;
    }

    public final w<String> g() {
        return this.p;
    }

    public final w<Integer> h() {
        return this.q;
    }

    public final w<Boolean> i() {
        return this.v;
    }

    public final w<String> j() {
        return this.w;
    }

    public final w<Boolean> k() {
        return this.x;
    }

    public final w<Integer> l() {
        return this.y;
    }

    public final w<Integer> m() {
        return this.z;
    }
}

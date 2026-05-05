package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.model.response.MaaPaymentMethods;
import id.anteraja.maa.agent.model.response.MaaPaymentMethodsResponseBody;
import id.anteraja.maa.agent.model.response.MaaSakuajaBalanceResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import io.b.g;
import io.b.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cv, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020%R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/PaymentMethodViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_errMsg", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "_isProgressRunning", BuildConfig.FLAVOR, "_paymentList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/PaymentMethod;", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "errMsg", "Landroidx/lifecycle/LiveData;", "getErrMsg", "()Landroidx/lifecycle/LiveData;", "isProgressRunning", "paymentApi", "Lid/anteraja/maa/agent/network/MaaPaymentApi;", "getPaymentApi", "()Lid/anteraja/maa/agent/network/MaaPaymentApi;", "setPaymentApi", "(Lid/anteraja/maa/agent/network/MaaPaymentApi;)V", "paymentList", "getPaymentList", "saldoSakuAja", BuildConfig.FLAVOR, "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "userRepo", "Lid/anteraja/maa/db/service/model/MaaUser;", "getSakuBalanceAndPaymentMethods", BuildConfig.FLAVOR, "onGetPaymentMethodFailed", "e", BuildConfig.FLAVOR, "onGetPaymentMethodSuccess", "responseBody", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "setInvoicePayment", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentMethodViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaPaymentApi f12446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaAgentApi f12447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.b.b.a f12448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LiveData<MaaUser> f12449d = MaaUserRepository.f16690a.a().a();
    private final w<List<PaymentMethod>> e;
    private final LiveData<List<PaymentMethod>> f;
    private final w<Boolean> g;
    private final LiveData<Boolean> h;
    private final w<String> i;
    private final LiveData<String> j;
    private int k;

    public PaymentMethodViewModel() {
        w<List<PaymentMethod>> wVar = new w<>();
        this.e = wVar;
        this.f = wVar;
        w<Boolean> wVar2 = new w<>(false);
        this.g = wVar2;
        this.h = wVar2;
        w<String> wVar3 = new w<>();
        this.i = wVar3;
        this.j = wVar3;
    }

    public final LiveData<List<PaymentMethod>> b() {
        return this.f;
    }

    public final LiveData<Boolean> c() {
        return this.h;
    }

    public final LiveData<String> e() {
        return this.j;
    }

    public final void f() {
        this.e.b(j.d(new PaymentMethod("Invoice", "000", "INVOICE", "0", "http://35.198.223.219:8080/aca/assets/bayar/SakuAja.png", "0", false, 0, 0L, 384, null)));
    }

    public final void g() {
        String agentStaffId;
        if (kotlin.jvm.internal.j.a((Object) this.g.a(), (Object) false) || this.g.a() == null) {
            this.g.b(true);
            HashMap map = new HashMap();
            MaaUser maaUserA = this.f12449d.a();
            if (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) {
                agentStaffId = BuildConfig.FLAVOR;
            }
            MaaAgentApi maaAgentApi = this.f12447b;
            if (maaAgentApi == null) {
                kotlin.jvm.internal.j.b("agentApi");
            }
            HashMap map2 = map;
            g<MaaSakuajaBalanceResponseBody> gVarD = maaAgentApi.d(agentStaffId, map2);
            MaaPaymentApi maaPaymentApi = this.f12446a;
            if (maaPaymentApi == null) {
                kotlin.jvm.internal.j.b("paymentApi");
            }
            io.b.b.b bVarA = gVarD.b(new a()).a(new b()).a(new c(maaPaymentApi.b(map2))).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
            io.b.b.a aVar = this.f12448c;
            if (aVar != null) {
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cv$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "response", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaSakuajaBalanceResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaSakuajaBalanceResponseBody maaSakuajaBalanceResponseBody) {
            if (!kotlin.jvm.internal.j.a((Object) maaSakuajaBalanceResponseBody.getInfo(), (Object) "OK")) {
                PaymentMethodViewModel.this.i.b("Gagal mendapatkan info saldo SakuAja");
            } else {
                PaymentMethodViewModel.this.k = maaSakuajaBalanceResponseBody.getContent().getBalance();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cv$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            String strA = n.a(th);
            w wVar = PaymentMethodViewModel.this.i;
            String str = strA;
            if (str == null || str.length() == 0) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cv$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "it", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "apply"}, k = 3, mv = {1, 1, 15})
    static final class c<T, R> implements io.b.d.e<T, h<? extends R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f12452a;

        c(g gVar) {
            this.f12452a = gVar;
        }

        @Override // io.b.d.e
        public final g<MaaPaymentMethodsResponseBody> a(MaaSakuajaBalanceResponseBody maaSakuajaBalanceResponseBody) {
            kotlin.jvm.internal.j.c(maaSakuajaBalanceResponseBody, "it");
            return this.f12452a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cv$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaPaymentMethodsResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaPaymentMethodsResponseBody maaPaymentMethodsResponseBody) {
            PaymentMethodViewModel paymentMethodViewModel = PaymentMethodViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaPaymentMethodsResponseBody, "it");
            paymentMethodViewModel.a(maaPaymentMethodsResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cv$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentMethodViewModel paymentMethodViewModel = PaymentMethodViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            paymentMethodViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaPaymentMethodsResponseBody maaPaymentMethodsResponseBody) {
        List<PaymentMethod> listA;
        if (kotlin.jvm.internal.j.a((Object) maaPaymentMethodsResponseBody.getInfo(), (Object) "OK")) {
            w<List<PaymentMethod>> wVar = this.e;
            MaaPaymentMethods content = maaPaymentMethodsResponseBody.getContent();
            wVar.b(content != null ? content.getPaymentMethodList() : null);
            List<PaymentMethod> listA2 = this.e.a();
            if (listA2 != null) {
                int i = 0;
                for (Object obj : listA2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        j.b();
                    }
                    if (kotlin.jvm.internal.j.a((Object) ((PaymentMethod) obj).getPaymentCode(), (Object) "004") && (listA = this.e.a()) != null) {
                        kotlin.jvm.internal.j.a((Object) listA, "data");
                        List<PaymentMethod> list = listA;
                        ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
                        for (PaymentMethod paymentMethod : list) {
                            arrayList.add(paymentMethod.copy((511 & 1) != 0 ? paymentMethod.paymentMethod : null, (511 & 2) != 0 ? paymentMethod.paymentCode : null, (511 & 4) != 0 ? paymentMethod.pmGroup : null, (511 & 8) != 0 ? paymentMethod.pmSort : null, (511 & 16) != 0 ? paymentMethod.pmPathImage : null, (511 & 32) != 0 ? paymentMethod.requiredPhone : null, (511 & 64) != 0 ? paymentMethod.editablePhone : false, (511 & 128) != 0 ? paymentMethod.saldo : 0, (511 & 256) != 0 ? paymentMethod.transLimit : 0L));
                        }
                        ArrayList arrayList2 = arrayList;
                        ((PaymentMethod) arrayList2.get(i)).setSaldo(this.k);
                        this.e.b(arrayList2);
                    }
                    i = i2;
                }
            }
        }
        this.g.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.Throwable r6) {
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
            androidx.lifecycle.w<java.lang.Boolean> r6 = r5.g
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r6.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.PaymentMethodViewModel.a(java.lang.Throwable):void");
    }
}

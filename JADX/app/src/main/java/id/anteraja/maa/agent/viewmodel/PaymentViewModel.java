package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import c.h;
import com.google.gson.f;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.request.MaaPaymentBizaReqBody;
import id.anteraja.maa.agent.model.request.MaaPaymentRequestBody;
import id.anteraja.maa.agent.model.request.TaskDetail;
import id.anteraja.maa.agent.model.response.MaaPaymentResponseBody;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.model.response.PaymentResp;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cy, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0002J\u000e\u0010=\u001a\u0002072\u0006\u0010>\u001a\u00020\u0007J\u0006\u0010?\u001a\u000207J\u0016\u0010@\u001a\u0002072\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u0007J\u0016\u0010C\u001a\u0002072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0007J&\u0010E\u001a\u0002072\f\u0010F\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u001bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0014R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010/\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006J"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/PaymentViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_isProgressRunning", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "_paymentUrl", BuildConfig.FLAVOR, "_reqPaymentSuccess", "cash", "getCash", "()Landroidx/lifecycle/MutableLiveData;", "errMsg", "getErrMsg", "setErrMsg", "(Landroidx/lifecycle/MutableLiveData;)V", "failedMsg", "getFailedMsg", "isProgressRunning", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "mPhone", "getMPhone", "()Ljava/lang/String;", "setMPhone", "(Ljava/lang/String;)V", "mPromo", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "getMPromo", "()Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "setMPromo", "(Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;)V", "opName", "getOpName", "setOpName", "paymentApi", "Lid/anteraja/maa/agent/network/MaaPaymentApi;", "getPaymentApi", "()Lid/anteraja/maa/agent/network/MaaPaymentApi;", "setPaymentApi", "(Lid/anteraja/maa/agent/network/MaaPaymentApi;)V", "paymentUrl", "getPaymentUrl", "reqPaymentSuccess", "getReqPaymentSuccess", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tasks", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "getTasks", "()Ljava/util/List;", "setTasks", "(Ljava/util/List;)V", "onRequestPaymentFailed", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "onRequestPaymentSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "requestPayment", "type", "requestPaymentBiza", "setOptName", "name", "platform", "setPhone", "phone", "setTask", "taskCodes", "cashBill", BuildConfig.FLAVOR, "promo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaPaymentApi f12458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.b.b.a f12459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<Boolean> f12460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LiveData<Boolean> f12461d;
    private final w<Boolean> e;
    private final LiveData<Boolean> f;
    private final w<String> g;
    private final LiveData<String> h;
    private final w<String> i;
    private String j;
    private String k;
    private MaaRedeemPromoDetail l;
    private List<MaaTask> m;
    private w<String> n;
    private final w<String> o;

    public PaymentViewModel() {
        w<Boolean> wVar = new w<>(null);
        this.f12460c = wVar;
        this.f12461d = wVar;
        w<Boolean> wVar2 = new w<>(false);
        this.e = wVar2;
        this.f = wVar2;
        w<String> wVar3 = new w<>();
        this.g = wVar3;
        this.h = wVar3;
        this.i = new w<>();
        this.n = new w<>();
        this.o = new w<>(null);
    }

    public final LiveData<Boolean> b() {
        return this.f12461d;
    }

    public final LiveData<Boolean> c() {
        return this.f;
    }

    public final LiveData<String> e() {
        return this.h;
    }

    public final w<String> f() {
        return this.i;
    }

    public final w<String> g() {
        return this.n;
    }

    public final w<String> h() {
        return this.o;
    }

    public final void a(List<MaaTask> list, int i, MaaRedeemPromoDetail maaRedeemPromoDetail) {
        j.c(list, "taskCodes");
        this.m = list;
        this.i.b(StringUtils.f16651a.d(String.valueOf(i)));
        this.l = maaRedeemPromoDetail;
    }

    public final void a(String str, String str2) {
        j.c(str, "phone");
        j.c(str2, "type");
        this.k = str;
        if (this.m != null) {
            a(str2);
        } else {
            this.o.b("Empty tasklist, please try again later");
        }
    }

    public final void b(String str, String str2) {
        j.c(str, "name");
        j.c(str2, "platform");
        this.j = str;
        int iHashCode = str2.hashCode();
        if (iHashCode == 561275264) {
            if (str2.equals("MAA_BIZA")) {
                i();
            }
        } else if (iHashCode == 1542136603 && str2.equals("MAA_MAA")) {
            a("004");
        }
    }

    public final void a(String str) {
        ArrayList arrayList;
        String agentStaffId;
        String strA;
        j.c(str, "type");
        if (j.a((Object) this.f12460c.a(), (Object) false) || this.f12460c.a() == null) {
            this.f12460c.b(true);
            List<MaaTask> list = this.m;
            String str2 = BuildConfig.FLAVOR;
            Integer numC = null;
            if (list != null) {
                List<MaaTask> list2 = list;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    String taskCode = ((MaaTask) it.next()).getTaskCode();
                    if (taskCode == null) {
                        taskCode = BuildConfig.FLAVOR;
                    }
                    arrayList2.add(new TaskDetail(taskCode, null, null, null));
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            MaaRedeemPromoDetail maaRedeemPromoDetail = this.l;
            String promoCode = maaRedeemPromoDetail != null ? maaRedeemPromoDetail.getPromoCode() : null;
            if (arrayList != null) {
                ArrayList arrayList3 = arrayList;
                String strA2 = this.i.a();
                if (strA2 != null && (strA = n.a(strA2, "[^a-zA-Z0-9]", BuildConfig.FLAVOR, false, 4, (Object) null)) != null) {
                    numC = n.c(strA);
                }
                MaaPaymentRequestBody maaPaymentRequestBody = new MaaPaymentRequestBody(promoCode, arrayList3, numC, this.j, str, this.k);
                HashMap map = new HashMap();
                MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
                if (maaUserA != null && (agentStaffId = maaUserA.getAgentStaffId()) != null) {
                    str2 = agentStaffId;
                }
                if (str2 != null) {
                    MaaPaymentApi maaPaymentApi = this.f12458a;
                    if (maaPaymentApi == null) {
                        j.b("paymentApi");
                    }
                    io.b.b.b bVarA = maaPaymentApi.a(str2, maaPaymentRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
                    j.a((Object) bVarA, "order\n                  …questPaymentFailed(it) })");
                    io.b.b.a aVar = this.f12459b;
                    if (aVar != null) {
                        aVar.a(bVarA);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.request.TaskDetail> /* = java.util.ArrayList<id.anteraja.maa.agent.model.request.TaskDetail> */");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cy$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaPaymentResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaPaymentResponseBody maaPaymentResponseBody) {
            PaymentViewModel paymentViewModel = PaymentViewModel.this;
            j.a((Object) maaPaymentResponseBody, "it");
            paymentViewModel.a(maaPaymentResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cy$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentViewModel paymentViewModel = PaymentViewModel.this;
            j.a((Object) th, "it");
            paymentViewModel.a(th);
        }
    }

    public final void i() {
        if (j.a((Object) this.f12460c.a(), (Object) false) || this.f12460c.a() == null) {
            this.f12460c.b(true);
            List<MaaTask> list = this.m;
            String str = BuildConfig.FLAVOR;
            ArrayList arrayList = null;
            if (list != null) {
                List<MaaTask> list2 = list;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    String taskCode = ((MaaTask) it.next()).getTaskCode();
                    if (taskCode == null) {
                        taskCode = BuildConfig.FLAVOR;
                    }
                    arrayList2.add(new TaskDetail(taskCode, null, null, null));
                }
                arrayList = arrayList2;
            }
            String str2 = this.j;
            if (str2 != null) {
                str = str2;
            }
            if (arrayList != null) {
                MaaPaymentBizaReqBody maaPaymentBizaReqBody = new MaaPaymentBizaReqBody(str, arrayList);
                MaaPaymentApi maaPaymentApi = this.f12458a;
                if (maaPaymentApi == null) {
                    j.b("paymentApi");
                }
                io.b.b.b bVarA = maaPaymentApi.a(maaPaymentBizaReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
                j.a((Object) bVarA, "request\n                …questPaymentFailed(it) })");
                io.b.b.a aVar = this.f12459b;
                if (aVar != null) {
                    aVar.a(bVarA);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.request.TaskDetail> /* = java.util.ArrayList<id.anteraja.maa.agent.model.request.TaskDetail> */");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cy$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaPaymentResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaPaymentResponseBody maaPaymentResponseBody) {
            PaymentViewModel paymentViewModel = PaymentViewModel.this;
            j.a((Object) maaPaymentResponseBody, "it");
            paymentViewModel.a(maaPaymentResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cy$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PaymentViewModel paymentViewModel = PaymentViewModel.this;
            j.a((Object) th, "it");
            paymentViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaPaymentResponseBody maaPaymentResponseBody) {
        this.f12460c.b(false);
        if (j.a((Object) maaPaymentResponseBody.getInfo(), (Object) "OK") || maaPaymentResponseBody.getStatus() == 200) {
            w<String> wVar = this.g;
            PaymentResp content = maaPaymentResponseBody.getContent();
            wVar.b(content != null ? content.getPaymentUrl() : null);
            this.e.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        this.f12460c.b(false);
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new f().a(responseBodyF.f(), (Class<Object>) MaaPaymentResponseBody.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.response.MaaPaymentResponseBody");
                }
                this.o.b(((MaaPaymentResponseBody) objA).getInfo());
                this.n.b(th.getMessage());
                return;
            } catch (Exception e) {
                e.printStackTrace();
                this.n.b(e.getMessage());
                return;
            }
        }
        w<String> wVar = this.n;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }
}

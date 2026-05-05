package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.CommissionReport;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import io.b.d.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ds, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'J&\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005J\u0016\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005J\u000e\u00100\u001a\u00020\"2\u0006\u00101\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007¨\u00062"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/TransactionReportViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "activeFilter", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getActiveFilter", "()Landroidx/lifecycle/MutableLiveData;", "commissionApi", "Lid/anteraja/maa/agent/network/CommissionApi;", "getCommissionApi", "()Lid/anteraja/maa/agent/network/CommissionApi;", "setCommissionApi", "(Lid/anteraja/maa/agent/network/CommissionApi;)V", "endDate", "getEndDate", "errMsg", "getErrMsg", "fltPeriode", "getFltPeriode", "fltProduct", "getFltProduct", "isProgressRunning", BuildConfig.FLAVOR, "reqReportSent", "getReqReportSent", "startDate", "getStartDate", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "user", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUser", "onSendEmailFailed", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "onSendEmailSuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "sendEmail", "product", "periode", "start", "end", "setCustomFilter", "dateType", "filterDate", "setFilter", "value", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TransactionReportViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CommissionApi f12553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<String> f12555c = new w<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12556d = new w<>();
    private final w<String> e = new w<>(BuildConfig.FLAVOR);
    private final w<String> f = new w<>(BuildConfig.FLAVOR);
    private final w<String> g = new w<>(BuildConfig.FLAVOR);
    private final w<MaaUser> h;
    private final w<Boolean> i;
    private final w<Boolean> j;
    private final w<String> k;

    public TransactionReportViewModel() {
        w<MaaUser> wVar = new w<>();
        this.h = wVar;
        this.i = new w<>();
        this.j = new w<>(false);
        this.k = new w<>();
        wVar.b(MaaUserRepository.f16690a.a().a().a());
    }

    public final w<String> b() {
        return this.f12555c;
    }

    public final w<String> c() {
        return this.f12556d;
    }

    public final w<String> e() {
        return this.f;
    }

    public final w<String> f() {
        return this.g;
    }

    public final w<MaaUser> g() {
        return this.h;
    }

    public final w<Boolean> h() {
        return this.i;
    }

    public final w<Boolean> i() {
        return this.j;
    }

    public final w<String> j() {
        return this.k;
    }

    public final void a(String str, String str2) {
        j.c(str, "dateType");
        j.c(str2, "filterDate");
        if (j.a((Object) str, (Object) "start")) {
            this.f.b(str2);
        } else {
            this.g.b(str2);
        }
    }

    public final void a(String str, String str2, String str3, String str4) {
        CommissionReport commissionReport;
        j.c(str, "product");
        j.c(str2, "periode");
        j.c(str3, "start");
        j.c(str4, "end");
        Boolean boolA = this.j.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.j.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        new HashMap();
        if (j.a((Object) str2, (Object) "4")) {
            commissionReport = new CommissionReport("DISPLAY_OUT", str, str3, str4, "transaction_report");
        } else {
            commissionReport = new CommissionReport("DISPLAY_OUT", str, str3, str4, "transaction_report");
        }
        CommissionApi commissionApi = this.f12553a;
        if (commissionApi == null) {
            j.b("commissionApi");
        }
        io.b.b.b bVarA = commissionApi.a(commissionReport).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "commision\n              … onSendEmailFailed(it) })");
        io.b.b.a aVar = this.f12554b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ds$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<CommonResponse> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            TransactionReportViewModel transactionReportViewModel = TransactionReportViewModel.this;
            j.a((Object) commonResponse, "it");
            transactionReportViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ds$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            TransactionReportViewModel transactionReportViewModel = TransactionReportViewModel.this;
            j.a((Object) th, "it");
            transactionReportViewModel.a(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        j.c(commonResponse, "response");
        if (commonResponse.getStatus() == 200) {
            this.i.b(true);
        } else {
            this.k.b(commonResponse.getInfo());
        }
        this.j.b(false);
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.k;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
        this.j.b(false);
    }
}

package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResp;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import io.b.d.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.al, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010-\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u000fJ\u000e\u00101\u001a\u00020/2\u0006\u00102\u001a\u000203J\u0016\u00104\u001a\u00020/2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u000fR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0012R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDropoffActivityViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "accessGranted", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAccessGranted", "()Landroidx/lifecycle/MutableLiveData;", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "agentStaffId", BuildConfig.FLAVOR, "cariOrder", "getCariOrder", "()Ljava/lang/String;", "createOrder", "getCreateOrder", "createOrderBiza", "getCreateOrderBiza", "enableBiza", "getEnableBiza", "errorMessage", "getErrorMessage", "isProgressRunning", "mPermissionCreateOrder", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;", "getMPermissionCreateOrder", "()Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;", "setMPermissionCreateOrder", "(Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;)V", "mSelectedMenu", "getMSelectedMenu", "setMSelectedMenu", "(Ljava/lang/String;)V", "scanOrder", "getScanOrder", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "checkAccess", "checkEnableCreateOrder", BuildConfig.FLAVOR, "selectedMenu", "oncheckEnableCreateOrderFailed", "e", BuildConfig.FLAVOR, "oncheckEnableCreateOrderSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "actionType", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffActivityViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.b.b.a f12152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12153c = "CARI_ORDER";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12154d = "CREATE_ORDER";
    private final String e = "CREATE_ORDER_BIZA";
    private final String f = "SCAN_ORDER";
    private String g;
    private String h;
    private MaaEnableTransactionResp i;
    private final w<Boolean> j;
    private final LiveData<MaaUser> k;
    private final String l;
    private final w<Boolean> m;
    private final w<String> n;

    public MaaDropoffActivityViewModel() {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        this.g = maaUserA.getAgentStaffId();
        this.j = new w<>(false);
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.k = liveDataA;
        MaaUser maaUserA2 = liveDataA.a();
        if (maaUserA2 == null) {
            j.a();
        }
        this.l = maaUserA2.getBizaOrderEnabled();
        this.m = new w<>(false);
        this.n = new w<>();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF12153c() {
        return this.f12153c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF12154d() {
        return this.f12154d;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getH() {
        return this.h;
    }

    public final w<Boolean> h() {
        return this.j;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getL() {
        return this.l;
    }

    public final w<String> j() {
        return this.n;
    }

    public final void a(String str) {
        j.c(str, "selectedMenu");
        Boolean boolA = this.m.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.m.b(true);
        this.h = str;
        HashMap map = new HashMap();
        MaaAgentApi maaAgentApi = this.f12151a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(this.g, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(str), new b());
        j.a((Object) bVarA, "submission\n             …eCreateOrderFailed(it) })");
        io.b.b.a aVar = this.f12152b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.al$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<MaaEnableTransactionResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12156b;

        a(String str) {
            this.f12156b = str;
        }

        @Override // io.b.d.d
        public final void a(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody) {
            MaaDropoffActivityViewModel maaDropoffActivityViewModel = MaaDropoffActivityViewModel.this;
            j.a((Object) maaEnableTransactionResponseBody, "it");
            maaDropoffActivityViewModel.a(maaEnableTransactionResponseBody, this.f12156b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.al$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffActivityViewModel maaDropoffActivityViewModel = MaaDropoffActivityViewModel.this;
            j.a((Object) th, "it");
            maaDropoffActivityViewModel.a(th);
        }
    }

    public final void a(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody, String str) {
        j.c(maaEnableTransactionResponseBody, "response");
        j.c(str, "actionType");
        if (j.a((Object) maaEnableTransactionResponseBody.getInfo(), (Object) "OK")) {
            this.i = maaEnableTransactionResponseBody.getContent();
            k();
        }
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.n;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.m.b(false);
    }

    public final boolean k() {
        this.n.b((String) null);
        MaaEnableTransactionResp maaEnableTransactionResp = this.i;
        if (maaEnableTransactionResp == null) {
            this.n.b("request access create order failed");
            this.m.b(false);
            return false;
        }
        if (maaEnableTransactionResp == null) {
            j.a();
        }
        if (maaEnableTransactionResp.getPendingContractTermination()) {
            this.n.b("Anda Sudah Mengajukan Terminate Contract");
            this.m.b(false);
            return false;
        }
        MaaEnableTransactionResp maaEnableTransactionResp2 = this.i;
        if (maaEnableTransactionResp2 == null) {
            j.a();
        }
        if (maaEnableTransactionResp2.getDisableCreateOrderClosedTime()) {
            MaaEnableTransactionResp maaEnableTransactionResp3 = this.i;
            if (maaEnableTransactionResp3 == null) {
                j.a();
            }
            if (maaEnableTransactionResp3.getClosedTime()) {
                this.n.b("Maaf Waktu Operasi Telah Berakhir");
                this.m.b(false);
                return false;
            }
            this.j.b(true);
            this.m.b(false);
            return true;
        }
        this.j.b(true);
        this.m.b(false);
        return true;
    }
}

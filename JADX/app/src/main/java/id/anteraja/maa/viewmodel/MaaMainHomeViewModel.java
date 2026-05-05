package id.anteraja.maa.viewmodel;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.request.CheckUpdateReq;
import id.anteraja.maa.agent.model.response.CheckUpdateResp;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResp;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResponseBody;
import id.anteraja.maa.agent.model.response.MaaHistoryFilterResponseBody;
import id.anteraja.maa.agent.model.response.UpdateInfo;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.base.MaaMainViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import id.anteraja.maa.db.service.repository.ProfileRepository;
import id.anteraja.maa.network.MaaMainApi;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.f.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010B\u001a\u00020\u0005J\u0006\u0010C\u001a\u00020DJ\u0006\u0010E\u001a\u00020\u0005J\u0006\u0010F\u001a\u00020DJ\u0006\u0010G\u001a\u00020DJ\u0006\u0010H\u001a\u00020\u001dJ\u000e\u0010I\u001a\u00020D2\u0006\u0010J\u001a\u00020KJ\u000e\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020NJ\u000e\u0010O\u001a\u00020D2\u0006\u0010J\u001a\u00020KJ\u000e\u0010P\u001a\u00020D2\u0006\u0010M\u001a\u00020QJ\u0010\u0010R\u001a\u00020D2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010S\u001a\u00020D2\u0006\u0010M\u001a\u00020TH\u0002J\u000e\u0010U\u001a\u00020D2\u0006\u0010V\u001a\u00020\u0005R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0082\u0004¢\u0006\u0002\n\u0000R'\u00103\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`60\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010:\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020A01X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "Lid/anteraja/maa/base/MaaMainViewModel;", "()V", "accessGranted", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAccessGranted", "()Landroidx/lifecycle/MutableLiveData;", "addressBookVisibility", BuildConfig.FLAVOR, "getAddressBookVisibility", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "downloadCompleteReceiver", "Landroid/content/BroadcastReceiver;", "getDownloadCompleteReceiver", "downloadId", BuildConfig.FLAVOR, "getDownloadId", "downloadManager", "Landroid/app/DownloadManager;", "getDownloadManager", "errorMessage", BuildConfig.FLAVOR, "getErrorMessage", "mAccess", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;", "getMAccess", "mainApi", "Lid/anteraja/maa/network/MaaMainApi;", "getMainApi", "()Lid/anteraja/maa/network/MaaMainApi;", "setMainApi", "(Lid/anteraja/maa/network/MaaMainApi;)V", "notifyUpdate", "Lid/anteraja/maa/agent/model/response/UpdateInfo;", "getNotifyUpdate", "openMultiScan", "getOpenMultiScan", "()Z", "setOpenMultiScan", "(Z)V", "partnerRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/Partner;", "serviceOptions", "Ljava/util/ArrayList;", "Lid/anteraja/maa/common/model/MaaService;", "Lkotlin/collections/ArrayList;", "getServiceOptions", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "userRepo", "Lid/anteraja/maa/db/service/model/MaaUser;", "checkAccess", "checkAgentStatus", BuildConfig.FLAVOR, "checkLoggedIn", "checkUpdate", "getFilterOptions", "getUserNia", "onCheckAgentStatusFailed", "e", BuildConfig.FLAVOR, "onCheckAgentStatusSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "onCheckUpdateFailed", "onCheckUpdateSuccess", "Lid/anteraja/maa/agent/model/response/CheckUpdateResp;", "onGetFilterFailed", "onGetFilterSuccess", "Lid/anteraja/maa/agent/model/response/MaaHistoryFilterResponseBody;", "requestScan", "req", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaMainHomeViewModel extends MaaMainViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f16803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaMainApi f16804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaTaskApi f16805c;
    private io.b.b.a h;
    private boolean p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<BroadcastReceiver> f16806d = new w<>(null);
    private final w<DownloadManager> e = new w<>(null);
    private final w<Long> f = new w<>(0L);
    private final w<UpdateInfo> g = new w<>(null);
    private final w<String> i = new w<>();
    private final w<ArrayList<MaaService>> j = new w<>();
    private final LiveData<MaaUser> k = MaaUserRepository.f16690a.a().a();
    private final LiveData<Partner> l = PartnerRepository.f16694a.a().a();
    private final w<Integer> m = new w<>(8);
    private final w<MaaEnableTransactionResp> n = new w<>(null);
    private final w<Boolean> o = new w<>(null);

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
    }

    public final void a(Throwable th) {
        j.c(th, "e");
    }

    public final w<BroadcastReceiver> b() {
        return this.f16806d;
    }

    public final w<DownloadManager> c() {
        return this.e;
    }

    public final w<Long> e() {
        return this.f;
    }

    public final w<UpdateInfo> f() {
        return this.g;
    }

    public final w<String> g() {
        return this.i;
    }

    public final w<ArrayList<MaaService>> h() {
        return this.j;
    }

    public final w<MaaEnableTransactionResp> i() {
        return this.n;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getP() {
        return this.p;
    }

    public final void a(boolean z) {
        this.p = z;
    }

    public final void k() {
        HashMap map = new HashMap();
        map.put("content-type", "application/json");
        map.put("version", BuildConfig.VERSION_NAME);
        String packageName = CommonLib.f16471b.a().getPackageName();
        j.a((Object) packageName, "CommonLib.mContext.packageName");
        CheckUpdateReq checkUpdateReq = new CheckUpdateReq("2", packageName, String.valueOf(283));
        MaaMainApi maaMainApi = this.f16804b;
        if (maaMainApi == null) {
            j.b("mainApi");
        }
        io.b.b.b bVarA = maaMainApi.a(checkUpdateReq, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        io.b.b.a aVar = this.h;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/CheckUpdateResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<CheckUpdateResp> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(CheckUpdateResp checkUpdateResp) {
            MaaMainHomeViewModel maaMainHomeViewModel = MaaMainHomeViewModel.this;
            j.a((Object) checkUpdateResp, "it");
            maaMainHomeViewModel.a(checkUpdateResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaMainHomeViewModel maaMainHomeViewModel = MaaMainHomeViewModel.this;
            j.a((Object) th, "it");
            maaMainHomeViewModel.a(th);
        }
    }

    public final void a(CheckUpdateResp checkUpdateResp) {
        j.c(checkUpdateResp, "response");
        if (checkUpdateResp.getSuccess() && checkUpdateResp.getObj() != null) {
            UpdateInfo obj = checkUpdateResp.getObj();
            if (283 < (obj != null ? obj.getVersionCode() : 0)) {
                this.g.b(checkUpdateResp.getObj());
            }
        }
        d.a.a.a("CHECK-UPDATE").a(checkUpdateResp.toString(), new Object[0]);
    }

    public final void l() {
        HashMap map = new HashMap();
        MaaUser maaUserA = this.k.a();
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        MaaAgentApi maaAgentApi = this.f16803a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(agentStaffId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "submission\n             …kAgentStatusFailed(it) })");
        io.b.b.a aVar = this.h;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaEnableTransactionResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody) {
            MaaMainHomeViewModel maaMainHomeViewModel = MaaMainHomeViewModel.this;
            j.a((Object) maaEnableTransactionResponseBody, "it");
            maaMainHomeViewModel.a(maaEnableTransactionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaMainHomeViewModel maaMainHomeViewModel = MaaMainHomeViewModel.this;
            j.a((Object) th, "it");
            maaMainHomeViewModel.b(th);
        }
    }

    public final void a(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody) {
        j.c(maaEnableTransactionResponseBody, "response");
        com.d.a.a.a.b("addressBookEnabled", maaEnableTransactionResponseBody.getContent().getAddressBookEnabled());
        this.n.b(maaEnableTransactionResponseBody.getContent());
        if (j.a((Object) maaEnableTransactionResponseBody.getInfo(), (Object) "OK") && maaEnableTransactionResponseBody.getContent().getAddressBookEnabled()) {
            this.m.b(0);
        } else {
            this.m.b(8);
        }
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.i;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    public final void m() {
        HashMap map = new HashMap();
        MaaTaskApi maaTaskApi = this.f16805c;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        io.b.b.b bVarA = maaTaskApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        j.a((Object) bVarA, "filter\n            .obse… onGetFilterFailed(it) })");
        io.b.b.a aVar = this.h;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.c$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaHistoryFilterResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<MaaHistoryFilterResponseBody> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(MaaHistoryFilterResponseBody maaHistoryFilterResponseBody) {
            MaaMainHomeViewModel maaMainHomeViewModel = MaaMainHomeViewModel.this;
            j.a((Object) maaHistoryFilterResponseBody, "it");
            maaMainHomeViewModel.a(maaHistoryFilterResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.c$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaMainHomeViewModel maaMainHomeViewModel = MaaMainHomeViewModel.this;
            j.a((Object) th, "it");
            maaMainHomeViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaHistoryFilterResponseBody maaHistoryFilterResponseBody) {
        this.j.b(maaHistoryFilterResponseBody.getContent().getServiceType());
    }

    public final boolean n() {
        this.i.b((String) null);
        MaaEnableTransactionResp maaEnableTransactionRespA = this.n.a();
        if (maaEnableTransactionRespA != null ? maaEnableTransactionRespA.getPendingContractTermination() : false) {
            this.i.b("Anda Sudah Mengajukan Terminate Contract");
            return false;
        }
        MaaEnableTransactionResp maaEnableTransactionRespA2 = this.n.a();
        if (maaEnableTransactionRespA2 != null ? maaEnableTransactionRespA2.getDisableCreateOrderClosedTime() : false) {
            MaaEnableTransactionResp maaEnableTransactionRespA3 = this.n.a();
            if (maaEnableTransactionRespA3 != null ? maaEnableTransactionRespA3.getClosedTime() : false) {
                this.i.b("Maaf Waktu Operasi Telah Berakhir");
                return false;
            }
            this.o.b(true);
            return true;
        }
        this.o.b(true);
        return true;
    }

    public final boolean o() {
        Partner partnerA;
        LiveData<Partner> liveDataE = MaaLoginUserUtil.f12718d.e();
        String code = (liveDataE == null || (partnerA = liveDataE.a()) == null) ? null : partnerA.getCode();
        if (code != null) {
            int iHashCode = code.hashCode();
            if (iHashCode != -1558241561) {
                if (iHashCode == -1462189506 && code.equals("REKAN_SATRIA")) {
                    return ProfileRepository.f16696a.a().a().a() != null;
                }
            } else if (code.equals("REKAN_OUTLET")) {
                return MaaUserRepository.f16690a.a().a().a() != null;
            }
        }
        return MaaUserRepository.f16690a.a().a().a() != null;
    }
}

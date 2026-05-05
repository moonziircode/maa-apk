package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaClaimTaskRequest;
import id.anteraja.maa.agent.model.MaaClaimTaskResponse;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.request.MaaClaimTaskRequestBody;
import id.anteraja.maa.agent.model.response.MaaClaimTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaSearchTaskResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.an, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020'J\u0010\u00101\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020/2\u0006\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u00020/H\u0014J\u0010\u00108\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00109\u001a\u00020/2\u0006\u00105\u001a\u00020:H\u0002J\u0006\u0010;\u001a\u00020/J\u0006\u0010<\u001a\u00020/J\u000e\u0010=\u001a\u00020/2\u0006\u0010\u0003\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u0019R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\u0019R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010%\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\u0019R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDropoffCariViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "code", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getCode", "()Landroidx/lifecycle/MutableLiveData;", "disposable", "Lio/reactivex/disposables/Disposable;", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errorMessage", "getErrorMessage", "extraAcaPhoneNumber", "getExtraAcaPhoneNumber", "extraTopedBookingId", "getExtraTopedBookingId", "isClaimSuccess", BuildConfig.FLAVOR, "setClaimSuccess", "(Landroidx/lifecycle/MutableLiveData;)V", "isProgressRunning", "isRetrySuccess", "setRetrySuccess", "rejectedMessage", "getRejectedMessage", "retrySearchCount", BuildConfig.FLAVOR, "getRetrySearchCount", "setRetrySearchCount", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getTaskList", "setTaskList", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "claimTask", BuildConfig.FLAVOR, "task", "onClaimFailed", "e", BuildConfig.FLAVOR, "onClaimSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaClaimTaskResponseBody;", "onCleared", "onSearchFailed", "onSearchSuccess", "Lid/anteraja/maa/agent/model/response/MaaSearchTaskResponseBody;", "retrySearch", "searchTask", "setCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffCariViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w<ArrayList<MaaTask>> f12161d = new w<>();
    private final w<String> e = new w<>();
    private w<Integer> f = new w<>(0);
    private w<Boolean> g = new w<>();
    private w<Boolean> h = new w<>();
    private final w<String> i = new w<>();
    private final w<Boolean> j = new w<>(false);
    private final w<String> k = new w<>();
    private final w<String> l = new w<>(null);
    private final w<String> m = new w<>(null);
    private final LiveData<MaaUser> n = MaaUserRepository.f16690a.a().a();

    public final w<ArrayList<MaaTask>> b() {
        return this.f12161d;
    }

    public final w<Integer> c() {
        return this.f;
    }

    public final w<Boolean> e() {
        return this.g;
    }

    public final w<String> f() {
        return this.i;
    }

    public final w<String> g() {
        return this.k;
    }

    public final w<String> h() {
        return this.l;
    }

    public final void a(String str) {
        j.c(str, "code");
        this.e.b(str);
    }

    public final void i() {
        String strA = this.e.a();
        if (strA == null || strA.length() == 0) {
            return;
        }
        Boolean boolA = this.j.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.j.b(true);
        w<Integer> wVar = this.f;
        Integer numA = wVar.a();
        wVar.b(numA != null ? Integer.valueOf(numA.intValue() + 1) : null);
        HashMap map = new HashMap();
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        MaaDropoffApi maaDropoffApi = this.f12158a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        String strA2 = this.e.a();
        if (strA2 == null) {
            j.a();
        }
        j.a((Object) strA2, "code.value!!");
        String str = strA2;
        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
        io.b.b.b bVarA = maaDropoffApi.b(n.b((CharSequence) str).toString(), agentStaffId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        this.f12160c = bVarA;
        io.b.b.a aVar = this.f12159b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.an$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaSearchTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaSearchTaskResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaSearchTaskResponseBody maaSearchTaskResponseBody) throws InterruptedException {
            MaaDropoffCariViewModel maaDropoffCariViewModel = MaaDropoffCariViewModel.this;
            j.a((Object) maaSearchTaskResponseBody, "it");
            maaDropoffCariViewModel.a(maaSearchTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.an$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffCariViewModel maaDropoffCariViewModel = MaaDropoffCariViewModel.this;
            j.a((Object) th, "it");
            maaDropoffCariViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaSearchTaskResponseBody maaSearchTaskResponseBody) throws InterruptedException {
        if (j.a((Object) maaSearchTaskResponseBody.getInfo(), (Object) "OK")) {
            if (maaSearchTaskResponseBody.getContent().size() < 1) {
                j();
            } else {
                Integer numA = this.f.a();
                if (numA == null) {
                    numA = 0;
                }
                if (j.a(numA.intValue(), 0) > 0) {
                    this.g.b(true);
                    this.f.b(0);
                }
                this.f12161d.b(maaSearchTaskResponseBody.getContent());
            }
        } else {
            this.f12161d.b(new ArrayList<>());
            this.g.b(false);
            this.f.b(0);
        }
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.i;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.f12161d.b(new ArrayList<>());
        this.g.b(false);
        this.f.b(0);
        this.j.b(false);
    }

    public final void j() throws InterruptedException {
        Thread.sleep(500L);
        Integer numA = this.f.a();
        if (numA == null) {
            numA = 0;
        }
        if (j.a(3, numA.intValue()) >= 0) {
            this.j.b(false);
            i();
        } else {
            this.g.b(false);
            this.f.b(0);
            this.j.b(false);
        }
    }

    public final void a(MaaTask maaTask) {
        j.c(maaTask, "task");
        String strA = this.e.a();
        if (strA == null || strA.length() == 0) {
            return;
        }
        Boolean boolA = this.j.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.j.b(true);
        HashMap map = new HashMap();
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        String orderSource = maaTask.getOrderSource();
        String sourceOrderNo = maaTask.getSourceOrderNo();
        if (sourceOrderNo == null) {
            j.a();
        }
        MaaClaimTaskRequestBody maaClaimTaskRequestBody = new MaaClaimTaskRequestBody(agentStaffId, kotlin.collections.j.a(new MaaClaimTaskRequest(orderSource, sourceOrderNo)));
        MaaDropoffApi maaDropoffApi = this.f12158a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        String strA2 = this.e.a();
        if (strA2 == null) {
            j.a();
        }
        j.a((Object) strA2, "code.value!!");
        String str = strA2;
        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
        io.b.b.b bVarA = maaDropoffApi.a(n.b((CharSequence) str).toString(), maaClaimTaskRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        this.f12160c = bVarA;
        io.b.b.a aVar = this.f12159b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.an$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaClaimTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaClaimTaskResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaClaimTaskResponseBody maaClaimTaskResponseBody) {
            MaaDropoffCariViewModel maaDropoffCariViewModel = MaaDropoffCariViewModel.this;
            j.a((Object) maaClaimTaskResponseBody, "it");
            maaDropoffCariViewModel.a(maaClaimTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.an$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffCariViewModel maaDropoffCariViewModel = MaaDropoffCariViewModel.this;
            j.a((Object) th, "it");
            maaDropoffCariViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaClaimTaskResponseBody maaClaimTaskResponseBody) {
        if (j.a((Object) maaClaimTaskResponseBody.getInfo(), (Object) "OK")) {
            this.j.b(false);
            String status = ((MaaClaimTaskResponse) kotlin.collections.j.d((List) maaClaimTaskResponseBody.getContent())).getStatus();
            if (j.a((Object) status, (Object) "PRICE_MISMATCH") || j.a((Object) status, (Object) "EXCEED_PICKUP_TIME") || j.a((Object) status, (Object) "OUT_OF_COVERAGE") || j.a((Object) status, (Object) "CANCELED_ORDER") || j.a((Object) status, (Object) "NOT_CLAIMED")) {
                w<String> wVar = this.k;
                String error = ((MaaClaimTaskResponse) kotlin.collections.j.d((List) maaClaimTaskResponseBody.getContent())).getError();
                if (error == null) {
                    error = BuildConfig.FLAVOR;
                }
                wVar.b(error);
                this.j.b(false);
                return;
            }
            this.k.b("Berhasil \n Order sudah berada di TaskList");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.i;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.j.b(false);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12159b;
        if (aVar != null) {
            aVar.c();
        }
    }
}

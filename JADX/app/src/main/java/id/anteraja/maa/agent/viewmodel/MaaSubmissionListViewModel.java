package id.anteraja.maa.agent.viewmodel;

import android.util.Log;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.AdditionalInfo;
import id.anteraja.maa.agent.model.MaaSubmission;
import id.anteraja.maa.agent.model.MaaSubmissionDetails;
import id.anteraja.maa.agent.model.request.MaaCancelTerminateContractRequestBody;
import id.anteraja.maa.agent.model.request.MaaPartnerSubmissionRequestBody;
import id.anteraja.maa.agent.model.response.MaaPartnerSubmissionResponseBody;
import id.anteraja.maa.agent.model.response.MaaResponseBody;
import id.anteraja.maa.agent.model.response.MaaSubmissionListResponseBody;
import id.anteraja.maa.agent.model.response.MaaSubmissionResp;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.utils.Constants;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 N2\u00020\u0001:\u0001NB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00107\u001a\u000208J\u0006\u00109\u001a\u000208J\u0006\u0010:\u001a\u00020\u001dJ\u0006\u0010;\u001a\u00020\u001dJ\u0006\u0010(\u001a\u00020\fJ\u0006\u0010<\u001a\u00020\u0019J\u0006\u0010-\u001a\u000208J\u000e\u0010=\u001a\u0002082\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u0002082\u0006\u0010A\u001a\u00020BJ\u000e\u0010C\u001a\u0002082\u0006\u0010>\u001a\u00020?J\u000e\u0010D\u001a\u0002082\u0006\u0010A\u001a\u00020BJ\u000e\u0010E\u001a\u0002082\u0006\u0010>\u001a\u00020?J\u000e\u0010F\u001a\u0002082\u0006\u0010A\u001a\u00020GJ\u000e\u0010H\u001a\u0002082\u0006\u0010>\u001a\u00020?J\u000e\u0010I\u001a\u0002082\u0006\u0010A\u001a\u00020JJ\u0006\u0010K\u001a\u000208J\u0006\u0010L\u001a\u000208J\u0006\u0010M\u001a\u000208R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R'\u0010\u0017\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u001a\u0010\u001f\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u001a\u0010%\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0016R\u001d\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190,0\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0016R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0016R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u000e\"\u0004\b4\u0010\u0010R'\u00105\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a0\u0014¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0016¨\u0006O"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSubmissionListViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "agentStaffId", BuildConfig.FLAVOR, "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "firstSubmissionList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "Lkotlin/collections/ArrayList;", "getFirstSubmissionList", "isCancelled", BuildConfig.FLAVOR, "isDeleted", "isFirst", "()Z", "setFirst", "(Z)V", "isProgressRunning", "isSubmitted", "isUpdate", "setUpdate", "lastSize", "getLastSize", "selectedPosition", "getSelectedPosition", "submissionList", BuildConfig.FLAVOR, "getSubmissionList", "submissionType", "getSubmissionType", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tempPage", "getTempPage", "setTempPage", "updateSubmissionList", "getUpdateSubmissionList", "cancelTerminateContractSubmission", BuildConfig.FLAVOR, "deleteSubmission", "getIsLoading", "getIsUpdate", "getSelectedSubmission", "onCancelTerminateContractFailed", "e", BuildConfig.FLAVOR, "onCancelTerminateContractSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "onDeleteSubmissionFailed", "onDeleteSubmissionSuccess", "onGetSubmissionFailed", "onGetSubmissionSuccess", "Lid/anteraja/maa/agent/model/response/MaaSubmissionListResponseBody;", "onSubmitFailed", "onSubmitSuccess", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "refreshSubmissionList", "removeListItem", "sendAwbRollSubmission", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSubmissionListViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12374b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12375a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f12377d;
    private String e;
    private final w<String> f;
    private final w<Integer> g;
    private final w<List<MaaSubmissionDetails>> h;
    private final w<ArrayList<MaaSubmissionDetails>> i;
    private final w<ArrayList<MaaSubmissionDetails>> j;
    private final w<Integer> k;
    private int l;
    private boolean m;
    private boolean n;
    private int o;
    private final w<Boolean> p;
    private final w<Boolean> q;
    private final w<Boolean> r;
    private final w<String> s;
    private final w<Boolean> t;

    public MaaSubmissionListViewModel() {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        this.e = maaUserA.getAgentStaffId();
        this.f = new w<>(Constants.f16514a.a());
        this.g = new w<>(-1);
        this.h = new w<>(new ArrayList());
        this.i = new w<>();
        this.j = new w<>();
        this.k = new w<>(0);
        this.m = true;
        this.p = new w<>();
        this.q = new w<>();
        this.r = new w<>(false);
        this.s = new w<>();
        this.t = new w<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSubmissionListViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final w<String> b() {
        return this.f;
    }

    public final w<Integer> c() {
        return this.g;
    }

    public final w<List<MaaSubmissionDetails>> e() {
        return this.h;
    }

    public final w<ArrayList<MaaSubmissionDetails>> f() {
        return this.i;
    }

    public final w<ArrayList<MaaSubmissionDetails>> g() {
        return this.j;
    }

    public final w<Boolean> h() {
        return this.p;
    }

    public final w<Boolean> i() {
        return this.t;
    }

    public final void j() {
        this.l = 0;
        this.o = 0;
        this.r.b(false);
        this.m = true;
        this.n = false;
        k();
    }

    public final void k() {
        Boolean boolA = this.r.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.r.b(true);
        HashMap map = new HashMap();
        MaaAgentApi maaAgentApi = this.f12375a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(this.e, this.f.a(), 10, this.l, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
        j.a((Object) bVarA, "submissionList\n         …etSubmissionFailed(it) })");
        io.b.b.a aVar = this.f12377d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaSubmissionListResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<MaaSubmissionListResponseBody> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(MaaSubmissionListResponseBody maaSubmissionListResponseBody) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) maaSubmissionListResponseBody, "it");
            maaSubmissionListViewModel.a(maaSubmissionListResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) th, "it");
            maaSubmissionListViewModel.a(th);
        }
    }

    public final void a(MaaSubmissionListResponseBody maaSubmissionListResponseBody) {
        j.c(maaSubmissionListResponseBody, "response");
        if (j.a((Object) maaSubmissionListResponseBody.getInfo(), (Object) "OK")) {
            if (maaSubmissionListResponseBody.getContent().size() == 10) {
                int i2 = this.l;
                this.n = i2 == this.o;
                this.l = i2 + 1;
                this.k.b(0);
            } else {
                this.k.b(Integer.valueOf(maaSubmissionListResponseBody.getContent().size()));
                int i3 = this.l;
                this.n = i3 == this.o;
                this.o = i3;
            }
            if (this.m) {
                this.m = false;
                this.i.b(maaSubmissionListResponseBody.getContent());
            } else {
                this.j.b(maaSubmissionListResponseBody.getContent());
            }
        } else {
            this.i.b(new ArrayList<>());
            this.l = 0;
            this.m = true;
        }
        this.r.b(false);
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.s;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.r.b(false);
    }

    public final void l() {
        Boolean boolA = this.r.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.r.b(true);
        List<MaaSubmissionDetails> listA = this.h.a();
        if (listA == null) {
            j.a();
        }
        j.a((Object) listA, "submissionList.value!!");
        ArrayList<MaaSubmissionResp> arrayListD = kotlin.collections.j.d(new MaaSubmissionResp(((MaaSubmissionDetails) kotlin.collections.j.d((List) listA)).getSubmissionNo()));
        HashMap map = new HashMap();
        MaaAgentApi maaAgentApi = this.f12375a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(this.e, arrayListD, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        j.a((Object) bVarA, "submissionList\n         …teSubmissionFailed(it) })");
        io.b.b.a aVar = this.f12377d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaResponseBody maaResponseBody) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) maaResponseBody, "it");
            maaSubmissionListViewModel.a(maaResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) th, "it");
            maaSubmissionListViewModel.b(th);
        }
    }

    public final void a(MaaResponseBody maaResponseBody) {
        j.c(maaResponseBody, "response");
        if (j.a((Object) maaResponseBody.getInfo(), (Object) "OK")) {
            o();
        }
        this.p.b(true);
        this.r.b(false);
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.s;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.p.b(false);
        this.r.b(false);
    }

    public final void m() {
        Boolean boolA = this.r.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.r.b(true);
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        maaUserA.getAgentStaffId();
        new HashMap();
        String[] strArr = new String[1];
        List<MaaSubmissionDetails> listA = this.h.a();
        if (listA == null) {
            j.a();
        }
        List<MaaSubmissionDetails> list = listA;
        Integer numA = this.g.a();
        if (numA == null) {
            j.a();
        }
        j.a((Object) numA, "selectedPosition.value!!");
        strArr[0] = list.get(numA.intValue()).getSubmissionNo();
        MaaCancelTerminateContractRequestBody maaCancelTerminateContractRequestBody = new MaaCancelTerminateContractRequestBody(kotlin.collections.j.d(strArr), "CANCELLED");
        MaaAgentApi maaAgentApi = this.f12375a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaCancelTerminateContractRequestBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        this.f12376c = bVarA;
        io.b.b.a aVar = this.f12377d;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaResponseBody maaResponseBody) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) maaResponseBody, "it");
            maaSubmissionListViewModel.b(maaResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) th, "it");
            maaSubmissionListViewModel.c(th);
        }
    }

    public final void b(MaaResponseBody maaResponseBody) {
        j.c(maaResponseBody, "response");
        if (j.a((Object) maaResponseBody.getInfo(), (Object) "OK")) {
            Log.e("onSubmitSuccess", maaResponseBody.getInfo());
        } else {
            Log.e("onSubmitSuccess", maaResponseBody.getInfo());
        }
        this.t.b(true);
        this.r.b(false);
    }

    public final void c(Throwable th) {
        j.c(th, "e");
        this.r.b(false);
        String strA = n.a(th);
        w<String> wVar = this.s;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.t.b(true);
    }

    public final void n() {
        Boolean boolA = this.r.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.r.b(true);
        MaaSubmission maaSubmission = new MaaSubmission(null, null, null, new AdditionalInfo("1", null, null));
        HashMap map = new HashMap();
        MaaPartnerSubmissionRequestBody maaPartnerSubmissionRequestBody = new MaaPartnerSubmissionRequestBody(this.e, "AWB_ROLL", maaSubmission);
        MaaAgentApi maaAgentApi = this.f12375a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaPartnerSubmissionRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new h(), new i());
        this.f12376c = bVarA;
        io.b.b.a aVar = this.f12377d;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<MaaPartnerSubmissionResponseBody> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) maaPartnerSubmissionResponseBody, "it");
            maaSubmissionListViewModel.a(maaPartnerSubmissionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cj$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<Throwable> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSubmissionListViewModel maaSubmissionListViewModel = MaaSubmissionListViewModel.this;
            j.a((Object) th, "it");
            maaSubmissionListViewModel.d(th);
        }
    }

    public final void a(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
        j.c(maaPartnerSubmissionResponseBody, "response");
        if (j.a((Object) maaPartnerSubmissionResponseBody.getInfo(), (Object) "OK")) {
            Log.e("onSubmitSuccess", maaPartnerSubmissionResponseBody.getInfo());
        } else {
            Log.e("onSubmitSuccess", maaPartnerSubmissionResponseBody.getInfo());
        }
        this.t.b(true);
        this.r.b(false);
    }

    public final void d(Throwable th) {
        j.c(th, "e");
        this.r.b(false);
        String message = th.getMessage();
        if (message == null) {
            j.a();
        }
        if (kotlin.text.n.c((CharSequence) message, (CharSequence) "400", false, 2, (Object) null)) {
            this.t.b(false);
            this.s.b(th.getMessage());
            return;
        }
        String strA = n.a(th);
        w<String> wVar = this.s;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    public final void o() {
        List<MaaSubmissionDetails> listA = this.h.a();
        if (listA != null) {
            Integer numA = this.g.a();
            if (numA == null) {
                j.a();
            }
            j.a((Object) numA, "selectedPosition.value!!");
            listA.remove(numA.intValue());
        }
        w<List<MaaSubmissionDetails>> wVar = this.h;
        wVar.b(wVar.a());
    }

    public final int p() {
        Integer numA = this.k.a();
        if (numA == null) {
            j.a();
        }
        return numA.intValue();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getN() {
        return this.n;
    }

    public final boolean r() {
        Boolean boolA = this.r.a();
        if (boolA == null) {
            j.a();
        }
        return boolA.booleanValue();
    }

    public final MaaSubmissionDetails s() {
        List<MaaSubmissionDetails> listA = this.h.a();
        if (listA == null) {
            j.a();
        }
        List<MaaSubmissionDetails> list = listA;
        Integer numA = this.g.a();
        if (numA == null) {
            j.a();
        }
        j.a((Object) numA, "selectedPosition.value!!");
        return list.get(numA.intValue());
    }
}

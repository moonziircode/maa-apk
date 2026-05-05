package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.response.MaaCreateTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaHistoryTaskResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bd, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u0004J\b\u0010*\u001a\u00020!H\u0014J\u0010\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020&H\u0002J\u0010\u0010-\u001a\u00020!2\u0006\u0010(\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020!2\u0006\u0010,\u001a\u00020&H\u0002J\u0010\u00100\u001a\u00020!2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u00101\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0004H\u0002J\u000e\u00102\u001a\u00020!2\u0006\u00103\u001a\u00020\u0004J\u000e\u00104\u001a\u00020!2\u0006\u00105\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R#\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u00170\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R#\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u00170\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaMultiScanViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentStaffId", BuildConfig.FLAVOR, "disposableGetTask", "Lio/reactivex/disposables/Disposable;", "disposableScan", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errorInput", "Landroidx/lifecycle/MutableLiveData;", "getErrorInput", "()Landroidx/lifecycle/MutableLiveData;", "errorMessage", "getErrorMessage", "errorMsg", "getErrorMsg", "hasClaimed", "Lkotlin/Pair;", BuildConfig.FLAVOR, "getHasClaimed", "inputtedText", "getInputtedText", "isProgressRunning", "isSuccess", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "checkTaskHasClaimed", BuildConfig.FLAVOR, "awb", "getTask", "onCheckFailed", "throwable", BuildConfig.FLAVOR, "onCheckSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "onCleared", "onCompleteTaskFailed", "e", "onCompleteTaskSuccess", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "onGetTaskFailed", "onGetTaskSuccess", "scanDropoffAWB", "setErrorMessage", "error", "setWaybillInputValue", "waybill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaMultiScanViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12235d;
    private final w<Pair<Boolean, String>> e = new w<>(new Pair(false, BuildConfig.FLAVOR));
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<Pair<Boolean, String>> h = new w<>(new Pair(true, BuildConfig.FLAVOR));
    private final w<Boolean> i = new w<>(false);
    private final String j;
    private final w<String> k;
    private final w<String> l;

    public MaaMultiScanViewModel() {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        this.j = maaUserA.getAgentStaffId();
        this.k = new w<>();
        this.l = new w<>();
    }

    public final w<Pair<Boolean, String>> b() {
        return this.e;
    }

    public final w<String> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.g;
    }

    public final w<Pair<Boolean, String>> f() {
        return this.h;
    }

    public final w<Boolean> g() {
        return this.i;
    }

    public final w<String> h() {
        return this.k;
    }

    public final w<String> i() {
        return this.l;
    }

    public final void a(String str) {
        j.c(str, "waybill");
        this.k.b(str);
    }

    public final void c(String str) {
        j.c(str, "awb");
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.i.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaLoginUserUtil.getUserRepo()?.value!!");
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12232a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        io.b.b.b bVarA = maaDropoffApi.e("ACTIVE", n.b((CharSequence) str).toString(), map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        this.f12234c = bVarA;
        io.b.b.a aVar = this.f12233b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bd$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaHistoryTaskResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaHistoryTaskResponseBody maaHistoryTaskResponseBody) {
            MaaMultiScanViewModel maaMultiScanViewModel = MaaMultiScanViewModel.this;
            j.a((Object) maaHistoryTaskResponseBody, "it");
            maaMultiScanViewModel.a(maaHistoryTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bd$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaMultiScanViewModel maaMultiScanViewModel = MaaMultiScanViewModel.this;
            j.a((Object) th, "it");
            maaMultiScanViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaHistoryTaskResponseBody maaHistoryTaskResponseBody) {
        if (j.a((Object) maaHistoryTaskResponseBody.getInfo(), (Object) "OK")) {
            if (maaHistoryTaskResponseBody.getContent().getCount() == 1) {
                MaaTask maaTask = maaHistoryTaskResponseBody.getContent().getTasks().get(0);
                j.a((Object) maaTask, "response.content.tasks[0]");
                MaaTask maaTask2 = maaTask;
                if (j.a((Object) maaTask2.getTaskType(), (Object) "DROPOFF") && j.a((Object) maaTask2.getTaskStatus(), (Object) "WAITING_FOR_DROPOFF")) {
                    String waybillNo = maaTask2.getWaybillNo();
                    if (waybillNo == null) {
                        j.a();
                    }
                    e(waybillNo);
                    return;
                }
                if (j.a((Object) maaTask2.getTaskType(), (Object) "DROPOFF") && j.a((Object) maaTask2.getTaskStatus(), (Object) "NEW")) {
                    this.e.b(new Pair<>(Boolean.valueOf(j.a((Object) maaHistoryTaskResponseBody.getInfo(), (Object) "OK")), CommonLib.f16471b.a().getString(b.l.bM)));
                    this.i.b(false);
                    return;
                } else {
                    this.f.b("AWB sudah discan");
                    this.i.b(false);
                    return;
                }
            }
            this.e.b(new Pair<>(Boolean.valueOf(j.a((Object) maaHistoryTaskResponseBody.getInfo(), (Object) "OK")), CommonLib.f16471b.a().getString(b.l.bL)));
            this.i.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.g;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    private final void e(String str) {
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12232a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
        io.b.b.b bVarA = maaDropoffApi.d(n.b((CharSequence) str).toString(), this.j, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        this.f12235d = bVarA;
        io.b.b.a aVar = this.f12233b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bd$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaCreateTaskResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
            MaaMultiScanViewModel maaMultiScanViewModel = MaaMultiScanViewModel.this;
            j.a((Object) maaCreateTaskResponseBody, "it");
            maaMultiScanViewModel.a(maaCreateTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bd$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaMultiScanViewModel maaMultiScanViewModel = MaaMultiScanViewModel.this;
            j.a((Object) th, "it");
            maaMultiScanViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
        this.e.b(new Pair<>(Boolean.valueOf(j.a((Object) maaCreateTaskResponseBody.getInfo(), (Object) "OK")), CommonLib.f16471b.a().getString(b.l.bD)));
        this.i.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.g;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void d(String str) {
        j.c(str, "error");
        this.f.b(str);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12233b;
        if (aVar != null) {
            aVar.c();
        }
    }
}

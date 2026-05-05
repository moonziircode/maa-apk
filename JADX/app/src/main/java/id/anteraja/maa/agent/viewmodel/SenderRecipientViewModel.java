package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.common.utils.n;
import io.b.d.d;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.de, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)J\b\u0010*\u001a\u00020$H\u0002J\u000e\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020\rJ\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/SenderRecipientViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_detailAddress", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/SenderRecipient;", "_errMsg", BuildConfig.FLAVOR, "_isLoading", BuildConfig.FLAVOR, "_postalCodes", BuildConfig.FLAVOR, "address", "Lid/anteraja/maa/agent/model/MaaAddress;", "detailAddress", "Landroidx/lifecycle/LiveData;", "getDetailAddress", "()Landroidx/lifecycle/LiveData;", "errMsg", "getErrMsg", "isLoading", "isSaveAddress", "()Z", "setSaveAddress", "(Z)V", "postalCodes", "getPostalCodes", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "onSaveAddressFailed", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "onSaveAddressSuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "saveAddress", "setAddress", "addr", "setPreInputData", "details", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SenderRecipientViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaTaskApi f12489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.b.b.a f12490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<List<String>> f12491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LiveData<List<String>> f12492d;
    private final w<Boolean> e;
    private final LiveData<Boolean> f;
    private final w<String> g;
    private final LiveData<String> h;
    private final w<SenderRecipient> i;
    private final LiveData<SenderRecipient> j;
    private boolean k;
    private MaaAddress l;

    public SenderRecipientViewModel() {
        w<List<String>> wVar = new w<>();
        this.f12491c = wVar;
        this.f12492d = wVar;
        w<Boolean> wVar2 = new w<>(false);
        this.e = wVar2;
        this.f = wVar2;
        w<String> wVar3 = new w<>();
        this.g = wVar3;
        this.h = wVar3;
        w<SenderRecipient> wVar4 = new w<>();
        this.i = wVar4;
        this.j = wVar4;
    }

    public final LiveData<List<String>> b() {
        return this.f12492d;
    }

    public final LiveData<Boolean> c() {
        return this.f;
    }

    public final LiveData<String> e() {
        return this.h;
    }

    public final LiveData<SenderRecipient> f() {
        return this.j;
    }

    public final void a(boolean z) {
        this.k = z;
    }

    public final void a(MaaAddress maaAddress) {
        j.c(maaAddress, "addr");
        this.l = maaAddress;
        g();
    }

    private final void g() {
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.e.b(true);
        new HashMap();
        MaaTaskApi maaTaskApi = this.f12489a;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        MaaAddress maaAddress = this.l;
        if (maaAddress == null) {
            j.a();
        }
        io.b.b.b bVarA = maaTaskApi.a(maaAddress).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12490b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.de$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<CommonResponse> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            SenderRecipientViewModel senderRecipientViewModel = SenderRecipientViewModel.this;
            j.a((Object) commonResponse, "it");
            senderRecipientViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.de$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            SenderRecipientViewModel senderRecipientViewModel = SenderRecipientViewModel.this;
            j.a((Object) th, "it");
            senderRecipientViewModel.a(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        j.c(commonResponse, "response");
        this.e.b(false);
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.g;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.e.b(false);
    }

    public final void a(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "details");
        this.i.b(senderRecipient);
    }
}

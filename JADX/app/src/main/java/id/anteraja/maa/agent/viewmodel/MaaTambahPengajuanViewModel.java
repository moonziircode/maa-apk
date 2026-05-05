package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import c.h;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.AdditionalInfo;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaSubmission;
import id.anteraja.maa.agent.model.request.MaaPartnerSubmissionRequestBody;
import id.anteraja.maa.agent.model.response.MaaPartnerSubmissionResponseBody;
import id.anteraja.maa.agent.model.response.MaaSubmissionResp;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.text.n;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.aj;
import kotlinx.coroutines.at;
import kotlinx.coroutines.f;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cl, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaTambahPengajuanViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "agentStaffId", BuildConfig.FLAVOR, "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "isProgressRunning", BuildConfig.FLAVOR, "isSubmitted", "selectedPaymentMethod", "Lid/anteraja/maa/agent/viewmodel/MaaTambahPengajuanViewModel$PengajuanTerpilih;", "getSelectedPaymentMethod", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "usingRealAPI", "getUsingRealAPI", "()Z", "onSubmitFailed", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "onSubmitSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "sendAwbRollSubmission", "submittedAwbRoll", BuildConfig.FLAVOR, "PengajuanTerpilih", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTambahPengajuanViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12387b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f12389d;
    private String e;
    private final w<String> f;
    private final w<Boolean> g;
    private final w<a> h;
    private final w<Boolean> i;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cl$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaTambahPengajuanViewModel$PengajuanTerpilih;", BuildConfig.FLAVOR, "(Ljava/lang/String;I)V", "BELUM_PILIH", "AWB_ROLL", "TUTUP_TOKO", "PUTUS_KONTRAK", "agent_release"}, k = 1, mv = {1, 1, 15})
    public enum a {
        BELUM_PILIH,
        AWB_ROLL,
        TUTUP_TOKO,
        PUTUS_KONTRAK
    }

    public MaaTambahPengajuanViewModel() {
        String agentStaffId;
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        this.e = (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) ? BuildConfig.FLAVOR : agentStaffId;
        this.f = new w<>(null);
        this.g = new w<>(false);
        this.h = new w<>(a.BELUM_PILIH);
        this.i = new w<>();
    }

    public final w<String> b() {
        return this.f;
    }

    public final w<a> c() {
        return this.h;
    }

    public final w<Boolean> e() {
        return this.i;
    }

    public final void a(int i) {
        Boolean boolA = this.g.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.g.b(true);
        if (!this.f12387b) {
            f.a(aj.a(Dispatchers.b()), null, null, new d(null), 3, null);
            return;
        }
        MaaSubmission maaSubmission = new MaaSubmission(null, null, null, new AdditionalInfo(String.valueOf(i), null, null));
        HashMap map = new HashMap();
        MaaPartnerSubmissionRequestBody maaPartnerSubmissionRequestBody = new MaaPartnerSubmissionRequestBody(this.e, "AWB_ROLL", maaSubmission);
        MaaAgentApi maaAgentApi = this.f12386a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaPartnerSubmissionRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        this.f12388c = bVarA;
        io.b.b.a aVar = this.f12389d;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cl$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaPartnerSubmissionResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
            MaaTambahPengajuanViewModel maaTambahPengajuanViewModel = MaaTambahPengajuanViewModel.this;
            j.a((Object) maaPartnerSubmissionResponseBody, "it");
            maaTambahPengajuanViewModel.a(maaPartnerSubmissionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cl$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaTambahPengajuanViewModel maaTambahPengajuanViewModel = MaaTambahPengajuanViewModel.this;
            j.a((Object) th, "it");
            maaTambahPengajuanViewModel.a(th);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cl$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaTambahPengajuanViewModel.kt", c = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, d = "invokeSuspend", e = "id.anteraja.maa.agent.viewmodel.MaaTambahPengajuanViewModel$sendAwbRollSubmission$3")
    static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12397b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CoroutineScope f12399d;

        d(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((d) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            d dVar = MaaTambahPengajuanViewModel.this.new d(continuation);
            dVar.f12399d = (CoroutineScope) obj;
            return dVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            Object objA = kotlin.coroutines.intrinsics.b.a();
            int i = this.f12397b;
            if (i == 0) {
                p.a(obj);
                this.f12396a = this.f12399d;
                this.f12397b = 1;
                if (at.a(1000L, this) == objA) {
                    return objA;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            MaaTambahPengajuanViewModel.this.a(new MaaPartnerSubmissionResponseBody(200, "OK", new MaaSubmissionResp(BuildConfig.FLAVOR)));
            return v.f17480a;
        }
    }

    public final void a(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
        j.c(maaPartnerSubmissionResponseBody, "response");
        this.g.b(false);
        if (maaPartnerSubmissionResponseBody.getStatus() == 0 && j.a((Object) maaPartnerSubmissionResponseBody.getInfo(), (Object) "OK")) {
            this.i.b(true);
        } else {
            this.f.b(maaPartnerSubmissionResponseBody.getInfo());
        }
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        this.g.b(false);
        String message = th.getMessage();
        if (message == null) {
            j.a();
        }
        if (n.c((CharSequence) message, (CharSequence) "400", false, 2, (Object) null) && (th instanceof h)) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.f.b(commonResponse.getInfo());
                    return;
                }
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.f;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }
}

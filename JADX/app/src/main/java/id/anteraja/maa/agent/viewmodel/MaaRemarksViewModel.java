package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaRemarks;
import id.anteraja.maa.agent.model.TempRemarksData;
import id.anteraja.maa.agent.model.request.MaaSetRemarksRequestBody;
import id.anteraja.maa.agent.model.response.MaaGetRemarksResponseBody;
import id.anteraja.maa.agent.model.response.MaaResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaRemarksApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.zelory.compressor.Compressor;
import id.zelory.compressor.constraint.Compression;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010D\u001a\u00020EH\u0002J\u000e\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020HJ\b\u0010=\u001a\u0004\u0018\u00010$J\b\u0010I\u001a\u00020EH\u0014J\u0010\u0010J\u001a\u00020E2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010M\u001a\u00020E2\u0006\u0010N\u001a\u00020OH\u0002J\u0010\u0010P\u001a\u00020E2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010Q\u001a\u00020E2\u0006\u0010N\u001a\u00020RH\u0002J\u0010\u0010S\u001a\u00020E2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010T\u001a\u00020E2\u0006\u0010N\u001a\u00020UH\u0002J\u0006\u0010V\u001a\u00020EJ\u0006\u0010W\u001a\u00020EJ\u000e\u0010X\u001a\u00020E2\u0006\u0010Y\u001a\u00020\u0005J\u0006\u0010Z\u001a\u00020EJ\u000e\u0010[\u001a\u00020E2\u0006\u0010\\\u001a\u00020\u0005J\u0006\u0010]\u001a\u00020EJ\u000e\u0010^\u001a\u00020E2\u0006\u0010_\u001a\u00020$J\u0006\u0010`\u001a\u00020EJ\u0006\u0010a\u001a\u00020ER\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000bR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000bR'\u0010\"\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%0\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000bR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000bR'\u0010)\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050#j\b\u0012\u0004\u0012\u00020\u0005`%0\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u000bR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000bR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u000bR$\u0010-\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000bR\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u000bR\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u000bR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020$0\b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u000bR\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u000bR\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "NAME_CODE", BuildConfig.FLAVOR, "agentStaffId", "capturedImage", "Landroidx/lifecycle/MutableLiveData;", "Lcom/esafirm/imagepicker/model/Image;", "getCapturedImage", "()Landroidx/lifecycle/MutableLiveData;", "compressedImage", "Ljava/io/File;", "getCompressedImage", "confirmEnable", BuildConfig.FLAVOR, "getConfirmEnable", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "disposable", "Lio/reactivex/disposables/Disposable;", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "enableUpload", "getEnableUpload", "errorMessage", "getErrorMessage", "filteredRemarks", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaRemarks;", "Lkotlin/collections/ArrayList;", "getFilteredRemarks", "imageURI", "getImageURI", "imagesName", "getImagesName", "isProgressRunning", "isSetRemarksSuccess", "listRemarks", "note", "getNote", "partner", "Lid/anteraja/maa/db/service/model/Partner;", "remarkSearch", "getRemarkSearch", "remarksApi", "Lid/anteraja/maa/agent/network/MaaRemarksApi;", "getRemarksApi", "()Lid/anteraja/maa/agent/network/MaaRemarksApi;", "setRemarksApi", "(Lid/anteraja/maa/agent/network/MaaRemarksApi;)V", "searchNotFound", "getSearchNotFound", "selectedRemarks", "getSelectedRemarks", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskCode", "getTaskCode", "user", "Lid/anteraja/maa/db/service/model/MaaUser;", "clearSelectedRemarks", BuildConfig.FLAVOR, "compressImageFile", "context", "Landroid/content/Context;", "onCleared", "onGetRemarksFailed", "e", BuildConfig.FLAVOR, "onGetRemarksSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaGetRemarksResponseBody;", "onSetRemarksFailed", "onSetRemarksSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "onUploadFailed", "onUploadSuccess", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "refreshRemarks", "resetSearchRemarks", "searchRemarks", "code", "setImageNameUpload", "setKtpUpload", "data", "setRemarks", "setSelectedRemarks", "remarks", "uploadImage", "uploadImage1", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRemarksViewModel extends MaaAgentViewModel implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaRemarksApi f12294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.a f12296d;
    private io.b.b.b e;
    private final w<Boolean> f;
    private final w<Boolean> g;
    private final w<MaaRemarks> h;
    private final w<ArrayList<MaaRemarks>> i;
    private final String j;
    private final w<ArrayList<String>> k;
    private final w<Image> l;
    private final w<File> m;
    private final w<String> n;
    private final w<String> o;
    private final w<String> p;
    private final w<Boolean> q;
    private final w<Boolean> r;
    private final w<ArrayList<MaaRemarks>> s;
    private final MaaUser t;
    private final Partner u;
    private final w<String> v;
    private final w<Boolean> w;
    private final w<String> x;
    private final CoroutineContext y;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaRemarksViewModel.kt", c = {178}, d = "invokeSuspend", e = "id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel$compressImageFile$1")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12298b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f12300d;
        private CoroutineScope e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation continuation) {
            super(2, continuation);
            this.f12300d = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            a aVar = MaaRemarksViewModel.this.new a(this.f12300d, continuation);
            aVar.e = (CoroutineScope) obj;
            return aVar;
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lid/zelory/compressor/constraint/Compression;", "invoke"}, k = 3, mv = {1, 1, 15})
        static final class C0239a extends Lambda implements Function1<Compression, v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0239a f12301a = new C0239a();

            C0239a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ v a(Compression compression) {
                a2(compression);
                return v.f17480a;
            }

            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
            public final void a2(Compression compression) {
                j.c(compression, "$receiver");
                id.zelory.compressor.constraint.d.a(compression, 640, 0, Bitmap.CompressFormat.JPEG, 0, 10, null);
                id.zelory.compressor.constraint.f.a(compression, 102400L, 0, 0, 6, null);
            }
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            Object objA = kotlin.coroutines.intrinsics.b.a();
            int i = this.f12298b;
            if (i == 0) {
                p.a(obj);
                CoroutineScope coroutineScope = this.e;
                Compressor compressor = Compressor.f11095a;
                Context context = this.f12300d;
                Image imageA = MaaRemarksViewModel.this.g().a();
                if (imageA == null) {
                    j.a();
                }
                File file = new File(imageA.getF4495d());
                C0239a c0239a = C0239a.f12301a;
                this.f12297a = coroutineScope;
                this.f12298b = 1;
                obj = Compressor.a(compressor, context, file, null, c0239a, this, 4, null);
                if (obj == objA) {
                    return objA;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            MaaRemarksViewModel.this.h().a((File) obj);
            return v.f17480a;
        }
    }

    public MaaRemarksViewModel() {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        this.f12295c = maaUserA.getAgentStaffId();
        w<Boolean> wVar = new w<>();
        this.f = wVar;
        w<Boolean> wVar2 = new w<>();
        this.g = wVar2;
        w<MaaRemarks> wVar3 = new w<>();
        this.h = wVar3;
        w<ArrayList<MaaRemarks>> wVar4 = new w<>();
        this.i = wVar4;
        this.j = "104_1";
        w<ArrayList<String>> wVar5 = new w<>();
        this.k = wVar5;
        this.l = new w<>();
        this.m = new w<>();
        this.n = new w<>();
        this.o = new w<>();
        this.p = new w<>();
        this.q = new w<>(false);
        this.r = new w<>(false);
        w<ArrayList<MaaRemarks>> wVar6 = new w<>();
        this.s = wVar6;
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA2 = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA2 == null) {
            j.a();
        }
        j.a((Object) maaUserA2, "MaaLoginUserUtil.getUserRepo()?.value!!");
        this.t = maaUserA2;
        LiveData<Partner> liveDataE = MaaLoginUserUtil.f12718d.e();
        Partner partnerA = liveDataE != null ? liveDataE.a() : null;
        if (partnerA == null) {
            j.a();
        }
        j.a((Object) partnerA, "MaaLoginUserUtil.getPertnerRepo()?.value!!");
        this.u = partnerA;
        w<String> wVar7 = new w<>();
        this.v = wVar7;
        w<Boolean> wVar8 = new w<>();
        this.w = wVar8;
        this.x = new w<>();
        wVar.b(false);
        wVar2.b(false);
        wVar7.b((String) null);
        wVar8.b(false);
        wVar3.b((MaaRemarks) null);
        wVar4.b(new ArrayList<>());
        wVar6.b(new ArrayList<>());
        wVar5.b(new ArrayList<>());
        this.y = Dispatchers.a();
    }

    public final w<Boolean> b() {
        return this.f;
    }

    public final w<Boolean> c() {
        return this.g;
    }

    public final w<MaaRemarks> e() {
        return this.h;
    }

    public final w<ArrayList<MaaRemarks>> f() {
        return this.i;
    }

    public final w<Image> g() {
        return this.l;
    }

    public final w<File> h() {
        return this.m;
    }

    public final w<String> i() {
        return this.n;
    }

    public final w<String> j() {
        return this.o;
    }

    public final w<String> k() {
        return this.p;
    }

    public final w<Boolean> l() {
        return this.q;
    }

    public final w<Boolean> m() {
        return this.r;
    }

    public final w<String> n() {
        return this.v;
    }

    public final w<Boolean> o() {
        return this.w;
    }

    public final void a(MaaRemarks maaRemarks) {
        j.c(maaRemarks, "remarks");
        this.h.b(maaRemarks);
    }

    private final void u() {
        this.h.b((MaaRemarks) null);
    }

    public final void p() {
        u();
        Boolean boolA = this.f.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.f.b(true);
        HashMap map = new HashMap();
        MaaRemarksApi maaRemarksApi = this.f12294b;
        if (maaRemarksApi == null) {
            j.b("remarksApi");
        }
        io.b.b.b bVarA = maaRemarksApi.a("DROPOFF", map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        this.e = bVarA;
        io.b.b.a aVar = this.f12296d;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaGetRemarksResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaGetRemarksResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaGetRemarksResponseBody maaGetRemarksResponseBody) {
            MaaRemarksViewModel maaRemarksViewModel = MaaRemarksViewModel.this;
            j.a((Object) maaGetRemarksResponseBody, "it");
            maaRemarksViewModel.a(maaGetRemarksResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaRemarksViewModel maaRemarksViewModel = MaaRemarksViewModel.this;
            j.a((Object) th, "it");
            maaRemarksViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaGetRemarksResponseBody maaGetRemarksResponseBody) {
        if (j.a((Object) maaGetRemarksResponseBody.getInfo(), (Object) "OK")) {
            this.i.b(maaGetRemarksResponseBody.getContent());
            this.s.b(maaGetRemarksResponseBody.getContent());
        } else {
            this.i.b(new ArrayList<>());
            this.s.b(new ArrayList<>());
        }
        this.f.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.v;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(new ArrayList<>());
        this.s.b(new ArrayList<>());
        this.f.b(false);
    }

    public final void a(String str) {
        ArrayList arrayList;
        j.c(str, "code");
        this.w.b(false);
        u();
        ArrayList<MaaRemarks> arrayListA = this.s.a();
        if (arrayListA != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayListA) {
                if (((MaaRemarks) obj).getRemarkCode() == Integer.parseInt(str)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            this.i.b(new ArrayList<>());
            this.w.b(true);
        } else {
            this.i.b(new ArrayList<>(arrayList3));
        }
    }

    public final void q() {
        this.x.b(BuildConfig.FLAVOR);
        u();
        this.w.b(false);
        this.i.b(this.s.a());
    }

    public final void a(Context context) {
        j.c(context, "context");
        kotlinx.coroutines.f.a(this, null, null, new a(context, null), 3, null);
    }

    public final void r() {
        ArrayList<String> arrayListA = this.k.a();
        if (arrayListA != null) {
            File fileA = this.m.a();
            if (fileA == null) {
                j.a();
            }
            j.a((Object) fileA, "compressedImage.value!!");
            arrayListA.add(fileA.getName());
        }
        s();
    }

    public final void s() {
        Boolean boolA = this.f.a();
        if (boolA == null) {
            j.a();
        }
        if (!boolA.booleanValue()) {
            boolean z = true;
            this.f.b(true);
            HashMap map = new HashMap();
            String str = this.f12295c;
            MaaRemarks maaRemarksA = this.h.a();
            if (maaRemarksA == null) {
                j.a();
            }
            int remarkCode = maaRemarksA.getRemarkCode();
            String strA = this.o.a();
            if (strA != null && strA.length() != 0) {
                z = false;
            }
            String strA2 = z ? null : this.o.a();
            ArrayList<String> arrayListA = this.k.a();
            if (arrayListA == null) {
                j.a();
            }
            j.a((Object) arrayListA, "imagesName.value!!");
            MaaSetRemarksRequestBody maaSetRemarksRequestBody = new MaaSetRemarksRequestBody(str, remarkCode, new TempRemarksData(strA2, arrayListA));
            MaaDropoffApi maaDropoffApi = this.f12293a;
            if (maaDropoffApi == null) {
                j.b("dropoffApi");
            }
            String strA3 = this.p.a();
            if (strA3 == null) {
                strA3 = BuildConfig.FLAVOR;
            }
            this.e = maaDropoffApi.a(strA3, maaSetRemarksRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        }
        io.b.b.a aVar = this.f12296d;
        if (aVar != null) {
            io.b.b.b bVar = this.e;
            if (bVar == null) {
                j.a();
            }
            aVar.a(bVar);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<CommonResponse> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaRemarksViewModel maaRemarksViewModel = MaaRemarksViewModel.this;
            j.a((Object) commonResponse, "it");
            maaRemarksViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaRemarksViewModel maaRemarksViewModel = MaaRemarksViewModel.this;
            j.a((Object) th, "it");
            maaRemarksViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.g.b(true);
        }
        this.f.b(false);
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.v;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.f.b(false);
    }

    public final void t() {
        MediaType.f18182a.b("application/json");
        MultipartBody.a aVarA = new MultipartBody.a(null, 1, null).a(MultipartBody.e);
        File fileA = this.m.a();
        String path = fileA != null ? fileA.getPath() : null;
        RequestBody.a aVar = RequestBody.g;
        MediaType mediaTypeB = MediaType.f18182a.b("application/octet-stream");
        File fileA2 = this.m.a();
        MultipartBody multipartBodyA = aVarA.a("file", path, aVar.a(mediaTypeB, new File(fileA2 != null ? fileA2.getPath() : null))).a();
        MaaDropoffApi maaDropoffApi = this.f12293a;
        if (maaDropoffApi == null) {
            j.b("dropoffApi");
        }
        String strA = this.p.a();
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        io.b.b.b bVarA = maaDropoffApi.a(strA, this.t.getAgentStaffId(), multipartBodyA).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
        this.e = bVarA;
        io.b.b.a aVar2 = this.f12296d;
        if (aVar2 != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar2.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<MaaResponseBody> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(MaaResponseBody maaResponseBody) {
            MaaRemarksViewModel maaRemarksViewModel = MaaRemarksViewModel.this;
            j.a((Object) maaResponseBody, "it");
            maaRemarksViewModel.a(maaResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bu$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaRemarksViewModel maaRemarksViewModel = MaaRemarksViewModel.this;
            j.a((Object) th, "it");
            maaRemarksViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaResponseBody maaResponseBody) {
        if (j.a((Object) maaResponseBody.getInfo(), (Object) "OK")) {
            this.g.b(true);
        }
        this.f.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.v;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.f.b(false);
    }

    public final void c(String str) {
        j.c(str, "data");
        this.n.b(str);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12296d;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getAa() {
        return this.y;
    }
}

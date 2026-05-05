package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import c.h;
import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.response.MaaResponseBody;
import id.anteraja.maa.agent.model.response.TotalTransactionResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.zelory.compressor.Compressor;
import id.zelory.compressor.constraint.Compression;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 m2\u00020\u00012\u00020\u0002:\u0001mB\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010V\u001a\u00020WJ\u000e\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020ZJ\u0006\u0010[\u001a\u00020WJ\u0006\u0010\\\u001a\u000201J\u0006\u0010]\u001a\u000201J\u000e\u0010^\u001a\u00020W2\u0006\u0010_\u001a\u00020`J\u000e\u0010a\u001a\u00020W2\u0006\u0010b\u001a\u00020cJ\u000e\u0010d\u001a\u00020W2\u0006\u0010_\u001a\u00020`J\u000e\u0010e\u001a\u00020W2\u0006\u0010b\u001a\u00020fJ\u0006\u0010g\u001a\u00020WJ\u000e\u0010h\u001a\u00020W2\u0006\u0010i\u001a\u00020\fJ\u000e\u0010j\u001a\u00020W2\u0006\u0010k\u001a\u00020\fJ\u0006\u0010l\u001a\u00020WR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000eR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000eR\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000eR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000eR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u000eR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000eR\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u000eR\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002010\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u000eR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u000eR\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u000eR\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000eR\"\u00109\u001a\n ;*\u0004\u0018\u00010:0:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u0002010\u000b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u000eR\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u000eR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u000eR\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u000eR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u000b¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u000eR\u001c\u0010K\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u000eR\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u000e¨\u0006n"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSetorCashViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "bankName", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getBankName", "()Landroidx/lifecycle/MutableLiveData;", "bankNameError", "getBankNameError", "capturedImage", "Lcom/esafirm/imagepicker/model/Image;", "getCapturedImage", "cash", "getCash", "cashClean", "getCashClean", "cashError", "getCashError", "compressedImage", "Ljava/io/File;", "getCompressedImage", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "curCashInPlaceBalance", BuildConfig.FLAVOR, "getCurCashInPlaceBalance", "dateError", "getDateError", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "getErrorMessage", "failedMsg", "getFailedMsg", "imageURI", "getImageURI", "initialCashInPlace", "getInitialCashInPlace", "isPastMinTreshold", BuildConfig.FLAVOR, "isProgressRunning", "mBeritaAcara", "getMBeritaAcara", "mBeritaAcaraError", "getMBeritaAcaraError", "mDate", "getMDate", "maxDate", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "getMaxDate", "()Ljava/util/Calendar;", "setMaxDate", "(Ljava/util/Calendar;)V", "onSetorCashSucced", "getOnSetorCashSucced", "operatorName", "getOperatorName", "operatorNameError", "getOperatorNameError", "picName", "getPicName", "picNameVisibility", BuildConfig.FLAVOR, "getPicNameVisibility", "standardDate", "getStandardDate", "()Ljava/lang/String;", "setStandardDate", "(Ljava/lang/String;)V", "statusInfo", "getStatusInfo", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tfCode", "getTfCode", "clearImageProof", BuildConfig.FLAVOR, "compressImageFile", "context", "Landroid/content/Context;", "getSetorAmount", "isMinTresholdValid", "isSetorValid", "onGetAmountFailed", "e", BuildConfig.FLAVOR, "onGetAmountSuccess", "response", "Lid/anteraja/maa/agent/model/response/TotalTransactionResponseBody;", "onSetorCashFailed", "onSetorCashSuccesss", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "resetDate", "setPicUpload", "data", "setSelectedDate", "d", "setorCash", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSetorCashViewModel extends MaaAgentViewModel implements CoroutineScope {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12357b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12358a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12360d;
    private String t;
    private final w<String> e = new w<>();
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<String> h = new w<>();
    private final w<String> i = new w<>();
    private final w<String> j = new w<>();
    private final w<String> k = new w<>();
    private final w<String> l = new w<>();
    private final w<String> m = new w<>();
    private final w<String> n = new w<>();
    private final w<String> o = new w<>();
    private final w<String> p = new w<>();
    private final w<String> q = new w<>();
    private final w<String> r = new w<>();
    private final w<String> s = new w<>();
    private final w<Double> u = new w<>(Double.valueOf(0.0d));
    private final w<Double> v = new w<>();
    private final w<Boolean> w = new w<>(false);
    private final w<String> x = new w<>();
    private final w<Image> y = new w<>();
    private final w<File> z = new w<>();
    private final w<String> A = new w<>(null);
    private final w<Integer> B = new w<>(8);
    private final w<Boolean> C = new w<>(false);
    private final w<Boolean> D = new w<>();
    private Calendar E = Calendar.getInstance();
    private final CoroutineContext F = Dispatchers.a();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaSetorCashViewModel.kt", c = {237}, d = "invokeSuspend", e = "id.anteraja.maa.agent.viewmodel.MaaSetorCashViewModel$compressImageFile$1")
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12362b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f12364d;
        private CoroutineScope e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, Continuation continuation) {
            super(2, continuation);
            this.f12364d = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((b) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            b bVar = MaaSetorCashViewModel.this.new b(this.f12364d, continuation);
            bVar.e = (CoroutineScope) obj;
            return bVar;
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lid/zelory/compressor/constraint/Compression;", "invoke"}, k = 3, mv = {1, 1, 15})
        static final class a extends Lambda implements Function1<Compression, v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f12365a = new a();

            a() {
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
            int i = this.f12362b;
            if (i == 0) {
                p.a(obj);
                CoroutineScope coroutineScope = this.e;
                Compressor compressor = Compressor.f11095a;
                Context context = this.f12364d;
                Image imageA = MaaSetorCashViewModel.this.r().a();
                if (imageA == null) {
                    j.a();
                }
                File file = new File(imageA.getF4495d());
                a aVar = a.f12365a;
                this.f12361a = coroutineScope;
                this.f12362b = 1;
                obj = Compressor.a(compressor, context, file, null, aVar, this, 4, null);
                if (obj == objA) {
                    return objA;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            MaaSetorCashViewModel.this.s().a((File) obj);
            return v.f17480a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSetorCashViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final w<String> b() {
        return this.e;
    }

    public final w<String> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.g;
    }

    public final w<String> f() {
        return this.h;
    }

    public final w<String> g() {
        return this.j;
    }

    public final w<String> h() {
        return this.k;
    }

    public final w<String> i() {
        return this.l;
    }

    public final w<String> j() {
        return this.m;
    }

    public final w<String> k() {
        return this.n;
    }

    public final w<String> l() {
        return this.o;
    }

    public final w<String> m() {
        return this.q;
    }

    public final w<String> n() {
        return this.r;
    }

    public final w<Double> o() {
        return this.u;
    }

    public final w<Double> p() {
        return this.v;
    }

    public final w<Boolean> q() {
        return this.w;
    }

    public final w<Image> r() {
        return this.y;
    }

    public final w<File> s() {
        return this.z;
    }

    public final w<String> t() {
        return this.A;
    }

    public final w<Integer> u() {
        return this.B;
    }

    public final void v() {
        this.r.b((String) null);
        this.t = (String) null;
        this.n.b((String) null);
        this.o.b((String) null);
    }

    public final void a(String str) {
        j.c(str, "d");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        Date date = (Date) null;
        this.r.b(str);
        try {
            date = simpleDateFormat.parse(this.r.a());
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
        if (date == null) {
            j.a();
        }
        Calendar calendar = this.E;
        j.a((Object) calendar, "maxDate");
        if (!date.after(calendar.getTime())) {
            this.t = simpleDateFormat2.format(date);
        } else {
            v();
        }
    }

    public final void w() {
        if (!j.a((Object) this.C.a(), (Object) false) || this.t == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.t != null) {
            d.a.a.a("date: ").a(this.t, new Object[0]);
            MaaAgentApi maaAgentApi = this.f12358a;
            if (maaAgentApi == null) {
                j.b("agentApi");
            }
            String str = this.t;
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            io.b.b.b bVarA = maaAgentApi.e(str, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(map), new d(map));
            this.f12360d = bVarA;
            io.b.b.a aVar = this.f12359c;
            if (aVar != null) {
                if (bVarA == null) {
                    j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/TotalTransactionResponseBody;", "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/MaaSetorCashViewModel$getSetorAmount$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<TotalTransactionResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12367b;

        c(HashMap map) {
            this.f12367b = map;
        }

        @Override // io.b.d.d
        public final void a(TotalTransactionResponseBody totalTransactionResponseBody) {
            MaaSetorCashViewModel maaSetorCashViewModel = MaaSetorCashViewModel.this;
            j.a((Object) totalTransactionResponseBody, "it");
            maaSetorCashViewModel.a(totalTransactionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/MaaSetorCashViewModel$getSetorAmount$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12369b;

        d(HashMap map) {
            this.f12369b = map;
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSetorCashViewModel maaSetorCashViewModel = MaaSetorCashViewModel.this;
            j.a((Object) th, "it");
            maaSetorCashViewModel.a(th);
        }
    }

    public final void a(TotalTransactionResponseBody totalTransactionResponseBody) {
        j.c(totalTransactionResponseBody, "response");
        if (totalTransactionResponseBody.getStatus() == 0) {
            String message = totalTransactionResponseBody.getContent().getMessage();
            if (message == null || message.length() == 0) {
                this.o.b(String.valueOf(totalTransactionResponseBody.getContent().getTotal()));
                w<String> wVar = this.n;
                Context contextA = CommonLib.f16471b.a();
                int i = b.l.bd;
                Object[] objArr = new Object[1];
                StringUtils stringUtils = StringUtils.f16651a;
                String strA = this.o.a();
                if (strA == null) {
                    strA = "0";
                }
                objArr[0] = stringUtils.d(strA);
                wVar.b(contextA.getString(i, objArr));
                this.s.b(totalTransactionResponseBody.getContent().getTfCode());
                return;
            }
        }
        this.j.b(totalTransactionResponseBody.getContent().getMessage());
        v();
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        if (th instanceof h) {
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
                    this.k.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.j;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.C.b(false);
    }

    public final void x() {
        Boolean boolA = this.C.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.C.b(true);
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        MediaType.f18182a.b("application/json");
        MultipartBody.a aVarA = new MultipartBody.a(null, 1, null).a(MultipartBody.e);
        String strA = this.m.a();
        String str = BuildConfig.FLAVOR;
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        MultipartBody.a aVarA2 = aVarA.a("pic", strA);
        String strA2 = this.s.a();
        if (strA2 == null) {
            strA2 = BuildConfig.FLAVOR;
        }
        MultipartBody.a aVarA3 = aVarA2.a("transfer_code", strA2);
        String strA3 = this.l.a();
        if (strA3 == null) {
            strA3 = BuildConfig.FLAVOR;
        }
        MultipartBody.a aVarA4 = aVarA3.a("bank_transfer_name", strA3);
        String strA4 = this.o.a();
        if (strA4 == null) {
            strA4 = BuildConfig.FLAVOR;
        }
        MultipartBody.a aVarA5 = aVarA4.a("amount", strA4);
        String str2 = this.t;
        if (str2 != null) {
            str = str2;
        }
        MultipartBody.a aVarA6 = aVarA5.a("transaction_date", str);
        File fileA = this.z.a();
        String name = fileA != null ? fileA.getName() : null;
        RequestBody.a aVar = RequestBody.g;
        MediaType mediaTypeB = MediaType.f18182a.b("application/octet-stream");
        File fileA2 = this.z.a();
        MultipartBody multipartBodyA = aVarA6.a("file", name, aVar.a(mediaTypeB, new File(fileA2 != null ? fileA2.getPath() : null))).a();
        MaaAgentApi maaAgentApi = this.f12358a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(agentStaffId, multipartBodyA).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        this.f12360d = bVarA;
        io.b.b.a aVar2 = this.f12359c;
        if (aVar2 != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar2.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<MaaResponseBody> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(MaaResponseBody maaResponseBody) {
            MaaSetorCashViewModel maaSetorCashViewModel = MaaSetorCashViewModel.this;
            j.a((Object) maaResponseBody, "it");
            maaSetorCashViewModel.a(maaResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cg$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSetorCashViewModel maaSetorCashViewModel = MaaSetorCashViewModel.this;
            j.a((Object) th, "it");
            maaSetorCashViewModel.b(th);
        }
    }

    public final void a(MaaResponseBody maaResponseBody) {
        j.c(maaResponseBody, "response");
        this.A.b(maaResponseBody.getContent());
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.j;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.C.b(false);
    }

    public final void c(String str) {
        j.c(str, "data");
        this.x.b(str);
        w<String> wVar = this.q;
        Image imageA = this.y.a();
        wVar.b(imageA != null ? imageA.getF4494c() : null);
        this.B.b(0);
    }

    public final void a(Context context) {
        j.c(context, "context");
        kotlinx.coroutines.f.a(this, null, null, new b(context, null), 3, null);
    }

    public final void y() {
        this.x.b((String) null);
        this.q.b(BuildConfig.FLAVOR);
        this.y.b((Image) null);
        this.z.b((File) null);
        this.B.b(8);
    }

    public final boolean z() {
        String string;
        this.f.b(BuildConfig.FLAVOR);
        this.g.b(BuildConfig.FLAVOR);
        this.h.b(BuildConfig.FLAVOR);
        this.i.b(BuildConfig.FLAVOR);
        this.j.b(BuildConfig.FLAVOR);
        String strA = this.r.a();
        if (strA == null || strA.length() == 0) {
            this.e.b("Tanggal Transaksi harus diisi");
            return false;
        }
        String strA2 = this.m.a();
        String string2 = null;
        if (strA2 != null) {
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA2).toString();
        } else {
            string = null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.f.b(CommonLib.f16471b.a().getString(b.l.U));
            return false;
        }
        String strA3 = this.l.a();
        if (strA3 != null) {
            Objects.requireNonNull(strA3, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = kotlin.text.n.b((CharSequence) strA3).toString();
        }
        String str2 = string2;
        if (str2 == null || str2.length() == 0) {
            this.g.b(CommonLib.f16471b.a().getString(b.l.G));
            return false;
        }
        String strA4 = this.o.a();
        if (strA4 == null || strA4.length() == 0) {
            this.h.b(CommonLib.f16471b.a().getString(b.l.O));
            return false;
        }
        String strA5 = this.q.a();
        if (strA5 == null || strA5.length() == 0) {
            this.j.b(CommonLib.f16471b.a().getString(b.l.Y));
            return false;
        }
        if (!A()) {
            return true;
        }
        this.w.b(true);
        return false;
    }

    public final boolean A() {
        Double dA = this.v.a();
        if (dA != null) {
            double dDoubleValue = (int) dA.doubleValue();
            String strA = this.o.a();
            d = dDoubleValue - (strA != null ? Double.parseDouble(strA) : 0.0d);
        }
        Double dA2 = this.u.a();
        if (dA2 == null) {
            j.a();
        }
        return d < ((double) ((int) dA2.doubleValue()));
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF16776c() {
        return this.F;
    }
}

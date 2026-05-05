package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.w;
import c.h;
import com.a.a.a.k;
import com.esafirm.imagepicker.model.Image;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.CashDetail;
import id.anteraja.maa.agent.model.request.CashOpnameReq;
import id.anteraja.maa.agent.model.request.CashOpnameResp;
import id.anteraja.maa.agent.model.request.CashType;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.utils.StringUtils;
import id.zelory.compressor.Compressor;
import id.zelory.compressor.constraint.Compression;
import id.zelory.compressor.constraint.f;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.text.n;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import net.sqlcipher.database.SQLiteDatabase;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0088\u0001\u001a\u00030\u0089\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001J\u0007\u0010\u008c\u0001\u001a\u00020OJ\u0012\u0010\u008d\u0001\u001a\u00030\u0089\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u0012\u0010\u0090\u0001\u001a\u00030\u0089\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001J\u0012\u0010\u0093\u0001\u001a\u00030\u0089\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u0012\u0010\u0094\u0001\u001a\u00030\u0089\u00012\b\u0010\u0091\u0001\u001a\u00030\u0095\u0001J\b\u0010\u0096\u0001\u001a\u00030\u0089\u0001J\b\u0010\u0097\u0001\u001a\u00030\u0089\u0001J!\u0010\u0098\u0001\u001a\u00030\u0089\u00012\u0017\u0010\u0099\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00050dj\b\u0012\u0004\u0012\u00020\u0005`eJ\u0011\u0010\u009a\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u0005J\u0011\u0010\u009c\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u0005J\b\u0010\u009e\u0001\u001a\u00030\u0089\u0001J\b\u0010\u009f\u0001\u001a\u00030\u0089\u0001J\b\u0010 \u0001\u001a\u00030\u0089\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u001a\u0010'\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0014R\u0014\u0010.\u001a\u00020/X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0014R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0014R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0014R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0014R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0014R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0014R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0014R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0014R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0014R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0014R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0014R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0014R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0014R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u0011¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0014R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0014R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0014R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0014R\u001a\u0010V\u001a\u00020WX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\\\u001a\n ^*\u0004\u0018\u00010]0]X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR+\u0010c\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010dj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`e0\u0011¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0014R\u001c\u0010g\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010*R\u0010\u0010j\u001a\u0004\u0018\u00010kX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u0014R\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020O0\u0011¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0014R\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\bq\u0010\u0014R\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\bs\u0010\u0014R\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0014R\u0017\u0010v\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0014R\u0017\u0010x\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u0014R\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\b{\u0010\u0014R\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0014R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0014R\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0014R\u0019\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0014R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0014R\u0019\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u0011¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0014¨\u0006¡\u0001"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/CashOpnameViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "COIN", BuildConfig.FLAVOR, "getCOIN", "()Ljava/lang/String;", "PAPER", "getPAPER", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "capturedImage", "Landroidx/lifecycle/MutableLiveData;", "Lcom/esafirm/imagepicker/model/Image;", "getCapturedImage", "()Landroidx/lifecycle/MutableLiveData;", "cash100", "getCash100", "cash100k", "getCash100k", "cash10k", "getCash10k", "cash200", "getCash200", "cash20k", "getCash20k", "cash2k", "getCash2k", "cash500", "getCash500", "cash50k", "getCash50k", "cash5k", "getCash5k", "cashOpId", "getCashOpId", "setCashOpId", "(Ljava/lang/String;)V", "compressedImage", "Ljava/io/File;", "getCompressedImage", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "disposable", "Lio/reactivex/disposables/Disposable;", "errCash100", "getErrCash100", "errCash100k", "getErrCash100k", "errCash10k", "getErrCash10k", "errCash1k", "getErrCash1k", "errCash200", "getErrCash200", "errCash20k", "getErrCash20k", "errCash2k", "getErrCash2k", "errCash500", "getErrCash500", "errCash50k", "getErrCash50k", "errCash5k", "getErrCash5k", "errDate", "getErrDate", "errMsg", "getErrMsg", "imageURI", "getImageURI", "isProgressRunning", BuildConfig.FLAVOR, "lgCash1k", "getLgCash1k", "lmCash1k", "getLmCash1k", "mDate", "getMDate", "mTotal", BuildConfig.FLAVOR, "getMTotal", "()I", "setMTotal", "(I)V", "maxDate", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "getMaxDate", "()Ljava/util/Calendar;", "setMaxDate", "(Ljava/util/Calendar;)V", "selectedCash", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getSelectedCash", "standardDate", "getStandardDate", "setStandardDate", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "totalCash", "getTotalCash", "uploadSuccess", "getUploadSuccess", "vAddCash1", "getVAddCash1", "vAddCash2", "getVAddCash2", "vCash100", "getVCash100", "vCash100k", "getVCash100k", "vCash10k", "getVCash10k", "vCash1k", "getVCash1k", "vCash200", "getVCash200", "vCash20k", "getVCash20k", "vCash2k", "getVCash2k", "vCash500", "getVCash500", "vCash50k", "getVCash50k", "vCash5k", "getVCash5k", "compressImageFile", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "isDataValid", "onSetorCashOpFailed", "e", BuildConfig.FLAVOR, "onSetorCashOpSuccess", "response", "Lid/anteraja/maa/agent/model/request/CashOpnameResp;", "onUploadCashOpFailed", "onUploadCashOpSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "resetDate", "resetForm", "setCashDetailsForm", "cashType", "setPicProve", "data", "setSelectedDate", "d", "setorCashOpname", "sumCash", "uploadOpProve", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CashOpnameViewModel extends MaaAgentViewModel implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12320a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.a f12323d;
    private io.b.b.b e;
    private String k;
    private int l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12321b = "PAPER";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12322c = "COIN";
    private final w<ArrayList<String>> f = new w<>();
    private final w<String> g = new w<>();
    private final w<Image> h = new w<>();
    private final w<File> i = new w<>();
    private Calendar j = Calendar.getInstance();
    private String m = BuildConfig.FLAVOR;
    private final w<String> n = new w<>();
    private final w<Integer> o = new w<>(0);
    private final w<Integer> p = new w<>(8);
    private final w<Integer> q = new w<>(8);
    private final w<Integer> r = new w<>(8);
    private final w<Integer> s = new w<>(8);
    private final w<Integer> t = new w<>(8);
    private final w<Integer> u = new w<>(8);
    private final w<Integer> v = new w<>(8);
    private final w<Integer> w = new w<>(8);
    private final w<Integer> x = new w<>(8);
    private final w<Integer> y = new w<>(8);
    private final w<Integer> z = new w<>(8);
    private final w<String> A = new w<>();
    private final w<String> B = new w<>();
    private final w<String> C = new w<>();
    private final w<String> D = new w<>();
    private final w<String> E = new w<>();
    private final w<String> F = new w<>();
    private final w<String> G = new w<>();
    private final w<String> H = new w<>();
    private final w<String> I = new w<>();
    private final w<String> J = new w<>();
    private final w<String> K = new w<>();
    private final w<String> L = new w<>();
    private final w<String> M = new w<>();
    private final w<String> N = new w<>();
    private final w<String> O = new w<>();
    private final w<String> P = new w<>();
    private final w<String> Q = new w<>();
    private final w<String> R = new w<>();
    private final w<String> S = new w<>();
    private final w<String> T = new w<>();
    private final w<String> U = new w<>();
    private final w<String> V = new w<>();
    private final w<String> W = new w<>();
    private final w<String> X = new w<>();
    private final w<Boolean> Y = new w<>(false);
    private final w<Boolean> Z = new w<>(false);
    private final CoroutineContext aa = Dispatchers.a();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "CashOpnameViewModel.kt", c = {259}, d = "invokeSuspend", e = "id.anteraja.maa.agent.viewmodel.CashOpnameViewModel$compressImageFile$1")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12325b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f12327d;
        private CoroutineScope e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation continuation) {
            super(2, continuation);
            this.f12327d = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            a aVar = CashOpnameViewModel.this.new a(this.f12327d, continuation);
            aVar.e = (CoroutineScope) obj;
            return aVar;
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.f.c$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lid/zelory/compressor/constraint/Compression;", "invoke"}, k = 3, mv = {1, 1, 15})
        static final class C0240a extends Lambda implements Function1<Compression, v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0240a f12328a = new C0240a();

            C0240a() {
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
                f.a(compression, 102400L, 0, 0, 6, null);
            }
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            Object objA = kotlin.coroutines.intrinsics.b.a();
            int i = this.f12325b;
            if (i == 0) {
                p.a(obj);
                CoroutineScope coroutineScope = this.e;
                Compressor compressor = Compressor.f11095a;
                Context context = this.f12327d;
                Image imageA = CashOpnameViewModel.this.e().a();
                if (imageA == null) {
                    j.a();
                }
                File file = new File(imageA.getF4495d());
                C0240a c0240a = C0240a.f12328a;
                this.f12324a = coroutineScope;
                this.f12325b = 1;
                obj = Compressor.a(compressor, context, file, null, c0240a, this, 4, null);
                if (obj == objA) {
                    return objA;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            CashOpnameViewModel.this.f().a((File) obj);
            return v.f17480a;
        }
    }

    public final w<ArrayList<String>> b() {
        return this.f;
    }

    public final w<String> c() {
        return this.g;
    }

    public final w<Image> e() {
        return this.h;
    }

    public final w<File> f() {
        return this.i;
    }

    public final w<String> g() {
        return this.n;
    }

    public final w<Integer> h() {
        return this.o;
    }

    public final w<Integer> i() {
        return this.p;
    }

    public final w<Integer> j() {
        return this.q;
    }

    public final w<Integer> k() {
        return this.r;
    }

    public final w<Integer> l() {
        return this.s;
    }

    public final w<Integer> m() {
        return this.t;
    }

    public final w<Integer> n() {
        return this.u;
    }

    public final w<Integer> o() {
        return this.v;
    }

    public final w<Integer> p() {
        return this.w;
    }

    public final w<Integer> q() {
        return this.x;
    }

    public final w<Integer> r() {
        return this.y;
    }

    public final w<Integer> s() {
        return this.z;
    }

    public final w<String> t() {
        return this.A;
    }

    public final w<String> u() {
        return this.B;
    }

    public final w<String> v() {
        return this.C;
    }

    public final w<String> w() {
        return this.D;
    }

    public final w<String> x() {
        return this.E;
    }

    public final w<String> y() {
        return this.F;
    }

    public final w<String> z() {
        return this.G;
    }

    public final w<String> A() {
        return this.H;
    }

    public final w<String> B() {
        return this.I;
    }

    public final w<String> C() {
        return this.J;
    }

    public final w<String> D() {
        return this.K;
    }

    public final w<String> E() {
        return this.L;
    }

    public final w<String> F() {
        return this.M;
    }

    public final w<String> G() {
        return this.N;
    }

    public final w<String> H() {
        return this.O;
    }

    public final w<String> I() {
        return this.P;
    }

    public final w<String> J() {
        return this.Q;
    }

    public final w<String> K() {
        return this.R;
    }

    public final w<String> L() {
        return this.S;
    }

    public final w<String> M() {
        return this.T;
    }

    public final w<String> N() {
        return this.U;
    }

    public final w<String> O() {
        return this.V;
    }

    public final w<String> P() {
        return this.W;
    }

    public final w<String> Q() {
        return this.X;
    }

    public final w<Boolean> R() {
        return this.Z;
    }

    public final void a(String str) {
        j.c(str, "d");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        Date date = (Date) null;
        this.A.b(str);
        try {
            date = simpleDateFormat.parse(this.A.a());
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
        if (date == null) {
            j.a();
        }
        Calendar calendar = this.j;
        j.a((Object) calendar, "maxDate");
        if (!date.after(calendar.getTime())) {
            this.k = simpleDateFormat2.format(date);
        } else {
            S();
        }
    }

    public final void S() {
        this.A.b((String) null);
        this.k = (String) null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(ArrayList<String> arrayList) {
        j.c(arrayList, "cashType");
        this.f.b(arrayList);
        T();
        this.o.b(8);
        this.p.b(0);
        for (String str : arrayList) {
            switch (str.hashCode()) {
                case 48625:
                    if (str.equals("100")) {
                        this.z.b(0);
                    }
                    break;
                case 49586:
                    if (str.equals("200")) {
                        this.y.b(0);
                    }
                    break;
                case 52469:
                    if (str.equals("500")) {
                        this.x.b(0);
                    }
                    break;
                case 46670579:
                    if (str.equals("1.000")) {
                        this.w.b(0);
                    }
                    break;
                case 47594100:
                    if (str.equals("2.000")) {
                        this.v.b(0);
                    }
                    break;
                case 50364663:
                    if (str.equals("5.000")) {
                        this.u.b(0);
                    }
                    break;
                case 1448575457:
                    if (str.equals("10.000")) {
                        this.t.b(0);
                    }
                    break;
                case 1477204608:
                    if (str.equals("20.000")) {
                        this.s.b(0);
                    }
                    break;
                case 1563092061:
                    if (str.equals("50.000")) {
                        this.r.b(0);
                    }
                    break;
                case 1957953715:
                    if (str.equals("100.000")) {
                        this.q.b(0);
                    }
                    break;
            }
        }
    }

    public final void T() {
        this.o.b(0);
        this.p.b(8);
        this.q.b(8);
        this.r.b(8);
        this.s.b(8);
        this.t.b(8);
        this.u.b(8);
        this.v.b(8);
        this.w.b(8);
        this.x.b(8);
        this.y.b(8);
        this.z.b(8);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:139:0x022f A[PHI: r3
      0x022f: PHI (r3v7 int) = (r3v5 int), (r3v5 int), (r3v5 int), (r3v6 int), (r3v5 int), (r3v5 int), (r3v5 int), (r3v5 int), (r3v5 int), (r3v5 int) binds: [B:138:0x022d, B:126:0x01fd, B:114:0x01cd, B:102:0x019b, B:80:0x0140, B:68:0x010e, B:56:0x00dc, B:44:0x00aa, B:32:0x0078, B:19:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U() {
        /*
            Method dump skipped, instruction units count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.CashOpnameViewModel.U():void");
    }

    public final void c(String str) {
        j.c(str, "data");
        this.g.b(str);
    }

    public final void a(Context context) {
        j.c(context, "context");
        kotlinx.coroutines.f.a(this, null, null, new a(context, null), 3, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean V() {
        int i;
        int i2;
        int i3;
        int i4;
        this.X.b((String) null);
        this.N.b((String) null);
        this.O.b((String) null);
        this.P.b((String) null);
        this.Q.b((String) null);
        this.R.b((String) null);
        this.S.b((String) null);
        this.T.b((String) null);
        this.U.b((String) null);
        this.V.b((String) null);
        this.W.b((String) null);
        String strA = this.A.a();
        if (strA == null || n.a((CharSequence) strA)) {
            this.X.b("Tanggal harus diisi");
            this.n.b("Harap lengkapi data");
            return false;
        }
        ArrayList<String> arrayListA = this.f.a();
        if (arrayListA == null || arrayListA.isEmpty()) {
            this.n.b("Harap tambahkan cash detail");
            return false;
        }
        ArrayList<String> arrayListA2 = this.f.a();
        if (arrayListA2 != null) {
            i = 0;
            for (String str : arrayListA2) {
                switch (str.hashCode()) {
                    case 48625:
                        if (str.equals("100")) {
                            String strA2 = this.L.a();
                            if ((strA2 == null || n.a((CharSequence) strA2)) || j.a((Object) this.L.a(), (Object) "0")) {
                                this.W.b("koin harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i2 = Integer.parseInt(String.valueOf(this.L.a())) * 100;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 49586:
                        if (str.equals("200")) {
                            String strA3 = this.K.a();
                            if ((strA3 == null || n.a((CharSequence) strA3)) || j.a((Object) this.K.a(), (Object) "0")) {
                                this.V.b("koin harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i2 = Integer.parseInt(String.valueOf(this.K.a())) * 200;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 52469:
                        if (str.equals("500")) {
                            String strA4 = this.J.a();
                            if ((strA4 == null || n.a((CharSequence) strA4)) || j.a((Object) this.J.a(), (Object) "0")) {
                                this.U.b("koin harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i2 = Integer.parseInt(String.valueOf(this.J.a())) * 500;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 46670579:
                        if (str.equals("1.000")) {
                            String strA5 = this.I.a();
                            int i5 = (((strA5 == null || n.a((CharSequence) strA5)) || j.a((Object) this.I.a(), (Object) "0")) ? 0 : Integer.parseInt(String.valueOf(this.I.a())) * k.DEFAULT_IMAGE_TIMEOUT_MS) + 0;
                            String strA6 = this.H.a();
                            i2 = i5 + (((strA6 == null || n.a((CharSequence) strA6)) || j.a((Object) this.H.a(), (Object) "0")) ? 0 : Integer.parseInt(String.valueOf(this.H.a())) * k.DEFAULT_IMAGE_TIMEOUT_MS);
                            if (i2 == 0) {
                                this.T.b("lembar / koin harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i + i2;
                            }
                            i += i2;
                        } else {
                            continue;
                        }
                        break;
                    case 47594100:
                        if (str.equals("2.000")) {
                            String strA7 = this.G.a();
                            if ((strA7 == null || n.a((CharSequence) strA7)) || j.a((Object) this.G.a(), (Object) "0")) {
                                this.S.b("lembar harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i2 = Integer.parseInt(String.valueOf(this.G.a())) * 2000;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 50364663:
                        if (str.equals("5.000")) {
                            String strA8 = this.F.a();
                            if ((strA8 == null || n.a((CharSequence) strA8)) || j.a((Object) this.F.a(), (Object) "0")) {
                                this.R.b("lembar harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i2 = Integer.parseInt(String.valueOf(this.F.a())) * 5000;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 1448575457:
                        if (str.equals("10.000")) {
                            String strA9 = this.E.a();
                            if ((strA9 == null || n.a((CharSequence) strA9)) || j.a((Object) this.E.a(), (Object) "0")) {
                                this.Q.b("lembar harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i2 = Integer.parseInt(String.valueOf(this.E.a())) * ModuleDescriptor.MODULE_VERSION;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 1477204608:
                        if (str.equals("20.000")) {
                            String strA10 = this.D.a();
                            if ((strA10 == null || n.a((CharSequence) strA10)) || j.a((Object) this.D.a(), (Object) "0")) {
                                this.P.b("lembar harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i2 = Integer.parseInt(String.valueOf(this.D.a())) * 20000;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 1563092061:
                        if (str.equals("50.000")) {
                            String strA11 = this.C.a();
                            if ((strA11 == null || n.a((CharSequence) strA11)) || j.a((Object) this.C.a(), (Object) "0")) {
                                this.O.b("lembar harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i3 = Integer.parseInt(String.valueOf(this.C.a()));
                                i4 = SQLiteDatabase.SQLITE_MAX_LIKE_PATTERN_LENGTH;
                                i2 = i3 * i4;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 1957953715:
                        if (str.equals("100.000")) {
                            String strA12 = this.B.a();
                            if ((strA12 == null || n.a((CharSequence) strA12)) || j.a((Object) this.B.a(), (Object) "0")) {
                                this.N.b("lembar harus diisi");
                                this.n.b("Harap lengkapi data");
                                this.l = i;
                            } else {
                                i3 = Integer.parseInt(String.valueOf(this.B.a()));
                                i4 = 100000;
                                i2 = i3 * i4;
                                i += i2;
                            }
                        } else {
                            continue;
                        }
                        break;
                }
                return false;
            }
        }
        i = 0;
        this.l = i;
        if (this.i.a() != null) {
            return true;
        }
        this.n.b("Gambar masih kosong");
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void W() {
        Integer numC;
        Integer numC2;
        Integer numC3;
        Integer numC4;
        Integer numC5;
        Integer numC6;
        Integer numC7;
        Integer numC8;
        Integer numC9;
        Integer numC10;
        Integer numC11;
        Boolean boolA = this.Y.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.Y.b(true);
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayListA = this.f.a();
        if (arrayListA != null) {
            for (String str : arrayListA) {
                int iIntValue = 0;
                switch (str.hashCode()) {
                    case 48625:
                        if (str.equals("100")) {
                            CashType[] cashTypeArr = new CashType[1];
                            String str2 = this.f12322c;
                            String strA = this.L.a();
                            cashTypeArr[0] = new CashType(str2, (strA == null || (numC = n.c(strA)) == null) ? 0 : numC.intValue());
                            arrayList.add(new CashDetail(100, kotlin.collections.j.d(cashTypeArr)));
                        }
                        break;
                    case 49586:
                        if (str.equals("200")) {
                            CashType[] cashTypeArr2 = new CashType[1];
                            String str3 = this.f12322c;
                            String strA2 = this.K.a();
                            cashTypeArr2[0] = new CashType(str3, (strA2 == null || (numC2 = n.c(strA2)) == null) ? 0 : numC2.intValue());
                            arrayList.add(new CashDetail(200, kotlin.collections.j.d(cashTypeArr2)));
                        }
                        break;
                    case 52469:
                        if (str.equals("500")) {
                            CashType[] cashTypeArr3 = new CashType[1];
                            String str4 = this.f12322c;
                            String strA3 = this.J.a();
                            cashTypeArr3[0] = new CashType(str4, (strA3 == null || (numC3 = n.c(strA3)) == null) ? 0 : numC3.intValue());
                            arrayList.add(new CashDetail(500, kotlin.collections.j.d(cashTypeArr3)));
                        }
                        break;
                    case 46670579:
                        if (str.equals("1.000")) {
                            CashType[] cashTypeArr4 = new CashType[2];
                            String str5 = this.f12321b;
                            String strA4 = this.I.a();
                            cashTypeArr4[0] = new CashType(str5, (strA4 == null || (numC5 = n.c(strA4)) == null) ? 0 : numC5.intValue());
                            String str6 = this.f12322c;
                            String strA5 = this.H.a();
                            if (strA5 != null && (numC4 = n.c(strA5)) != null) {
                                iIntValue = numC4.intValue();
                            }
                            cashTypeArr4[1] = new CashType(str6, iIntValue);
                            arrayList.add(new CashDetail(k.DEFAULT_IMAGE_TIMEOUT_MS, kotlin.collections.j.d(cashTypeArr4)));
                        }
                        break;
                    case 47594100:
                        if (str.equals("2.000")) {
                            CashType[] cashTypeArr5 = new CashType[1];
                            String str7 = this.f12321b;
                            String strA6 = this.G.a();
                            cashTypeArr5[0] = new CashType(str7, (strA6 == null || (numC6 = n.c(strA6)) == null) ? 0 : numC6.intValue());
                            arrayList.add(new CashDetail(2000, kotlin.collections.j.d(cashTypeArr5)));
                        }
                        break;
                    case 50364663:
                        if (str.equals("5.000")) {
                            CashType[] cashTypeArr6 = new CashType[1];
                            String str8 = this.f12321b;
                            String strA7 = this.F.a();
                            cashTypeArr6[0] = new CashType(str8, (strA7 == null || (numC7 = n.c(strA7)) == null) ? 0 : numC7.intValue());
                            arrayList.add(new CashDetail(5000, kotlin.collections.j.d(cashTypeArr6)));
                        }
                        break;
                    case 1448575457:
                        if (str.equals("10.000")) {
                            CashType[] cashTypeArr7 = new CashType[1];
                            String str9 = this.f12321b;
                            String strA8 = this.E.a();
                            cashTypeArr7[0] = new CashType(str9, (strA8 == null || (numC8 = n.c(strA8)) == null) ? 0 : numC8.intValue());
                            arrayList.add(new CashDetail(ModuleDescriptor.MODULE_VERSION, kotlin.collections.j.d(cashTypeArr7)));
                        }
                        break;
                    case 1477204608:
                        if (str.equals("20.000")) {
                            CashType[] cashTypeArr8 = new CashType[1];
                            String str10 = this.f12321b;
                            String strA9 = this.D.a();
                            cashTypeArr8[0] = new CashType(str10, (strA9 == null || (numC9 = n.c(strA9)) == null) ? 0 : numC9.intValue());
                            arrayList.add(new CashDetail(20000, kotlin.collections.j.d(cashTypeArr8)));
                        }
                        break;
                    case 1563092061:
                        if (str.equals("50.000")) {
                            CashType[] cashTypeArr9 = new CashType[1];
                            String str11 = this.f12321b;
                            String strA10 = this.C.a();
                            cashTypeArr9[0] = new CashType(str11, (strA10 == null || (numC10 = n.c(strA10)) == null) ? 0 : numC10.intValue());
                            arrayList.add(new CashDetail(SQLiteDatabase.SQLITE_MAX_LIKE_PATTERN_LENGTH, kotlin.collections.j.d(cashTypeArr9)));
                        }
                        break;
                    case 1957953715:
                        if (str.equals("100.000")) {
                            CashType[] cashTypeArr10 = new CashType[1];
                            String str12 = this.f12321b;
                            String strA11 = this.B.a();
                            cashTypeArr10[0] = new CashType(str12, (strA11 == null || (numC11 = n.c(strA11)) == null) ? 0 : numC11.intValue());
                            arrayList.add(new CashDetail(100000, kotlin.collections.j.d(cashTypeArr10)));
                        }
                        break;
                }
            }
        }
        int i = this.l;
        String strA12 = this.k;
        if (strA12 == null) {
            strA12 = StringUtils.f16651a.a();
        }
        CashOpnameReq cashOpnameReq = new CashOpnameReq(i, strA12, arrayList);
        MaaAgentApi maaAgentApi = this.f12320a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(cashOpnameReq).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        this.e = bVarA;
        io.b.b.a aVar = this.f12323d;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/request/CashOpnameResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<CashOpnameResp> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(CashOpnameResp cashOpnameResp) {
            CashOpnameViewModel cashOpnameViewModel = CashOpnameViewModel.this;
            j.a((Object) cashOpnameResp, "it");
            cashOpnameViewModel.a(cashOpnameResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            CashOpnameViewModel cashOpnameViewModel = CashOpnameViewModel.this;
            j.a((Object) th, "it");
            cashOpnameViewModel.a(th);
        }
    }

    public final void a(CashOpnameResp cashOpnameResp) {
        j.c(cashOpnameResp, "response");
        if (j.a((Object) cashOpnameResp.getInfo(), (Object) "OK")) {
            this.m = cashOpnameResp.getContent().getCashId();
        }
        X();
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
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
                    this.n.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.n;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.Y.b(false);
    }

    public final void X() {
        MediaType.f18182a.b("application/json");
        MultipartBody.a aVarA = new MultipartBody.a(null, 1, null).a(MultipartBody.e);
        File fileA = this.i.a();
        String name = fileA != null ? fileA.getName() : null;
        RequestBody.a aVar = RequestBody.g;
        MediaType mediaTypeB = MediaType.f18182a.b("application/octet-stream");
        File fileA2 = this.i.a();
        MultipartBody multipartBodyA = aVarA.a("file", name, aVar.a(mediaTypeB, new File(fileA2 != null ? fileA2.getPath() : null))).a();
        MaaAgentApi maaAgentApi = this.f12320a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(this.m, multipartBodyA).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        this.e = bVarA;
        io.b.b.a aVar2 = this.f12323d;
        if (aVar2 != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar2.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<CommonResponse> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            CashOpnameViewModel cashOpnameViewModel = CashOpnameViewModel.this;
            j.a((Object) commonResponse, "it");
            cashOpnameViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.c$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            CashOpnameViewModel cashOpnameViewModel = CashOpnameViewModel.this;
            j.a((Object) th, "it");
            cashOpnameViewModel.b(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        j.c(commonResponse, "response");
        if (j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.Y.b(false);
            this.Z.b(true);
        }
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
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
                    this.n.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.n;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.Y.b(false);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF() {
        return this.aa;
    }
}

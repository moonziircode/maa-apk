package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.request.MaaTransferProofReqBody;
import id.anteraja.maa.agent.model.response.MaaCashflowDetails;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import io.b.d.d;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.aa, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0002J\u0010\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020-H\u0002J\u0006\u0010.\u001a\u00020%R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\r¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaBuktiSetorCashViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "amount", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAmount", "()Landroidx/lifecycle/MutableLiveData;", "bankName", "getBankName", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "getErrorMessage", "historyDetails", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "getHistoryDetails", "imageBinary", "Landroid/graphics/Bitmap;", "getImageBinary", "isFailedLoad", BuildConfig.FLAVOR, "isProgressRunning", "mBeritaAcara", "getMBeritaAcara", "progressVisibility", BuildConfig.FLAVOR, "getProgressVisibility", "transDate", "getTransDate", "getImageProof", BuildConfig.FLAVOR, "onGetImageProofFailed", "e", BuildConfig.FLAVOR, "onProgressFinish", "onProgressStart", "onRetrieveImagePodSuccess", "response", "Lokhttp3/ResponseBody;", "setHistoryDetails", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaBuktiSetorCashViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12090a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12092c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<MaaCashflowDetails> f12091b = new w<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12093d = new w<>();
    private final w<String> e = new w<>();
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<Bitmap> h = new w<>();
    private final w<String> i = new w<>();
    private final w<Integer> j = new w<>(0);
    private final w<Boolean> k = new w<>(false);
    private final w<Boolean> l = new w<>(false);

    public final w<MaaCashflowDetails> b() {
        return this.f12091b;
    }

    public final w<String> c() {
        return this.f12093d;
    }

    public final w<String> e() {
        return this.e;
    }

    public final w<String> f() {
        return this.f;
    }

    public final w<String> g() {
        return this.g;
    }

    public final w<Bitmap> h() {
        return this.h;
    }

    public final w<Integer> i() {
        return this.j;
    }

    public final w<Boolean> j() {
        return this.k;
    }

    public final w<Boolean> k() {
        return this.l;
    }

    public final void l() {
        String bankTransferName;
        String bankTransferNo;
        w<String> wVar = this.f12093d;
        Context contextA = CommonLib.f16471b.a();
        int i = b.l.as;
        Object[] objArr = new Object[1];
        MaaCashflowDetails maaCashflowDetailsA = this.f12091b.a();
        if (maaCashflowDetailsA == null || (bankTransferName = maaCashflowDetailsA.getBankTransferName()) == null) {
            bankTransferName = "Bank BCA";
        }
        objArr[0] = bankTransferName;
        wVar.b(contextA.getString(i, objArr));
        w<String> wVar2 = this.e;
        Context contextA2 = CommonLib.f16471b.a();
        int i2 = b.l.ap;
        Object[] objArr2 = new Object[1];
        StringUtils stringUtils = StringUtils.f16651a;
        MaaCashflowDetails maaCashflowDetailsA2 = this.f12091b.a();
        objArr2[0] = stringUtils.d(String.valueOf(maaCashflowDetailsA2 != null ? Integer.valueOf((int) maaCashflowDetailsA2.getAmount()) : null));
        wVar2.b(contextA2.getString(i2, objArr2));
        w<String> wVar3 = this.f;
        Context contextA3 = CommonLib.f16471b.a();
        int i3 = b.l.br;
        Object[] objArr3 = new Object[1];
        MaaCashflowDetails maaCashflowDetailsA3 = this.f12091b.a();
        if (maaCashflowDetailsA3 == null || (bankTransferNo = maaCashflowDetailsA3.getBankTransferNo()) == null) {
            bankTransferNo = "xxxxxxxxxxxxxxxxxx";
        }
        objArr3[0] = bankTransferNo;
        wVar3.b(contextA3.getString(i3, objArr3));
        StringUtils stringUtils2 = StringUtils.f16651a;
        MaaCashflowDetails maaCashflowDetailsA4 = this.f12091b.a();
        if (maaCashflowDetailsA4 == null) {
            j.a();
        }
        this.g.b(StringUtils.f16651a.a(stringUtils2.a(maaCashflowDetailsA4.getTransTimeStamp(), "yyyy-MM-dd'T'HH:mm:ss.SSSZ", (Locale) null).getTime(), "dd/MM/yyyy"));
    }

    public final void m() {
        n();
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        MaaCashflowDetails maaCashflowDetailsA = this.f12091b.a();
        if (maaCashflowDetailsA == null) {
            j.a();
        }
        String url = maaCashflowDetailsA.getUrl();
        MaaCashflowDetails maaCashflowDetailsA2 = this.f12091b.a();
        if (maaCashflowDetailsA2 == null) {
            j.a();
        }
        MaaTransferProofReqBody maaTransferProofReqBody = new MaaTransferProofReqBody(url, maaCashflowDetailsA2.getHistoryNo());
        MaaAgentApi maaAgentApi = this.f12090a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        this.f12092c = maaAgentApi.a(agentStaffId, maaTransferProofReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aa$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lokhttp3/ResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<ResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(ResponseBody responseBody) {
            MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel = MaaBuktiSetorCashViewModel.this;
            j.a((Object) responseBody, "it");
            maaBuktiSetorCashViewModel.a(responseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aa$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel = MaaBuktiSetorCashViewModel.this;
            j.a((Object) th, "it");
            maaBuktiSetorCashViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ResponseBody responseBody) {
        this.h.b(BitmapFactory.decodeStream(responseBody.e()));
        o();
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.i;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.k.b(false);
        this.l.b(true);
        o();
    }

    private final void n() {
        this.k.b(true);
    }

    private final void o() {
        this.k.b(false);
    }
}

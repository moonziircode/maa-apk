package id.anteraja.maa.viewmodel;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import c.m;
import c.n;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.app.App;
import id.anteraja.maa.base.MaaMainViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ZipUtil;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.external.MaaExternalDatabaseAccess;
import id.anteraja.maa.db.service.external.MaaExternalDbAccess;
import id.anteraja.maa.db.service.model.District;
import id.anteraja.maa.db.service.model.MaaNotificationDb;
import id.anteraja.maa.db.service.model.MaaPackaging;
import id.anteraja.maa.db.service.model.UserPreference;
import id.anteraja.maa.db.service.repository.MaaDistrictRepository;
import id.anteraja.maa.db.service.repository.MaaNotificationRepository;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import id.anteraja.maa.model.VersionResponse;
import id.anteraja.maa.network.ExternalApi;
import id.anteraja.maa.network.MaaMainApi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.bs;
import kotlinx.coroutines.cf;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.f.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0013H\u0002J\u0006\u00101\u001a\u00020.J\u001c\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020504032\u0006\u00106\u001a\u000207H\u0002J\u0016\u00108\u001a\u00020.2\f\u00109\u001a\b\u0012\u0004\u0012\u00020504H\u0002J\b\u0010:\u001a\u00020.H\u0002J\u0010\u0010;\u001a\u00020.2\u0006\u0010<\u001a\u00020=H\u0002J\u0016\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0005J\b\u0010B\u001a\u00020\u0013H\u0002J\b\u0010C\u001a\u00020.H\u0014J\u0010\u0010D\u001a\u00020.2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u00020.2\u0006\u0010H\u001a\u00020IH\u0002J\u000e\u0010J\u001a\u00020.2\u0006\u0010<\u001a\u00020=J\u000e\u0010K\u001a\u00020.2\u0006\u0010L\u001a\u00020\u0017J\b\u0010M\u001a\u00020.H\u0002J\u001a\u0010N\u001a\u00020\u00132\b\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0010R#\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130&0\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0010R\u000e\u0010(\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lid/anteraja/maa/viewmodel/MaaSplashViewModel;", "Lid/anteraja/maa/base/MaaMainViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "apkUrl", BuildConfig.FLAVOR, "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "csContact", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "filePath", "isFetchDistrictFinish", BuildConfig.FLAVOR, "job", "Lkotlinx/coroutines/CompletableJob;", "mUserPreferenceRepository", "Lid/anteraja/maa/db/service/repository/UserPreferenceRepository;", "maaDbHostUrl", "maaDbVersionRemote", "Lid/anteraja/maa/utils/Version;", "maaOrderSettingVersion", "mainApi", "Lid/anteraja/maa/network/MaaMainApi;", "getMainApi", "()Lid/anteraja/maa/network/MaaMainApi;", "setMainApi", "(Lid/anteraja/maa/network/MaaMainApi;)V", "mouUrl", "showMessage", "getShowMessage", "showUpdateVersion", "Lkotlin/Pair;", "getShowUpdateVersion", "sopUrl", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tncContractTermination", "tncTutupToko", "deleteCurrentDistrictsData", BuildConfig.FLAVOR, "downloadMasterDistrictDb", "deleteDistrict", "fetchVersioning", "getDistrictsRepo", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/MaaDistrict;", "context", "Landroid/content/Context;", "insertDistrictsRepo", "districts", "insertDistrictsToRoom", "insertNotification", "notification", "Lid/anteraja/maa/db/service/model/MaaNotificationDb;", "isNotificationExist", "timestamp", BuildConfig.FLAVOR, "code", "isPackagingEmpty", "onCleared", "onErrorVersioning", "e", BuildConfig.FLAVOR, "onSuccessVersioning", "response", "Lid/anteraja/maa/model/VersionResponse;", "saveNotification", "setUserPreferenceRepository", "userPreferenceRepository", "setupDistrictRepo", "writeResponseBodyToDisk", "body", "Lokhttp3/ResponseBody;", "fileName", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSplashViewModel extends MaaMainViewModel implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaMainApi f16825a;
    private io.b.b.a e;
    private io.b.b.b f;
    private id.anteraja.maa.utils.c g;
    private id.anteraja.maa.utils.c h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private UserPreferenceRepository q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CompletableJob f16826b = cf.a(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f16827c = Dispatchers.b().plus(this.f16826b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16828d = BuildConfig.FLAVOR;
    private final w<String> p = new w<>();
    private final w<Boolean> r = new w<>(false);
    private final w<Pair<Boolean, Boolean>> s = new w<>();
    private final w<String> t = new w<>();

    public static final /* synthetic */ id.anteraja.maa.utils.c d(MaaSplashViewModel maaSplashViewModel) {
        id.anteraja.maa.utils.c cVar = maaSplashViewModel.g;
        if (cVar == null) {
            j.b("maaDbVersionRemote");
        }
        return cVar;
    }

    public static final /* synthetic */ UserPreferenceRepository e(MaaSplashViewModel maaSplashViewModel) {
        UserPreferenceRepository userPreferenceRepository = maaSplashViewModel.q;
        if (userPreferenceRepository == null) {
            j.b("mUserPreferenceRepository");
        }
        return userPreferenceRepository;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF16827c() {
        return this.f16827c;
    }

    public final w<String> b() {
        return this.p;
    }

    public final w<Boolean> c() {
        return this.r;
    }

    public final w<String> e() {
        return this.t;
    }

    public final void a(UserPreferenceRepository userPreferenceRepository) {
        j.c(userPreferenceRepository, "userPreferenceRepository");
        this.q = userPreferenceRepository;
    }

    public final void f() {
        HashMap map = new HashMap();
        map.put("type", "300");
        HashMap map2 = new HashMap();
        MaaMainApi maaMainApi = this.f16825a;
        if (maaMainApi == null) {
            j.b("mainApi");
        }
        io.b.b.b bVarA = maaMainApi.a(map, map2).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        this.f = bVarA;
        io.b.b.a aVar = this.e;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/model/VersionResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<VersionResponse> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(VersionResponse versionResponse) {
            MaaSplashViewModel maaSplashViewModel = MaaSplashViewModel.this;
            j.a((Object) versionResponse, "it");
            maaSplashViewModel.a(versionResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.f$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaSplashViewModel maaSplashViewModel = MaaSplashViewModel.this;
            j.a((Object) th, "it");
            maaSplashViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(VersionResponse versionResponse) {
        id.anteraja.maa.utils.c cVar = new id.anteraja.maa.utils.c("2.2.2");
        UserPreferenceRepository userPreferenceRepository = this.q;
        if (userPreferenceRepository == null) {
            j.b("mUserPreferenceRepository");
        }
        LiveData<UserPreference> liveDataA = userPreferenceRepository.a("acaDbVersion");
        UserPreferenceRepository userPreferenceRepository2 = this.q;
        if (userPreferenceRepository2 == null) {
            j.b("mUserPreferenceRepository");
        }
        LiveData<UserPreference> liveDataA2 = userPreferenceRepository2.a("orderSettingVersion");
        boolean z = false;
        if (j.a((Object) versionResponse.getStatus(), (Object) "200")) {
            new id.anteraja.maa.utils.c(versionResponse.getContent().getObj().getConfig().getMin_version());
            new id.anteraja.maa.utils.c(versionResponse.getContent().getObj().getConfig().getCurrent_version());
            this.g = new id.anteraja.maa.utils.c(versionResponse.getContent().getObj().getConfig().getAcaDbVersion());
            this.h = new id.anteraja.maa.utils.c(versionResponse.getContent().getObj().getConfig().getMaaOrderSettingVersion());
            this.i = versionResponse.getContent().getObj().getConfig().getAcaDbHostUrl();
            String sopurl = versionResponse.getContent().getObj().getConfig().getSopurl();
            if (sopurl == null) {
                sopurl = "https://anteraja.id";
            }
            this.j = sopurl;
            String mouurl = versionResponse.getContent().getObj().getConfig().getMouurl();
            if (mouurl == null) {
                mouurl = "https://anteraja.id";
            }
            this.k = mouurl;
            String apk_url = versionResponse.getContent().getObj().getConfig().getApk_url();
            this.l = apk_url != null ? apk_url : "https://anteraja.id";
            String tnc_contract_termination = versionResponse.getContent().getObj().getConfig().getTnc_contract_termination();
            if (tnc_contract_termination == null) {
                tnc_contract_termination = "https://anteraja.id/download-aplikasi-anteraja";
            }
            this.m = tnc_contract_termination;
            String tnc_tutup_toko = versionResponse.getContent().getObj().getConfig().getTnc_tutup_toko();
            this.n = tnc_tutup_toko != null ? tnc_tutup_toko : "https://anteraja.id/download-aplikasi-anteraja";
            String cs_number = versionResponse.getContent().getObj().getConfig().getCs_number();
            if (cs_number == null) {
                cs_number = "02150603333";
            }
            this.o = cs_number;
            String str = this.l;
            if (str == null) {
                j.b("apkUrl");
            }
            com.d.a.a.a.b("APK_URL", str);
            String str2 = this.k;
            if (str2 == null) {
                j.b("mouUrl");
            }
            com.d.a.a.a.b("MOU_URL", str2);
            String str3 = this.j;
            if (str3 == null) {
                j.b("sopUrl");
            }
            com.d.a.a.a.b("SOP_URL", str3);
            String str4 = this.m;
            if (str4 == null) {
                j.b("tncContractTermination");
            }
            com.d.a.a.a.b("TNC_CONTRACT_TERMINATION", str4);
            String str5 = this.n;
            if (str5 == null) {
                j.b("tncTutupToko");
            }
            com.d.a.a.a.b("TNC_TUTUP_TOKO", str5);
            String str6 = this.o;
            if (str6 == null) {
                j.b("csContact");
            }
            com.d.a.a.a.b("CS_NUMBER", str6);
            com.d.a.a.a.b("CURRENT_VERSION", "2.2.2");
            if (liveDataA.a() == null) {
                a(false);
            } else {
                id.anteraja.maa.utils.c cVar2 = this.g;
                if (cVar2 == null) {
                    j.b("maaDbVersionRemote");
                }
                String strA = cVar2.a();
                UserPreference userPreferenceA = liveDataA.a();
                if (userPreferenceA == null) {
                    j.a();
                }
                if (strA.compareTo(userPreferenceA.getPreferenceValue()) > 0) {
                    a(true);
                }
            }
            if (g()) {
                com.d.a.a.a.b("ORDER_SETTING_STATE", 3);
                id.anteraja.maa.utils.c cVar3 = this.h;
                if (cVar3 == null) {
                    j.b("maaOrderSettingVersion");
                }
                com.d.a.a.a.b("orderSettingVersion", cVar3.a());
            } else {
                id.anteraja.maa.utils.c cVar4 = this.h;
                if (cVar4 == null) {
                    j.b("maaOrderSettingVersion");
                }
                String strA2 = cVar4.a();
                UserPreference userPreferenceA2 = liveDataA2.a();
                if (userPreferenceA2 == null) {
                    j.a();
                }
                if (strA2.compareTo(userPreferenceA2.getPreferenceValue()) > 0) {
                    com.d.a.a.a.b("ORDER_SETTING_STATE", 1);
                    id.anteraja.maa.utils.c cVar5 = this.h;
                    if (cVar5 == null) {
                        j.b("maaOrderSettingVersion");
                    }
                    com.d.a.a.a.b("orderSettingVersion", cVar5.a());
                } else {
                    com.d.a.a.a.b("ORDER_SETTING_STATE", 0);
                }
            }
            if (!j.a((Object) com.d.a.a.a.a("LAST_VERSION", "0"), (Object) cVar.a())) {
                com.d.a.a.a.b("JUST_FINISHED_UPDATE", true);
                com.d.a.a.a.b("LAST_VERSION", cVar.a());
            } else {
                com.d.a.a.a.b("JUST_FINISHED_UPDATE", false);
            }
            com.d.a.a.a.b("IS_DOWNLOADING", false);
        }
        int iIs_pickup_enabled = versionResponse.getContent().getObj().getConfig().is_pickup_enabled();
        int iIs_delivery_enabled = versionResponse.getContent().getObj().getConfig().is_delivery_enabled();
        Integer numIs_awb_roll_enabled = versionResponse.getContent().getObj().getConfig().is_awb_roll_enabled();
        com.d.a.a.a.b("IS_PICKUP_ENABLED", iIs_pickup_enabled == 1);
        com.d.a.a.a.b("IS_DELIVERY_ENABLED", iIs_delivery_enabled == 1);
        if (numIs_awb_roll_enabled != null && numIs_awb_roll_enabled.intValue() == 1) {
            z = true;
        }
        com.d.a.a.a.b("IS_AWB_ROLL_ENABLED", z);
        this.r.b(true);
    }

    private final boolean g() {
        List<MaaPackaging> listA = MaaPackagingsRepository.f16687a.a().a().a();
        if (listA == null) {
            j.a();
        }
        return listA.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.p;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    private final void a(boolean z) {
        StringBuilder sb = new StringBuilder();
        String str = this.i;
        if (str == null) {
            j.b("maaDbHostUrl");
        }
        sb.append(str);
        id.anteraja.maa.utils.c cVar = this.g;
        if (cVar == null) {
            j.b("maaDbVersionRemote");
        }
        sb.append(cVar.a());
        sb.append("/");
        ((ExternalApi) new n.a().a(sb.toString()).a(c.b.a.a.a()).a().a(ExternalApi.class)).a().a(new a(z));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J(\u0010\t\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/viewmodel/MaaSplashViewModel$downloadMasterDistrictDb$1", "Lretrofit2/Callback;", "Lokhttp3/ResponseBody;", "onFailure", BuildConfig.FLAVOR, "call", "Lretrofit2/Call;", "t", BuildConfig.FLAVOR, "onResponse", "response", "Lretrofit2/Response;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements c.d<ResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f16830b;

        a(boolean z) {
            this.f16830b = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[Catch: IOException -> 0x0015, TRY_LEAVE, TryCatch #0 {IOException -> 0x0015, blocks: (B:4:0x0003, B:6:0x000a, B:9:0x0017), top: B:14:0x0003 }] */
        @Override // c.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(c.b<okhttp3.ResponseBody> r3, c.m<okhttp3.ResponseBody> r4) {
            /*
                r2 = this;
                r3 = 0
                if (r4 == 0) goto L17
                boolean r0 = r4.d()     // Catch: java.io.IOException -> L15
                r1 = 1
                if (r0 != r1) goto L17
                id.anteraja.maa.f.f$a$a r0 = new id.anteraja.maa.f.f$a$a     // Catch: java.io.IOException -> L15
                r0.<init>(r4)     // Catch: java.io.IOException -> L15
                java.lang.Void[] r4 = new java.lang.Void[r3]     // Catch: java.io.IOException -> L15
                r0.execute(r4)     // Catch: java.io.IOException -> L15
                goto L2f
            L15:
                r4 = move-exception
                goto L1d
            L17:
                id.anteraja.maa.f.f r4 = id.anteraja.maa.viewmodel.MaaSplashViewModel.this     // Catch: java.io.IOException -> L15
                id.anteraja.maa.viewmodel.MaaSplashViewModel.f(r4)     // Catch: java.io.IOException -> L15
                goto L2f
            L1d:
                java.lang.String r0 = "Exc dwnlMstDistrictDb()"
                d.a.a$b r0 = d.a.a.a(r0)
                java.lang.String r1 = r4.getMessage()
                java.lang.Object[] r3 = new java.lang.Object[r3]
                r0.c(r1, r3)
                r4.printStackTrace()
            L2f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.viewmodel.MaaSplashViewModel.a.a(c.b, c.m):void");
        }

        /* JADX INFO: renamed from: id.anteraja.maa.f.f$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001J#\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\"\u00020\u0002H\u0015¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"id/anteraja/maa/viewmodel/MaaSplashViewModel$downloadMasterDistrictDb$1$onResponse$execute$1", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "doInBackground", "voids", BuildConfig.FLAVOR, "([Ljava/lang/Void;)Ljava/lang/Void;", "app_release"}, k = 1, mv = {1, 1, 15})
        public static final class AsyncTaskC0253a extends AsyncTask<Void, Void, Void> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f16832b;

            AsyncTaskC0253a(m mVar) {
                this.f16832b = mVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                j.c(voidArr, "voids");
                if (!MaaSplashViewModel.this.a((ResponseBody) this.f16832b.e(), "database.zip")) {
                    try {
                        MaaSplashViewModel.this.j();
                    } catch (Exception e) {
                        d.a.a.a("Exc setupDistrictRepo()").c(e.getMessage(), new Object[0]);
                    }
                } else if (!ZipUtil.f16512a.a().a(new File(MaaSplashViewModel.this.f16828d), String.valueOf(CommonLib.f16471b.a().getExternalFilesDir(null)))) {
                    try {
                        MaaSplashViewModel.this.j();
                    } catch (Exception e2) {
                        d.a.a.a("Exc setupDistrictRepo()").c(e2.getMessage(), new Object[0]);
                    }
                } else {
                    if (a.this.f16830b) {
                        MaaSplashViewModel.this.h();
                    }
                    MaaSplashViewModel.this.i();
                    String strA = MaaSplashViewModel.d(MaaSplashViewModel.this).a();
                    j.a((Object) strA, "maaDbVersionRemote.get()");
                    MaaSplashViewModel.e(MaaSplashViewModel.this).a(new UserPreference("acaDbVersion", strA));
                }
                return null;
            }
        }

        @Override // c.d
        public void a(c.b<ResponseBody> bVar, Throwable th) {
            String strA = id.anteraja.maa.common.utils.n.a(th);
            w<String> wVarB = MaaSplashViewModel.this.b();
            String str = strA;
            if (str == null || str.length() == 0) {
                strA = th != null ? th.getMessage() : null;
            }
            wVarB.b(strA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(ResponseBody responseBody, String str) throws Throwable {
        try {
            this.f16828d = String.valueOf(App.f16397c.a().getExternalFilesDir(null)) + File.separator + str;
            File file = new File(this.f16828d);
            InputStream inputStream = (InputStream) null;
            OutputStream outputStream = (OutputStream) null;
            try {
                byte[] bArr = new byte[4096];
                InputStream inputStreamE = responseBody != null ? responseBody.e() : null;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    while (true) {
                        if (inputStreamE == null) {
                            try {
                                j.a();
                            } catch (IOException unused) {
                                outputStream = fileOutputStream;
                                inputStream = inputStreamE;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                return false;
                            } catch (Throwable th) {
                                outputStream = fileOutputStream;
                                th = th;
                                inputStream = inputStreamE;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                throw th;
                            }
                        }
                        int i = inputStreamE.read(bArr);
                        if (i != -1) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            fileOutputStream.flush();
                            inputStreamE.close();
                            fileOutputStream.close();
                            return true;
                        }
                    }
                } catch (IOException unused2) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused3) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused4) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        MaaDistrictRepository.f16679a.a(new CommonLib().a()).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        MaaExternalDatabaseAccess maaExternalDatabaseAccessA = MaaExternalDatabaseAccess.f16671a.a(new CommonLib().a());
        maaExternalDatabaseAccessA.a();
        List<District> listA = maaExternalDatabaseAccessA.a(BuildConfig.FLAVOR);
        maaExternalDatabaseAccessA.b();
        a(listA);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.f$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f16835a;

        d(List list) {
            this.f16835a = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MaaDistrictRepository.f16679a.a(new CommonLib().a()).a(this.f16835a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<District> list) {
        new Handler(Looper.getMainLooper()).post(new d(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        List<District> listA = a(new CommonLib().a()).a();
        if (listA == null) {
            j.a();
        }
        if (listA.isEmpty()) {
            kotlinx.coroutines.f.a(this, null, null, new g(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.f$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaSplashViewModel.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.viewmodel.MaaSplashViewModel$setupDistrictRepo$1")
    static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16841a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CoroutineScope f16843c;

        g(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((g) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            g gVar = MaaSplashViewModel.this.new g(continuation);
            gVar.f16843c = (CoroutineScope) obj;
            return gVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f16841a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.a(obj);
            MaaExternalDbAccess maaExternalDbAccessA = MaaExternalDbAccess.f16675a.a(new CommonLib().a());
            maaExternalDbAccessA.a();
            List<District> listA = maaExternalDbAccessA.a(BuildConfig.FLAVOR);
            maaExternalDbAccessA.b();
            MaaSplashViewModel.this.a(listA);
            return v.f17480a;
        }
    }

    private final LiveData<List<District>> a(Context context) {
        return MaaDistrictRepository.f16679a.a(context).a();
    }

    public final boolean a(long j, String str) {
        j.c(str, "code");
        return MaaNotificationRepository.f16685a.a().a(j, str).a() != null;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.f$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaSplashViewModel.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.viewmodel.MaaSplashViewModel$saveNotification$1")
    static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16837a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaNotificationDb f16839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CoroutineScope f16840d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(MaaNotificationDb maaNotificationDb, Continuation continuation) {
            super(2, continuation);
            this.f16839c = maaNotificationDb;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((f) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            f fVar = MaaSplashViewModel.this.new f(this.f16839c, continuation);
            fVar.f16840d = (CoroutineScope) obj;
            return fVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f16837a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.a(obj);
            MaaSplashViewModel.this.b(this.f16839c);
            return v.f17480a;
        }
    }

    public final void a(MaaNotificationDb maaNotificationDb) {
        j.c(maaNotificationDb, "notification");
        kotlinx.coroutines.f.a(this, null, null, new f(maaNotificationDb, null), 3, null);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.f$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaNotificationDb f16836a;

        e(MaaNotificationDb maaNotificationDb) {
            this.f16836a = maaNotificationDb;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MaaNotificationRepository.f16685a.a().a(this.f16836a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaNotificationDb maaNotificationDb) {
        new Handler(Looper.getMainLooper()).post(new e(maaNotificationDb));
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.e;
        if (aVar != null) {
            aVar.c();
        }
        bs.b(getF16827c(), null, 1, null);
    }
}

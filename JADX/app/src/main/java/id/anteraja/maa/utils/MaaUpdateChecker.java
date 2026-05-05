package id.anteraja.maa.utils;

import androidx.lifecycle.w;
import c.b;
import c.d;
import c.m;
import c.n;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.model.VersionResponse;
import id.anteraja.maa.network.MaaExternalMainApi;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.cf;

/* JADX INFO: renamed from: id.anteraja.maa.e.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/utils/MaaUpdateChecker;", "Lkotlinx/coroutines/CoroutineScope;", "retrofit", "Lretrofit2/Retrofit;", "(Lretrofit2/Retrofit;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "job", "Lkotlinx/coroutines/CompletableJob;", "getRetrofit", "()Lretrofit2/Retrofit;", "fetchVersioning", BuildConfig.FLAVOR, "onErrorVersioning", "e", BuildConfig.FLAVOR, "onSuccessVersioning", "response", "Lid/anteraja/maa/model/VersionResponse;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaUpdateChecker implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<String> f16774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CompletableJob f16775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f16776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f16777d;

    public MaaUpdateChecker(n nVar) {
        j.c(nVar, "retrofit");
        this.f16777d = nVar;
        this.f16774a = new w<>();
        this.f16775b = cf.a(null, 1, null);
        this.f16776c = Dispatchers.b().plus(this.f16775b);
    }

    public final void b() {
        HashMap map = new HashMap();
        map.put("type", "300");
        ((MaaExternalMainApi) this.f16777d.a(MaaExternalMainApi.class)).a(map, new HashMap()).a(new a());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.e.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J$\u0010\t\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/utils/MaaUpdateChecker$fetchVersioning$1", "Lretrofit2/Callback;", "Lid/anteraja/maa/model/VersionResponse;", "onFailure", BuildConfig.FLAVOR, "call", "Lretrofit2/Call;", "t", BuildConfig.FLAVOR, "onResponse", "response", "Lretrofit2/Response;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements d<VersionResponse> {
        a() {
        }

        @Override // c.d
        public void a(b<VersionResponse> bVar, m<VersionResponse> mVar) {
            j.c(bVar, "call");
            j.c(mVar, "response");
            MaaUpdateChecker.this.a(mVar.e());
        }

        @Override // c.d
        public void a(b<VersionResponse> bVar, Throwable th) {
            j.c(bVar, "call");
            j.c(th, "t");
            MaaUpdateChecker.this.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(VersionResponse versionResponse) {
        VersionResponse.ContentVersion content;
        VersionResponse.ContentVersion.Obj obj;
        VersionResponse.ContentVersion.Obj.Config config;
        VersionResponse.ContentVersion content2;
        VersionResponse.ContentVersion.Obj obj2;
        VersionResponse.ContentVersion.Obj.Config config2;
        c cVar = new c("2.2.2");
        String current_version = null;
        if (j.a((Object) (versionResponse != null ? versionResponse.getStatus() : null), (Object) "200")) {
            c cVar2 = new c((versionResponse == null || (content2 = versionResponse.getContent()) == null || (obj2 = content2.getObj()) == null || (config2 = obj2.getConfig()) == null) ? null : config2.getMin_version());
            if (versionResponse != null && (content = versionResponse.getContent()) != null && (obj = content.getObj()) != null && (config = obj.getConfig()) != null) {
                current_version = config.getCurrent_version();
            }
            c cVar3 = new c(current_version);
            String strA = cVar.a();
            String strA2 = cVar2.a();
            j.a((Object) strA2, "minimalVersion.get()");
            if (strA.compareTo(strA2) < 0) {
                com.d.a.a.a.b("UPDATE_STATE", 2);
                return;
            }
            String strA3 = cVar.a();
            String strA4 = cVar3.a();
            j.a((Object) strA4, "latestVersion.get()");
            if (strA3.compareTo(strA4) < 0) {
                com.d.a.a.a.b("UPDATE_STATE", 1);
                com.d.a.a.a.b("IS_UPDATE_AVAILABLE", true);
            } else {
                com.d.a.a.a.b("UPDATE_STATE", 0);
                com.d.a.a.a.b("IS_UPDATE_AVAILABLE", false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.f16774a;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF16776c() {
        return this.f16776c;
    }
}

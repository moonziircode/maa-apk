package id.anteraja.maa.agent.network;

import android.content.Context;
import c.a.a.h;
import c.b.a.a;
import c.n;
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory;
import com.karumi.dexter.BuildConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.q, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/network/ServiceGenerator;", BuildConfig.FLAVOR, "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "httpBuilder", "Lokhttp3/OkHttpClient$Builder;", "httpClient", "createService", "Lretrofit2/Retrofit;", "url", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ServiceGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OkHttpClient.a f12061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OkHttpClient.a f12062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f12063c;

    public ServiceGenerator(Context context) {
        j.c(context, "appContext");
        this.f12063c = context;
        OkHttpClient.a aVar = new OkHttpClient.a();
        this.f12061a = aVar;
        aVar.b(30L, TimeUnit.SECONDS);
        aVar.c(30L, TimeUnit.SECONDS);
        aVar.a(10L, TimeUnit.SECONDS);
        HttpLoggingInterceptor.b bVar = null;
        byte b2 = 0;
        if ((context.getApplicationInfo().flags & 2) != 0) {
            aVar.a(new HttpLoggingInterceptor(bVar, 1, b2 == true ? 1 : 0).a(HttpLoggingInterceptor.a.BODY));
        }
        aVar.a(new NoConnectionInterceptor());
        aVar.a(new NetworkInterceptor());
        aVar.a((Cache) null);
        this.f12062b = aVar;
    }

    public final n a(String str) {
        j.c(str, "url");
        n nVarA = new n.a().a(str).a(h.a()).a(CoroutineCallAdapterFactory.f4420a.a()).a(a.a()).a(this.f12062b.E()).a();
        j.a((Object) nVarA, "builder.client(httpClient.build()).build()");
        return nVarA;
    }
}

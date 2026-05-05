package id.anteraja.maa.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import c.n;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.network.NetworkInterceptor;
import id.anteraja.maa.agent.network.NoConnectionInterceptor;
import id.anteraja.maa.common.utils.p;
import id.anteraja.maa.utils.MaaUpdateChecker;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"Lid/anteraja/maa/service/JobSchedularService;", "Landroid/app/job/JobService;", "()V", "onStartJob", BuildConfig.FLAVOR, "params", "Landroid/app/job/JobParameters;", "onStopJob", "app_release"}, k = 1, mv = {1, 1, 15})
public final class JobSchedularService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters params) {
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters params) {
        String strA = p.a(new MaaAgentLib().a(), "SERVICE_LOGIN_URL");
        if (strA == null) {
            j.a();
        }
        new Thread(new a(new n.a().a(strA).a(c.b.a.a.a()).a(new OkHttpClient.a().b(30L, TimeUnit.SECONDS).c(30L, TimeUnit.SECONDS).a(10L, TimeUnit.SECONDS).a(new HttpLoggingInterceptor(null, 1, null).a(HttpLoggingInterceptor.a.BODY)).a(new NetworkInterceptor()).a(new NoConnectionInterceptor()).a((Cache) null).E()).a())).start();
        return false;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f16864a;

        a(n nVar) {
            this.f16864a = nVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar = this.f16864a;
            j.a((Object) nVar, "retrofit");
            new MaaUpdateChecker(nVar).b();
        }
    }
}

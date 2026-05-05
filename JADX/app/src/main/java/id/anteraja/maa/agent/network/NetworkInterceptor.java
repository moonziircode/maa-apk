package id.anteraja.maa.agent.network;

import com.google.firebase.crashlytics.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.Interceptor;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.o, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/network/NetworkInterceptor;", "Lokhttp3/Interceptor;", "()V", "crashlytics", "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "getCrashlytics", "()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "partner", "Lid/anteraja/maa/db/service/model/Partner;", "user", "Lid/anteraja/maa/db/service/model/MaaUser;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "NetworkErrorException", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class NetworkInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MaaUser f12058b = MaaUserRepository.f16690a.a().a().a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Partner f12059c = PartnerRepository.f16694a.a().a().a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f12060d;

    public NetworkInterceptor() {
        c cVarA = c.a();
        j.a((Object) cVarA, "FirebaseCrashlytics.getInstance()");
        this.f12060d = cVarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0143  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response a(okhttp3.Interceptor.a r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.network.NetworkInterceptor.a(okhttp3.w$a):okhttp3.ad");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.d.o$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/network/NetworkInterceptor$NetworkErrorException;", "Ljava/lang/Exception;", "message", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(str);
            j.c(str, "message");
        }
    }
}

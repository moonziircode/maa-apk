package id.anteraja.maa.agent.network;

import c.c.c;
import c.c.d;
import c.c.e;
import c.c.i;
import c.c.o;
import c.c.t;
import c.m;
import com.karumi.dexter.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.Deferred;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0007H'JH\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\u0014\b\u0001\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\fH'J(\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u0007H'¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/network/MaaCasApi;", BuildConfig.FLAVOR, "getHeadersDef", "Lkotlinx/coroutines/Deferred;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "isapp", BuildConfig.FLAVOR, "acctype", "getTgcDef", "lastCookie", "params", BuildConfig.FLAVOR, "getTicketDef", "tgc", "service", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaCasApi {
    @o(a = "cas/login")
    Deferred<m<ResponseBody>> a(@t(a = "isapp") String str, @t(a = "acctype") String str2);

    @o(a = "cas/login")
    @e
    Deferred<m<ResponseBody>> a(@c(a = "isapp") String str, @c(a = "acctype") String str2, @i(a = "Cookie") String str3, @d Map<String, String> map);

    @o(a = "cas/login")
    Deferred<m<ResponseBody>> b(@i(a = "Cookie") String str, @t(a = "service") String str2);
}

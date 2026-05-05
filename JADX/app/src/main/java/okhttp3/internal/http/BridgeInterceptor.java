package okhttp3.internal.http;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.b;
import okio.GzipSource;
import okio.p;

/* JADX INFO: renamed from: okhttp3.internal.e.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/http/BridgeInterceptor;", "Lokhttp3/Interceptor;", "cookieJar", "Lokhttp3/CookieJar;", "(Lokhttp3/CookieJar;)V", "cookieHeader", BuildConfig.FLAVOR, "cookies", BuildConfig.FLAVOR, "Lokhttp3/Cookie;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class BridgeInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CookieJar f17896b;

    public BridgeInterceptor(CookieJar cookieJar) {
        j.d(cookieJar, "cookieJar");
        this.f17896b = cookieJar;
    }

    @Override // okhttp3.Interceptor
    public Response a(Interceptor.a aVar) throws IOException {
        ResponseBody h;
        j.d(aVar, "chain");
        Request f = aVar.getF();
        Request.a aVarB = f.b();
        RequestBody e = f.getE();
        if (e != null) {
            MediaType h2 = e.getH();
            if (h2 != null) {
                aVarB.a("Content-Type", h2.getF18183b());
            }
            long jB = e.b();
            if (jB != -1) {
                aVarB.a("Content-Length", String.valueOf(jB));
                aVarB.b("Transfer-Encoding");
            } else {
                aVarB.a("Transfer-Encoding", "chunked");
                aVarB.b("Content-Length");
            }
        }
        boolean z = false;
        if (f.a("Host") == null) {
            aVarB.a("Host", b.a(f.getF17695b(), false, 1, (Object) null));
        }
        if (f.a("Connection") == null) {
            aVarB.a("Connection", "Keep-Alive");
        }
        if (f.a("Accept-Encoding") == null && f.a("Range") == null) {
            aVarB.a("Accept-Encoding", "gzip");
            z = true;
        }
        List<Cookie> listA = this.f17896b.a(f.getF17695b());
        if (!listA.isEmpty()) {
            aVarB.a("Cookie", a(listA));
        }
        if (f.a("User-Agent") == null) {
            aVarB.a("User-Agent", "okhttp/4.9.3");
        }
        Response responseA = aVar.a(aVarB.a());
        e.a(this.f17896b, f.getF17695b(), responseA.getG());
        Response.a aVarA = responseA.b().a(f);
        if (z && n.a("gzip", Response.a(responseA, "Content-Encoding", null, 2, null), true) && e.a(responseA) && (h = responseA.getH()) != null) {
            GzipSource gzipSource = new GzipSource(h.getF17741b());
            aVarA.a(responseA.getG().b().b("Content-Encoding").b("Content-Length").b());
            aVarA.a(new RealResponseBody(Response.a(responseA, "Content-Type", null, 2, null), -1L, p.a(gzipSource)));
        }
        return aVarA.b();
    }

    private final String a(List<Cookie> list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.j.b();
            }
            Cookie cookie = (Cookie) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(cookie.getF18141b());
            sb.append('=');
            sb.append(cookie.getF18142c());
            i = i2;
        }
        String string = sb.toString();
        j.b(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}

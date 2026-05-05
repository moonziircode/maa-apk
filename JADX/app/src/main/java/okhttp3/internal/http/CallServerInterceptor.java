package okhttp3.internal.http;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.b;
import okhttp3.internal.connection.Exchange;
import okio.BufferedSink;
import okio.p;

/* JADX INFO: renamed from: okhttp3.internal.e.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "forWebSocket", BuildConfig.FLAVOR, "(Z)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class CallServerInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f17897b;

    public CallServerInterceptor(boolean z) {
        this.f17897b = z;
    }

    @Override // okhttp3.Interceptor
    public Response a(Interceptor.a aVar) throws IOException {
        boolean z;
        Response responseB;
        j.d(aVar, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) aVar;
        Exchange e = realInterceptorChain.getE();
        j.a(e);
        Request requestG = realInterceptorChain.g();
        RequestBody e2 = requestG.getE();
        long jCurrentTimeMillis = System.currentTimeMillis();
        e.a(requestG);
        Response.a aVarA = (Response.a) null;
        if (HttpMethod.c(requestG.getF17696c()) && e2 != null) {
            if (n.a("100-continue", requestG.a("Expect"), true)) {
                e.d();
                aVarA = e.a(true);
                e.f();
                z = false;
            } else {
                z = true;
            }
            if (aVarA == null) {
                if (e2.d()) {
                    e.d();
                    e2.a(p.a(e.a(requestG, true)));
                } else {
                    BufferedSink bufferedSinkA = p.a(e.a(requestG, false));
                    e2.a(bufferedSinkA);
                    bufferedSinkA.close();
                }
            } else {
                e.j();
                if (!e.getF17849b().f()) {
                    e.g();
                }
            }
        } else {
            e.j();
            z = true;
        }
        if (e2 == null || !e2.d()) {
            e.e();
        }
        if (aVarA == null) {
            aVarA = e.a(false);
            j.a(aVarA);
            if (z) {
                e.f();
                z = false;
            }
        }
        Response responseB2 = aVarA.a(requestG).a(e.getF17849b().getF()).a(jCurrentTimeMillis).b(System.currentTimeMillis()).b();
        int code = responseB2.getCode();
        if (code == 100) {
            Response.a aVarA2 = e.a(false);
            j.a(aVarA2);
            if (z) {
                e.f();
            }
            responseB2 = aVarA2.a(requestG).a(e.getF17849b().getF()).a(jCurrentTimeMillis).b(System.currentTimeMillis()).b();
            code = responseB2.getCode();
        }
        e.a(responseB2);
        if (this.f17897b && code == 101) {
            responseB = responseB2.b().a(b.f17783c).b();
        } else {
            responseB = responseB2.b().a(e.b(responseB2)).b();
        }
        if (n.a("close", responseB.getF17711b().a("Connection"), true) || n.a("close", Response.a(responseB, "Connection", null, 2, null), true)) {
            e.g();
        }
        if (code == 204 || code == 205) {
            ResponseBody h = responseB.getH();
            if ((h != null ? h.getF17911c() : -1L) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(code);
                sb.append(" had non-zero Content-Length: ");
                ResponseBody h2 = responseB.getH();
                sb.append(h2 != null ? Long.valueOf(h2.getF17911c()) : null);
                throw new ProtocolException(sb.toString());
            }
        }
        return responseB;
    }
}

package okhttp3.internal.http;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Collection;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.b;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;

/* JADX INFO: renamed from: okhttp3.internal.e.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J(\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0006H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/http/RetryAndFollowUpInterceptor;", "Lokhttp3/Interceptor;", "client", "Lokhttp3/OkHttpClient;", "(Lokhttp3/OkHttpClient;)V", "buildRedirectRequest", "Lokhttp3/Request;", "userResponse", "Lokhttp3/Response;", "method", BuildConfig.FLAVOR, "followUpRequest", "exchange", "Lokhttp3/internal/connection/Exchange;", "intercept", "chain", "Lokhttp3/Interceptor$Chain;", "isRecoverable", BuildConfig.FLAVOR, "e", "Ljava/io/IOException;", "requestSendStarted", "recover", "call", "Lokhttp3/internal/connection/RealCall;", "userRequest", "requestIsOneShot", "retryAfter", BuildConfig.FLAVOR, "defaultDelay", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17914b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OkHttpClient f17915c;

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient) {
        j.d(okHttpClient, "client");
        this.f17915c = okHttpClient;
    }

    @Override // okhttp3.Interceptor
    public Response a(Interceptor.a aVar) throws IOException {
        Exchange i;
        Request requestA;
        j.d(aVar, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) aVar;
        Request requestG = realInterceptorChain.g();
        RealCall f17907b = realInterceptorChain.getF17907b();
        Response response = (Response) null;
        List listA = kotlin.collections.j.a();
        boolean z = true;
        int i2 = 0;
        while (true) {
            f17907b.a(requestG, z);
            try {
                if (f17907b.getM()) {
                    throw new IOException("Canceled");
                }
                try {
                    Response responseA = realInterceptorChain.a(requestG);
                    if (response != null) {
                        responseA = responseA.b().c(response.b().a((ResponseBody) null).b()).b();
                    }
                    response = responseA;
                    i = f17907b.getI();
                    requestA = a(response, i);
                } catch (IOException e) {
                    if (!a(e, f17907b, requestG, !(e instanceof ConnectionShutdownException))) {
                        throw b.a(e, (List<? extends Exception>) listA);
                    }
                    listA = kotlin.collections.j.a((Collection<? extends IOException>) listA, e);
                    f17907b.a(true);
                    z = false;
                } catch (RouteException e2) {
                    if (!a(e2.getF17885a(), f17907b, requestG, false)) {
                        throw b.a(e2.getF17886b(), (List<? extends Exception>) listA);
                    }
                    listA = kotlin.collections.j.a((Collection<? extends IOException>) listA, e2.getF17886b());
                    f17907b.a(true);
                    z = false;
                }
                if (requestA == null) {
                    if (i != null && i.getF17848a()) {
                        f17907b.k();
                    }
                    f17907b.a(false);
                    return response;
                }
                RequestBody e3 = requestA.getE();
                if (e3 != null && e3.e()) {
                    f17907b.a(false);
                    return response;
                }
                ResponseBody h = response.getH();
                if (h != null) {
                    b.a(h);
                }
                i2++;
                if (i2 > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i2);
                }
                f17907b.a(true);
                requestG = requestA;
                z = true;
            } catch (Throwable th) {
                f17907b.a(true);
                throw th;
            }
        }
    }

    private final boolean a(IOException iOException, RealCall realCall, Request request, boolean z) {
        if (this.f17915c.getG()) {
            return !(z && a(iOException, request)) && a(iOException, z) && realCall.l();
        }
        return false;
    }

    private final boolean a(IOException iOException, Request request) {
        RequestBody e = request.getE();
        return (e != null && e.e()) || (iOException instanceof FileNotFoundException);
    }

    private final boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final Request a(Response response, Exchange exchange) throws IOException {
        RealConnection f17849b;
        Route t = (exchange == null || (f17849b = exchange.getF17849b()) == null) ? null : f17849b.getT();
        int code = response.getCode();
        String f17696c = response.getF17711b().getF17696c();
        if (code != 307 && code != 308) {
            if (code == 401) {
                return this.f17915c.getH().a(t, response);
            }
            if (code == 421) {
                RequestBody e = response.getF17711b().getE();
                if ((e != null && e.e()) || exchange == null || !exchange.c()) {
                    return null;
                }
                exchange.getF17849b().h();
                return response.getF17711b();
            }
            if (code == 503) {
                Response k = response.getK();
                if ((k == null || k.getCode() != 503) && a(response, Reader.READ_DONE) == 0) {
                    return response.getF17711b();
                }
                return null;
            }
            if (code == 407) {
                j.a(t);
                if (t.getF17728b().type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.f17915c.getP().a(t, response);
            }
            if (code == 408) {
                if (!this.f17915c.getG()) {
                    return null;
                }
                RequestBody e2 = response.getF17711b().getE();
                if (e2 != null && e2.e()) {
                    return null;
                }
                Response k2 = response.getK();
                if ((k2 == null || k2.getCode() != 408) && a(response, 0) <= 0) {
                    return response.getF17711b();
                }
                return null;
            }
            switch (code) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return a(response, f17696c);
    }

    private final Request a(Response response, String str) {
        String strA;
        HttpUrl httpUrlA;
        if (!this.f17915c.getI() || (strA = Response.a(response, "Location", null, 2, null)) == null || (httpUrlA = response.getF17711b().getF17695b().a(strA)) == null) {
            return null;
        }
        if (!j.a((Object) httpUrlA.getF18174c(), (Object) response.getF17711b().getF17695b().getF18174c()) && !this.f17915c.getJ()) {
            return null;
        }
        Request.a aVarB = response.getF17711b().b();
        if (HttpMethod.c(str)) {
            int code = response.getCode();
            boolean z = HttpMethod.f17905a.d(str) || code == 308 || code == 307;
            if (HttpMethod.f17905a.e(str) && code != 308 && code != 307) {
                aVarB.a("GET", (RequestBody) null);
            } else {
                aVarB.a(str, z ? response.getF17711b().getE() : null);
            }
            if (!z) {
                aVarB.b("Transfer-Encoding");
                aVarB.b("Content-Length");
                aVarB.b("Content-Type");
            }
        }
        if (!b.a(response.getF17711b().getF17695b(), httpUrlA)) {
            aVarB.b("Authorization");
        }
        return aVarB.a(httpUrlA).a();
    }

    private final int a(Response response, int i) {
        String strA = Response.a(response, "Retry-After", null, 2, null);
        if (strA == null) {
            return i;
        }
        if (!new Regex("\\d+").a(strA)) {
            return Reader.READ_DONE;
        }
        Integer numValueOf = Integer.valueOf(strA);
        j.b(numValueOf, "Integer.valueOf(header)");
        return numValueOf.intValue();
    }

    /* JADX INFO: renamed from: okhttp3.internal.e.j$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http/RetryAndFollowUpInterceptor$Companion;", BuildConfig.FLAVOR, "()V", "MAX_FOLLOW_UPS", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

package okhttp3.internal.http;

import com.karumi.dexter.BuildConfig;
import java.net.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* JADX INFO: renamed from: okhttp3.internal.e.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/http/RequestLine;", BuildConfig.FLAVOR, "()V", "get", BuildConfig.FLAVOR, "request", "Lokhttp3/Request;", "proxyType", "Ljava/net/Proxy$Type;", "includeAuthorityInRequestLine", BuildConfig.FLAVOR, "requestPath", "url", "Lokhttp3/HttpUrl;", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RequestLine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RequestLine f17913a = new RequestLine();

    private RequestLine() {
    }

    public final String a(Request request, Proxy.Type type) {
        j.d(request, "request");
        j.d(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(request.getF17696c());
        sb.append(' ');
        RequestLine requestLine = f17913a;
        if (requestLine.b(request, type)) {
            sb.append(request.getF17695b());
        } else {
            sb.append(requestLine.a(request.getF17695b()));
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        j.b(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private final boolean b(Request request, Proxy.Type type) {
        return !request.a() && type == Proxy.Type.HTTP;
    }

    public final String a(HttpUrl httpUrl) {
        j.d(httpUrl, "url");
        String strF = httpUrl.f();
        String strH = httpUrl.h();
        if (strH == null) {
            return strF;
        }
        return strF + '?' + strH;
    }
}

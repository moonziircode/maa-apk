package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: okhttp3.r, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 ?2\u00020\u0001:\u0002?@B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J*\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J2\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J+\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!2\u0011\u0010\"\u001a\r\u0012\t\u0012\u00070$¢\u0006\u0002\b%0#H\u0016J\u0018\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!H\u0016J+\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)2\u0011\u0010*\u001a\r\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b%0#H\u0016J\u0018\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010,\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u00100\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u00101\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u00105\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u00106\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u00107\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u00108\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0016J\u0010\u00109\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010:\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0016J\u001a\u0010;\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0010\u0010>\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006A"}, d2 = {"Lokhttp3/EventListener;", BuildConfig.FLAVOR, "()V", "cacheConditionalHit", BuildConfig.FLAVOR, "call", "Lokhttp3/Call;", "cachedResponse", "Lokhttp3/Response;", "cacheHit", "response", "cacheMiss", "callEnd", "callFailed", "ioe", "Ljava/io/IOException;", "callStart", "canceled", "connectEnd", "inetSocketAddress", "Ljava/net/InetSocketAddress;", "proxy", "Ljava/net/Proxy;", "protocol", "Lokhttp3/Protocol;", "connectFailed", "connectStart", "connectionAcquired", "connection", "Lokhttp3/Connection;", "connectionReleased", "dnsEnd", "domainName", BuildConfig.FLAVOR, "inetAddressList", BuildConfig.FLAVOR, "Ljava/net/InetAddress;", "Lkotlin/jvm/JvmSuppressWildcards;", "dnsStart", "proxySelectEnd", "url", "Lokhttp3/HttpUrl;", "proxies", "proxySelectStart", "requestBodyEnd", "byteCount", BuildConfig.FLAVOR, "requestBodyStart", "requestFailed", "requestHeadersEnd", "request", "Lokhttp3/Request;", "requestHeadersStart", "responseBodyEnd", "responseBodyStart", "responseFailed", "responseHeadersEnd", "responseHeadersStart", "satisfactionFailure", "secureConnectEnd", "handshake", "Lokhttp3/Handshake;", "secureConnectStart", "Companion", "Factory", "okhttp"}, k = 1, mv = {1, 4, 0})
public abstract class EventListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18154b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EventListener f18153a = new b();

    /* JADX INFO: renamed from: okhttp3.r$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lokhttp3/EventListener$Factory;", BuildConfig.FLAVOR, "create", "Lokhttp3/EventListener;", "call", "Lokhttp3/Call;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public interface c {
        EventListener a(Call call);
    }

    public void a(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void a(Call call, long j) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void a(Call call, IOException iOException) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(iOException, "ioe");
    }

    public void a(Call call, String str) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(str, "domainName");
    }

    public void a(Call call, String str, List<InetAddress> list) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(str, "domainName");
        kotlin.jvm.internal.j.d(list, "inetAddressList");
    }

    public void a(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(inetSocketAddress, "inetSocketAddress");
        kotlin.jvm.internal.j.d(proxy, "proxy");
    }

    public void a(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(inetSocketAddress, "inetSocketAddress");
        kotlin.jvm.internal.j.d(proxy, "proxy");
    }

    public void a(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(inetSocketAddress, "inetSocketAddress");
        kotlin.jvm.internal.j.d(proxy, "proxy");
        kotlin.jvm.internal.j.d(iOException, "ioe");
    }

    public void a(Call call, Request request) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(request, "request");
    }

    public void a(Call call, Response response) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(response, "response");
    }

    public void a(Call call, Connection connection) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(connection, "connection");
    }

    public void a(Call call, Handshake handshake) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void a(Call call, HttpUrl httpUrl) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(httpUrl, "url");
    }

    public void a(Call call, HttpUrl httpUrl, List<Proxy> list) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(httpUrl, "url");
        kotlin.jvm.internal.j.d(list, "proxies");
    }

    public void b(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void b(Call call, long j) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void b(Call call, IOException iOException) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(iOException, "ioe");
    }

    public void b(Call call, Response response) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(response, "response");
    }

    public void b(Call call, Connection connection) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(connection, "connection");
    }

    public void c(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void c(Call call, IOException iOException) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(iOException, "ioe");
    }

    public void c(Call call, Response response) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(response, "response");
    }

    public void d(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void d(Call call, Response response) {
        kotlin.jvm.internal.j.d(call, "call");
        kotlin.jvm.internal.j.d(response, "cachedResponse");
    }

    public void e(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void f(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void g(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void h(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    public void i(Call call) {
        kotlin.jvm.internal.j.d(call, "call");
    }

    /* JADX INFO: renamed from: okhttp3.r$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/EventListener$Companion;", BuildConfig.FLAVOR, "()V", "NONE", "Lokhttp3/EventListener;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: okhttp3.r$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"okhttp3/EventListener$Companion$NONE$1", "Lokhttp3/EventListener;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b extends EventListener {
        b() {
        }
    }
}

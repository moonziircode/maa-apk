package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.Address;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.b;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: renamed from: okhttp3.internal.d.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ0\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0002J8\u0010%\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002J\u0006\u0010'\u001a\u00020$J\n\u0010(\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lokhttp3/internal/connection/ExchangeFinder;", BuildConfig.FLAVOR, "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "address", "Lokhttp3/Address;", "call", "Lokhttp3/internal/connection/RealCall;", "eventListener", "Lokhttp3/EventListener;", "(Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Address;Lokhttp3/internal/connection/RealCall;Lokhttp3/EventListener;)V", "getAddress$okhttp", "()Lokhttp3/Address;", "connectionShutdownCount", BuildConfig.FLAVOR, "nextRouteToTry", "Lokhttp3/Route;", "otherFailureCount", "refusedStreamCount", "routeSelection", "Lokhttp3/internal/connection/RouteSelector$Selection;", "routeSelector", "Lokhttp3/internal/connection/RouteSelector;", "find", "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "chain", "Lokhttp3/internal/http/RealInterceptorChain;", "findConnection", "Lokhttp3/internal/connection/RealConnection;", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", BuildConfig.FLAVOR, "findHealthyConnection", "doExtensiveHealthChecks", "retryAfterFailure", "retryRoute", "sameHostAndPort", "url", "Lokhttp3/HttpUrl;", "trackFailure", BuildConfig.FLAVOR, "e", "Ljava/io/IOException;", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class ExchangeFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RouteSelector.b f17860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RouteSelector f17861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17863d;
    private int e;
    private Route f;
    private final RealConnectionPool g;
    private final Address h;
    private final RealCall i;
    private final EventListener j;

    public ExchangeFinder(RealConnectionPool realConnectionPool, Address address, RealCall realCall, EventListener eventListener) {
        j.d(realConnectionPool, "connectionPool");
        j.d(address, "address");
        j.d(realCall, "call");
        j.d(eventListener, "eventListener");
        this.g = realConnectionPool;
        this.h = address;
        this.i = realCall;
        this.j = eventListener;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Address getH() {
        return this.h;
    }

    public final ExchangeCodec a(OkHttpClient okHttpClient, RealInterceptorChain realInterceptorChain) {
        j.d(okHttpClient, "client");
        j.d(realInterceptorChain, "chain");
        try {
            return a(realInterceptorChain.getG(), realInterceptorChain.i(), realInterceptorChain.getI(), okHttpClient.getC(), okHttpClient.getG(), !j.a((Object) realInterceptorChain.g().getF17696c(), (Object) "GET")).a(okHttpClient, realInterceptorChain);
        } catch (IOException e) {
            a(e);
            throw new RouteException(e);
        } catch (RouteException e2) {
            a(e2.getF17885a());
            throw e2;
        }
    }

    private final RealConnection a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            RealConnection realConnectionA = a(i, i2, i3, i4, z);
            if (realConnectionA.b(z2)) {
                return realConnectionA;
            }
            realConnectionA.g();
            if (this.f == null) {
                RouteSelector.b bVar = this.f17860a;
                if (bVar != null ? bVar.a() : true) {
                    continue;
                } else {
                    RouteSelector routeSelector = this.f17861b;
                    if (!(routeSelector != null ? routeSelector.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final okhttp3.internal.connection.RealConnection a(int r15, int r16, int r17, int r18, boolean r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ExchangeFinder.a(int, int, int, int, boolean):okhttp3.internal.d.f");
    }

    public final void a(IOException iOException) {
        j.d(iOException, "e");
        this.f = (Route) null;
        if ((iOException instanceof StreamResetException) && ((StreamResetException) iOException).f18063a == ErrorCode.REFUSED_STREAM) {
            this.f17862c++;
        } else if (iOException instanceof ConnectionShutdownException) {
            this.f17863d++;
        } else {
            this.e++;
        }
    }

    public final boolean a() {
        RouteSelector routeSelector;
        if (this.f17862c == 0 && this.f17863d == 0 && this.e == 0) {
            return false;
        }
        if (this.f != null) {
            return true;
        }
        Route routeC = c();
        if (routeC != null) {
            this.f = routeC;
            return true;
        }
        RouteSelector.b bVar = this.f17860a;
        if ((bVar == null || !bVar.a()) && (routeSelector = this.f17861b) != null) {
            return routeSelector.a();
        }
        return true;
    }

    private final Route c() {
        RealConnection g;
        if (this.f17862c > 1 || this.f17863d > 1 || this.e > 0 || (g = this.i.getG()) == null) {
            return null;
        }
        synchronized (g) {
            if (g.getM() != 0) {
                return null;
            }
            if (b.a(g.getT().getF17727a().getF17677a(), this.h.getF17677a())) {
                return g.getT();
            }
            return null;
        }
    }

    public final boolean a(HttpUrl httpUrl) {
        j.d(httpUrl, "url");
        HttpUrl f17677a = this.h.getF17677a();
        return httpUrl.getG() == f17677a.getG() && j.a((Object) httpUrl.getF(), (Object) f17677a.getF());
    }
}

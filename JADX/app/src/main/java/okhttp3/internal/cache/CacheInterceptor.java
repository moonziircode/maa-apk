package okhttp3.internal.cache;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.http.e;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import okio.p;

/* JADX INFO: renamed from: okhttp3.internal.b.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor;", "Lokhttp3/Interceptor;", "cache", "Lokhttp3/Cache;", "(Lokhttp3/Cache;)V", "getCache$okhttp", "()Lokhttp3/Cache;", "cacheWritingResponse", "Lokhttp3/Response;", "cacheRequest", "Lokhttp3/internal/cache/CacheRequest;", "response", "intercept", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class CacheInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17788b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Cache f17789c;

    public CacheInterceptor(Cache cache) {
        this.f17789c = cache;
    }

    @Override // okhttp3.Interceptor
    public Response a(Interceptor.a aVar) throws IOException {
        EventListener f17865b;
        ResponseBody h;
        ResponseBody h2;
        j.d(aVar, "chain");
        Call callC = aVar.c();
        Cache cache = this.f17789c;
        Response responseA = cache != null ? cache.a(aVar.getF()) : null;
        CacheStrategy cacheStrategyA = new CacheStrategy.b(System.currentTimeMillis(), aVar.getF(), responseA).a();
        Request requestA = cacheStrategyA.getF17795b();
        Response responseB = cacheStrategyA.getF17796c();
        Cache cache2 = this.f17789c;
        if (cache2 != null) {
            cache2.a(cacheStrategyA);
        }
        RealCall realCall = (RealCall) (!(callC instanceof RealCall) ? null : callC);
        if (realCall == null || (f17865b = realCall.getF17865b()) == null) {
            f17865b = EventListener.f18153a;
        }
        if (responseA != null && responseB == null && (h2 = responseA.getH()) != null) {
            okhttp3.internal.b.a(h2);
        }
        if (requestA == null && responseB == null) {
            Response responseB2 = new Response.a().a(aVar.getF()).a(Protocol.HTTP_1_1).a(504).a("Unsatisfiable Request (only-if-cached)").a(okhttp3.internal.b.f17783c).a(-1L).b(System.currentTimeMillis()).b();
            f17865b.b(callC, responseB2);
            return responseB2;
        }
        if (requestA == null) {
            j.a(responseB);
            Response responseB3 = responseB.b().b(f17788b.a(responseB)).b();
            f17865b.c(callC, responseB3);
            return responseB3;
        }
        if (responseB != null) {
            f17865b.d(callC, responseB);
        } else if (this.f17789c != null) {
            f17865b.i(callC);
        }
        try {
            Response responseA2 = aVar.a(requestA);
            if (responseA2 == null && responseA != null && h != null) {
            }
            if (responseB != null) {
                if (responseA2 != null && responseA2.getCode() == 304) {
                    Response.a aVarB = responseB.b();
                    a aVar2 = f17788b;
                    Response responseB4 = aVarB.a(aVar2.a(responseB.getG(), responseA2.getG())).a(responseA2.getL()).b(responseA2.getM()).b(aVar2.a(responseB)).a(aVar2.a(responseA2)).b();
                    ResponseBody h3 = responseA2.getH();
                    j.a(h3);
                    h3.close();
                    Cache cache3 = this.f17789c;
                    j.a(cache3);
                    cache3.c();
                    this.f17789c.a(responseB, responseB4);
                    f17865b.c(callC, responseB4);
                    return responseB4;
                }
                ResponseBody h4 = responseB.getH();
                if (h4 != null) {
                    okhttp3.internal.b.a(h4);
                }
            }
            j.a(responseA2);
            Response.a aVarB2 = responseA2.b();
            a aVar3 = f17788b;
            Response responseB5 = aVarB2.b(aVar3.a(responseB)).a(aVar3.a(responseA2)).b();
            if (this.f17789c != null) {
                if (e.a(responseB5) && CacheStrategy.f17794a.a(responseB5, requestA)) {
                    Response responseA3 = a(this.f17789c.a(responseB5), responseB5);
                    if (responseB != null) {
                        f17865b.i(callC);
                    }
                    return responseA3;
                }
                if (HttpMethod.f17905a.a(requestA.getF17696c())) {
                    try {
                        this.f17789c.b(requestA);
                    } catch (IOException unused) {
                    }
                }
            }
            return responseB5;
        } finally {
            if (responseA != null && (h = responseA.getH()) != null) {
                okhttp3.internal.b.a(h);
            }
        }
    }

    private final Response a(CacheRequest cacheRequest, Response response) throws IOException {
        if (cacheRequest == null) {
            return response;
        }
        Sink f17752c = cacheRequest.getF17752c();
        ResponseBody h = response.getH();
        j.a(h);
        b bVar = new b(h.getF17741b(), cacheRequest, p.a(f17752c));
        return response.b().a(new RealResponseBody(Response.a(response, "Content-Type", null, 2, null), response.getH().getF17911c(), p.a(bVar))).b();
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"okhttp3/internal/cache/CacheInterceptor$cacheWritingResponse$cacheWritingSource$1", "Lokio/Source;", "cacheRequestClosed", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "timeout", "Lokio/Timeout;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Source {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BufferedSource f17790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CacheRequest f17791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BufferedSink f17792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17793d;

        b(BufferedSource bufferedSource, CacheRequest cacheRequest, BufferedSink bufferedSink) {
            this.f17790a = bufferedSource;
            this.f17791b = cacheRequest;
            this.f17792c = bufferedSink;
        }

        @Override // okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            try {
                long jA = this.f17790a.a(buffer, j);
                if (jA == -1) {
                    if (!this.f17793d) {
                        this.f17793d = true;
                        this.f17792c.close();
                    }
                    return -1L;
                }
                buffer.a(this.f17792c.getF3438a(), buffer.getF3405b() - jA, jA);
                this.f17792c.f();
                return jA;
            } catch (IOException e) {
                if (!this.f17793d) {
                    this.f17793d = true;
                    this.f17791b.b();
                }
                throw e;
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: a */
        public Timeout getF3424b() {
            return this.f17790a.getF3424b();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f17793d && !okhttp3.internal.b.b(this, 100, TimeUnit.MILLISECONDS)) {
                this.f17793d = true;
                this.f17791b.b();
            }
            this.f17790a.close();
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor$Companion;", BuildConfig.FLAVOR, "()V", "combine", "Lokhttp3/Headers;", "cachedHeaders", "networkHeaders", "isContentSpecificHeader", BuildConfig.FLAVOR, "fieldName", BuildConfig.FLAVOR, "isEndToEnd", "stripBody", "Lokhttp3/Response;", "response", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Response a(Response response) {
            return (response != null ? response.getH() : null) != null ? response.b().a((ResponseBody) null).b() : response;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Headers a(Headers headers, Headers headers2) {
            Headers.a aVar = new Headers.a();
            int iA = headers.a();
            for (int i = 0; i < iA; i++) {
                String strA = headers.a(i);
                String strB = headers.b(i);
                if (!n.a("Warning", strA, true) || !n.b(strB, "1", false, 2, (Object) null)) {
                    a aVar2 = this;
                    if (aVar2.b(strA) || !aVar2.a(strA) || headers2.a(strA) == null) {
                        aVar.c(strA, strB);
                    }
                }
            }
            int iA2 = headers2.a();
            for (int i2 = 0; i2 < iA2; i2++) {
                String strA2 = headers2.a(i2);
                a aVar3 = this;
                if (!aVar3.b(strA2) && aVar3.a(strA2)) {
                    aVar.c(strA2, headers2.b(i2));
                }
            }
            return aVar.b();
        }

        private final boolean a(String str) {
            return (n.a("Connection", str, true) || n.a("Keep-Alive", str, true) || n.a("Proxy-Authenticate", str, true) || n.a("Proxy-Authorization", str, true) || n.a("TE", str, true) || n.a("Trailers", str, true) || n.a("Transfer-Encoding", str, true) || n.a("Upgrade", str, true)) ? false : true;
        }

        private final boolean b(String str) {
            return n.a("Content-Length", str, true) || n.a("Content-Encoding", str, true) || n.a("Content-Type", str, true);
        }
    }
}

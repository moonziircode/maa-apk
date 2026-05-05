package okhttp3.internal.http2;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.b;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.http.e;
import okio.Sink;
import okio.Source;

/* JADX INFO: renamed from: okhttp3.internal.g.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lokhttp3/internal/http2/Http2ExchangeCodec;", "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "connection", "Lokhttp3/internal/connection/RealConnection;", "chain", "Lokhttp3/internal/http/RealInterceptorChain;", "http2Connection", "Lokhttp3/internal/http2/Http2Connection;", "(Lokhttp3/OkHttpClient;Lokhttp3/internal/connection/RealConnection;Lokhttp3/internal/http/RealInterceptorChain;Lokhttp3/internal/http2/Http2Connection;)V", "canceled", BuildConfig.FLAVOR, "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "protocol", "Lokhttp3/Protocol;", "stream", "Lokhttp3/internal/http2/Http2Stream;", "cancel", BuildConfig.FLAVOR, "createRequestBody", "Lokio/Sink;", "request", "Lokhttp3/Request;", "contentLength", BuildConfig.FLAVOR, "finishRequest", "flushRequest", "openResponseBodySource", "Lokio/Source;", "response", "Lokhttp3/Response;", "readResponseHeaders", "Lokhttp3/Response$Builder;", "expectContinue", "reportedContentLength", "trailers", "Lokhttp3/Headers;", "writeRequestHeaders", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Http2ExchangeCodec implements ExchangeCodec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18023b = new a(null);
    private static final List<String> i = b.a("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    private static final List<String> j = b.a("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Http2Stream f18024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Protocol f18025d;
    private volatile boolean e;
    private final RealConnection f;
    private final RealInterceptorChain g;
    private final Http2Connection h;

    public Http2ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, RealInterceptorChain realInterceptorChain, Http2Connection http2Connection) {
        Protocol protocol;
        j.d(okHttpClient, "client");
        j.d(realConnection, "connection");
        j.d(realInterceptorChain, "chain");
        j.d(http2Connection, "http2Connection");
        this.f = realConnection;
        this.g = realInterceptorChain;
        this.h = http2Connection;
        if (okHttpClient.s().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        } else {
            protocol = Protocol.HTTP_2;
        }
        this.f18025d = protocol;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: a, reason: from getter */
    public RealConnection getF() {
        return this.f;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Sink a(Request request, long j2) {
        j.d(request, "request");
        Http2Stream http2Stream = this.f18024c;
        j.a(http2Stream);
        return http2Stream.p();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void a(Request request) throws IOException {
        j.d(request, "request");
        if (this.f18024c != null) {
            return;
        }
        this.f18024c = this.h.a(f18023b.a(request), request.getE() != null);
        if (this.e) {
            Http2Stream http2Stream = this.f18024c;
            j.a(http2Stream);
            http2Stream.a(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        Http2Stream http2Stream2 = this.f18024c;
        j.a(http2Stream2);
        http2Stream2.n().a(this.g.i(), TimeUnit.MILLISECONDS);
        Http2Stream http2Stream3 = this.f18024c;
        j.a(http2Stream3);
        http2Stream3.o().a(this.g.getI(), TimeUnit.MILLISECONDS);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void b() throws IOException {
        this.h.k();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void c() throws IOException {
        Http2Stream http2Stream = this.f18024c;
        j.a(http2Stream);
        http2Stream.p().close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Response.a a(boolean z) throws IOException {
        Http2Stream http2Stream = this.f18024c;
        j.a(http2Stream);
        Response.a aVarA = f18023b.a(http2Stream.m(), this.f18025d);
        if (z && aVarA.getF17716c() == 100) {
            return null;
        }
        return aVarA;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long a(Response response) {
        j.d(response, "response");
        if (e.a(response)) {
            return b.a(response);
        }
        return 0L;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Source b(Response response) {
        j.d(response, "response");
        Http2Stream http2Stream = this.f18024c;
        j.a(http2Stream);
        return http2Stream.getH();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void d() {
        this.e = true;
        Http2Stream http2Stream = this.f18024c;
        if (http2Stream != null) {
            http2Stream.a(ErrorCode.CANCEL);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.g$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/http2/Http2ExchangeCodec$Companion;", BuildConfig.FLAVOR, "()V", "CONNECTION", BuildConfig.FLAVOR, "ENCODING", "HOST", "HTTP_2_SKIPPED_REQUEST_HEADERS", BuildConfig.FLAVOR, "HTTP_2_SKIPPED_RESPONSE_HEADERS", "KEEP_ALIVE", "PROXY_CONNECTION", "TE", "TRANSFER_ENCODING", "UPGRADE", "http2HeadersList", "Lokhttp3/internal/http2/Header;", "request", "Lokhttp3/Request;", "readHttp2HeadersList", "Lokhttp3/Response$Builder;", "headerBlock", "Lokhttp3/Headers;", "protocol", "Lokhttp3/Protocol;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final List<Header> a(Request request) {
            j.d(request, "request");
            Headers f17697d = request.getF17697d();
            ArrayList arrayList = new ArrayList(f17697d.a() + 4);
            arrayList.add(new Header(Header.f, request.getF17696c()));
            arrayList.add(new Header(Header.g, RequestLine.f17913a.a(request.getF17695b())));
            String strA = request.a("Host");
            if (strA != null) {
                arrayList.add(new Header(Header.i, strA));
            }
            arrayList.add(new Header(Header.h, request.getF17695b().getF18174c()));
            int iA = f17697d.a();
            for (int i = 0; i < iA; i++) {
                String strA2 = f17697d.a(i);
                Locale locale = Locale.US;
                j.b(locale, "Locale.US");
                Objects.requireNonNull(strA2, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = strA2.toLowerCase(locale);
                j.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!Http2ExchangeCodec.i.contains(lowerCase) || (j.a((Object) lowerCase, (Object) "te") && j.a((Object) f17697d.b(i), (Object) "trailers"))) {
                    arrayList.add(new Header(lowerCase, f17697d.b(i)));
                }
            }
            return arrayList;
        }

        public final Response.a a(Headers headers, Protocol protocol) throws IOException {
            j.d(headers, "headerBlock");
            j.d(protocol, "protocol");
            StatusLine statusLineA = (StatusLine) null;
            Headers.a aVar = new Headers.a();
            int iA = headers.a();
            for (int i = 0; i < iA; i++) {
                String strA = headers.a(i);
                String strB = headers.b(i);
                if (!j.a((Object) strA, (Object) ":status")) {
                    if (!Http2ExchangeCodec.j.contains(strA)) {
                        aVar.c(strA, strB);
                    }
                } else {
                    statusLineA = StatusLine.f17916d.a("HTTP/1.1 " + strB);
                }
            }
            if (statusLineA == null) {
                throw new ProtocolException("Expected ':status' header not present");
            }
            return new Response.a().a(protocol).a(statusLineA.f17918b).a(statusLineA.f17919c).a(aVar.b());
        }
    }
}

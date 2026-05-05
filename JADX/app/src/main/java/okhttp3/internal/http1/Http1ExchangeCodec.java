package okhttp3.internal.http1;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: renamed from: okhttp3.internal.f.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 ?2\u00020\u0001:\u0007<=>?@ABB'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020\u001cH\u0016J\b\u0010'\u001a\u00020\u001eH\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020!H\u0002J\b\u0010.\u001a\u00020\u001eH\u0002J\b\u0010/\u001a\u00020)H\u0002J\u0010\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u0019H\u0016J\u0012\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u0010H\u0016J\u0010\u00105\u001a\u00020!2\u0006\u00101\u001a\u00020\u0019H\u0016J\u000e\u00106\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u0019J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u00152\u0006\u00109\u001a\u00020:J\u0010\u0010;\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0017H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0016\u001a\u00020\u0010*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0018\u0010\u0016\u001a\u00020\u0010*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001a¨\u0006C"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec;", "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "connection", "Lokhttp3/internal/connection/RealConnection;", "source", "Lokio/BufferedSource;", "sink", "Lokio/BufferedSink;", "(Lokhttp3/OkHttpClient;Lokhttp3/internal/connection/RealConnection;Lokio/BufferedSource;Lokio/BufferedSink;)V", "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "headersReader", "Lokhttp3/internal/http1/HeadersReader;", "isClosed", BuildConfig.FLAVOR, "()Z", "state", BuildConfig.FLAVOR, "trailers", "Lokhttp3/Headers;", "isChunked", "Lokhttp3/Request;", "(Lokhttp3/Request;)Z", "Lokhttp3/Response;", "(Lokhttp3/Response;)Z", "cancel", BuildConfig.FLAVOR, "createRequestBody", "Lokio/Sink;", "request", "contentLength", BuildConfig.FLAVOR, "detachTimeout", "timeout", "Lokio/ForwardingTimeout;", "finishRequest", "flushRequest", "newChunkedSink", "newChunkedSource", "Lokio/Source;", "url", "Lokhttp3/HttpUrl;", "newFixedLengthSource", "length", "newKnownLengthSink", "newUnknownLengthSource", "openResponseBodySource", "response", "readResponseHeaders", "Lokhttp3/Response$Builder;", "expectContinue", "reportedContentLength", "skipConnectBody", "writeRequest", "headers", "requestLine", BuildConfig.FLAVOR, "writeRequestHeaders", "AbstractSource", "ChunkedSink", "ChunkedSource", "Companion", "FixedLengthSource", "KnownLengthSink", "UnknownLengthSource", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Http1ExchangeCodec implements ExchangeCodec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f17923b = new d(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HeadersReader f17925d;
    private Headers e;
    private final OkHttpClient f;
    private final RealConnection g;
    private final BufferedSource h;
    private final BufferedSink i;

    public Http1ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        j.d(realConnection, "connection");
        j.d(bufferedSource, "source");
        j.d(bufferedSink, "sink");
        this.f = okHttpClient;
        this.g = realConnection;
        this.h = bufferedSource;
        this.i = bufferedSink;
        this.f17925d = new HeadersReader(bufferedSource);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: a, reason: from getter */
    public RealConnection getF() {
        return this.g;
    }

    private final boolean d(Response response) {
        return n.a("chunked", Response.a(response, "Transfer-Encoding", null, 2, null), true);
    }

    private final boolean b(Request request) {
        return n.a("chunked", request.a("Transfer-Encoding"), true);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Sink a(Request request, long j) throws ProtocolException {
        j.d(request, "request");
        if (request.getE() != null && request.getE().d()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (b(request)) {
            return e();
        }
        if (j != -1) {
            return f();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void d() {
        getF().k();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void a(Request request) {
        j.d(request, "request");
        RequestLine requestLine = RequestLine.f17913a;
        Proxy.Type type = getF().getT().getF17728b().type();
        j.b(type, "connection.route().proxy.type()");
        a(request.getF17697d(), requestLine.a(request, type));
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long a(Response response) {
        j.d(response, "response");
        if (!okhttp3.internal.http.e.a(response)) {
            return 0L;
        }
        if (d(response)) {
            return -1L;
        }
        return okhttp3.internal.b.a(response);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Source b(Response response) {
        j.d(response, "response");
        if (!okhttp3.internal.http.e.a(response)) {
            return a(0L);
        }
        if (d(response)) {
            return a(response.getF17711b().getF17695b());
        }
        long jA = okhttp3.internal.b.a(response);
        if (jA != -1) {
            return a(jA);
        }
        return g();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void b() throws IOException {
        this.i.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void c() {
        this.i.flush();
    }

    public final void a(Headers headers, String str) {
        j.d(headers, "headers");
        j.d(str, "requestLine");
        if (!(this.f17924c == 0)) {
            throw new IllegalStateException(("state: " + this.f17924c).toString());
        }
        this.i.b(str).b("\r\n");
        int iA = headers.a();
        for (int i = 0; i < iA; i++) {
            this.i.b(headers.a(i)).b(": ").b(headers.b(i)).b("\r\n");
        }
        this.i.b("\r\n");
        this.f17924c = 1;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Response.a a(boolean z) {
        int i = this.f17924c;
        boolean z2 = true;
        if (i != 1 && i != 3) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException(("state: " + this.f17924c).toString());
        }
        try {
            StatusLine statusLineA = StatusLine.f17916d.a(this.f17925d.a());
            Response.a aVarA = new Response.a().a(statusLineA.f17917a).a(statusLineA.f17918b).a(statusLineA.f17919c).a(this.f17925d.b());
            if (z && statusLineA.f17918b == 100) {
                return null;
            }
            if (statusLineA.f17918b == 100) {
                this.f17924c = 3;
                return aVarA;
            }
            this.f17924c = 4;
            return aVarA;
        } catch (EOFException e2) {
            throw new IOException("unexpected end of stream on " + getF().getT().getF17727a().getF17677a().k(), e2);
        }
    }

    private final Sink e() {
        if (!(this.f17924c == 1)) {
            throw new IllegalStateException(("state: " + this.f17924c).toString());
        }
        this.f17924c = 2;
        return new b();
    }

    private final Sink f() {
        if (!(this.f17924c == 1)) {
            throw new IllegalStateException(("state: " + this.f17924c).toString());
        }
        this.f17924c = 2;
        return new f();
    }

    private final Source a(long j) {
        if (!(this.f17924c == 4)) {
            throw new IllegalStateException(("state: " + this.f17924c).toString());
        }
        this.f17924c = 5;
        return new e(j);
    }

    private final Source a(HttpUrl httpUrl) {
        if (!(this.f17924c == 4)) {
            throw new IllegalStateException(("state: " + this.f17924c).toString());
        }
        this.f17924c = 5;
        return new c(this, httpUrl);
    }

    private final Source g() {
        if (!(this.f17924c == 4)) {
            throw new IllegalStateException(("state: " + this.f17924c).toString());
        }
        this.f17924c = 5;
        getF().g();
        return new g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ForwardingTimeout forwardingTimeout) {
        Timeout f3414a = forwardingTimeout.getF3414a();
        forwardingTimeout.a(Timeout.f3394c);
        f3414a.ab_();
        f3414a.d();
    }

    public final void c(Response response) {
        j.d(response, "response");
        long jA = okhttp3.internal.b.a(response);
        if (jA == -1) {
            return;
        }
        Source sourceA = a(jA);
        okhttp3.internal.b.a(sourceA, Reader.READ_DONE, TimeUnit.MILLISECONDS);
        sourceA.close();
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0005\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$KnownLengthSink;", "Lokio/Sink;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "closed", BuildConfig.FLAVOR, "timeout", "Lokio/ForwardingTimeout;", "close", BuildConfig.FLAVOR, "flush", "Lokio/Timeout;", "write", "source", "Lokio/Buffer;", "byteCount", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    private final class f implements Sink {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ForwardingTimeout f17938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17939c;

        public f() {
            this.f17938b = new ForwardingTimeout(Http1ExchangeCodec.this.i.getF3430b());
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: a */
        public Timeout getF3430b() {
            return this.f17938b;
        }

        @Override // okio.Sink
        public void a_(Buffer buffer, long j) {
            j.d(buffer, "source");
            if (!(!this.f17939c)) {
                throw new IllegalStateException("closed".toString());
            }
            okhttp3.internal.b.a(buffer.getF3405b(), 0L, j);
            Http1ExchangeCodec.this.i.a_(buffer, j);
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (this.f17939c) {
                return;
            }
            Http1ExchangeCodec.this.i.flush();
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f17939c) {
                return;
            }
            this.f17939c = true;
            Http1ExchangeCodec.this.a(this.f17938b);
            Http1ExchangeCodec.this.f17924c = 3;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0005\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSink;", "Lokio/Sink;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "closed", BuildConfig.FLAVOR, "timeout", "Lokio/ForwardingTimeout;", "close", BuildConfig.FLAVOR, "flush", "Lokio/Timeout;", "write", "source", "Lokio/Buffer;", "byteCount", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    private final class b implements Sink {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ForwardingTimeout f17930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17931c;

        public b() {
            this.f17930b = new ForwardingTimeout(Http1ExchangeCodec.this.i.getF3430b());
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: a */
        public Timeout getF3430b() {
            return this.f17930b;
        }

        @Override // okio.Sink
        public void a_(Buffer buffer, long j) throws IOException {
            j.d(buffer, "source");
            if (!(!this.f17931c)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j == 0) {
                return;
            }
            Http1ExchangeCodec.this.i.m(j);
            Http1ExchangeCodec.this.i.b("\r\n");
            Http1ExchangeCodec.this.i.a_(buffer, j);
            Http1ExchangeCodec.this.i.b("\r\n");
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() {
            if (this.f17931c) {
                return;
            }
            Http1ExchangeCodec.this.i.flush();
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f17931c) {
                return;
            }
            this.f17931c = true;
            Http1ExchangeCodec.this.i.b("0\r\n\r\n");
            Http1ExchangeCodec.this.a(this.f17930b);
            Http1ExchangeCodec.this.f17924c = 3;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b¢\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\t\u001a\u00020\u0014H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokio/Source;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "closed", BuildConfig.FLAVOR, "getClosed", "()Z", "setClosed", "(Z)V", "timeout", "Lokio/ForwardingTimeout;", "getTimeout", "()Lokio/ForwardingTimeout;", "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "responseBodyComplete", BuildConfig.FLAVOR, "Lokio/Timeout;", "okhttp"}, k = 1, mv = {1, 4, 0})
    private abstract class a implements Source {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ForwardingTimeout f17927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17928c;

        public a() {
            this.f17927b = new ForwardingTimeout(Http1ExchangeCodec.this.h.getF3424b());
        }

        protected final void a(boolean z) {
            this.f17928c = z;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        protected final boolean getF17928c() {
            return this.f17928c;
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: a */
        public Timeout getF3424b() {
            return this.f17927b;
        }

        @Override // okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            try {
                return Http1ExchangeCodec.this.h.a(buffer, j);
            } catch (IOException e) {
                Http1ExchangeCodec.this.getF().g();
                c();
                throw e;
            }
        }

        public final void c() {
            if (Http1ExchangeCodec.this.f17924c == 6) {
                return;
            }
            if (Http1ExchangeCodec.this.f17924c == 5) {
                Http1ExchangeCodec.this.a(this.f17927b);
                Http1ExchangeCodec.this.f17924c = 6;
            } else {
                throw new IllegalStateException("state: " + Http1ExchangeCodec.this.f17924c);
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$FixedLengthSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "bytesRemaining", BuildConfig.FLAVOR, "(Lokhttp3/internal/http1/Http1ExchangeCodec;J)V", "close", BuildConfig.FLAVOR, "read", "sink", "Lokio/Buffer;", "byteCount", "okhttp"}, k = 1, mv = {1, 4, 0})
    private final class e extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17936c;

        public e(long j) {
            super();
            this.f17936c = j;
            if (j == 0) {
                c();
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            if (!(true ^ getF17928c())) {
                throw new IllegalStateException("closed".toString());
            }
            long j2 = this.f17936c;
            if (j2 == 0) {
                return -1L;
            }
            long jA = super.a(buffer, Math.min(j2, j));
            if (jA == -1) {
                Http1ExchangeCodec.this.getF().g();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                c();
                throw protocolException;
            }
            long j3 = this.f17936c - jA;
            this.f17936c = j3;
            if (j3 == 0) {
                c();
            }
            return jA;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getF17928c()) {
                return;
            }
            if (this.f17936c != 0 && !okhttp3.internal.b.b(this, 100, TimeUnit.MILLISECONDS)) {
                Http1ExchangeCodec.this.getF().g();
                c();
            }
            a(true);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "url", "Lokhttp3/HttpUrl;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;Lokhttp3/HttpUrl;)V", "bytesRemainingInChunk", BuildConfig.FLAVOR, "hasMoreChunks", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "read", "sink", "Lokio/Buffer;", "byteCount", "readChunkSize", "okhttp"}, k = 1, mv = {1, 4, 0})
    private final class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Http1ExchangeCodec f17932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17934d;
        private final HttpUrl e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            super();
            j.d(httpUrl, "url");
            this.f17932b = http1ExchangeCodec;
            this.e = httpUrl;
            this.f17933c = -1L;
            this.f17934d = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            if (!(true ^ getF17928c())) {
                throw new IllegalStateException("closed".toString());
            }
            if (!this.f17934d) {
                return -1L;
            }
            long j2 = this.f17933c;
            if (j2 == 0 || j2 == -1) {
                d();
                if (!this.f17934d) {
                    return -1L;
                }
            }
            long jA = super.a(buffer, Math.min(j, this.f17933c));
            if (jA == -1) {
                this.f17932b.getF().g();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                c();
                throw protocolException;
            }
            this.f17933c -= jA;
            return jA;
        }

        private final void d() throws IOException {
            if (this.f17933c != -1) {
                this.f17932b.h.t();
            }
            try {
                this.f17933c = this.f17932b.h.q();
                String strT = this.f17932b.h.t();
                if (strT == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = n.b((CharSequence) strT).toString();
                if (this.f17933c >= 0) {
                    if (!(string.length() > 0) || n.b(string, ";", false, 2, (Object) null)) {
                        if (this.f17933c == 0) {
                            this.f17934d = false;
                            Http1ExchangeCodec http1ExchangeCodec = this.f17932b;
                            http1ExchangeCodec.e = http1ExchangeCodec.f17925d.b();
                            OkHttpClient okHttpClient = this.f17932b.f;
                            j.a(okHttpClient);
                            CookieJar k = okHttpClient.getK();
                            HttpUrl httpUrl = this.e;
                            Headers headers = this.f17932b.e;
                            j.a(headers);
                            okhttp3.internal.http.e.a(k, httpUrl, headers);
                            c();
                            return;
                        }
                        return;
                    }
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f17933c + string + '\"');
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getF17928c()) {
                return;
            }
            if (this.f17934d && !okhttp3.internal.b.b(this, 100, TimeUnit.MILLISECONDS)) {
                this.f17932b.getF().g();
                c();
            }
            a(true);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$UnknownLengthSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "inputExhausted", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "okhttp"}, k = 1, mv = {1, 4, 0})
    private final class g extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17941c;

        public g() {
            super();
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            if (!(!getF17928c())) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.f17941c) {
                return -1L;
            }
            long jA = super.a(buffer, j);
            if (jA != -1) {
                return jA;
            }
            this.f17941c = true;
            c();
            return -1L;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getF17928c()) {
                return;
            }
            if (!this.f17941c) {
                c();
            }
            a(true);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$Companion;", BuildConfig.FLAVOR, "()V", "NO_CHUNK_YET", BuildConfig.FLAVOR, "STATE_CLOSED", BuildConfig.FLAVOR, "STATE_IDLE", "STATE_OPEN_REQUEST_BODY", "STATE_OPEN_RESPONSE_BODY", "STATE_READING_RESPONSE_BODY", "STATE_READ_RESPONSE_HEADERS", "STATE_WRITING_REQUEST_BODY", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}

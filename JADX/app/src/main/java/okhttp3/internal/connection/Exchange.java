package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Sink;
import okio.Source;
import okio.p;

/* JADX INFO: renamed from: okhttp3.internal.d.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002ABB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ7\u0010\u001c\u001a\u0002H\u001d\"\n\b\u0000\u0010\u001d*\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u0002H\u001d¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0016J\u0006\u0010,\u001a\u00020&J\u0006\u0010-\u001a\u00020&J\u0006\u0010.\u001a\u00020&J\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020&J\u0006\u00102\u001a\u00020&J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u000206J\u0010\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u0016J\u000e\u0010:\u001a\u00020&2\u0006\u00105\u001a\u000206J\u0006\u0010;\u001a\u00020&J\u0010\u0010<\u001a\u00020&2\u0006\u0010#\u001a\u00020\u001eH\u0002J\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020&J\u000e\u0010@\u001a\u00020&2\u0006\u0010)\u001a\u00020*R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018¨\u0006C"}, d2 = {"Lokhttp3/internal/connection/Exchange;", BuildConfig.FLAVOR, "call", "Lokhttp3/internal/connection/RealCall;", "eventListener", "Lokhttp3/EventListener;", "finder", "Lokhttp3/internal/connection/ExchangeFinder;", "codec", "Lokhttp3/internal/http/ExchangeCodec;", "(Lokhttp3/internal/connection/RealCall;Lokhttp3/EventListener;Lokhttp3/internal/connection/ExchangeFinder;Lokhttp3/internal/http/ExchangeCodec;)V", "getCall$okhttp", "()Lokhttp3/internal/connection/RealCall;", "connection", "Lokhttp3/internal/connection/RealConnection;", "getConnection$okhttp", "()Lokhttp3/internal/connection/RealConnection;", "getEventListener$okhttp", "()Lokhttp3/EventListener;", "getFinder$okhttp", "()Lokhttp3/internal/connection/ExchangeFinder;", "isCoalescedConnection", BuildConfig.FLAVOR, "isCoalescedConnection$okhttp", "()Z", "<set-?>", "isDuplex", "isDuplex$okhttp", "bodyComplete", "E", "Ljava/io/IOException;", "bytesRead", BuildConfig.FLAVOR, "responseDone", "requestDone", "e", "(JZZLjava/io/IOException;)Ljava/io/IOException;", "cancel", BuildConfig.FLAVOR, "createRequestBody", "Lokio/Sink;", "request", "Lokhttp3/Request;", "duplex", "detachWithViolence", "finishRequest", "flushRequest", "newWebSocketStreams", "Lokhttp3/internal/ws/RealWebSocket$Streams;", "noNewExchangesOnConnection", "noRequestBody", "openResponseBody", "Lokhttp3/ResponseBody;", "response", "Lokhttp3/Response;", "readResponseHeaders", "Lokhttp3/Response$Builder;", "expectContinue", "responseHeadersEnd", "responseHeadersStart", "trackFailure", "trailers", "Lokhttp3/Headers;", "webSocketUpgradeFailed", "writeRequestHeaders", "RequestBodySink", "ResponseBodySource", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Exchange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RealConnection f17849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RealCall f17850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EventListener f17851d;
    private final ExchangeFinder e;
    private final ExchangeCodec f;

    public Exchange(RealCall realCall, EventListener eventListener, ExchangeFinder exchangeFinder, ExchangeCodec exchangeCodec) {
        j.d(realCall, "call");
        j.d(eventListener, "eventListener");
        j.d(exchangeFinder, "finder");
        j.d(exchangeCodec, "codec");
        this.f17850c = realCall;
        this.f17851d = eventListener;
        this.e = exchangeFinder;
        this.f = exchangeCodec;
        this.f17849b = exchangeCodec.getF();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final RealCall getF17850c() {
        return this.f17850c;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final EventListener getF17851d() {
        return this.f17851d;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ExchangeFinder getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF17848a() {
        return this.f17848a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final RealConnection getF17849b() {
        return this.f17849b;
    }

    public final boolean c() {
        return !j.a((Object) this.e.getH().getF17677a().getF(), (Object) this.f17849b.getT().getF17727a().getF17677a().getF());
    }

    public final void a(Request request) throws IOException {
        j.d(request, "request");
        try {
            this.f17851d.c(this.f17850c);
            this.f.a(request);
            this.f17851d.a(this.f17850c, request);
        } catch (IOException e) {
            this.f17851d.a(this.f17850c, e);
            a(e);
            throw e;
        }
    }

    public final Sink a(Request request, boolean z) throws IOException {
        j.d(request, "request");
        this.f17848a = z;
        RequestBody e = request.getE();
        j.a(e);
        long jB = e.b();
        this.f17851d.d(this.f17850c);
        return new a(this, this.f.a(request, jB), jB);
    }

    public final void d() throws IOException {
        try {
            this.f.b();
        } catch (IOException e) {
            this.f17851d.a(this.f17850c, e);
            a(e);
            throw e;
        }
    }

    public final void e() throws IOException {
        try {
            this.f.c();
        } catch (IOException e) {
            this.f17851d.a(this.f17850c, e);
            a(e);
            throw e;
        }
    }

    public final void f() {
        this.f17851d.e(this.f17850c);
    }

    public final Response.a a(boolean z) throws IOException {
        try {
            Response.a aVarA = this.f.a(z);
            if (aVarA != null) {
                aVarA.a(this);
            }
            return aVarA;
        } catch (IOException e) {
            this.f17851d.b(this.f17850c, e);
            a(e);
            throw e;
        }
    }

    public final void a(Response response) {
        j.d(response, "response");
        this.f17851d.a(this.f17850c, response);
    }

    public final ResponseBody b(Response response) throws IOException {
        j.d(response, "response");
        try {
            String strA = Response.a(response, "Content-Type", null, 2, null);
            long jA = this.f.a(response);
            return new RealResponseBody(strA, jA, p.a(new b(this, this.f.b(response), jA)));
        } catch (IOException e) {
            this.f17851d.b(this.f17850c, e);
            a(e);
            throw e;
        }
    }

    public final void g() {
        this.f.getF().g();
    }

    public final void h() {
        this.f.d();
    }

    public final void i() {
        this.f.d();
        this.f17850c.a(this, true, true, null);
    }

    private final void a(IOException iOException) {
        this.e.a(iOException);
        this.f.getF().a(this.f17850c, iOException);
    }

    public final <E extends IOException> E a(long j, boolean z, boolean z2, E e) {
        if (e != null) {
            a(e);
        }
        if (z2) {
            if (e != null) {
                this.f17851d.a(this.f17850c, e);
            } else {
                this.f17851d.a(this.f17850c, j);
            }
        }
        if (z) {
            if (e != null) {
                this.f17851d.b(this.f17850c, e);
            } else {
                this.f17851d.b(this.f17850c, j);
            }
        }
        return (E) this.f17850c.a(this, z2, z, e);
    }

    public final void j() {
        this.f17850c.a(this, true, false, null);
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J!\u0010\r\u001a\u0002H\u000e\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u0002H\u000eH\u0002¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/connection/Exchange$RequestBodySink;", "Lokio/ForwardingSink;", "delegate", "Lokio/Sink;", "contentLength", BuildConfig.FLAVOR, "(Lokhttp3/internal/connection/Exchange;Lokio/Sink;J)V", "bytesReceived", "closed", BuildConfig.FLAVOR, "completed", "close", BuildConfig.FLAVOR, "complete", "E", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)Ljava/io/IOException;", "flush", "write", "source", "Lokio/Buffer;", "byteCount", "okhttp"}, k = 1, mv = {1, 4, 0})
    private final class a extends ForwardingSink {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Exchange f17852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17855d;
        private final long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Exchange exchange, Sink sink, long j) {
            super(sink);
            j.d(sink, "delegate");
            this.f17852a = exchange;
            this.e = j;
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void a_(Buffer buffer, long j) throws IOException {
            j.d(buffer, "source");
            if (!(!this.f17855d)) {
                throw new IllegalStateException("closed".toString());
            }
            long j2 = this.e;
            if (j2 != -1 && this.f17854c + j > j2) {
                throw new ProtocolException("expected " + this.e + " bytes but received " + (this.f17854c + j));
            }
            try {
                super.a_(buffer, j);
                this.f17854c += j;
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f17855d) {
                return;
            }
            this.f17855d = true;
            long j = this.e;
            if (j != -1 && this.f17854c != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        private final <E extends IOException> E a(E e) {
            if (this.f17853b) {
                return e;
            }
            this.f17853b = true;
            return (E) this.f17852a.a(this.f17854c, false, true, e);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J\u001f\u0010\u000e\u001a\u0002H\u000f\"\n\b\u0000\u0010\u000f*\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u0002H\u000f¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/connection/Exchange$ResponseBodySource;", "Lokio/ForwardingSource;", "delegate", "Lokio/Source;", "contentLength", BuildConfig.FLAVOR, "(Lokhttp3/internal/connection/Exchange;Lokio/Source;J)V", "bytesReceived", "closed", BuildConfig.FLAVOR, "completed", "invokeStartEvent", "close", BuildConfig.FLAVOR, "complete", "E", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)Ljava/io/IOException;", "read", "sink", "Lokio/Buffer;", "byteCount", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class b extends ForwardingSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Exchange f17856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f17857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17859d;
        private boolean e;
        private final long f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Exchange exchange, Source source, long j) {
            super(source);
            j.d(source, "delegate");
            this.f17856a = exchange;
            this.f = j;
            this.f17858c = true;
            if (j == 0) {
                a(null);
            }
        }

        @Override // okio.ForwardingSource, okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            if (!(!this.e)) {
                throw new IllegalStateException("closed".toString());
            }
            try {
                long jA = getF3413a().a(buffer, j);
                if (this.f17858c) {
                    this.f17858c = false;
                    this.f17856a.getF17851d().f(this.f17856a.getF17850c());
                }
                if (jA == -1) {
                    a(null);
                    return -1L;
                }
                long j2 = this.f17857b + jA;
                long j3 = this.f;
                if (j3 != -1 && j2 > j3) {
                    throw new ProtocolException("expected " + this.f + " bytes but received " + j2);
                }
                this.f17857b = j2;
                if (j2 == j3) {
                    a(null);
                }
                return jA;
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.e) {
                return;
            }
            this.e = true;
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        public final <E extends IOException> E a(E e) {
            if (this.f17859d) {
                return e;
            }
            this.f17859d = true;
            if (e == null && this.f17858c) {
                this.f17858c = false;
                this.f17856a.getF17851d().f(this.f17856a.getF17850c());
            }
            return (E) this.f17856a.a(this.f17857b, true, false, e);
        }
    }
}

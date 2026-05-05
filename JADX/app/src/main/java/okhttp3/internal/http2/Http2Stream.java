package okhttp3.internal.http2;

import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.v;
import okhttp3.Headers;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: renamed from: okhttp3.internal.g.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 _2\u00020\u0001:\u0004_`abB1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020#J\r\u0010C\u001a\u00020AH\u0000¢\u0006\u0002\bDJ\r\u0010E\u001a\u00020AH\u0000¢\u0006\u0002\bFJ\u0018\u0010G\u001a\u00020A2\u0006\u0010H\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001a\u0010I\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010J\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020\nJ\u0006\u0010M\u001a\u00020NJ\u0006\u0010O\u001a\u00020PJ\u0006\u0010,\u001a\u00020QJ\u0016\u0010R\u001a\u00020A2\u0006\u00104\u001a\u00020S2\u0006\u0010T\u001a\u00020\u0003J\u0016\u0010U\u001a\u00020A2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010V\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010W\u001a\u00020\nJ\u0006\u0010L\u001a\u00020\nJ\r\u0010X\u001a\u00020AH\u0000¢\u0006\u0002\bYJ$\u0010Z\u001a\u00020A2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u0007J\u0006\u0010>\u001a\u00020QR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u0018\u0010,\u001a\u00060-R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u00100\u001a\u000601R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u00104\u001a\u000605R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R$\u00108\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010&\"\u0004\b:\u0010(R$\u0010;\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010&\"\u0004\b=\u0010(R\u0018\u0010>\u001a\u00060-R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/¨\u0006c"}, d2 = {"Lokhttp3/internal/http2/Http2Stream;", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "connection", "Lokhttp3/internal/http2/Http2Connection;", "outFinished", BuildConfig.FLAVOR, "inFinished", "headers", "Lokhttp3/Headers;", "(ILokhttp3/internal/http2/Http2Connection;ZZLokhttp3/Headers;)V", "getConnection", "()Lokhttp3/internal/http2/Http2Connection;", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "getErrorCode$okhttp", "()Lokhttp3/internal/http2/ErrorCode;", "setErrorCode$okhttp", "(Lokhttp3/internal/http2/ErrorCode;)V", "errorException", "Ljava/io/IOException;", "getErrorException$okhttp", "()Ljava/io/IOException;", "setErrorException$okhttp", "(Ljava/io/IOException;)V", "hasResponseHeaders", "headersQueue", "Ljava/util/ArrayDeque;", "getId", "()I", "isLocallyInitiated", "()Z", "isOpen", "<set-?>", BuildConfig.FLAVOR, "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "setReadBytesAcknowledged$okhttp", "(J)V", "readBytesTotal", "getReadBytesTotal", "setReadBytesTotal$okhttp", "readTimeout", "Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "getReadTimeout$okhttp", "()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "sink", "Lokhttp3/internal/http2/Http2Stream$FramingSink;", "getSink$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSink;", "source", "Lokhttp3/internal/http2/Http2Stream$FramingSource;", "getSource$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSource;", "writeBytesMaximum", "getWriteBytesMaximum", "setWriteBytesMaximum$okhttp", "writeBytesTotal", "getWriteBytesTotal", "setWriteBytesTotal$okhttp", "writeTimeout", "getWriteTimeout$okhttp", "addBytesToWriteWindow", BuildConfig.FLAVOR, "delta", "cancelStreamIfNecessary", "cancelStreamIfNecessary$okhttp", "checkOutNotClosed", "checkOutNotClosed$okhttp", "close", "rstStatusCode", "closeInternal", "closeLater", "enqueueTrailers", "trailers", "getSink", "Lokio/Sink;", "getSource", "Lokio/Source;", "Lokio/Timeout;", "receiveData", "Lokio/BufferedSource;", "length", "receiveHeaders", "receiveRstStream", "takeHeaders", "waitForIo", "waitForIo$okhttp", "writeHeaders", "responseHeaders", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "flushHeaders", "Companion", "FramingSink", "FramingSource", "StreamTimeout", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Http2Stream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18034a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f18037d;
    private long e;
    private final ArrayDeque<Headers> f;
    private boolean g;
    private final c h;
    private final b i;
    private final d j;
    private final d k;
    private ErrorCode l;
    private IOException m;
    private final int n;
    private final Http2Connection o;

    public Http2Stream(int i, Http2Connection http2Connection, boolean z, boolean z2, Headers headers) {
        j.d(http2Connection, "connection");
        this.n = i;
        this.o = http2Connection;
        this.e = http2Connection.getU().b();
        ArrayDeque<Headers> arrayDeque = new ArrayDeque<>();
        this.f = arrayDeque;
        this.h = new c(http2Connection.getT().b(), z2);
        this.i = new b(z);
        this.j = new d();
        this.k = new d();
        if (headers != null) {
            if (!(!l())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(headers);
        } else if (!l()) {
            throw new IllegalStateException("remotely-initiated streams should have headers".toString());
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Http2Connection getO() {
        return this.o;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getF18035b() {
        return this.f18035b;
    }

    public final void a(long j) {
        this.f18035b = j;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getF18036c() {
        return this.f18036c;
    }

    public final void b(long j) {
        this.f18036c = j;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getF18037d() {
        return this.f18037d;
    }

    public final void c(long j) {
        this.f18037d = j;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final b getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final d getJ() {
        return this.j;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final d getK() {
        return this.k;
    }

    public final synchronized ErrorCode i() {
        return this.l;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final IOException getM() {
        return this.m;
    }

    public final synchronized boolean k() {
        if (this.l != null) {
            return false;
        }
        if ((this.h.getG() || this.h.getE()) && (this.i.getE() || this.i.getF18041d())) {
            if (this.g) {
                return false;
            }
        }
        return true;
    }

    public final boolean l() {
        return this.o.getF17966b() == ((this.n & 1) == 1);
    }

    public final synchronized Headers m() throws IOException {
        Headers headersRemoveFirst;
        this.j.Y_();
        while (this.f.isEmpty() && this.l == null) {
            try {
                s();
            } catch (Throwable th) {
                this.j.b();
                throw th;
            }
        }
        this.j.b();
        if (!this.f.isEmpty()) {
            headersRemoveFirst = this.f.removeFirst();
            j.b(headersRemoveFirst, "headersQueue.removeFirst()");
        } else {
            Throwable streamResetException = this.m;
            if (streamResetException == null) {
                ErrorCode errorCode = this.l;
                j.a(errorCode);
                streamResetException = new StreamResetException(errorCode);
            }
            throw streamResetException;
        }
        return headersRemoveFirst;
    }

    public final Timeout n() {
        return this.j;
    }

    public final Timeout o() {
        return this.k;
    }

    public final Sink p() {
        synchronized (this) {
            if (!(this.g || l())) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
            v vVar = v.f17480a;
        }
        return this.i;
    }

    public final void a(ErrorCode errorCode, IOException iOException) throws IOException {
        j.d(errorCode, "rstStatusCode");
        if (b(errorCode, iOException)) {
            this.o.b(this.n, errorCode);
        }
    }

    public final void a(ErrorCode errorCode) {
        j.d(errorCode, "errorCode");
        if (b(errorCode, null)) {
            this.o.a(this.n, errorCode);
        }
    }

    public final synchronized void b(ErrorCode errorCode) {
        j.d(errorCode, "errorCode");
        if (this.l == null) {
            this.l = errorCode;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.i$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u001d\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\"J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002R\u001a\u0010\u0007\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSource;", "Lokio/Source;", "maxByteCount", BuildConfig.FLAVOR, "finished", BuildConfig.FLAVOR, "(Lokhttp3/internal/http2/Http2Stream;JZ)V", "closed", "getClosed$okhttp", "()Z", "setClosed$okhttp", "(Z)V", "getFinished$okhttp", "setFinished$okhttp", "readBuffer", "Lokio/Buffer;", "getReadBuffer", "()Lokio/Buffer;", "receiveBuffer", "getReceiveBuffer", "trailers", "Lokhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", BuildConfig.FLAVOR, "read", "sink", "byteCount", "receive", "source", "Lokio/BufferedSource;", "receive$okhttp", "timeout", "Lokio/Timeout;", "updateConnectionFlowControl", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class c implements Source {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Buffer f18043b = new Buffer();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Buffer f18044c = new Buffer();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Headers f18045d;
        private boolean e;
        private final long f;
        private boolean g;

        public c(long j, boolean z) {
            this.f = j;
            this.g = z;
        }

        public final void a(boolean z) {
            this.g = z;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getG() {
            return this.g;
        }

        public final void a(Headers headers) {
            this.f18045d = headers;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getE() {
            return this.e;
        }

        @Override // okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            StreamResetException m;
            long jA;
            boolean z;
            j.d(buffer, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            do {
                m = (IOException) null;
                synchronized (Http2Stream.this) {
                    Http2Stream.this.getJ().Y_();
                    try {
                        if (Http2Stream.this.i() != null && (m = Http2Stream.this.getM()) == null) {
                            ErrorCode errorCodeI = Http2Stream.this.i();
                            j.a(errorCodeI);
                            m = new StreamResetException(errorCodeI);
                        }
                        if (this.e) {
                            throw new IOException("stream closed");
                        }
                        if (this.f18044c.getF3405b() > 0) {
                            Buffer buffer2 = this.f18044c;
                            jA = buffer2.a(buffer, Math.min(j, buffer2.getF3405b()));
                            Http2Stream http2Stream = Http2Stream.this;
                            http2Stream.a(http2Stream.getF18035b() + jA);
                            long f18035b = Http2Stream.this.getF18035b() - Http2Stream.this.getF18036c();
                            if (m == null && f18035b >= Http2Stream.this.getO().getT().b() / 2) {
                                Http2Stream.this.getO().a(Http2Stream.this.getN(), f18035b);
                                Http2Stream http2Stream2 = Http2Stream.this;
                                http2Stream2.b(http2Stream2.getF18035b());
                            }
                        } else if (this.g || m != null) {
                            jA = -1;
                        } else {
                            Http2Stream.this.s();
                            jA = -1;
                            z = true;
                            Http2Stream.this.getJ().b();
                            v vVar = v.f17480a;
                        }
                        z = false;
                        Http2Stream.this.getJ().b();
                        v vVar2 = v.f17480a;
                    } catch (Throwable th) {
                        Http2Stream.this.getJ().b();
                        throw th;
                    }
                }
            } while (z);
            if (jA != -1) {
                a(jA);
                return jA;
            }
            if (m == null) {
                return -1L;
            }
            j.a((Object) m);
            throw m;
        }

        private final void a(long j) {
            Http2Stream http2Stream = Http2Stream.this;
            if (!okhttp3.internal.b.f || !Thread.holdsLock(http2Stream)) {
                Http2Stream.this.getO().a(j);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(http2Stream);
            throw new AssertionError(sb.toString());
        }

        public final void a(BufferedSource bufferedSource, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long f3405b;
            j.d(bufferedSource, "source");
            Http2Stream http2Stream = Http2Stream.this;
            if (okhttp3.internal.b.f && Thread.holdsLock(http2Stream)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                j.b(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(http2Stream);
                throw new AssertionError(sb.toString());
            }
            while (j > 0) {
                synchronized (Http2Stream.this) {
                    z = this.g;
                    z2 = true;
                    z3 = this.f18044c.getF3405b() + j > this.f;
                    v vVar = v.f17480a;
                }
                if (z3) {
                    bufferedSource.i(j);
                    Http2Stream.this.a(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    bufferedSource.i(j);
                    return;
                }
                long jA = bufferedSource.a(this.f18043b, j);
                if (jA == -1) {
                    throw new EOFException();
                }
                j -= jA;
                synchronized (Http2Stream.this) {
                    if (this.e) {
                        f3405b = this.f18043b.getF3405b();
                        this.f18043b.w();
                    } else {
                        if (this.f18044c.getF3405b() != 0) {
                            z2 = false;
                        }
                        this.f18044c.a((Source) this.f18043b);
                        if (z2) {
                            Http2Stream http2Stream2 = Http2Stream.this;
                            if (http2Stream2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                            }
                            http2Stream2.notifyAll();
                        }
                        f3405b = 0;
                    }
                    v vVar2 = v.f17480a;
                }
                if (f3405b > 0) {
                    a(f3405b);
                }
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: a */
        public Timeout getF3424b() {
            return Http2Stream.this.getJ();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long f3405b;
            synchronized (Http2Stream.this) {
                this.e = true;
                f3405b = this.f18044c.getF3405b();
                this.f18044c.w();
                Http2Stream http2Stream = Http2Stream.this;
                if (http2Stream != null) {
                    http2Stream.notifyAll();
                    v vVar = v.f17480a;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
            }
            if (f3405b > 0) {
                a(f3405b);
            }
            Http2Stream.this.q();
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.i$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSink;", "Lokio/Sink;", "finished", BuildConfig.FLAVOR, "(Lokhttp3/internal/http2/Http2Stream;Z)V", "closed", "getClosed", "()Z", "setClosed", "(Z)V", "getFinished", "setFinished", "sendBuffer", "Lokio/Buffer;", "trailers", "Lokhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", BuildConfig.FLAVOR, "emitFrame", "outFinishedOnLastFrame", "flush", "timeout", "Lokio/Timeout;", "write", "source", "byteCount", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class b implements Sink {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Buffer f18039b = new Buffer();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Headers f18040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f18041d;
        private boolean e;

        public b(boolean z) {
            this.e = z;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getE() {
            return this.e;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getF18041d() {
            return this.f18041d;
        }

        @Override // okio.Sink
        public void a_(Buffer buffer, long j) throws IOException {
            j.d(buffer, "source");
            Http2Stream http2Stream = Http2Stream.this;
            if (!okhttp3.internal.b.f || !Thread.holdsLock(http2Stream)) {
                this.f18039b.a_(buffer, j);
                while (this.f18039b.getF3405b() >= 16384) {
                    a(false);
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(http2Stream);
            throw new AssertionError(sb.toString());
        }

        private final void a(boolean z) throws IOException {
            long jMin;
            boolean z2;
            synchronized (Http2Stream.this) {
                Http2Stream.this.getK().Y_();
                while (Http2Stream.this.getF18037d() >= Http2Stream.this.getE() && !this.e && !this.f18041d && Http2Stream.this.i() == null) {
                    try {
                        Http2Stream.this.s();
                    } finally {
                    }
                }
                Http2Stream.this.getK().b();
                Http2Stream.this.r();
                jMin = Math.min(Http2Stream.this.getE() - Http2Stream.this.getF18037d(), this.f18039b.getF3405b());
                Http2Stream http2Stream = Http2Stream.this;
                http2Stream.c(http2Stream.getF18037d() + jMin);
                z2 = z && jMin == this.f18039b.getF3405b();
                v vVar = v.f17480a;
            }
            Http2Stream.this.getK().Y_();
            try {
                Http2Stream.this.getO().a(Http2Stream.this.getN(), z2, this.f18039b, jMin);
            } finally {
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            Http2Stream http2Stream = Http2Stream.this;
            if (!okhttp3.internal.b.f || !Thread.holdsLock(http2Stream)) {
                synchronized (Http2Stream.this) {
                    Http2Stream.this.r();
                    v vVar = v.f17480a;
                }
                while (this.f18039b.getF3405b() > 0) {
                    a(false);
                    Http2Stream.this.getO().k();
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(http2Stream);
            throw new AssertionError(sb.toString());
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: a */
        public Timeout getF3430b() {
            return Http2Stream.this.getK();
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Http2Stream http2Stream = Http2Stream.this;
            if (!okhttp3.internal.b.f || !Thread.holdsLock(http2Stream)) {
                synchronized (Http2Stream.this) {
                    if (this.f18041d) {
                        return;
                    }
                    boolean z = Http2Stream.this.i() == null;
                    v vVar = v.f17480a;
                    if (!Http2Stream.this.getI().e) {
                        boolean z2 = this.f18039b.getF3405b() > 0;
                        if (this.f18040c != null) {
                            while (this.f18039b.getF3405b() > 0) {
                                a(false);
                            }
                            Http2Connection o = Http2Stream.this.getO();
                            int n = Http2Stream.this.getN();
                            Headers headers = this.f18040c;
                            j.a(headers);
                            o.a(n, z, okhttp3.internal.b.a(headers));
                        } else if (z2) {
                            while (this.f18039b.getF3405b() > 0) {
                                a(true);
                            }
                        } else if (z) {
                            Http2Stream.this.getO().a(Http2Stream.this.getN(), true, (Buffer) null, 0L);
                        }
                    }
                    synchronized (Http2Stream.this) {
                        this.f18041d = true;
                        v vVar2 = v.f17480a;
                    }
                    Http2Stream.this.getO().k();
                    Http2Stream.this.q();
                    return;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(http2Stream);
            throw new AssertionError(sb.toString());
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.i$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$Companion;", BuildConfig.FLAVOR, "()V", "EMIT_BUFFER_SIZE", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void d(long j) {
        this.e += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void r() throws Throwable {
        if (this.i.getF18041d()) {
            throw new IOException("stream closed");
        }
        if (this.i.getE()) {
            throw new IOException("stream finished");
        }
        if (this.l != null) {
            Throwable streamResetException = this.m;
            if (streamResetException == null) {
                ErrorCode errorCode = this.l;
                j.a(errorCode);
                streamResetException = new StreamResetException(errorCode);
            }
            throw streamResetException;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.i$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014¨\u0006\t"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "Lokio/AsyncTimeout;", "(Lokhttp3/internal/http2/Http2Stream;)V", "exitAndThrowIfTimedOut", BuildConfig.FLAVOR, "newTimeoutException", "Ljava/io/IOException;", "cause", "timedOut", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class d extends AsyncTimeout {
        public d() {
        }

        @Override // okio.AsyncTimeout
        protected void a() {
            Http2Stream.this.a(ErrorCode.CANCEL);
            Http2Stream.this.getO().l();
        }

        @Override // okio.AsyncTimeout
        protected IOException a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public final void b() throws IOException {
            if (Z_()) {
                throw a((IOException) null);
            }
        }
    }

    private final boolean b(ErrorCode errorCode, IOException iOException) {
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (this.l != null) {
                    return false;
                }
                if (this.h.getG() && this.i.getE()) {
                    return false;
                }
                this.l = errorCode;
                this.m = iOException;
                notifyAll();
                v vVar = v.f17480a;
                this.o.c(this.n);
                return true;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void a(BufferedSource bufferedSource, int i) throws IOException {
        j.d(bufferedSource, "source");
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            this.h.a(bufferedSource, i);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void a(Headers headers, boolean z) {
        boolean zK;
        j.d(headers, "headers");
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (!this.g || !z) {
                    this.g = true;
                    this.f.add(headers);
                } else {
                    this.h.a(headers);
                }
                if (z) {
                    this.h.a(true);
                }
                zK = k();
                notifyAll();
                v vVar = v.f17480a;
            }
            if (zK) {
                return;
            }
            this.o.c(this.n);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void q() throws IOException {
        boolean z;
        boolean zK;
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            synchronized (this) {
                z = !this.h.getG() && this.h.getE() && (this.i.getE() || this.i.getF18041d());
                zK = k();
                v vVar = v.f17480a;
            }
            if (z) {
                a(ErrorCode.CANCEL, (IOException) null);
                return;
            } else {
                if (zK) {
                    return;
                }
                this.o.c(this.n);
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void s() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}

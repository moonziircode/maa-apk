package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.p;

/* JADX INFO: renamed from: okhttp3.internal.d.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001{B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u00105\u001a\u000206J\u0018\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u0002092\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J>\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CJ%\u0010D\u001a\u0002062\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020IH\u0000¢\u0006\u0002\bJJ(\u0010K\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010L\u001a\u0002062\u0006\u0010M\u001a\u00020NH\u0002J0\u0010O\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J*\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010R\u001a\u00020Q2\u0006\u00108\u001a\u000209H\u0002J\b\u0010S\u001a\u00020QH\u0002J(\u0010T\u001a\u0002062\u0006\u0010M\u001a\u00020N2\u0006\u0010>\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\r\u0010U\u001a\u000206H\u0000¢\u0006\u0002\bVJ%\u0010W\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020Y2\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010[H\u0000¢\u0006\u0002\b\\J\u000e\u0010]\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020\u001dJ\u001d\u0010_\u001a\u00020`2\u0006\u0010E\u001a\u00020F2\u0006\u0010a\u001a\u00020bH\u0000¢\u0006\u0002\bcJ\u0015\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0000¢\u0006\u0002\bhJ\r\u0010 \u001a\u000206H\u0000¢\u0006\u0002\biJ\r\u0010!\u001a\u000206H\u0000¢\u0006\u0002\bjJ\u0018\u0010k\u001a\u0002062\u0006\u0010l\u001a\u00020\u00152\u0006\u0010m\u001a\u00020nH\u0016J\u0010\u0010o\u001a\u0002062\u0006\u0010p\u001a\u00020qH\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0016\u0010r\u001a\u00020\u001d2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00060[H\u0002J\b\u00101\u001a\u00020(H\u0016J\u0010\u0010t\u001a\u0002062\u0006\u0010>\u001a\u00020\tH\u0002J\u0010\u0010u\u001a\u00020\u001d2\u0006\u00108\u001a\u000209H\u0002J\b\u0010v\u001a\u00020wH\u0016J\u001f\u0010x\u001a\u0002062\u0006\u0010@\u001a\u00020\r2\b\u0010y\u001a\u0004\u0018\u00010IH\u0000¢\u0006\u0002\bzR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lokhttp3/internal/connection/RealConnection;", "Lokhttp3/internal/http2/Http2Connection$Listener;", "Lokhttp3/Connection;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "route", "Lokhttp3/Route;", "(Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Route;)V", "allocationLimit", BuildConfig.FLAVOR, "calls", BuildConfig.FLAVOR, "Ljava/lang/ref/Reference;", "Lokhttp3/internal/connection/RealCall;", "getCalls", "()Ljava/util/List;", "getConnectionPool", "()Lokhttp3/internal/connection/RealConnectionPool;", "handshake", "Lokhttp3/Handshake;", "http2Connection", "Lokhttp3/internal/http2/Http2Connection;", "idleAtNs", BuildConfig.FLAVOR, "getIdleAtNs$okhttp", "()J", "setIdleAtNs$okhttp", "(J)V", "isMultiplexed", BuildConfig.FLAVOR, "isMultiplexed$okhttp", "()Z", "noCoalescedConnections", "noNewExchanges", "getNoNewExchanges", "setNoNewExchanges", "(Z)V", "protocol", "Lokhttp3/Protocol;", "rawSocket", "Ljava/net/Socket;", "refusedStreamCount", "routeFailureCount", "getRouteFailureCount$okhttp", "()I", "setRouteFailureCount$okhttp", "(I)V", "sink", "Lokio/BufferedSink;", "socket", "source", "Lokio/BufferedSource;", "successCount", "cancel", BuildConfig.FLAVOR, "certificateSupportHost", "url", "Lokhttp3/HttpUrl;", "connect", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "call", "Lokhttp3/Call;", "eventListener", "Lokhttp3/EventListener;", "connectFailed", "client", "Lokhttp3/OkHttpClient;", "failedRoute", "failure", "Ljava/io/IOException;", "connectFailed$okhttp", "connectSocket", "connectTls", "connectionSpecSelector", "Lokhttp3/internal/connection/ConnectionSpecSelector;", "connectTunnel", "createTunnel", "Lokhttp3/Request;", "tunnelRequest", "createTunnelRequest", "establishProtocol", "incrementSuccessCount", "incrementSuccessCount$okhttp", "isEligible", "address", "Lokhttp3/Address;", "routes", BuildConfig.FLAVOR, "isEligible$okhttp", "isHealthy", "doExtensiveChecks", "newCodec", "Lokhttp3/internal/http/ExchangeCodec;", "chain", "Lokhttp3/internal/http/RealInterceptorChain;", "newCodec$okhttp", "newWebSocketStreams", "Lokhttp3/internal/ws/RealWebSocket$Streams;", "exchange", "Lokhttp3/internal/connection/Exchange;", "newWebSocketStreams$okhttp", "noCoalescedConnections$okhttp", "noNewExchanges$okhttp", "onSettings", "connection", "settings", "Lokhttp3/internal/http2/Settings;", "onStream", "stream", "Lokhttp3/internal/http2/Http2Stream;", "routeMatchesAny", "candidates", "startHttp2", "supportsUrl", "toString", BuildConfig.FLAVOR, "trackFailure", "e", "trackFailure$okhttp", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RealConnection extends Http2Connection.d implements Connection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17873a = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Socket f17874d;
    private Socket e;
    private Handshake f;
    private Protocol g;
    private Http2Connection h;
    private BufferedSource i;
    private BufferedSink j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private int p;
    private final List<Reference<RealCall>> q;
    private long r;
    private final RealConnectionPool s;
    private final Route t;

    public RealConnection(RealConnectionPool realConnectionPool, Route route) {
        j.d(realConnectionPool, "connectionPool");
        j.d(route, "route");
        this.s = realConnectionPool;
        this.t = route;
        this.p = 1;
        this.q = new ArrayList();
        this.r = Long.MAX_VALUE;
    }

    public final void a(boolean z) {
        this.k = z;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getK() {
        return this.k;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getM() {
        return this.m;
    }

    public final List<Reference<RealCall>> d() {
        return this.q;
    }

    public final void a(long j) {
        this.r = j;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getR() {
        return this.r;
    }

    public final boolean f() {
        return this.h != null;
    }

    public final synchronized void g() {
        this.k = true;
    }

    public final synchronized void h() {
        this.l = true;
    }

    public final synchronized void i() {
        this.n++;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016e A[EDGE_INSN: B:75:0x016e->B:61:0x016e BREAK  A[LOOP:0: B:71:0x00a5->B:77:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r17, int r18, int r19, int r20, boolean r21, okhttp3.Call r22, okhttp3.EventListener r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.a(int, int, int, int, boolean, okhttp3.e, okhttp3.r):void");
    }

    private final void a(int i, int i2, int i3, Call call, EventListener eventListener) throws IOException {
        Request requestN = n();
        HttpUrl f17695b = requestN.getF17695b();
        for (int i4 = 0; i4 < 21; i4++) {
            a(i, i2, call, eventListener);
            requestN = a(i2, i3, requestN, f17695b);
            if (requestN == null) {
                return;
            }
            Socket socket = this.f17874d;
            if (socket != null) {
                okhttp3.internal.b.a(socket);
            }
            this.f17874d = (Socket) null;
            this.j = (BufferedSink) null;
            this.i = (BufferedSource) null;
            eventListener.a(call, this.t.getF17729c(), this.t.getF17728b(), null);
        }
    }

    private final void a(int i, int i2, Call call, EventListener eventListener) throws IOException {
        Socket socket;
        int i3;
        Proxy f17728b = this.t.getF17728b();
        Address f17727a = this.t.getF17727a();
        Proxy.Type type = f17728b.type();
        if (type != null && ((i3 = g.$EnumSwitchMapping$0[type.ordinal()]) == 1 || i3 == 2)) {
            socket = f17727a.getE().createSocket();
            j.a(socket);
        } else {
            socket = new Socket(f17728b);
        }
        this.f17874d = socket;
        eventListener.a(call, this.t.getF17729c(), f17728b);
        socket.setSoTimeout(i2);
        try {
            Platform.f18119b.a().a(socket, this.t.getF17729c(), i);
            try {
                this.i = p.a(p.b(socket));
                this.j = p.a(p.a(socket));
            } catch (NullPointerException e) {
                if (j.a((Object) e.getMessage(), (Object) "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.t.getF17729c());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private final void a(ConnectionSpecSelector connectionSpecSelector, int i, Call call, EventListener eventListener) throws Throwable {
        if (this.t.getF17727a().getF() == null) {
            if (this.t.getF17727a().b().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
                this.e = this.f17874d;
                this.g = Protocol.H2_PRIOR_KNOWLEDGE;
                a(i);
                return;
            } else {
                this.e = this.f17874d;
                this.g = Protocol.HTTP_1_1;
                return;
            }
        }
        eventListener.b(call);
        a(connectionSpecSelector);
        eventListener.a(call, this.f);
        if (this.g == Protocol.HTTP_2) {
            a(i);
        }
    }

    private final void a(int i) throws IOException {
        Socket socket = this.e;
        j.a(socket);
        BufferedSource bufferedSource = this.i;
        j.a(bufferedSource);
        BufferedSink bufferedSink = this.j;
        j.a(bufferedSink);
        socket.setSoTimeout(0);
        Http2Connection http2ConnectionH = new Http2Connection.b(true, TaskRunner.f17837a).a(socket, this.t.getF17727a().getF17677a().getF(), bufferedSource, bufferedSink).a(this).a(i).h();
        this.h = http2ConnectionH;
        this.p = Http2Connection.f17965a.a().d();
        Http2Connection.a(http2ConnectionH, false, null, 3, null);
    }

    private final void a(ConnectionSpecSelector connectionSpecSelector) throws Throwable {
        Address f17727a = this.t.getF17727a();
        SSLSocketFactory f = f17727a.getF();
        SSLSocket sSLSocket = (SSLSocket) null;
        try {
            j.a(f);
            Socket socketCreateSocket = f.createSocket(this.f17874d, f17727a.getF17677a().getF(), f17727a.getF17677a().getG(), true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ConnectionSpec connectionSpecA = connectionSpecSelector.a(sSLSocket2);
                if (connectionSpecA.getG()) {
                    Platform.f18119b.a().a(sSLSocket2, f17727a.getF17677a().getF(), f17727a.b());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                Handshake.a aVar = Handshake.f18162a;
                j.b(session, "sslSocketSession");
                Handshake handshakeA = aVar.a(session);
                HostnameVerifier g = f17727a.getG();
                j.a(g);
                if (!g.verify(f17727a.getF17677a().getF(), session)) {
                    List<Certificate> listA = handshakeA.a();
                    if (!listA.isEmpty()) {
                        Certificate certificate = listA.get(0);
                        if (certificate == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                        }
                        X509Certificate x509Certificate = (X509Certificate) certificate;
                        StringBuilder sb = new StringBuilder();
                        sb.append("\n              |Hostname ");
                        sb.append(f17727a.getF17677a().getF());
                        sb.append(" not verified:\n              |    certificate: ");
                        sb.append(CertificatePinner.f17764b.a((Certificate) x509Certificate));
                        sb.append("\n              |    DN: ");
                        Principal subjectDN = x509Certificate.getSubjectDN();
                        j.b(subjectDN, "cert.subjectDN");
                        sb.append(subjectDN.getName());
                        sb.append("\n              |    subjectAltNames: ");
                        sb.append(OkHostnameVerifier.f18126a.a(x509Certificate));
                        sb.append("\n              ");
                        throw new SSLPeerUnverifiedException(n.a(sb.toString(), (String) null, 1, (Object) null));
                    }
                    throw new SSLPeerUnverifiedException("Hostname " + f17727a.getF17677a().getF() + " not verified (no certificates)");
                }
                CertificatePinner h = f17727a.getH();
                j.a(h);
                this.f = new Handshake(handshakeA.getF18164c(), handshakeA.getF18165d(), handshakeA.d(), new b(h, handshakeA, f17727a));
                h.a(f17727a.getF17677a().getF(), new c());
                String strA = connectionSpecA.getG() ? Platform.f18119b.a().a(sSLSocket2) : null;
                this.e = sSLSocket2;
                this.i = p.a(p.b(sSLSocket2));
                this.j = p.a(p.a(sSLSocket2));
                this.g = strA != null ? Protocol.g.a(strA) : Protocol.HTTP_1_1;
                if (sSLSocket2 != null) {
                    Platform.f18119b.a().b(sSLSocket2);
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    Platform.f18119b.a().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    okhttp3.internal.b.a((Socket) sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Ljava/security/cert/Certificate;", "invoke"}, k = 3, mv = {1, 4, 0})
    static final class b extends Lambda implements Function0<List<? extends Certificate>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CertificatePinner f17875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Handshake f17876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Address f17877c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CertificatePinner certificatePinner, Handshake handshake, Address address) {
            super(0);
            this.f17875a = certificatePinner;
            this.f17876b = handshake;
            this.f17877c = address;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> a() {
            CertificateChainCleaner certificateChainCleanerA = this.f17875a.getF17766d();
            j.a(certificateChainCleanerA);
            return certificateChainCleanerA.a(this.f17876b.a(), this.f17877c.getF17677a().getF());
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.f$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Ljava/security/cert/X509Certificate;", "invoke"}, k = 3, mv = {1, 4, 0})
    static final class c extends Lambda implements Function0<List<? extends X509Certificate>> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> a() {
            Handshake handshake = RealConnection.this.f;
            j.a(handshake);
            List<Certificate> listA = handshake.a();
            ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) listA, 10));
            for (Certificate certificate : listA) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    private final Request a(int i, int i2, Request request, HttpUrl httpUrl) throws IOException {
        String str = "CONNECT " + okhttp3.internal.b.a(httpUrl, true) + " HTTP/1.1";
        while (true) {
            BufferedSource bufferedSource = this.i;
            j.a(bufferedSource);
            BufferedSink bufferedSink = this.j;
            j.a(bufferedSink);
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, this, bufferedSource, bufferedSink);
            bufferedSource.getF3424b().a(i, TimeUnit.MILLISECONDS);
            bufferedSink.getF3430b().a(i2, TimeUnit.MILLISECONDS);
            http1ExchangeCodec.a(request.getF17697d(), str);
            http1ExchangeCodec.c();
            Response.a aVarA = http1ExchangeCodec.a(false);
            j.a(aVarA);
            Response responseB = aVarA.a(request).b();
            http1ExchangeCodec.c(responseB);
            int code = responseB.getCode();
            if (code == 200) {
                if (bufferedSource.getF3438a().g() && bufferedSink.getF3438a().g()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (code == 407) {
                Request requestA = this.t.getF17727a().getI().a(this.t, responseB);
                if (requestA == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                if (n.a("close", Response.a(responseB, "Connection", null, 2, null), true)) {
                    return requestA;
                }
                request = requestA;
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + responseB.getCode());
            }
        }
    }

    private final Request n() throws IOException {
        Request requestA = new Request.a().a(this.t.getF17727a().getF17677a()).a("CONNECT", (RequestBody) null).a("Host", okhttp3.internal.b.a(this.t.getF17727a().getF17677a(), true)).a("Proxy-Connection", "Keep-Alive").a("User-Agent", "okhttp/4.9.3").a();
        Request requestA2 = this.t.getF17727a().getI().a(this.t, new Response.a().a(requestA).a(Protocol.HTTP_1_1).a(407).a("Preemptive Authenticate").a(okhttp3.internal.b.f17783c).a(-1L).b(-1L).a("Proxy-Authenticate", "OkHttp-Preemptive").b());
        return requestA2 != null ? requestA2 : requestA;
    }

    private final boolean a(List<Route> list) {
        List<Route> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (Route route : list2) {
                if (route.getF17728b().type() == Proxy.Type.DIRECT && this.t.getF17728b().type() == Proxy.Type.DIRECT && j.a(this.t.getF17729c(), route.getF17729c())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean a(HttpUrl httpUrl, Handshake handshake) {
        List<Certificate> listA = handshake.a();
        if (!listA.isEmpty()) {
            OkHostnameVerifier okHostnameVerifier = OkHostnameVerifier.f18126a;
            String f = httpUrl.getF();
            Certificate certificate = listA.get(0);
            Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (okHostnameVerifier.a(f, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    public final ExchangeCodec a(OkHttpClient okHttpClient, RealInterceptorChain realInterceptorChain) throws SocketException {
        j.d(okHttpClient, "client");
        j.d(realInterceptorChain, "chain");
        Socket socket = this.e;
        j.a(socket);
        BufferedSource bufferedSource = this.i;
        j.a(bufferedSource);
        BufferedSink bufferedSink = this.j;
        j.a(bufferedSink);
        Http2Connection http2Connection = this.h;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(okHttpClient, this, realInterceptorChain, http2Connection);
        }
        socket.setSoTimeout(realInterceptorChain.getH());
        bufferedSource.getF3424b().a(realInterceptorChain.i(), TimeUnit.MILLISECONDS);
        bufferedSink.getF3430b().a(realInterceptorChain.getI(), TimeUnit.MILLISECONDS);
        return new Http1ExchangeCodec(okHttpClient, this, bufferedSource, bufferedSink);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public Route getT() {
        return this.t;
    }

    public final void k() {
        Socket socket = this.f17874d;
        if (socket != null) {
            okhttp3.internal.b.a(socket);
        }
    }

    public Socket l() {
        Socket socket = this.e;
        j.a(socket);
        return socket;
    }

    @Override // okhttp3.internal.http2.Http2Connection.d
    public void a(Http2Stream http2Stream) throws IOException {
        j.d(http2Stream, "stream");
        http2Stream.a(ErrorCode.REFUSED_STREAM, (IOException) null);
    }

    @Override // okhttp3.internal.http2.Http2Connection.d
    public synchronized void a(Http2Connection http2Connection, Settings settings) {
        j.d(http2Connection, "connection");
        j.d(settings, "settings");
        this.p = settings.d();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public Handshake getF() {
        return this.f;
    }

    public final void a(OkHttpClient okHttpClient, Route route, IOException iOException) {
        j.d(okHttpClient, "client");
        j.d(route, "failedRoute");
        j.d(iOException, "failure");
        if (route.getF17728b().type() != Proxy.Type.DIRECT) {
            Address f17727a = route.getF17727a();
            f17727a.getK().connectFailed(f17727a.getF17677a().c(), route.getF17728b().address(), iOException);
        }
        okHttpClient.getE().a(route);
    }

    public final synchronized void a(RealCall realCall, IOException iOException) {
        j.d(realCall, "call");
        if (iOException instanceof StreamResetException) {
            if (((StreamResetException) iOException).f18063a == ErrorCode.REFUSED_STREAM) {
                int i = this.o + 1;
                this.o = i;
                if (i > 1) {
                    this.k = true;
                    this.m++;
                }
            } else if (((StreamResetException) iOException).f18063a != ErrorCode.CANCEL || !realCall.getM()) {
                this.k = true;
                this.m++;
            }
        } else if (!f() || (iOException instanceof ConnectionShutdownException)) {
            this.k = true;
            if (this.n == 0) {
                if (iOException != null) {
                    a(realCall.getP(), this.t, iOException);
                }
                this.m++;
            }
        }
    }

    @Override // okhttp3.Connection
    public Protocol a() {
        Protocol protocol = this.g;
        j.a(protocol);
        return protocol;
    }

    public String toString() {
        Object f18165d;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.t.getF17727a().getF17677a().getF());
        sb.append(':');
        sb.append(this.t.getF17727a().getF17677a().getG());
        sb.append(',');
        sb.append(" proxy=");
        sb.append(this.t.getF17728b());
        sb.append(" hostAddress=");
        sb.append(this.t.getF17729c());
        sb.append(" cipherSuite=");
        Handshake handshake = this.f;
        if (handshake == null || (f18165d = handshake.getF18165d()) == null) {
            f18165d = "none";
        }
        sb.append(f18165d);
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/connection/RealConnection$Companion;", BuildConfig.FLAVOR, "()V", "IDLE_CONNECTION_HEALTHY_NS", BuildConfig.FLAVOR, "MAX_TUNNEL_ATTEMPTS", BuildConfig.FLAVOR, "NPE_THROW_WITH_NULL", BuildConfig.FLAVOR, "newTestConnection", "Lokhttp3/internal/connection/RealConnection;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "route", "Lokhttp3/Route;", "socket", "Ljava/net/Socket;", "idleAtNs", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final boolean a(Address address, List<Route> list) {
        j.d(address, "address");
        if (!okhttp3.internal.b.f || Thread.holdsLock(this)) {
            if (this.q.size() >= this.p || this.k || !this.t.getF17727a().a(address)) {
                return false;
            }
            if (j.a((Object) address.getF17677a().getF(), (Object) getT().getF17727a().getF17677a().getF())) {
                return true;
            }
            if (this.h == null || list == null || !a(list) || address.getG() != OkHostnameVerifier.f18126a || !a(address.getF17677a())) {
                return false;
            }
            try {
                CertificatePinner h = address.getH();
                j.a(h);
                String f = address.getF17677a().getF();
                Handshake f2 = getF();
                j.a(f2);
                h.a(f, f2.a());
                return true;
            } catch (SSLPeerUnverifiedException unused) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    private final boolean a(HttpUrl httpUrl) {
        Handshake handshake;
        if (!okhttp3.internal.b.f || Thread.holdsLock(this)) {
            HttpUrl f17677a = this.t.getF17727a().getF17677a();
            if (httpUrl.getG() != f17677a.getG()) {
                return false;
            }
            if (j.a((Object) httpUrl.getF(), (Object) f17677a.getF())) {
                return true;
            }
            if (this.l || (handshake = this.f) == null) {
                return false;
            }
            j.a(handshake);
            return a(httpUrl, handshake);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final boolean b(boolean z) {
        long j;
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            long jNanoTime = System.nanoTime();
            Socket socket = this.f17874d;
            j.a(socket);
            Socket socket2 = this.e;
            j.a(socket2);
            BufferedSource bufferedSource = this.i;
            j.a(bufferedSource);
            if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
                return false;
            }
            Http2Connection http2Connection = this.h;
            if (http2Connection != null) {
                return http2Connection.b(jNanoTime);
            }
            synchronized (this) {
                j = jNanoTime - this.r;
            }
            if (j < 10000000000L || !z) {
                return true;
            }
            return okhttp3.internal.b.a(socket2, bufferedSource);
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
}

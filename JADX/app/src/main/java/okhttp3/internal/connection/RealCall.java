package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.v;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.CertificatePinner;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import okio.AsyncTimeout;

/* JADX INFO: renamed from: okhttp3.internal.d.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001.\u0018\u00002\u00020\u0001:\u0002deB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u00101\u001a\u0002022\u0006\u0010\u0010\u001a\u00020\u000fJ!\u00103\u001a\u0002H4\"\n\b\u0000\u00104*\u0004\u0018\u0001052\u0006\u00106\u001a\u0002H4H\u0002¢\u0006\u0002\u00107J\b\u00108\u001a\u000202H\u0002J\b\u00109\u001a\u000202H\u0016J\b\u0010:\u001a\u00020\u0000H\u0016J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020AH\u0016J\u0016\u0010B\u001a\u0002022\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0007J\b\u0010E\u001a\u00020FH\u0016J\u0015\u0010G\u001a\u0002022\u0006\u0010H\u001a\u00020\u0007H\u0000¢\u0006\u0002\bIJ\r\u0010J\u001a\u00020FH\u0000¢\u0006\u0002\bKJ\u0015\u0010L\u001a\u00020\u001e2\u0006\u0010M\u001a\u00020NH\u0000¢\u0006\u0002\bOJ\b\u0010P\u001a\u00020\u0007H\u0016J\b\u0010Q\u001a\u00020\u0007H\u0016J;\u0010R\u001a\u0002H4\"\n\b\u0000\u00104*\u0004\u0018\u0001052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00072\u0006\u00106\u001a\u0002H4H\u0000¢\u0006\u0004\bU\u0010VJ\u0019\u0010W\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000105H\u0000¢\u0006\u0002\bXJ\r\u0010Y\u001a\u00020ZH\u0000¢\u0006\u0002\b[J\u000f\u0010\\\u001a\u0004\u0018\u00010]H\u0000¢\u0006\u0002\b^J\b\u0010C\u001a\u00020\u0005H\u0016J\u0006\u0010_\u001a\u00020\u0007J\b\u0010-\u001a\u00020`H\u0016J\u0006\u00100\u001a\u000202J!\u0010a\u001a\u0002H4\"\n\b\u0000\u00104*\u0004\u0018\u0001052\u0006\u0010b\u001a\u0002H4H\u0002¢\u0006\u0002\u00107J\b\u0010c\u001a\u00020ZH\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\"\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001e@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u000e\u00100\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"Lokhttp3/internal/connection/RealCall;", "Lokhttp3/Call;", "client", "Lokhttp3/OkHttpClient;", "originalRequest", "Lokhttp3/Request;", "forWebSocket", BuildConfig.FLAVOR, "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Z)V", "callStackTrace", BuildConfig.FLAVOR, "canceled", "getClient", "()Lokhttp3/OkHttpClient;", "<set-?>", "Lokhttp3/internal/connection/RealConnection;", "connection", "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "connectionToCancel", "getConnectionToCancel", "setConnectionToCancel", "(Lokhttp3/internal/connection/RealConnection;)V", "eventListener", "Lokhttp3/EventListener;", "getEventListener$okhttp", "()Lokhttp3/EventListener;", "exchange", "Lokhttp3/internal/connection/Exchange;", "exchangeFinder", "Lokhttp3/internal/connection/ExchangeFinder;", "executed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "expectMoreExchanges", "getForWebSocket", "()Z", "interceptorScopedExchange", "getInterceptorScopedExchange$okhttp", "()Lokhttp3/internal/connection/Exchange;", "getOriginalRequest", "()Lokhttp3/Request;", "requestBodyOpen", "responseBodyOpen", "timeout", "okhttp3/internal/connection/RealCall$timeout$1", "Lokhttp3/internal/connection/RealCall$timeout$1;", "timeoutEarlyExit", "acquireConnectionNoEvents", BuildConfig.FLAVOR, "callDone", "E", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)Ljava/io/IOException;", "callStart", "cancel", "clone", "createAddress", "Lokhttp3/Address;", "url", "Lokhttp3/HttpUrl;", "enqueue", "responseCallback", "Lokhttp3/Callback;", "enterNetworkInterceptorExchange", "request", "newExchangeFinder", "execute", "Lokhttp3/Response;", "exitNetworkInterceptorExchange", "closeExchange", "exitNetworkInterceptorExchange$okhttp", "getResponseWithInterceptorChain", "getResponseWithInterceptorChain$okhttp", "initExchange", "chain", "Lokhttp3/internal/http/RealInterceptorChain;", "initExchange$okhttp", "isCanceled", "isExecuted", "messageDone", "requestDone", "responseDone", "messageDone$okhttp", "(Lokhttp3/internal/connection/Exchange;ZZLjava/io/IOException;)Ljava/io/IOException;", "noMoreExchanges", "noMoreExchanges$okhttp", "redactedUrl", BuildConfig.FLAVOR, "redactedUrl$okhttp", "releaseConnectionNoEvents", "Ljava/net/Socket;", "releaseConnectionNoEvents$okhttp", "retryAfterFailure", "Lokio/AsyncTimeout;", "timeoutExit", "cause", "toLoggableString", "AsyncCall", "CallReference", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RealCall implements Call {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RealConnectionPool f17864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventListener f17865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f17866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f17867d;
    private Object e;
    private ExchangeFinder f;
    private RealConnection g;
    private boolean h;
    private Exchange i;
    private boolean j;
    private boolean k;
    private boolean l;
    private volatile boolean m;
    private volatile Exchange n;
    private volatile RealConnection o;
    private final OkHttpClient p;
    private final Request q;
    private final boolean r;

    public RealCall(OkHttpClient okHttpClient, Request request, boolean z) {
        j.d(okHttpClient, "client");
        j.d(request, "originalRequest");
        this.p = okHttpClient;
        this.q = request;
        this.r = z;
        this.f17864a = okHttpClient.getF18198c().getF18131a();
        this.f17865b = okHttpClient.getF().a(this);
        c cVar = new c();
        cVar.a(okHttpClient.getY(), TimeUnit.MILLISECONDS);
        v vVar = v.f17480a;
        this.f17866c = cVar;
        this.f17867d = new AtomicBoolean();
        this.l = true;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final OkHttpClient getP() {
        return this.p;
    }

    public final Request o() {
        return this.q;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getR() {
        return this.r;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final EventListener getF17865b() {
        return this.f17865b;
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.e$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014¨\u0006\u0004"}, d2 = {"okhttp3/internal/connection/RealCall$timeout$1", "Lokio/AsyncTimeout;", "timedOut", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class c extends AsyncTimeout {
        c() {
        }

        @Override // okio.AsyncTimeout
        protected void a() {
            RealCall.this.c();
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final RealConnection getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Exchange getI() {
        return this.i;
    }

    public final void a(RealConnection realConnection) {
        this.o = realConnection;
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public RealCall clone() {
        return new RealCall(this.p, this.q, this.r);
    }

    @Override // okhttp3.Call
    /* JADX INFO: renamed from: a, reason: from getter */
    public Request getQ() {
        return this.q;
    }

    @Override // okhttp3.Call
    public void c() {
        if (this.m) {
            return;
        }
        this.m = true;
        Exchange exchange = this.n;
        if (exchange != null) {
            exchange.h();
        }
        RealConnection realConnection = this.o;
        if (realConnection != null) {
            realConnection.k();
        }
        this.f17865b.h(this);
    }

    @Override // okhttp3.Call
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getM() {
        return this.m;
    }

    @Override // okhttp3.Call
    public Response b() {
        if (!this.f17867d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        this.f17866c.Y_();
        q();
        try {
            this.p.getF18197b().a(this);
            return i();
        } finally {
            this.p.getF18197b().b(this);
        }
    }

    @Override // okhttp3.Call
    public void a(Callback callback) {
        j.d(callback, "responseCallback");
        if (!this.f17867d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        q();
        this.p.getF18197b().a(new a(this, callback));
    }

    private final void q() {
        this.e = Platform.f18119b.a().b("response.body().close()");
        this.f17865b.a(this);
    }

    public final Response i() throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = arrayList;
        kotlin.collections.j.a((Collection) arrayList2, (Iterable) this.p.c());
        arrayList2.add(new RetryAndFollowUpInterceptor(this.p));
        arrayList2.add(new BridgeInterceptor(this.p.getK()));
        arrayList2.add(new CacheInterceptor(this.p.getL()));
        arrayList2.add(ConnectInterceptor.f17843b);
        if (!this.r) {
            kotlin.collections.j.a((Collection) arrayList2, (Iterable) this.p.d());
        }
        arrayList2.add(new CallServerInterceptor(this.r));
        try {
            try {
                Response responseA = new RealInterceptorChain(this, arrayList, 0, null, this.q, this.p.getZ(), this.p.getA(), this.p.getB()).a(this.q);
                if (getM()) {
                    okhttp3.internal.b.a((Closeable) responseA);
                    throw new IOException("Canceled");
                }
                a((IOException) null);
                return responseA;
            } catch (IOException e) {
                IOException iOExceptionA = a(e);
                if (iOExceptionA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionA;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                a((IOException) null);
            }
            throw th;
        }
    }

    public final void a(Request request, boolean z) {
        j.d(request, "request");
        if (!(this.i == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        synchronized (this) {
            if (!(!this.k)) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
            }
            if (!(!this.j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            v vVar = v.f17480a;
        }
        if (z) {
            this.f = new ExchangeFinder(this.f17864a, a(request.getF17695b()), this, this.f17865b);
        }
    }

    public final Exchange a(RealInterceptorChain realInterceptorChain) throws IOException {
        j.d(realInterceptorChain, "chain");
        synchronized (this) {
            if (!this.l) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.k)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            v vVar = v.f17480a;
        }
        ExchangeFinder exchangeFinder = this.f;
        j.a(exchangeFinder);
        Exchange exchange = new Exchange(this, this.f17865b, exchangeFinder, exchangeFinder.a(this.p, realInterceptorChain));
        this.i = exchange;
        this.n = exchange;
        synchronized (this) {
            this.j = true;
            this.k = true;
            v vVar2 = v.f17480a;
        }
        if (this.m) {
            throw new IOException("Canceled");
        }
        return exchange;
    }

    public final <E extends IOException> E a(Exchange exchange, boolean z, boolean z2, E e) {
        boolean z3;
        j.d(exchange, "exchange");
        boolean z4 = true;
        if (!j.a(exchange, this.n)) {
            return e;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (!this.j) {
                        if (z2 || !this.k) {
                            z4 = false;
                        }
                    }
                    if (z) {
                        this.j = false;
                    }
                    if (z2) {
                        this.k = false;
                    }
                    boolean z5 = this.j;
                    boolean z6 = (z5 || this.k) ? false : true;
                    if (z5 || this.k || this.l) {
                        z4 = false;
                    }
                    z3 = z6;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z2) {
                }
                z4 = false;
            }
            v vVar = v.f17480a;
        }
        if (z3) {
            this.n = (Exchange) null;
            RealConnection realConnection = this.g;
            if (realConnection != null) {
                realConnection.i();
            }
        }
        return z4 ? (E) b(e) : e;
    }

    public final IOException a(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.l) {
                this.l = false;
                if (!this.j && !this.k) {
                    z = true;
                }
            }
            v vVar = v.f17480a;
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket j() {
        RealConnection realConnection = this.g;
        j.a(realConnection);
        if (!okhttp3.internal.b.f || Thread.holdsLock(realConnection)) {
            List<Reference<RealCall>> listD = realConnection.d();
            Iterator<Reference<RealCall>> it = listD.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (j.a(it.next().get(), this)) {
                    break;
                }
                i++;
            }
            if (!(i != -1)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            listD.remove(i);
            this.g = (RealConnection) null;
            if (listD.isEmpty()) {
                realConnection.a(System.nanoTime());
                if (this.f17864a.b(realConnection)) {
                    return realConnection.l();
                }
            }
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(realConnection);
        throw new AssertionError(sb.toString());
    }

    private final <E extends IOException> E c(E e) {
        if (this.h || !this.f17866c.Z_()) {
            return e;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (e != null) {
            interruptedIOException.initCause(e);
        }
        return interruptedIOException;
    }

    public final void k() {
        if (!(!this.h)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.h = true;
        this.f17866c.Z_();
    }

    public final void a(boolean z) {
        Exchange exchange;
        synchronized (this) {
            if (!this.l) {
                throw new IllegalStateException("released".toString());
            }
            v vVar = v.f17480a;
        }
        if (z && (exchange = this.n) != null) {
            exchange.i();
        }
        this.i = (Exchange) null;
    }

    private final Address a(HttpUrl httpUrl) {
        SSLSocketFactory sSLSocketFactoryQ = (SSLSocketFactory) null;
        HostnameVerifier v = (HostnameVerifier) null;
        CertificatePinner w = (CertificatePinner) null;
        if (httpUrl.getF18173b()) {
            sSLSocketFactoryQ = this.p.q();
            v = this.p.getV();
            w = this.p.getW();
        }
        SSLSocketFactory sSLSocketFactory = sSLSocketFactoryQ;
        HostnameVerifier hostnameVerifier = v;
        return new Address(httpUrl.getF(), httpUrl.getG(), this.p.getM(), this.p.getQ(), sSLSocketFactory, hostnameVerifier, w, this.p.getP(), this.p.getN(), this.p.s(), this.p.r(), this.p.getO());
    }

    public final boolean l() {
        ExchangeFinder exchangeFinder = this.f;
        j.a(exchangeFinder);
        return exchangeFinder.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String r() {
        StringBuilder sb = new StringBuilder();
        sb.append(getM() ? "canceled " : BuildConfig.FLAVOR);
        sb.append(this.r ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m());
        return sb.toString();
    }

    public final String m() {
        return this.q.getF17695b().k();
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.e$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0012\u0010\u001a\u001a\u00020\u00172\n\u0010\u001b\u001a\u00060\u0000R\u00020\u0006J\b\u0010\u001c\u001a\u00020\u0017H\u0016R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lokhttp3/internal/connection/RealCall$AsyncCall;", "Ljava/lang/Runnable;", "responseCallback", "Lokhttp3/Callback;", "(Lokhttp3/internal/connection/RealCall;Lokhttp3/Callback;)V", "call", "Lokhttp3/internal/connection/RealCall;", "getCall", "()Lokhttp3/internal/connection/RealCall;", "<set-?>", "Ljava/util/concurrent/atomic/AtomicInteger;", "callsPerHost", "getCallsPerHost", "()Ljava/util/concurrent/atomic/AtomicInteger;", "host", BuildConfig.FLAVOR, "getHost", "()Ljava/lang/String;", "request", "Lokhttp3/Request;", "getRequest", "()Lokhttp3/Request;", "executeOn", BuildConfig.FLAVOR, "executorService", "Ljava/util/concurrent/ExecutorService;", "reuseCallsPerHostFrom", "other", "run", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RealCall f17868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile AtomicInteger f17869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Callback f17870c;

        public a(RealCall realCall, Callback callback) {
            j.d(callback, "responseCallback");
            this.f17868a = realCall;
            this.f17870c = callback;
            this.f17869b = new AtomicInteger(0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AtomicInteger getF17869b() {
            return this.f17869b;
        }

        public final void a(a aVar) {
            j.d(aVar, "other");
            this.f17869b = aVar.f17869b;
        }

        public final String b() {
            return this.f17868a.o().getF17695b().getF();
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final RealCall getF17868a() {
            return this.f17868a;
        }

        public final void a(ExecutorService executorService) {
            j.d(executorService, "executorService");
            Dispatcher f18197b = this.f17868a.getP().getF18197b();
            if (!okhttp3.internal.b.f || !Thread.holdsLock(f18197b)) {
                try {
                    try {
                        executorService.execute(this);
                        return;
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e);
                        this.f17868a.a(interruptedIOException);
                        this.f17870c.a(this.f17868a, interruptedIOException);
                        this.f17868a.getP().getF18197b().b(this);
                        return;
                    }
                } catch (Throwable th) {
                    this.f17868a.getP().getF18197b().b(this);
                    throw th;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(f18197b);
            throw new AssertionError(sb.toString());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z;
            IOException e;
            Dispatcher f18197b;
            String str = "OkHttp " + this.f17868a.m();
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "currentThread");
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                try {
                    this.f17868a.f17866c.Y_();
                    try {
                        z = true;
                    } catch (IOException e2) {
                        e = e2;
                        z = false;
                    } catch (Throwable th2) {
                        th = th2;
                        z = false;
                    }
                    try {
                        this.f17870c.a(this.f17868a, this.f17868a.i());
                        f18197b = this.f17868a.getP().getF18197b();
                    } catch (IOException e3) {
                        e = e3;
                        if (z) {
                            Platform.f18119b.a().a("Callback failure for " + this.f17868a.r(), 4, e);
                        } else {
                            this.f17870c.a(this.f17868a, e);
                        }
                        f18197b = this.f17868a.getP().getF18197b();
                    } catch (Throwable th3) {
                        th = th3;
                        this.f17868a.c();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            kotlin.a.a(iOException, th);
                            this.f17870c.a(this.f17868a, iOException);
                        }
                        throw th;
                    }
                    f18197b.b(this);
                } catch (Throwable th4) {
                    this.f17868a.getP().getF18197b().b(this);
                    throw th4;
                }
            } finally {
                threadCurrentThread.setName(name);
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.e$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/connection/RealCall$CallReference;", "Ljava/lang/ref/WeakReference;", "Lokhttp3/internal/connection/RealCall;", "referent", "callStackTrace", BuildConfig.FLAVOR, "(Lokhttp3/internal/connection/RealCall;Ljava/lang/Object;)V", "getCallStackTrace", "()Ljava/lang/Object;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b extends WeakReference<RealCall> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f17871a;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getF17871a() {
            return this.f17871a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(RealCall realCall, Object obj) {
            super(realCall);
            j.d(realCall, "referent");
            this.f17871a = obj;
        }
    }

    public final void b(RealConnection realConnection) {
        j.d(realConnection, "connection");
        if (!okhttp3.internal.b.f || Thread.holdsLock(realConnection)) {
            if (!(this.g == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.g = realConnection;
            realConnection.d().add(new b(this, this.e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(realConnection);
        throw new AssertionError(sb.toString());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final <E extends IOException> E b(E e) {
        Socket socketJ;
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            RealConnection realConnection = this.g;
            if (realConnection != null) {
                if (!okhttp3.internal.b.f || !Thread.holdsLock(realConnection)) {
                    synchronized (realConnection) {
                        socketJ = j();
                    }
                    if (this.g == null) {
                        if (socketJ != null) {
                            okhttp3.internal.b.a(socketJ);
                        }
                        this.f17865b.b(this, realConnection);
                    } else {
                        if (!(socketJ == null)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Thread ");
                    Thread threadCurrentThread = Thread.currentThread();
                    j.b(threadCurrentThread, "Thread.currentThread()");
                    sb.append(threadCurrentThread.getName());
                    sb.append(" MUST NOT hold lock on ");
                    sb.append(realConnection);
                    throw new AssertionError(sb.toString());
                }
            }
            E e2 = (E) c(e);
            if (e != null) {
                j.a((Object) e2);
                this.f17865b.c(this, e2);
            } else {
                this.f17865b.g(this);
            }
            return e2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread threadCurrentThread2 = Thread.currentThread();
        j.b(threadCurrentThread2, "Thread.currentThread()");
        sb2.append(threadCurrentThread2.getName());
        sb2.append(" MUST NOT hold lock on ");
        sb2.append(this);
        throw new AssertionError(sb2.toString());
    }
}

package c;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;

/* JADX INFO: loaded from: classes.dex */
final class i<T> implements c.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<T, ?> f3502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f3503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f3504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Call f3505d;
    private Throwable e;
    private boolean f;

    i(o<T, ?> oVar, Object[] objArr) {
        this.f3502a = oVar;
        this.f3503b = objArr;
    }

    @Override // c.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public i<T> clone() {
        return new i<>(this.f3502a, this.f3503b);
    }

    @Override // c.b
    public void a(final d<T> dVar) {
        Call call;
        Throwable th;
        p.a(dVar, "callback == null");
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already executed.");
            }
            this.f = true;
            call = this.f3505d;
            th = this.e;
            if (call == null && th == null) {
                try {
                    Call callF = f();
                    this.f3505d = callF;
                    call = callF;
                } catch (Throwable th2) {
                    th = th2;
                    p.a(th);
                    this.e = th;
                }
            }
        }
        if (th != null) {
            dVar.a(this, th);
            return;
        }
        if (this.f3504c) {
            call.c();
        }
        FirebasePerfOkHttpClient.enqueue(call, new Callback() { // from class: c.i.1
            @Override // okhttp3.Callback
            public void a(Call call2, Response response) {
                try {
                    try {
                        dVar.a(i.this, i.this.a(response));
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                } catch (Throwable th4) {
                    a(th4);
                }
            }

            @Override // okhttp3.Callback
            public void a(Call call2, IOException iOException) {
                a(iOException);
            }

            private void a(Throwable th3) {
                try {
                    dVar.a(i.this, th3);
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            }
        });
    }

    @Override // c.b
    public m<T> a() throws IOException {
        Call callF;
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already executed.");
            }
            this.f = true;
            Throwable th = this.e;
            if (th != null) {
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            callF = this.f3505d;
            if (callF == null) {
                try {
                    callF = f();
                    this.f3505d = callF;
                } catch (IOException | Error | RuntimeException e) {
                    p.a(e);
                    this.e = e;
                    throw e;
                }
            }
        }
        if (this.f3504c) {
            callF.c();
        }
        return a(FirebasePerfOkHttpClient.execute(callF));
    }

    private Call f() throws IOException {
        Call callA = this.f3502a.a(this.f3503b);
        Objects.requireNonNull(callA, "Call.Factory returned null.");
        return callA;
    }

    m<T> a(Response response) throws IOException {
        ResponseBody h = response.getH();
        Response responseB = response.b().a(new b(h.getF17725c(), h.getF17911c())).b();
        int code = responseB.getCode();
        if (code < 200 || code >= 300) {
            try {
                return m.a(p.a(h), responseB);
            } finally {
                h.close();
            }
        }
        if (code == 204 || code == 205) {
            h.close();
            return m.a((Object) null, responseB);
        }
        a aVar = new a(h);
        try {
            return m.a(this.f3502a.a(aVar), responseB);
        } catch (RuntimeException e) {
            aVar.d();
            throw e;
        }
    }

    @Override // c.b
    public void b() {
        Call call;
        this.f3504c = true;
        synchronized (this) {
            call = this.f3505d;
        }
        if (call != null) {
            call.c();
        }
    }

    @Override // c.b
    public boolean c() {
        boolean z = true;
        if (this.f3504c) {
            return true;
        }
        synchronized (this) {
            Call call = this.f3505d;
            if (call == null || !call.getM()) {
                z = false;
            }
        }
        return z;
    }

    static final class b extends ResponseBody {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaType f3511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3512c;

        b(MediaType mediaType, long j) {
            this.f3511b = mediaType;
            this.f3512c = j;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: a */
        public MediaType getF17725c() {
            return this.f3511b;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: b */
        public long getF17911c() {
            return this.f3512c;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: c */
        public BufferedSource getF17912d() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    static final class a extends ResponseBody {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IOException f3508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ResponseBody f3509c;

        a(ResponseBody responseBody) {
            this.f3509c = responseBody;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: a */
        public MediaType getF17725c() {
            return this.f3509c.getF17725c();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: b */
        public long getF17911c() {
            return this.f3509c.getF17911c();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: c */
        public BufferedSource getF17912d() {
            return okio.p.a(new ForwardingSource(this.f3509c.getF17912d()) { // from class: c.i.a.1
                @Override // okio.ForwardingSource, okio.Source
                public long a(Buffer buffer, long j) throws IOException {
                    try {
                        return super.a(buffer, j);
                    } catch (IOException e) {
                        a.this.f3508b = e;
                        throw e;
                    }
                }
            });
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f3509c.close();
        }

        void d() throws IOException {
            IOException iOException = this.f3508b;
            if (iOException != null) {
                throw iOException;
            }
        }
    }
}

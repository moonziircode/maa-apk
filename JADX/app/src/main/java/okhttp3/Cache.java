package okhttp3;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Sink;
import okio.Source;

/* JADX INFO: renamed from: okhttp3.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0004BCDEB\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0018\u00010\"R\u00020\fH\u0002J\b\u0010#\u001a\u00020 H\u0016J\u0006\u0010$\u001a\u00020 J\r\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\b%J\u0006\u0010&\u001a\u00020 J\b\u0010'\u001a\u00020 H\u0016J\u0017\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b,J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010-\u001a\u00020 J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\u0011J\u0017\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020)H\u0000¢\u0006\u0002\b1J\u0015\u00102\u001a\u00020 2\u0006\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b3J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u00104\u001a\u00020\u0006J\r\u00105\u001a\u00020 H\u0000¢\u0006\u0002\b6J\u0015\u00107\u001a\u00020 2\u0006\u00108\u001a\u000209H\u0000¢\u0006\u0002\b:J\u001d\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)H\u0000¢\u0006\u0002\b>J\f\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006F"}, d2 = {"Lokhttp3/Cache;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "directory", "Ljava/io/File;", "maxSize", BuildConfig.FLAVOR, "(Ljava/io/File;J)V", "fileSystem", "Lokhttp3/internal/io/FileSystem;", "(Ljava/io/File;JLokhttp3/internal/io/FileSystem;)V", "cache", "Lokhttp3/internal/cache/DiskLruCache;", "getCache$okhttp", "()Lokhttp3/internal/cache/DiskLruCache;", "()Ljava/io/File;", "hitCount", BuildConfig.FLAVOR, "isClosed", BuildConfig.FLAVOR, "()Z", "networkCount", "requestCount", "writeAbortCount", "getWriteAbortCount$okhttp", "()I", "setWriteAbortCount$okhttp", "(I)V", "writeSuccessCount", "getWriteSuccessCount$okhttp", "setWriteSuccessCount$okhttp", "abortQuietly", BuildConfig.FLAVOR, "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "close", "delete", "-deprecated_directory", "evictAll", "flush", "get", "Lokhttp3/Response;", "request", "Lokhttp3/Request;", "get$okhttp", "initialize", "put", "Lokhttp3/internal/cache/CacheRequest;", "response", "put$okhttp", "remove", "remove$okhttp", "size", "trackConditionalCacheHit", "trackConditionalCacheHit$okhttp", "trackResponse", "cacheStrategy", "Lokhttp3/internal/cache/CacheStrategy;", "trackResponse$okhttp", "update", "cached", "network", "update$okhttp", "urls", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "CacheResponseBody", "Companion", "Entry", "RealCacheRequest", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Cache implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17737a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DiskLruCache f17738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17740d;
    private int e;
    private int f;
    private int g;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF17739c() {
        return this.f17739c;
    }

    public final void a(int i) {
        this.f17739c = i;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getF17740d() {
        return this.f17740d;
    }

    public final void b(int i) {
        this.f17740d = i;
    }

    public final Response a(Request request) {
        kotlin.jvm.internal.j.d(request, "request");
        try {
            DiskLruCache.d dVarA = this.f17738b.a(f17737a.a(request.getF17695b()));
            if (dVarA != null) {
                try {
                    c cVar = new c(dVarA.a(0));
                    Response responseA = cVar.a(dVarA);
                    if (cVar.a(request, responseA)) {
                        return responseA;
                    }
                    ResponseBody h = responseA.getH();
                    if (h != null) {
                        okhttp3.internal.b.a(h);
                    }
                    return null;
                } catch (IOException unused) {
                    okhttp3.internal.b.a(dVarA);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    public final CacheRequest a(Response response) {
        kotlin.jvm.internal.j.d(response, "response");
        String f17696c = response.getF17711b().getF17696c();
        if (HttpMethod.f17905a.a(response.getF17711b().getF17696c())) {
            try {
                b(response.getF17711b());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!kotlin.jvm.internal.j.a((Object) f17696c, (Object) "GET")) {
            return null;
        }
        b bVar = f17737a;
        if (bVar.a(response)) {
            return null;
        }
        c cVar = new c(response);
        DiskLruCache.b bVarA = (DiskLruCache.b) null;
        try {
            bVarA = DiskLruCache.a(this.f17738b, bVar.a(response.getF17711b().getF17695b()), 0L, 2, null);
            if (bVarA == null) {
                return null;
            }
            cVar.a(bVarA);
            return new d(this, bVarA);
        } catch (IOException unused2) {
            a(bVarA);
            return null;
        }
    }

    public final void b(Request request) throws IOException {
        kotlin.jvm.internal.j.d(request, "request");
        this.f17738b.b(f17737a.a(request.getF17695b()));
    }

    public final void a(Response response, Response response2) {
        kotlin.jvm.internal.j.d(response, "cached");
        kotlin.jvm.internal.j.d(response2, "network");
        c cVar = new c(response2);
        ResponseBody h = response.getH();
        Objects.requireNonNull(h, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        DiskLruCache.b bVarA = (DiskLruCache.b) null;
        try {
            bVarA = ((a) h).getF17742c().a();
            if (bVarA != null) {
                cVar.a(bVarA);
                bVarA.c();
            }
        } catch (IOException unused) {
            a(bVarA);
        }
    }

    private final void a(DiskLruCache.b bVar) {
        if (bVar != null) {
            try {
                bVar.d();
            } catch (IOException unused) {
            }
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f17738b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17738b.close();
    }

    public final synchronized void a(CacheStrategy cacheStrategy) {
        kotlin.jvm.internal.j.d(cacheStrategy, "cacheStrategy");
        this.g++;
        if (cacheStrategy.getF17795b() != null) {
            this.e++;
        } else if (cacheStrategy.getF17796c() != null) {
            this.f++;
        }
    }

    public final synchronized void c() {
        this.f++;
    }

    /* JADX INFO: renamed from: okhttp3.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u0002\u001a\u00060\u0003R\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokhttp3/Cache$RealCacheRequest;", "Lokhttp3/internal/cache/CacheRequest;", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "(Lokhttp3/Cache;Lokhttp3/internal/cache/DiskLruCache$Editor;)V", "body", "Lokio/Sink;", "cacheOut", "done", BuildConfig.FLAVOR, "getDone", "()Z", "setDone", "(Z)V", "abort", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    private final class d implements CacheRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Cache f17750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Sink f17751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Sink f17752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17753d;
        private final DiskLruCache.b e;

        public d(Cache cache, DiskLruCache.b bVar) {
            kotlin.jvm.internal.j.d(bVar, "editor");
            this.f17750a = cache;
            this.e = bVar;
            Sink sinkA = bVar.a(1);
            this.f17751b = sinkA;
            this.f17752c = new ForwardingSink(sinkA) { // from class: okhttp3.c.d.1
                @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (d.this.f17750a) {
                        if (d.this.getF17753d()) {
                            return;
                        }
                        d.this.a(true);
                        Cache cache2 = d.this.f17750a;
                        cache2.a(cache2.getF17739c() + 1);
                        super.close();
                        d.this.e.c();
                    }
                }
            };
        }

        public final void a(boolean z) {
            this.f17753d = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getF17753d() {
            return this.f17753d;
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void b() {
            synchronized (this.f17750a) {
                if (this.f17753d) {
                    return;
                }
                this.f17753d = true;
                Cache cache = this.f17750a;
                cache.b(cache.getF17740d() + 1);
                okhttp3.internal.b.a(this.f17751b);
                try {
                    this.e.d();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.cache.CacheRequest
        /* JADX INFO: renamed from: c, reason: from getter */
        public Sink getF17752c() {
            return this.f17752c;
        }
    }

    /* JADX INFO: renamed from: okhttp3.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\n\u0010#\u001a\u00060$R\u00020%J\u001e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0012\u0010+\u001a\u00020'2\n\u0010,\u001a\u00060-R\u00020%R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lokhttp3/Cache$Entry;", BuildConfig.FLAVOR, "rawSource", "Lokio/Source;", "(Lokio/Source;)V", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;)V", "code", BuildConfig.FLAVOR, "handshake", "Lokhttp3/Handshake;", "isHttps", BuildConfig.FLAVOR, "()Z", "message", BuildConfig.FLAVOR, "protocol", "Lokhttp3/Protocol;", "receivedResponseMillis", BuildConfig.FLAVOR, "requestMethod", "responseHeaders", "Lokhttp3/Headers;", "sentRequestMillis", "url", "varyHeaders", "matches", "request", "Lokhttp3/Request;", "readCertificateList", BuildConfig.FLAVOR, "Ljava/security/cert/Certificate;", "source", "Lokio/BufferedSource;", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Lokhttp3/internal/cache/DiskLruCache;", "writeCertList", BuildConfig.FLAVOR, "sink", "Lokio/BufferedSink;", "certificates", "writeTo", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f17746a = new a(null);
        private static final String l = Platform.f18119b.a().d() + "-Sent-Millis";
        private static final String m = Platform.f18119b.a().d() + "-Received-Millis";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f17747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Headers f17748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f17749d;
        private final Protocol e;
        private final int f;
        private final String g;
        private final Headers h;
        private final Handshake i;
        private final long j;
        private final long k;

        private final boolean a() {
            return kotlin.text.n.b(this.f17747b, "https://", false, 2, (Object) null);
        }

        public c(Source source) throws IOException {
            TlsVersion tlsVersionA;
            kotlin.jvm.internal.j.d(source, "rawSource");
            try {
                BufferedSource bufferedSourceA = okio.p.a(source);
                this.f17747b = bufferedSourceA.t();
                this.f17749d = bufferedSourceA.t();
                Headers.a aVar = new Headers.a();
                int iA = Cache.f17737a.a(bufferedSourceA);
                for (int i = 0; i < iA; i++) {
                    aVar.a(bufferedSourceA.t());
                }
                this.f17748c = aVar.b();
                StatusLine statusLineA = StatusLine.f17916d.a(bufferedSourceA.t());
                this.e = statusLineA.f17917a;
                this.f = statusLineA.f17918b;
                this.g = statusLineA.f17919c;
                Headers.a aVar2 = new Headers.a();
                int iA2 = Cache.f17737a.a(bufferedSourceA);
                for (int i2 = 0; i2 < iA2; i2++) {
                    aVar2.a(bufferedSourceA.t());
                }
                String str = l;
                String strC = aVar2.c(str);
                String str2 = m;
                String strC2 = aVar2.c(str2);
                aVar2.b(str);
                aVar2.b(str2);
                this.j = strC != null ? Long.parseLong(strC) : 0L;
                this.k = strC2 != null ? Long.parseLong(strC2) : 0L;
                this.h = aVar2.b();
                if (a()) {
                    String strT = bufferedSourceA.t();
                    if (strT.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strT + '\"');
                    }
                    CipherSuite cipherSuiteA = CipherSuite.bp.a(bufferedSourceA.t());
                    List<Certificate> listA = a(bufferedSourceA);
                    List<Certificate> listA2 = a(bufferedSourceA);
                    if (!bufferedSourceA.g()) {
                        tlsVersionA = TlsVersion.f.a(bufferedSourceA.t());
                    } else {
                        tlsVersionA = TlsVersion.SSL_3_0;
                    }
                    this.i = Handshake.f18162a.a(tlsVersionA, cipherSuiteA, listA, listA2);
                } else {
                    this.i = (Handshake) null;
                }
            } finally {
                source.close();
            }
        }

        public c(Response response) {
            kotlin.jvm.internal.j.d(response, "response");
            this.f17747b = response.getF17711b().getF17695b().getK();
            this.f17748c = Cache.f17737a.b(response);
            this.f17749d = response.getF17711b().getF17696c();
            this.e = response.getF17712c();
            this.f = response.getCode();
            this.g = response.getMessage();
            this.h = response.getG();
            this.i = response.getF();
            this.j = response.getL();
            this.k = response.getM();
        }

        public final void a(DiskLruCache.b bVar) throws IOException {
            kotlin.jvm.internal.j.d(bVar, "editor");
            BufferedSink bufferedSinkA = okio.p.a(bVar.a(0));
            Throwable th = (Throwable) null;
            try {
                BufferedSink bufferedSink = bufferedSinkA;
                bufferedSink.b(this.f17747b).c(10);
                bufferedSink.b(this.f17749d).c(10);
                bufferedSink.k(this.f17748c.a()).c(10);
                int iA = this.f17748c.a();
                for (int i = 0; i < iA; i++) {
                    bufferedSink.b(this.f17748c.a(i)).b(": ").b(this.f17748c.b(i)).c(10);
                }
                bufferedSink.b(new StatusLine(this.e, this.f, this.g).toString()).c(10);
                bufferedSink.k(this.h.a() + 2).c(10);
                int iA2 = this.h.a();
                for (int i2 = 0; i2 < iA2; i2++) {
                    bufferedSink.b(this.h.a(i2)).b(": ").b(this.h.b(i2)).c(10);
                }
                bufferedSink.b(l).b(": ").k(this.j).c(10);
                bufferedSink.b(m).b(": ").k(this.k).c(10);
                if (a()) {
                    bufferedSink.c(10);
                    Handshake handshake = this.i;
                    kotlin.jvm.internal.j.a(handshake);
                    bufferedSink.b(handshake.getF18165d().getBq()).c(10);
                    a(bufferedSink, this.i.a());
                    a(bufferedSink, this.i.d());
                    bufferedSink.b(this.i.getF18164c().getH()).c(10);
                }
                kotlin.v vVar = kotlin.v.f17480a;
                kotlin.io.b.a(bufferedSinkA, th);
            } finally {
            }
        }

        private final List<Certificate> a(BufferedSource bufferedSource) throws IOException {
            int iA = Cache.f17737a.a(bufferedSource);
            if (iA == -1) {
                return kotlin.collections.j.a();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iA);
                for (int i = 0; i < iA; i++) {
                    String strT = bufferedSource.t();
                    Buffer buffer = new Buffer();
                    ByteString byteStringB = ByteString.f3409b.b(strT);
                    kotlin.jvm.internal.j.a(byteStringB);
                    buffer.b(byteStringB);
                    arrayList.add(certificateFactory.generateCertificate(buffer.i()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        private final void a(BufferedSink bufferedSink, List<? extends Certificate> list) throws IOException {
            try {
                bufferedSink.k(list.size()).c(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    byte[] encoded = list.get(i).getEncoded();
                    ByteString.a aVar = ByteString.f3409b;
                    kotlin.jvm.internal.j.b(encoded, "bytes");
                    bufferedSink.b(ByteString.a.a(aVar, encoded, 0, 0, 3, null).d()).c(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final boolean a(Request request, Response response) {
            kotlin.jvm.internal.j.d(request, "request");
            kotlin.jvm.internal.j.d(response, "response");
            return kotlin.jvm.internal.j.a((Object) this.f17747b, (Object) request.getF17695b().getK()) && kotlin.jvm.internal.j.a((Object) this.f17749d, (Object) request.getF17696c()) && Cache.f17737a.a(response, this.f17748c, request);
        }

        public final Response a(DiskLruCache.d dVar) {
            kotlin.jvm.internal.j.d(dVar, "snapshot");
            String strA = this.h.a("Content-Type");
            String strA2 = this.h.a("Content-Length");
            return new Response.a().a(new Request.a().a(this.f17747b).a(this.f17749d, (RequestBody) null).a(this.f17748c).a()).a(this.e).a(this.f).a(this.g).a(this.h).a(new a(dVar, strA, strA2)).a(this.i).a(this.j).b(this.k).b();
        }

        /* JADX INFO: renamed from: okhttp3.c$c$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lokhttp3/Cache$Entry$Companion;", BuildConfig.FLAVOR, "()V", "RECEIVED_MILLIS", BuildConfig.FLAVOR, "SENT_MILLIS", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0007\u001a\u00020\rH\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lokhttp3/Cache$CacheResponseBody;", "Lokhttp3/ResponseBody;", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Lokhttp3/internal/cache/DiskLruCache;", "contentType", BuildConfig.FLAVOR, "contentLength", "(Lokhttp3/internal/cache/DiskLruCache$Snapshot;Ljava/lang/String;Ljava/lang/String;)V", "bodySource", "Lokio/BufferedSource;", "getSnapshot", "()Lokhttp3/internal/cache/DiskLruCache$Snapshot;", BuildConfig.FLAVOR, "Lokhttp3/MediaType;", "source", "okhttp"}, k = 1, mv = {1, 4, 0})
    private static final class a extends ResponseBody {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BufferedSource f17741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final DiskLruCache.d f17742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f17743d;
        private final String e;

        /* JADX INFO: renamed from: d, reason: from getter */
        public final DiskLruCache.d getF17742c() {
            return this.f17742c;
        }

        public a(DiskLruCache.d dVar, String str, String str2) {
            kotlin.jvm.internal.j.d(dVar, "snapshot");
            this.f17742c = dVar;
            this.f17743d = str;
            this.e = str2;
            final Source sourceA = dVar.a(1);
            this.f17741b = okio.p.a(new ForwardingSource(sourceA) { // from class: okhttp3.c.a.1
                @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    a.this.getF17742c().close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: a */
        public MediaType getF17725c() {
            String str = this.f17743d;
            if (str != null) {
                return MediaType.f18182a.b(str);
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: b */
        public long getF17911c() {
            String str = this.e;
            if (str != null) {
                return okhttp3.internal.b.a(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: c, reason: from getter */
        public BufferedSource getF17912d() {
            return this.f17741b;
        }
    }

    /* JADX INFO: renamed from: okhttp3.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\n\u0010\u001b\u001a\u00020\u0015*\u00020\u0017J\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001d*\u00020\u0011H\u0002J\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lokhttp3/Cache$Companion;", BuildConfig.FLAVOR, "()V", "ENTRY_BODY", BuildConfig.FLAVOR, "ENTRY_COUNT", "ENTRY_METADATA", "VERSION", "key", BuildConfig.FLAVOR, "url", "Lokhttp3/HttpUrl;", "readInt", "source", "Lokio/BufferedSource;", "readInt$okhttp", "varyHeaders", "Lokhttp3/Headers;", "requestHeaders", "responseHeaders", "varyMatches", BuildConfig.FLAVOR, "cachedResponse", "Lokhttp3/Response;", "cachedRequest", "newRequest", "Lokhttp3/Request;", "hasVaryAll", "varyFields", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a(HttpUrl httpUrl) {
            kotlin.jvm.internal.j.d(httpUrl, "url");
            return ByteString.f3409b.a(httpUrl.getK()).e().h();
        }

        public final int a(BufferedSource bufferedSource) throws IOException {
            kotlin.jvm.internal.j.d(bufferedSource, "source");
            try {
                long jP = bufferedSource.p();
                String strT = bufferedSource.t();
                if (jP >= 0 && jP <= Reader.READ_DONE) {
                    if (!(strT.length() > 0)) {
                        return (int) jP;
                    }
                }
                throw new IOException("expected an int but was \"" + jP + strT + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final boolean a(Response response, Headers headers, Request request) {
            kotlin.jvm.internal.j.d(response, "cachedResponse");
            kotlin.jvm.internal.j.d(headers, "cachedRequest");
            kotlin.jvm.internal.j.d(request, "newRequest");
            Set<String> setA = a(response.getG());
            if ((setA instanceof Collection) && setA.isEmpty()) {
                return true;
            }
            for (String str : setA) {
                if (!kotlin.jvm.internal.j.a(headers.b(str), request.b(str))) {
                    return false;
                }
            }
            return true;
        }

        public final boolean a(Response response) {
            kotlin.jvm.internal.j.d(response, "$this$hasVaryAll");
            return a(response.getG()).contains("*");
        }

        private final Set<String> a(Headers headers) {
            TreeSet treeSet = (Set) null;
            int iA = headers.a();
            for (int i = 0; i < iA; i++) {
                if (kotlin.text.n.a("Vary", headers.a(i), true)) {
                    String strB = headers.b(i);
                    if (treeSet == null) {
                        treeSet = new TreeSet(kotlin.text.n.a(StringCompanionObject.f17404a));
                    }
                    for (String str : kotlin.text.n.a((CharSequence) strB, new char[]{','}, false, 0, 6, (Object) null)) {
                        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                        treeSet.add(kotlin.text.n.b((CharSequence) str).toString());
                    }
                }
            }
            return treeSet != null ? treeSet : kotlin.collections.ag.a();
        }

        public final Headers b(Response response) {
            kotlin.jvm.internal.j.d(response, "$this$varyHeaders");
            Response i = response.getI();
            kotlin.jvm.internal.j.a(i);
            return a(i.getF17711b().getF17697d(), response.getG());
        }

        private final Headers a(Headers headers, Headers headers2) {
            Set<String> setA = a(headers2);
            if (setA.isEmpty()) {
                return okhttp3.internal.b.f17782b;
            }
            Headers.a aVar = new Headers.a();
            int iA = headers.a();
            for (int i = 0; i < iA; i++) {
                String strA = headers.a(i);
                if (setA.contains(strA)) {
                    aVar.a(strA, headers.b(i));
                }
            }
            return aVar.b();
        }
    }
}

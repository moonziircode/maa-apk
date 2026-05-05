package okhttp3.logging;

import com.karumi.dexter.BuildConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ag;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.e;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;

/* JADX INFO: renamed from: okhttp3.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\r\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\n\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor;", "Lokhttp3/Interceptor;", "logger", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "headersToRedact", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<set-?>", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "level", "getLevel", "()Lokhttp3/logging/HttpLoggingInterceptor$Level;", "(Lokhttp3/logging/HttpLoggingInterceptor$Level;)V", "bodyHasUnknownEncoding", BuildConfig.FLAVOR, "headers", "Lokhttp3/Headers;", "-deprecated_level", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "logHeader", BuildConfig.FLAVOR, "i", BuildConfig.FLAVOR, "redactHeader", "name", "setLevel", "Level", "Logger", "okhttp-logging-interceptor"}, k = 1, mv = {1, 4, 0})
public final class HttpLoggingInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<String> f17681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile a f17682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f17683d;

    /* JADX INFO: renamed from: okhttp3.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Level;", BuildConfig.FLAVOR, "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor"}, k = 1, mv = {1, 4, 0})
    public enum a {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public HttpLoggingInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public HttpLoggingInterceptor(b bVar) {
        j.d(bVar, "logger");
        this.f17683d = bVar;
        this.f17681b = ag.a();
        this.f17682c = a.NONE;
    }

    public /* synthetic */ HttpLoggingInterceptor(b bVar, int i, g gVar) {
        this((i & 1) != 0 ? b.f17688a : bVar);
    }

    /* JADX INFO: renamed from: okhttp3.a.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger;", BuildConfig.FLAVOR, "log", BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "Companion", "okhttp-logging-interceptor"}, k = 1, mv = {1, 4, 0})
    public interface b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f17689b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f17688a = new a.C0269a();

        void a(String str);

        /* JADX INFO: renamed from: okhttp3.a.a$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000¨\u0006\u0001\u0082\u0002\u0007\n\u0005\b\u0091F0\u0001¨\u0006\u0006"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger$Companion;", BuildConfig.FLAVOR, "()V", "DEFAULT", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "DefaultLogger", "okhttp-logging-interceptor"}, k = 1, mv = {1, 4, 0})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(g gVar) {
                this();
            }

            /* JADX INFO: renamed from: okhttp3.a.a$b$a$a, reason: collision with other inner class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger$Companion$DefaultLogger;", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "()V", "log", BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "okhttp-logging-interceptor"}, k = 1, mv = {1, 4, 0})
            private static final class C0269a implements b {
                @Override // okhttp3.logging.HttpLoggingInterceptor.b
                public void a(String str) {
                    j.d(str, "message");
                    Platform.a(Platform.f18119b.a(), str, 0, null, 6, null);
                }
            }
        }
    }

    public final HttpLoggingInterceptor a(a aVar) {
        j.d(aVar, "level");
        HttpLoggingInterceptor httpLoggingInterceptor = this;
        httpLoggingInterceptor.f17682c = aVar;
        return httpLoggingInterceptor;
    }

    @Override // okhttp3.Interceptor
    public Response a(Interceptor.a aVar) throws Exception {
        String str;
        String string;
        Charset charsetA;
        Charset charsetA2;
        j.d(aVar, "chain");
        a aVar2 = this.f17682c;
        Request f = aVar.getF();
        if (aVar2 == a.NONE) {
            return aVar.a(f);
        }
        boolean z = aVar2 == a.BODY;
        boolean z2 = z || aVar2 == a.HEADERS;
        RequestBody e = f.getE();
        Connection connectionB = aVar.b();
        StringBuilder sb = new StringBuilder();
        sb.append("--> ");
        sb.append(f.getF17696c());
        sb.append(' ');
        sb.append(f.getF17695b());
        sb.append(connectionB != null ? " " + connectionB.a() : BuildConfig.FLAVOR);
        String string2 = sb.toString();
        if (!z2 && e != null) {
            string2 = string2 + " (" + e.b() + "-byte body)";
        }
        this.f17683d.a(string2);
        if (z2) {
            Headers f17697d = f.getF17697d();
            if (e != null) {
                MediaType h = e.getH();
                if (h != null && f17697d.a("Content-Type") == null) {
                    this.f17683d.a("Content-Type: " + h);
                }
                if (e.b() != -1 && f17697d.a("Content-Length") == null) {
                    this.f17683d.a("Content-Length: " + e.b());
                }
            }
            int iA = f17697d.a();
            for (int i = 0; i < iA; i++) {
                a(f17697d, i);
            }
            if (!z || e == null) {
                this.f17683d.a("--> END " + f.getF17696c());
            } else if (a(f.getF17697d())) {
                this.f17683d.a("--> END " + f.getF17696c() + " (encoded body omitted)");
            } else if (e.d()) {
                this.f17683d.a("--> END " + f.getF17696c() + " (duplex request body omitted)");
            } else if (e.e()) {
                this.f17683d.a("--> END " + f.getF17696c() + " (one-shot body omitted)");
            } else {
                Buffer buffer = new Buffer();
                e.a(buffer);
                MediaType h2 = e.getH();
                if (h2 == null || (charsetA2 = h2.a(StandardCharsets.UTF_8)) == null) {
                    charsetA2 = StandardCharsets.UTF_8;
                    j.b(charsetA2, "UTF_8");
                }
                this.f17683d.a(BuildConfig.FLAVOR);
                if (okhttp3.logging.b.a(buffer)) {
                    this.f17683d.a(buffer.a(charsetA2));
                    this.f17683d.a("--> END " + f.getF17696c() + " (" + e.b() + "-byte body)");
                } else {
                    this.f17683d.a("--> END " + f.getF17696c() + " (binary " + e.b() + "-byte body omitted)");
                }
            }
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseA = aVar.a(f);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody h3 = responseA.getH();
            j.a(h3);
            long f17911c = h3.getF17911c();
            String str2 = f17911c != -1 ? f17911c + "-byte" : "unknown-length";
            b bVar = this.f17683d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<-- ");
            sb2.append(responseA.getCode());
            if (responseA.getMessage().length() == 0) {
                str = "-byte body omitted)";
                string = BuildConfig.FLAVOR;
            } else {
                String message = responseA.getMessage();
                StringBuilder sb3 = new StringBuilder();
                str = "-byte body omitted)";
                sb3.append(String.valueOf(' '));
                sb3.append(message);
                string = sb3.toString();
            }
            sb2.append(string);
            sb2.append(' ');
            sb2.append(responseA.getF17711b().getF17695b());
            sb2.append(" (");
            sb2.append(millis);
            sb2.append("ms");
            sb2.append(z2 ? BuildConfig.FLAVOR : ", " + str2 + " body");
            sb2.append(')');
            bVar.a(sb2.toString());
            if (z2) {
                Headers g = responseA.getG();
                int iA2 = g.a();
                for (int i2 = 0; i2 < iA2; i2++) {
                    a(g, i2);
                }
                if (!z || !e.a(responseA)) {
                    this.f17683d.a("<-- END HTTP");
                } else if (a(responseA.getG())) {
                    this.f17683d.a("<-- END HTTP (encoded body omitted)");
                } else {
                    BufferedSource f17912d = h3.getF17912d();
                    f17912d.c(Long.MAX_VALUE);
                    Buffer f3438a = f17912d.getF3438a();
                    Long lValueOf = (Long) null;
                    if (n.a("gzip", g.a("Content-Encoding"), true)) {
                        lValueOf = Long.valueOf(f3438a.getF3405b());
                        GzipSource gzipSource = new GzipSource(f3438a.clone());
                        Throwable th = (Throwable) null;
                        try {
                            Buffer buffer2 = new Buffer();
                            buffer2.a(gzipSource);
                            kotlin.io.b.a(gzipSource, th);
                            f3438a = buffer2;
                        } finally {
                        }
                    }
                    MediaType f17725c = h3.getF17725c();
                    if (f17725c == null || (charsetA = f17725c.a(StandardCharsets.UTF_8)) == null) {
                        charsetA = StandardCharsets.UTF_8;
                        j.b(charsetA, "UTF_8");
                    }
                    if (!okhttp3.logging.b.a(f3438a)) {
                        this.f17683d.a(BuildConfig.FLAVOR);
                        this.f17683d.a("<-- END HTTP (binary " + f3438a.getF3405b() + str);
                        return responseA;
                    }
                    if (f17911c != 0) {
                        this.f17683d.a(BuildConfig.FLAVOR);
                        this.f17683d.a(f3438a.clone().a(charsetA));
                    }
                    if (lValueOf != null) {
                        this.f17683d.a("<-- END HTTP (" + f3438a.getF3405b() + "-byte, " + lValueOf + "-gzipped-byte body)");
                    } else {
                        this.f17683d.a("<-- END HTTP (" + f3438a.getF3405b() + "-byte body)");
                    }
                }
            }
            return responseA;
        } catch (Exception e2) {
            this.f17683d.a("<-- HTTP FAILED: " + e2);
            throw e2;
        }
    }

    private final void a(Headers headers, int i) {
        String strB = this.f17681b.contains(headers.a(i)) ? "██" : headers.b(i);
        this.f17683d.a(headers.a(i) + ": " + strB);
    }

    private final boolean a(Headers headers) {
        String strA = headers.a("Content-Encoding");
        return (strA == null || n.a(strA, "identity", true) || n.a(strA, "gzip", true)) ? false : true;
    }
}

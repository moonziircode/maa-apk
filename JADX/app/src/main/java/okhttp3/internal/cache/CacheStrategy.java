package okhttp3.internal.cache;

import com.karumi.dexter.BuildConfig;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.c;

/* JADX INFO: renamed from: okhttp3.internal.b.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\fB\u001b\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lokhttp3/internal/cache/CacheStrategy;", BuildConfig.FLAVOR, "networkRequest", "Lokhttp3/Request;", "cacheResponse", "Lokhttp3/Response;", "(Lokhttp3/Request;Lokhttp3/Response;)V", "getCacheResponse", "()Lokhttp3/Response;", "getNetworkRequest", "()Lokhttp3/Request;", "Companion", "Factory", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class CacheStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17794a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Request f17795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Response f17796c;

    public CacheStrategy(Request request, Response response) {
        this.f17795b = request;
        this.f17796c = response;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Request getF17795b() {
        return this.f17795b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Response getF17796c() {
        return this.f17796c;
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/cache/CacheStrategy$Factory;", BuildConfig.FLAVOR, "nowMillis", BuildConfig.FLAVOR, "request", "Lokhttp3/Request;", "cacheResponse", "Lokhttp3/Response;", "(JLokhttp3/Request;Lokhttp3/Response;)V", "ageSeconds", BuildConfig.FLAVOR, "etag", BuildConfig.FLAVOR, "expires", "Ljava/util/Date;", "lastModified", "lastModifiedString", "receivedResponseMillis", "getRequest$okhttp", "()Lokhttp3/Request;", "sentRequestMillis", "servedDate", "servedDateString", "cacheResponseAge", "compute", "Lokhttp3/internal/cache/CacheStrategy;", "computeCandidate", "computeFreshnessLifetime", "hasConditions", BuildConfig.FLAVOR, "isFreshnessLifetimeHeuristic", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Date f17797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Date f17799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f17800d;
        private Date e;
        private long f;
        private long g;
        private String h;
        private int i;
        private final long j;
        private final Request k;
        private final Response l;

        public b(long j, Request request, Response response) {
            j.d(request, "request");
            this.j = j;
            this.k = request;
            this.l = response;
            this.i = -1;
            if (response != null) {
                this.f = response.getL();
                this.g = response.getM();
                Headers g = response.getG();
                int iA = g.a();
                for (int i = 0; i < iA; i++) {
                    String strA = g.a(i);
                    String strB = g.b(i);
                    if (n.a(strA, "Date", true)) {
                        this.f17797a = c.a(strB);
                        this.f17798b = strB;
                    } else if (n.a(strA, "Expires", true)) {
                        this.e = c.a(strB);
                    } else if (n.a(strA, "Last-Modified", true)) {
                        this.f17799c = c.a(strB);
                        this.f17800d = strB;
                    } else if (n.a(strA, "ETag", true)) {
                        this.h = strB;
                    } else if (n.a(strA, "Age", true)) {
                        this.i = okhttp3.internal.b.b(strB, -1);
                    }
                }
            }
        }

        private final boolean b() {
            Response response = this.l;
            j.a(response);
            return response.d().getF() == -1 && this.e == null;
        }

        public final CacheStrategy a() {
            CacheStrategy cacheStrategyC = c();
            return (cacheStrategyC.getF17795b() == null || !this.k.c().getM()) ? cacheStrategyC : new CacheStrategy(null, null);
        }

        private final CacheStrategy c() {
            if (this.l == null) {
                return new CacheStrategy(this.k, null);
            }
            if (this.k.a() && this.l.getF() == null) {
                return new CacheStrategy(this.k, null);
            }
            if (!CacheStrategy.f17794a.a(this.l, this.k)) {
                return new CacheStrategy(this.k, null);
            }
            CacheControl cacheControlC = this.k.c();
            if (cacheControlC.getF17758d() || a(this.k)) {
                return new CacheStrategy(this.k, null);
            }
            CacheControl cacheControlD = this.l.d();
            long jE = e();
            long jD = d();
            if (cacheControlC.getF() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(cacheControlC.getF()));
            }
            long millis = 0;
            long millis2 = cacheControlC.getL() != -1 ? TimeUnit.SECONDS.toMillis(cacheControlC.getL()) : 0L;
            if (!cacheControlD.getJ() && cacheControlC.getK() != -1) {
                millis = TimeUnit.SECONDS.toMillis(cacheControlC.getK());
            }
            if (!cacheControlD.getF17758d()) {
                long j = millis2 + jE;
                if (j < millis + jD) {
                    Response.a aVarB = this.l.b();
                    if (j >= jD) {
                        aVarB.b("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jE > 86400000 && b()) {
                        aVarB.b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new CacheStrategy(null, aVarB.b());
                }
            }
            String str = this.h;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.f17799c != null) {
                str = this.f17800d;
            } else if (this.f17797a != null) {
                str = this.f17798b;
            } else {
                return new CacheStrategy(this.k, null);
            }
            Headers.a aVarB2 = this.k.getF17697d().b();
            j.a((Object) str);
            aVarB2.c(str2, str);
            return new CacheStrategy(this.k.b().a(aVarB2.b()).a(), this.l);
        }

        private final long d() {
            Response response = this.l;
            j.a(response);
            if (response.d().getF() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.getF());
            }
            Date date = this.e;
            if (date != null) {
                Date date2 = this.f17797a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.g);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f17799c == null || this.l.getF17711b().getF17695b().i() != null) {
                return 0L;
            }
            Date date3 = this.f17797a;
            long time2 = date3 != null ? date3.getTime() : this.f;
            Date date4 = this.f17799c;
            j.a(date4);
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / ((long) 10);
            }
            return 0L;
        }

        private final long e() {
            Date date = this.f17797a;
            long jMax = date != null ? Math.max(0L, this.g - date.getTime()) : 0L;
            if (this.i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(this.i));
            }
            long j = this.g;
            return jMax + (j - this.f) + (this.j - j);
        }

        private final boolean a(Request request) {
            return (request.a("If-Modified-Since") == null && request.a("If-None-Match") == null) ? false : true;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/cache/CacheStrategy$Companion;", BuildConfig.FLAVOR, "()V", "isCacheable", BuildConfig.FLAVOR, "response", "Lokhttp3/Response;", "request", "Lokhttp3/Request;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean a(okhttp3.Response r5, okhttp3.Request r6) {
            /*
                r4 = this;
                java.lang.String r0 = "response"
                kotlin.jvm.internal.j.d(r5, r0)
                java.lang.String r0 = "request"
                kotlin.jvm.internal.j.d(r6, r0)
                int r0 = r5.getCode()
                r1 = 200(0xc8, float:2.8E-43)
                r2 = 0
                if (r0 == r1) goto L65
                r1 = 410(0x19a, float:5.75E-43)
                if (r0 == r1) goto L65
                r1 = 414(0x19e, float:5.8E-43)
                if (r0 == r1) goto L65
                r1 = 501(0x1f5, float:7.02E-43)
                if (r0 == r1) goto L65
                r1 = 203(0xcb, float:2.84E-43)
                if (r0 == r1) goto L65
                r1 = 204(0xcc, float:2.86E-43)
                if (r0 == r1) goto L65
                r1 = 307(0x133, float:4.3E-43)
                if (r0 == r1) goto L3b
                r1 = 308(0x134, float:4.32E-43)
                if (r0 == r1) goto L65
                r1 = 404(0x194, float:5.66E-43)
                if (r0 == r1) goto L65
                r1 = 405(0x195, float:5.68E-43)
                if (r0 == r1) goto L65
                switch(r0) {
                    case 300: goto L65;
                    case 301: goto L65;
                    case 302: goto L3b;
                    default: goto L3a;
                }
            L3a:
                return r2
            L3b:
                r0 = 2
                java.lang.String r1 = "Expires"
                r3 = 0
                java.lang.String r0 = okhttp3.Response.a(r5, r1, r3, r0, r3)
                if (r0 != 0) goto L65
                okhttp3.d r0 = r5.d()
                int r0 = r0.getF()
                r1 = -1
                if (r0 != r1) goto L65
                okhttp3.d r0 = r5.d()
                boolean r0 = r0.getI()
                if (r0 != 0) goto L65
                okhttp3.d r0 = r5.d()
                boolean r0 = r0.getH()
                if (r0 != 0) goto L65
                return r2
            L65:
                okhttp3.d r5 = r5.d()
                boolean r5 = r5.getE()
                if (r5 != 0) goto L7a
                okhttp3.d r5 = r6.c()
                boolean r5 = r5.getE()
                if (r5 != 0) goto L7a
                r2 = 1
            L7a:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.a.a(okhttp3.ad, okhttp3.ab):boolean");
        }
    }
}

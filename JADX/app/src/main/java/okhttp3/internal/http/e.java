package okhttp3.internal.http;

import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.b;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\u001a\n\u0010\r\u001a\u00020\u0004*\u00020\u0006\u001a\u001a\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002\u001a\u000e\u0010\u0013\u001a\u0004\u0018\u00010\f*\u00020\u0010H\u0002\u001a\u000e\u0010\u0014\u001a\u0004\u0018\u00010\f*\u00020\u0010H\u0002\u001a\u001a\u0010\u0015\u001a\u00020\u000f*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n\u001a\f\u0010\u001a\u001a\u00020\u0004*\u00020\u0010H\u0002\u001a\u0014\u0010\u001b\u001a\u00020\u0004*\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"QUOTED_STRING_DELIMITERS", "Lokio/ByteString;", "TOKEN_DELIMITERS", "hasBody", BuildConfig.FLAVOR, "response", "Lokhttp3/Response;", "parseChallenges", BuildConfig.FLAVOR, "Lokhttp3/Challenge;", "Lokhttp3/Headers;", "headerName", BuildConfig.FLAVOR, "promisesBody", "readChallengeHeader", BuildConfig.FLAVOR, "Lokio/Buffer;", "result", BuildConfig.FLAVOR, "readQuotedString", "readToken", "receiveHeaders", "Lokhttp3/CookieJar;", "url", "Lokhttp3/HttpUrl;", "headers", "skipCommasAndWhitespace", "startsWith", "prefix", BuildConfig.FLAVOR, "okhttp"}, k = 2, mv = {1, 4, 0})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ByteString f17903a = ByteString.f3409b.a("\"\\");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ByteString f17904b = ByteString.f3409b.a("\t ,=");

    public static final List<Challenge> a(Headers headers, String str) {
        j.d(headers, "$this$parseChallenges");
        j.d(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int iA = headers.a();
        for (int i = 0; i < iA; i++) {
            if (n.a(str, headers.a(i), true)) {
                try {
                    a(new Buffer().b(headers.b(i)), arrayList);
                } catch (EOFException e) {
                    Platform.f18119b.a().a("Unable to parse challenge", 5, e);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x008c, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x008c, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void a(okio.Buffer r8, java.util.List<okhttp3.Challenge> r9) throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.e.a(b.f, java.util.List):void");
    }

    private static final boolean a(Buffer buffer) throws EOFException {
        boolean z = false;
        while (!buffer.g()) {
            byte bD = buffer.d(0L);
            if (bD == 9 || bD == 32) {
                buffer.k();
            } else {
                if (bD != 44) {
                    break;
                }
                buffer.k();
                z = true;
            }
        }
        return z;
    }

    private static final boolean a(Buffer buffer, byte b2) {
        return !buffer.g() && buffer.d(0L) == b2;
    }

    private static final String b(Buffer buffer) throws EOFException {
        byte b2 = (byte) 34;
        if (!(buffer.k() == b2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Buffer buffer2 = new Buffer();
        while (true) {
            long jC = buffer.c(f17903a);
            if (jC == -1) {
                return null;
            }
            if (buffer.d(jC) == b2) {
                buffer2.a_(buffer, jC);
                buffer.k();
                return buffer2.s();
            }
            if (buffer.getF3405b() == jC + 1) {
                return null;
            }
            buffer2.a_(buffer, jC);
            buffer.k();
            buffer2.a_(buffer, 1L);
        }
    }

    private static final String c(Buffer buffer) {
        long jC = buffer.c(f17904b);
        if (jC == -1) {
            jC = buffer.getF3405b();
        }
        if (jC != 0) {
            return buffer.f(jC);
        }
        return null;
    }

    public static final void a(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        j.d(cookieJar, "$this$receiveHeaders");
        j.d(httpUrl, "url");
        j.d(headers, "headers");
        if (cookieJar == CookieJar.f18144a) {
            return;
        }
        List<Cookie> listA = Cookie.f18140a.a(httpUrl, headers);
        if (listA.isEmpty()) {
            return;
        }
        cookieJar.a(httpUrl, listA);
    }

    public static final boolean a(Response response) {
        j.d(response, "$this$promisesBody");
        if (j.a((Object) response.getF17711b().getF17696c(), (Object) "HEAD")) {
            return false;
        }
        int code = response.getCode();
        return (((code >= 100 && code < 200) || code == 204 || code == 304) && b.a(response) == -1 && !n.a("chunked", Response.a(response, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }
}

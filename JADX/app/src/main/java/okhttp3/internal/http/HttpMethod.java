package okhttp3.internal.http;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: okhttp3.internal.e.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/http/HttpMethod;", BuildConfig.FLAVOR, "()V", "invalidatesCache", BuildConfig.FLAVOR, "method", BuildConfig.FLAVOR, "permitsRequestBody", "redirectsToGet", "redirectsWithBody", "requiresRequestBody", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class HttpMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HttpMethod f17905a = new HttpMethod();

    private HttpMethod() {
    }

    public final boolean a(String str) {
        j.d(str, "method");
        return j.a((Object) str, (Object) "POST") || j.a((Object) str, (Object) "PATCH") || j.a((Object) str, (Object) "PUT") || j.a((Object) str, (Object) "DELETE") || j.a((Object) str, (Object) "MOVE");
    }

    public static final boolean b(String str) {
        j.d(str, "method");
        return j.a((Object) str, (Object) "POST") || j.a((Object) str, (Object) "PUT") || j.a((Object) str, (Object) "PATCH") || j.a((Object) str, (Object) "PROPPATCH") || j.a((Object) str, (Object) "REPORT");
    }

    public static final boolean c(String str) {
        j.d(str, "method");
        return (j.a((Object) str, (Object) "GET") || j.a((Object) str, (Object) "HEAD")) ? false : true;
    }

    public final boolean d(String str) {
        j.d(str, "method");
        return j.a((Object) str, (Object) "PROPFIND");
    }

    public final boolean e(String str) {
        j.d(str, "method");
        return !j.a((Object) str, (Object) "PROPFIND");
    }
}

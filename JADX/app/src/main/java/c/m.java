package c;

import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public final class m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Response f3547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f3548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResponseBody f3549c;

    public static <T> m<T> a(T t, Response response) {
        p.a(response, "rawResponse == null");
        if (!response.a()) {
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        return new m<>(response, t, null);
    }

    public static <T> m<T> a(int i, ResponseBody responseBody) {
        if (i < 400) {
            throw new IllegalArgumentException("code < 400: " + i);
        }
        return a(responseBody, new Response.a().a(i).a("Response.error()").a(Protocol.HTTP_1_1).a(new Request.a().a("http://localhost/").a()).b());
    }

    public static <T> m<T> a(ResponseBody responseBody, Response response) {
        p.a(responseBody, "body == null");
        p.a(response, "rawResponse == null");
        if (response.a()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new m<>(response, null, responseBody);
    }

    private m(Response response, T t, ResponseBody responseBody) {
        this.f3547a = response;
        this.f3548b = t;
        this.f3549c = responseBody;
    }

    public int a() {
        return this.f3547a.getCode();
    }

    public String b() {
        return this.f3547a.getMessage();
    }

    public Headers c() {
        return this.f3547a.getG();
    }

    public boolean d() {
        return this.f3547a.a();
    }

    public T e() {
        return this.f3548b;
    }

    public ResponseBody f() {
        return this.f3549c;
    }

    public String toString() {
        return this.f3547a.toString();
    }
}

package c;

import c.c.w;
import c.e;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
final class a extends e.a {
    a() {
    }

    @Override // c.e.a
    public c.e<ResponseBody, ?> a(Type type, Annotation[] annotationArr, n nVar) {
        if (type == ResponseBody.class) {
            if (p.a(annotationArr, (Class<? extends Annotation>) w.class)) {
                return c.f3454a;
            }
            return C0083a.f3452a;
        }
        if (type == Void.class) {
            return e.f3456a;
        }
        return null;
    }

    @Override // c.e.a
    public c.e<?, RequestBody> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, n nVar) {
        if (RequestBody.class.isAssignableFrom(p.a(type))) {
            return b.f3453a;
        }
        return null;
    }

    static final class e implements c.e<ResponseBody, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f3456a = new e();

        e() {
        }

        @Override // c.e
        public Void a(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    static final class b implements c.e<RequestBody, RequestBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f3453a = new b();

        @Override // c.e
        public RequestBody a(RequestBody requestBody) {
            return requestBody;
        }

        b() {
        }
    }

    static final class c implements c.e<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f3454a = new c();

        @Override // c.e
        public ResponseBody a(ResponseBody responseBody) {
            return responseBody;
        }

        c() {
        }
    }

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    static final class C0083a implements c.e<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0083a f3452a = new C0083a();

        C0083a() {
        }

        @Override // c.e
        public ResponseBody a(ResponseBody responseBody) throws IOException {
            try {
                return p.a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    static final class d implements c.e<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f3455a = new d();

        d() {
        }

        @Override // c.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String a(Object obj) {
            return obj.toString();
        }
    }
}

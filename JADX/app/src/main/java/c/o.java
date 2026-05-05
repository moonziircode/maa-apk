package c;

import c.c.q;
import c.c.r;
import c.c.s;
import c.c.t;
import c.c.u;
import c.c.v;
import c.c.x;
import c.j;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
final class o<R, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Pattern f3561a = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Pattern f3562b = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Call.a f3563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c<R, T> f3564d;
    private final HttpUrl e;
    private final e<ResponseBody, R> f;
    private final String g;
    private final String h;
    private final Headers i;
    private final MediaType j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final j<?>[] n;

    o(a<R, T> aVar) {
        this.f3563c = aVar.f3565a.a();
        this.f3564d = aVar.w;
        this.e = aVar.f3565a.b();
        this.f = aVar.v;
        this.g = aVar.m;
        this.h = aVar.q;
        this.i = aVar.r;
        this.j = aVar.s;
        this.k = aVar.n;
        this.l = aVar.o;
        this.m = aVar.p;
        this.n = aVar.u;
    }

    Call a(Object... objArr) throws IOException {
        l lVar = new l(this.g, this.e, this.h, this.i, this.j, this.k, this.l, this.m);
        j<?>[] jVarArr = this.n;
        int length = objArr != null ? objArr.length : 0;
        if (length != jVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + jVarArr.length + ")");
        }
        for (int i = 0; i < length; i++) {
            jVarArr[i].a(lVar, objArr[i]);
        }
        return this.f3563c.a(lVar.a());
    }

    T a(b<R> bVar) {
        return this.f3564d.b(bVar);
    }

    R a(ResponseBody responseBody) throws IOException {
        return this.f.a(responseBody);
    }

    static final class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n f3565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f3566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Annotation[] f3567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Annotation[][] f3568d;
        final Type[] e;
        Type f;
        boolean g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        String m;
        boolean n;
        boolean o;
        boolean p;
        String q;
        Headers r;
        MediaType s;
        Set<String> t;
        j<?>[] u;
        e<ResponseBody, T> v;
        c<T, R> w;

        a(n nVar, Method method) {
            this.f3565a = nVar;
            this.f3566b = method;
            this.f3567c = method.getAnnotations();
            this.e = method.getGenericParameterTypes();
            this.f3568d = method.getParameterAnnotations();
        }

        public o a() {
            c<T, R> cVarB = b();
            this.w = cVarB;
            Type typeA = cVarB.getF4425a();
            this.f = typeA;
            if (typeA == m.class || typeA == Response.class) {
                throw a("'" + p.a(this.f).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
            }
            this.v = c();
            for (Annotation annotation : this.f3567c) {
                a(annotation);
            }
            if (this.m == null) {
                throw a("HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.n) {
                if (this.p) {
                    throw a("Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.o) {
                    throw a("FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f3568d.length;
            this.u = new j[length];
            for (int i = 0; i < length; i++) {
                Type type = this.e[i];
                if (p.d(type)) {
                    throw a(i, "Parameter type must not include a type variable or wildcard: %s", type);
                }
                Annotation[] annotationArr = this.f3568d[i];
                if (annotationArr == null) {
                    throw a(i, "No Retrofit annotation found.", new Object[0]);
                }
                this.u[i] = a(i, type, annotationArr);
            }
            if (this.q == null && !this.l) {
                throw a("Missing either @%s URL or @Url parameter.", this.m);
            }
            boolean z = this.o;
            if (!z && !this.p && !this.n && this.i) {
                throw a("Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z && !this.g) {
                throw a("Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (this.p && !this.h) {
                throw a("Multipart method must contain at least one @Part.", new Object[0]);
            }
            return new o(this);
        }

        private c<T, R> b() {
            Type genericReturnType = this.f3566b.getGenericReturnType();
            if (p.d(genericReturnType)) {
                throw a("Method return type must not include a type variable or wildcard: %s", genericReturnType);
            }
            if (genericReturnType == Void.TYPE) {
                throw a("Service methods cannot return void.", new Object[0]);
            }
            try {
                return (c<T, R>) this.f3565a.a(genericReturnType, this.f3566b.getAnnotations());
            } catch (RuntimeException e) {
                throw a(e, "Unable to create call adapter for %s", genericReturnType);
            }
        }

        private void a(Annotation annotation) {
            if (annotation instanceof c.c.b) {
                a("DELETE", ((c.c.b) annotation).a(), false);
                return;
            }
            if (annotation instanceof c.c.f) {
                a("GET", ((c.c.f) annotation).a(), false);
                return;
            }
            if (annotation instanceof c.c.g) {
                a("HEAD", ((c.c.g) annotation).a(), false);
                if (!Void.class.equals(this.f)) {
                    throw a("HEAD method must use Void as response type.", new Object[0]);
                }
                return;
            }
            if (annotation instanceof c.c.n) {
                a("PATCH", ((c.c.n) annotation).a(), true);
                return;
            }
            if (annotation instanceof c.c.o) {
                a("POST", ((c.c.o) annotation).a(), true);
                return;
            }
            if (annotation instanceof c.c.p) {
                a("PUT", ((c.c.p) annotation).a(), true);
                return;
            }
            if (annotation instanceof c.c.m) {
                a("OPTIONS", ((c.c.m) annotation).a(), false);
                return;
            }
            if (annotation instanceof c.c.h) {
                c.c.h hVar = (c.c.h) annotation;
                a(hVar.a(), hVar.b(), hVar.c());
                return;
            }
            if (annotation instanceof c.c.k) {
                String[] strArrA = ((c.c.k) annotation).a();
                if (strArrA.length == 0) {
                    throw a("@Headers annotation is empty.", new Object[0]);
                }
                this.r = a(strArrA);
                return;
            }
            if (annotation instanceof c.c.l) {
                if (this.o) {
                    throw a("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.p = true;
            } else if (annotation instanceof c.c.e) {
                if (this.p) {
                    throw a("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.o = true;
            }
        }

        private void a(String str, String str2, boolean z) {
            String str3 = this.m;
            if (str3 != null) {
                throw a("Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.m = str;
            this.n = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (o.f3561a.matcher(strSubstring).find()) {
                    throw a("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.q = str2;
            this.t = o.a(str2);
        }

        private Headers a(String[] strArr) {
            Headers.a aVar = new Headers.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw a("@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    MediaType mediaTypeB = MediaType.b(strTrim);
                    if (mediaTypeB == null) {
                        throw a("Malformed content type: %s", strTrim);
                    }
                    this.s = mediaTypeB;
                } else {
                    aVar.a(strSubstring, strTrim);
                }
            }
            return aVar.b();
        }

        private j<?> a(int i, Type type, Annotation[] annotationArr) {
            j<?> jVar = null;
            for (Annotation annotation : annotationArr) {
                j<?> jVarA = a(i, type, annotationArr, annotation);
                if (jVarA != null) {
                    if (jVar != null) {
                        throw a(i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                    }
                    jVar = jVarA;
                }
            }
            if (jVar != null) {
                return jVar;
            }
            throw a(i, "No Retrofit annotation found.", new Object[0]);
        }

        private j<?> a(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof x) {
                if (this.l) {
                    throw a(i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.j) {
                    throw a(i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.k) {
                    throw a(i, "A @Url parameter must not come after a @Query", new Object[0]);
                }
                if (this.q != null) {
                    throw a(i, "@Url cannot be used with @%s URL", this.m);
                }
                this.l = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new j.m();
                }
                throw a(i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof s) {
                if (this.k) {
                    throw a(i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.l) {
                    throw a(i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.q == null) {
                    throw a(i, "@Path can only be used with relative url on @%s", this.m);
                }
                this.j = true;
                s sVar = (s) annotation;
                String strA = sVar.a();
                a(i, strA);
                return new j.h(strA, this.f3565a.c(type, annotationArr), sVar.b());
            }
            if (annotation instanceof t) {
                t tVar = (t) annotation;
                String strA2 = tVar.a();
                boolean zB = tVar.b();
                Class<?> clsA = p.a(type);
                this.k = true;
                if (Iterable.class.isAssignableFrom(clsA)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw a(i, clsA.getSimpleName() + " must include generic type (e.g., " + clsA.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new j.i(strA2, this.f3565a.c(p.a(0, (ParameterizedType) type), annotationArr), zB).a();
                }
                if (clsA.isArray()) {
                    return new j.i(strA2, this.f3565a.c(o.a(clsA.getComponentType()), annotationArr), zB).b();
                }
                return new j.i(strA2, this.f3565a.c(type, annotationArr), zB);
            }
            if (annotation instanceof v) {
                boolean zA = ((v) annotation).a();
                Class<?> clsA2 = p.a(type);
                this.k = true;
                if (Iterable.class.isAssignableFrom(clsA2)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw a(i, clsA2.getSimpleName() + " must include generic type (e.g., " + clsA2.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new j.k(this.f3565a.c(p.a(0, (ParameterizedType) type), annotationArr), zA).a();
                }
                if (clsA2.isArray()) {
                    return new j.k(this.f3565a.c(o.a(clsA2.getComponentType()), annotationArr), zA).b();
                }
                return new j.k(this.f3565a.c(type, annotationArr), zA);
            }
            if (annotation instanceof u) {
                Class<?> clsA3 = p.a(type);
                if (!Map.class.isAssignableFrom(clsA3)) {
                    throw a(i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeB = p.b(type, clsA3, Map.class);
                if (!(typeB instanceof ParameterizedType)) {
                    throw a(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeB;
                Type typeA = p.a(0, parameterizedType);
                if (String.class != typeA) {
                    throw a(i, "@QueryMap keys must be of type String: " + typeA, new Object[0]);
                }
                return new j.C0086j(this.f3565a.c(p.a(1, parameterizedType), annotationArr), ((u) annotation).a());
            }
            if (annotation instanceof c.c.i) {
                String strA3 = ((c.c.i) annotation).a();
                Class<?> clsA4 = p.a(type);
                if (Iterable.class.isAssignableFrom(clsA4)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw a(i, clsA4.getSimpleName() + " must include generic type (e.g., " + clsA4.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new j.d(strA3, this.f3565a.c(p.a(0, (ParameterizedType) type), annotationArr)).a();
                }
                if (clsA4.isArray()) {
                    return new j.d(strA3, this.f3565a.c(o.a(clsA4.getComponentType()), annotationArr)).b();
                }
                return new j.d(strA3, this.f3565a.c(type, annotationArr));
            }
            if (annotation instanceof c.c.j) {
                Class<?> clsA5 = p.a(type);
                if (!Map.class.isAssignableFrom(clsA5)) {
                    throw a(i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeB2 = p.b(type, clsA5, Map.class);
                if (!(typeB2 instanceof ParameterizedType)) {
                    throw a(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeB2;
                Type typeA2 = p.a(0, parameterizedType2);
                if (String.class != typeA2) {
                    throw a(i, "@HeaderMap keys must be of type String: " + typeA2, new Object[0]);
                }
                return new j.e(this.f3565a.c(p.a(1, parameterizedType2), annotationArr));
            }
            if (annotation instanceof c.c.c) {
                if (!this.o) {
                    throw a(i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                c.c.c cVar = (c.c.c) annotation;
                String strA4 = cVar.a();
                boolean zB2 = cVar.b();
                this.g = true;
                Class<?> clsA6 = p.a(type);
                if (Iterable.class.isAssignableFrom(clsA6)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw a(i, clsA6.getSimpleName() + " must include generic type (e.g., " + clsA6.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new j.b(strA4, this.f3565a.c(p.a(0, (ParameterizedType) type), annotationArr), zB2).a();
                }
                if (clsA6.isArray()) {
                    return new j.b(strA4, this.f3565a.c(o.a(clsA6.getComponentType()), annotationArr), zB2).b();
                }
                return new j.b(strA4, this.f3565a.c(type, annotationArr), zB2);
            }
            if (annotation instanceof c.c.d) {
                if (!this.o) {
                    throw a(i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsA7 = p.a(type);
                if (!Map.class.isAssignableFrom(clsA7)) {
                    throw a(i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeB3 = p.b(type, clsA7, Map.class);
                if (!(typeB3 instanceof ParameterizedType)) {
                    throw a(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeB3;
                Type typeA3 = p.a(0, parameterizedType3);
                if (String.class != typeA3) {
                    throw a(i, "@FieldMap keys must be of type String: " + typeA3, new Object[0]);
                }
                e<T, String> eVarC = this.f3565a.c(p.a(1, parameterizedType3), annotationArr);
                this.g = true;
                return new j.c(eVarC, ((c.c.d) annotation).a());
            }
            if (annotation instanceof q) {
                if (!this.p) {
                    throw a(i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                q qVar = (q) annotation;
                this.h = true;
                String strA5 = qVar.a();
                Class<?> clsA8 = p.a(type);
                if (strA5.isEmpty()) {
                    if (Iterable.class.isAssignableFrom(clsA8)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw a(i, clsA8.getSimpleName() + " must include generic type (e.g., " + clsA8.getSimpleName() + "<String>)", new Object[0]);
                        }
                        if (!MultipartBody.c.class.isAssignableFrom(p.a(p.a(0, (ParameterizedType) type)))) {
                            throw a(i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        return j.l.f3538a.a();
                    }
                    if (clsA8.isArray()) {
                        if (!MultipartBody.c.class.isAssignableFrom(clsA8.getComponentType())) {
                            throw a(i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        return j.l.f3538a.b();
                    }
                    if (MultipartBody.c.class.isAssignableFrom(clsA8)) {
                        return j.l.f3538a;
                    }
                    throw a(i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                Headers headersA = Headers.a("Content-Disposition", "form-data; name=\"" + strA5 + "\"", "Content-Transfer-Encoding", qVar.b());
                if (Iterable.class.isAssignableFrom(clsA8)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw a(i, clsA8.getSimpleName() + " must include generic type (e.g., " + clsA8.getSimpleName() + "<String>)", new Object[0]);
                    }
                    Type typeA4 = p.a(0, (ParameterizedType) type);
                    if (MultipartBody.c.class.isAssignableFrom(p.a(typeA4))) {
                        throw a(i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new j.f(headersA, this.f3565a.a(typeA4, annotationArr, this.f3567c)).a();
                }
                if (clsA8.isArray()) {
                    Class<?> clsA9 = o.a(clsA8.getComponentType());
                    if (MultipartBody.c.class.isAssignableFrom(clsA9)) {
                        throw a(i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new j.f(headersA, this.f3565a.a(clsA9, annotationArr, this.f3567c)).b();
                }
                if (MultipartBody.c.class.isAssignableFrom(clsA8)) {
                    throw a(i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new j.f(headersA, this.f3565a.a(type, annotationArr, this.f3567c));
            }
            if (annotation instanceof r) {
                if (!this.p) {
                    throw a(i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.h = true;
                Class<?> clsA10 = p.a(type);
                if (!Map.class.isAssignableFrom(clsA10)) {
                    throw a(i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeB4 = p.b(type, clsA10, Map.class);
                if (!(typeB4 instanceof ParameterizedType)) {
                    throw a(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeB4;
                Type typeA5 = p.a(0, parameterizedType4);
                if (String.class != typeA5) {
                    throw a(i, "@PartMap keys must be of type String: " + typeA5, new Object[0]);
                }
                Type typeA6 = p.a(1, parameterizedType4);
                if (MultipartBody.c.class.isAssignableFrom(p.a(typeA6))) {
                    throw a(i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                }
                return new j.g(this.f3565a.a(typeA6, annotationArr, this.f3567c), ((r) annotation).a());
            }
            if (!(annotation instanceof c.c.a)) {
                return null;
            }
            if (this.o || this.p) {
                throw a(i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            }
            if (this.i) {
                throw a(i, "Multiple @Body method annotations found.", new Object[0]);
            }
            try {
                e<T, RequestBody> eVarA = this.f3565a.a(type, annotationArr, this.f3567c);
                this.i = true;
                return new j.a(eVarA);
            } catch (RuntimeException e) {
                throw a(e, i, "Unable to create @Body converter for %s", type);
            }
        }

        private void a(int i, String str) {
            if (!o.f3562b.matcher(str).matches()) {
                throw a(i, "@Path parameter name must match %s. Found: %s", o.f3561a.pattern(), str);
            }
            if (!this.t.contains(str)) {
                throw a(i, "URL \"%s\" does not contain \"{%s}\".", this.q, str);
            }
        }

        private e<ResponseBody, T> c() {
            try {
                return this.f3565a.b(this.f, this.f3566b.getAnnotations());
            } catch (RuntimeException e) {
                throw a(e, "Unable to create converter for %s", this.f);
            }
        }

        private RuntimeException a(String str, Object... objArr) {
            return a((Throwable) null, str, objArr);
        }

        private RuntimeException a(Throwable th, String str, Object... objArr) {
            return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + this.f3566b.getDeclaringClass().getSimpleName() + "." + this.f3566b.getName(), th);
        }

        private RuntimeException a(Throwable th, int i, String str, Object... objArr) {
            return a(th, str + " (parameter #" + (i + 1) + ")", objArr);
        }

        private RuntimeException a(int i, String str, Object... objArr) {
            return a(str + " (parameter #" + (i + 1) + ")", objArr);
        }
    }

    static Set<String> a(String str) {
        Matcher matcher = f3561a.matcher(str);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        return linkedHashSet;
    }

    static Class<?> a(Class<?> cls) {
        return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
    }
}

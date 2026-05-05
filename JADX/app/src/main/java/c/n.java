package c;

import c.a;
import c.c;
import c.e;
import c.o;
import com.karumi.dexter.BuildConfig;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Call.a f3550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HttpUrl f3551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<e.a> f3552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<c.a> f3553d;
    final Executor e;
    final boolean f;
    private final Map<Method, o<?, ?>> g = new ConcurrentHashMap();

    n(Call.a aVar, HttpUrl httpUrl, List<e.a> list, List<c.a> list2, Executor executor, boolean z) {
        this.f3550a = aVar;
        this.f3551b = httpUrl;
        this.f3552c = list;
        this.f3553d = list2;
        this.e = executor;
        this.f = z;
    }

    public <T> T a(final Class<T> cls) {
        p.a((Class) cls);
        if (this.f) {
            b(cls);
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: c.n.1

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final k f3556c = k.a();

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (this.f3556c.a(method)) {
                    return this.f3556c.a(method, cls, obj, objArr);
                }
                o<?, ?> oVarA = n.this.a(method);
                return oVarA.a(new i(oVarA, objArr));
            }
        });
    }

    private void b(Class<?> cls) {
        k kVarA = k.a();
        for (Method method : cls.getDeclaredMethods()) {
            if (!kVarA.a(method)) {
                a(method);
            }
        }
    }

    o<?, ?> a(Method method) {
        o oVarA;
        o<?, ?> oVar = this.g.get(method);
        if (oVar != null) {
            return oVar;
        }
        synchronized (this.g) {
            oVarA = this.g.get(method);
            if (oVarA == null) {
                oVarA = new o.a(this, method).a();
                this.g.put(method, oVarA);
            }
        }
        return oVarA;
    }

    public Call.a a() {
        return this.f3550a;
    }

    public HttpUrl b() {
        return this.f3551b;
    }

    public c<?, ?> a(Type type, Annotation[] annotationArr) {
        return a((c.a) null, type, annotationArr);
    }

    public c<?, ?> a(c.a aVar, Type type, Annotation[] annotationArr) {
        p.a(type, "returnType == null");
        p.a(annotationArr, "annotations == null");
        int iIndexOf = this.f3553d.indexOf(aVar) + 1;
        int size = this.f3553d.size();
        for (int i = iIndexOf; i < size; i++) {
            c<?, ?> cVarA = this.f3553d.get(i).a(type, annotationArr, this);
            if (cVarA != null) {
                return cVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f3553d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f3553d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f3553d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> e<T, RequestBody> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return a(null, type, annotationArr, annotationArr2);
    }

    public <T> e<T, RequestBody> a(e.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        p.a(type, "type == null");
        p.a(annotationArr, "parameterAnnotations == null");
        p.a(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f3552c.indexOf(aVar) + 1;
        int size = this.f3552c.size();
        for (int i = iIndexOf; i < size; i++) {
            e<T, RequestBody> eVar = (e<T, RequestBody>) this.f3552c.get(i).a(type, annotationArr, annotationArr2, this);
            if (eVar != null) {
                return eVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f3552c.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f3552c.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f3552c.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> e<ResponseBody, T> b(Type type, Annotation[] annotationArr) {
        return a((e.a) null, type, annotationArr);
    }

    public <T> e<ResponseBody, T> a(e.a aVar, Type type, Annotation[] annotationArr) {
        p.a(type, "type == null");
        p.a(annotationArr, "annotations == null");
        int iIndexOf = this.f3552c.indexOf(aVar) + 1;
        int size = this.f3552c.size();
        for (int i = iIndexOf; i < size; i++) {
            e<ResponseBody, T> eVar = (e<ResponseBody, T>) this.f3552c.get(i).a(type, annotationArr, this);
            if (eVar != null) {
                return eVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f3552c.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f3552c.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f3552c.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> e<T, String> c(Type type, Annotation[] annotationArr) {
        p.a(type, "type == null");
        p.a(annotationArr, "annotations == null");
        int size = this.f3552c.size();
        for (int i = 0; i < size; i++) {
            e<T, String> eVar = (e<T, String>) this.f3552c.get(i).b(type, annotationArr, this);
            if (eVar != null) {
                return eVar;
            }
        }
        return a.d.f3455a;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f3557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Call.a f3558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HttpUrl f3559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<e.a> f3560d;
        private final List<c.a> e;
        private Executor f;
        private boolean g;

        a(k kVar) {
            this.f3560d = new ArrayList();
            this.e = new ArrayList();
            this.f3557a = kVar;
        }

        public a() {
            this(k.a());
        }

        public a a(OkHttpClient okHttpClient) {
            return a((Call.a) p.a(okHttpClient, "client == null"));
        }

        public a a(Call.a aVar) {
            this.f3558b = (Call.a) p.a(aVar, "factory == null");
            return this;
        }

        public a a(String str) {
            p.a(str, "baseUrl == null");
            HttpUrl httpUrlC = HttpUrl.c(str);
            if (httpUrlC == null) {
                throw new IllegalArgumentException("Illegal URL: " + str);
            }
            return a(httpUrlC);
        }

        public a a(HttpUrl httpUrl) {
            p.a(httpUrl, "baseUrl == null");
            if (!BuildConfig.FLAVOR.equals(httpUrl.p().get(r0.size() - 1))) {
                throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
            }
            this.f3559c = httpUrl;
            return this;
        }

        public a a(e.a aVar) {
            this.f3560d.add((e.a) p.a(aVar, "factory == null"));
            return this;
        }

        public a a(c.a aVar) {
            this.e.add((c.a) p.a(aVar, "factory == null"));
            return this;
        }

        public n a() {
            if (this.f3559c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            Call.a okHttpClient = this.f3558b;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            Call.a aVar = okHttpClient;
            Executor executorB = this.f;
            if (executorB == null) {
                executorB = this.f3557a.b();
            }
            Executor executor = executorB;
            ArrayList arrayList = new ArrayList(this.e);
            arrayList.add(this.f3557a.a(executor));
            ArrayList arrayList2 = new ArrayList(this.f3560d.size() + 1);
            arrayList2.add(new c.a());
            arrayList2.addAll(this.f3560d);
            return new n(aVar, this.f3559c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.g);
        }
    }
}

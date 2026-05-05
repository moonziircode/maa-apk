package c.b.a;

import c.e;
import c.n;
import com.google.gson.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f3478a;

    public static a a() {
        return a(new f());
    }

    public static a a(f fVar) {
        Objects.requireNonNull(fVar, "gson == null");
        return new a(fVar);
    }

    private a(f fVar) {
        this.f3478a = fVar;
    }

    @Override // c.e.a
    public e<ResponseBody, ?> a(Type type, Annotation[] annotationArr, n nVar) {
        return new c(this.f3478a, this.f3478a.a((com.google.gson.b.a) com.google.gson.b.a.a(type)));
    }

    @Override // c.e.a
    public e<?, RequestBody> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, n nVar) {
        return new b(this.f3478a, this.f3478a.a((com.google.gson.b.a) com.google.gson.b.a.a(type)));
    }
}

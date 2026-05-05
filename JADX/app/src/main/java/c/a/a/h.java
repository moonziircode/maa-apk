package c.a.a;

import c.c;
import c.m;
import c.n;
import io.b.j;
import io.b.k;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f3476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3477b;

    public static h a() {
        return new h(null, false);
    }

    private h(j jVar, boolean z) {
        this.f3476a = jVar;
        this.f3477b = z;
    }

    @Override // c.c.a
    public c.c<?, ?> a(Type type, Annotation[] annotationArr, n nVar) {
        Type typeB;
        boolean z;
        boolean z2;
        Class<?> clsB = b(type);
        if (clsB == io.b.b.class) {
            return new g(Void.class, this.f3476a, this.f3477b, false, true, false, false, false, true);
        }
        boolean z3 = clsB == io.b.e.class;
        boolean z4 = clsB == k.class;
        boolean z5 = clsB == io.b.f.class;
        if (clsB != io.b.g.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeB2 = b(0, (ParameterizedType) type);
        Class<?> clsB2 = b(typeB2);
        if (clsB2 == m.class) {
            if (!(typeB2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            typeB = b(0, (ParameterizedType) typeB2);
            z = false;
        } else if (clsB2 == e.class) {
            if (!(typeB2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            typeB = b(0, (ParameterizedType) typeB2);
            z = true;
        } else {
            typeB = typeB2;
            z = false;
            z2 = true;
            return new g(typeB, this.f3476a, this.f3477b, z, z2, z3, z4, z5, false);
        }
        z2 = false;
        return new g(typeB, this.f3476a, this.f3477b, z, z2, z3, z4, z5, false);
    }
}

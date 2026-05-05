package c;

import c.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
final class f extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c.a f3485a = new f();

    f() {
    }

    @Override // c.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, n nVar) {
        if (b(type) != b.class) {
            return null;
        }
        final Type typeE = p.e(type);
        return new c<Object, b<?>>() { // from class: c.f.1
            @Override // c.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b<Object> b(b<Object> bVar) {
                return bVar;
            }

            @Override // c.c
            public Type a() {
                return typeE;
            }
        };
    }
}

package c;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public interface c<R, T> {
    Type a();

    T b(b<R> bVar);

    public static abstract class a {
        public abstract c<?, ?> a(Type type, Annotation[] annotationArr, n nVar);

        protected static Type b(int i, ParameterizedType parameterizedType) {
            return p.a(i, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return p.a(type);
        }
    }
}

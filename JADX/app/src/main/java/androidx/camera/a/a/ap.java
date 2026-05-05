package androidx.camera.a.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface ap<T> {

    public interface a<T> {
        void a(T t);

        void a(Throwable th);
    }

    void a(a<T> aVar);

    void a(Executor executor, a<T> aVar);
}

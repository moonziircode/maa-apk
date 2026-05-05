package c;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import c.c;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f3539a = c();

    boolean a(Method method) {
        return false;
    }

    Executor b() {
        return null;
    }

    k() {
    }

    static k a() {
        return f3539a;
    }

    private static k c() {
        try {
            Class.forName("android.os.Build");
            if (Build.VERSION.SDK_INT != 0) {
                return new a();
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            Class.forName("java.util.Optional");
            return new b();
        } catch (ClassNotFoundException unused2) {
            return new k();
        }
    }

    c.a a(Executor executor) {
        if (executor != null) {
            return new g(executor);
        }
        return f.f3485a;
    }

    Object a(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        throw new UnsupportedOperationException();
    }

    static class b extends k {
        b() {
        }

        @Override // c.k
        boolean a(Method method) {
            return method.isDefault();
        }

        @Override // c.k
        Object a(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }
    }

    static class a extends k {
        a() {
        }

        @Override // c.k
        public Executor b() {
            return new ExecutorC0087a();
        }

        @Override // c.k
        c.a a(Executor executor) {
            if (executor == null) {
                throw new AssertionError();
            }
            return new g(executor);
        }

        /* JADX INFO: renamed from: c.k$a$a, reason: collision with other inner class name */
        static class ExecutorC0087a implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Handler f3540a = new Handler(Looper.getMainLooper());

            ExecutorC0087a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f3540a.post(runnable);
            }
        }
    }
}

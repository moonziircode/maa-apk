package androidx.lifecycle;

import androidx.lifecycle.i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static b f2694a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, a> f2695b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f2696c = new HashMap();

    b() {
    }

    boolean a(Class<?> cls) {
        Boolean bool = this.f2696c.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrC = c(cls);
        for (Method method : methodArrC) {
            if (((y) method.getAnnotation(y.class)) != null) {
                a(cls, methodArrC);
                return true;
            }
        }
        this.f2696c.put(cls, false);
        return false;
    }

    private Method[] c(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    a b(Class<?> cls) {
        a aVar = this.f2695b.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    private void a(Map<C0067b, i.a> map, C0067b c0067b, i.a aVar, Class<?> cls) {
        i.a aVar2 = map.get(c0067b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0067b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0067b.f2700b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i;
        a aVarB;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarB = b(superclass)) != null) {
            map.putAll(aVarB.f2698b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0067b, i.a> entry : b(cls2).f2698b.entrySet()) {
                a(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = c(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            y yVar = (y) method.getAnnotation(y.class);
            if (yVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(p.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                i.a aVarA = yVar.a();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(i.a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarA != i.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                a(map, new C0067b(i, method), aVarA, cls);
                z = true;
            }
        }
        a aVar = new a(map);
        this.f2695b.put(cls, aVar);
        this.f2696c.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<i.a, List<C0067b>> f2697a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<C0067b, i.a> f2698b;

        a(Map<C0067b, i.a> map) {
            this.f2698b = map;
            for (Map.Entry<C0067b, i.a> entry : map.entrySet()) {
                i.a value = entry.getValue();
                List<C0067b> arrayList = this.f2697a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f2697a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        void a(p pVar, i.a aVar, Object obj) {
            a(this.f2697a.get(aVar), pVar, aVar, obj);
            a(this.f2697a.get(i.a.ON_ANY), pVar, aVar, obj);
        }

        private static void a(List<C0067b> list, p pVar, i.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(pVar, aVar, obj);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    static final class C0067b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f2699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f2700b;

        C0067b(int i, Method method) {
            this.f2699a = i;
            this.f2700b = method;
            method.setAccessible(true);
        }

        void a(p pVar, i.a aVar, Object obj) {
            try {
                int i = this.f2699a;
                if (i == 0) {
                    this.f2700b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f2700b.invoke(obj, pVar);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.f2700b.invoke(obj, pVar, aVar);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0067b)) {
                return false;
            }
            C0067b c0067b = (C0067b) obj;
            return this.f2699a == c0067b.f2699a && this.f2700b.getName().equals(c0067b.f2700b.getName());
        }

        public int hashCode() {
            return (this.f2699a * 31) + this.f2700b.getName().hashCode();
        }
    }
}

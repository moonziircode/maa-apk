package rx.a;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends RuntimeException {
    public static Throwable a(Throwable th, Object obj) {
        if (th == null) {
            th = new NullPointerException();
        }
        Throwable thB = b.b(th);
        if ((thB instanceof a) && ((a) thB).a() == obj) {
            return th;
        }
        b.a(th, new a(obj));
        return th;
    }

    public static class a extends RuntimeException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f18320a;

        /* JADX INFO: renamed from: rx.a.g$a$a, reason: collision with other inner class name */
        static final class C0283a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Set<Class<?>> f18321a = a();

            private static Set<Class<?>> a() {
                HashSet hashSet = new HashSet();
                hashSet.add(Boolean.class);
                hashSet.add(Character.class);
                hashSet.add(Byte.class);
                hashSet.add(Short.class);
                hashSet.add(Integer.class);
                hashSet.add(Long.class);
                hashSet.add(Float.class);
                hashSet.add(Double.class);
                return hashSet;
            }
        }

        public a(Object obj) {
            super("OnError while emitting onNext value: " + a(obj));
            if (!(obj instanceof Serializable)) {
                try {
                    obj = String.valueOf(obj);
                } catch (Throwable th) {
                    obj = th.getMessage();
                }
            }
            this.f18320a = obj;
        }

        public Object a() {
            return this.f18320a;
        }

        static String a(Object obj) {
            if (obj == null) {
                return "null";
            }
            if (C0283a.f18321a.contains(obj.getClass())) {
                return obj.toString();
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            if (obj instanceof Enum) {
                return ((Enum) obj).name();
            }
            String strA = rx.e.f.a().b().a(obj);
            if (strA != null) {
                return strA;
            }
            return obj.getClass().getName() + ".class";
        }
    }
}

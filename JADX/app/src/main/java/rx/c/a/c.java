package rx.c.a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f18335a = new Serializable() { // from class: rx.c.a.c.1
        public String toString() {
            return "Notification=>Completed";
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f18336b = new Serializable() { // from class: rx.c.a.c.2
        public String toString() {
            return "Notification=>NULL";
        }
    };

    static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f18337a;

        public a(Throwable th) {
            this.f18337a = th;
        }

        public String toString() {
            return "Notification=>Error:" + this.f18337a;
        }
    }

    public static <T> Object a(T t) {
        return t == null ? f18336b : t;
    }

    public static Object a() {
        return f18335a;
    }

    public static Object a(Throwable th) {
        return new a(th);
    }

    public static <T> boolean a(rx.e<? super T> eVar, Object obj) {
        if (obj == f18335a) {
            eVar.ah_();
            return true;
        }
        if (obj == f18336b) {
            eVar.b(null);
            return false;
        }
        if (obj != null) {
            if (obj.getClass() == a.class) {
                eVar.a(((a) obj).f18337a);
                return true;
            }
            eVar.b(obj);
            return false;
        }
        throw new IllegalArgumentException("The lite notification can not be null");
    }
}

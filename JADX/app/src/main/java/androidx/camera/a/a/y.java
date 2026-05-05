package androidx.camera.a.a;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface y {

    public interface b {
        boolean onOptionMatched(a<?> aVar);
    }

    public enum c {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    <ValueT> ValueT a(a<ValueT> aVar, c cVar);

    <ValueT> ValueT a(a<ValueT> aVar, ValueT valuet);

    void a(String str, b bVar);

    boolean a(a<?> aVar);

    <ValueT> ValueT b(a<ValueT> aVar);

    c c(a<?> aVar);

    Set<a<?>> c();

    Set<c> d(a<?> aVar);

    public static abstract class a<T> {
        public abstract String a();

        public abstract Class<T> b();

        public abstract Object c();

        a() {
        }

        public static <T> a<T> a(String str, Class<?> cls) {
            return a(str, cls, null);
        }

        public static <T> a<T> a(String str, Class<?> cls, Object obj) {
            return new androidx.camera.a.a.b(str, cls, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.a.a.y$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean a(c cVar, c cVar2) {
            if (cVar == c.ALWAYS_OVERRIDE && cVar2 == c.ALWAYS_OVERRIDE) {
                return true;
            }
            return cVar == c.REQUIRED && cVar2 == c.REQUIRED;
        }

        public static y a(y yVar, y yVar2) {
            an anVarA;
            if (yVar == null && yVar2 == null) {
                return aq.b();
            }
            if (yVar2 != null) {
                anVarA = an.a(yVar2);
            } else {
                anVarA = an.a();
            }
            if (yVar != null) {
                for (a<?> aVar : yVar.c()) {
                    anVarA.a(aVar, yVar.c(aVar), yVar.b(aVar));
                }
            }
            return aq.b(anVarA);
        }
    }
}

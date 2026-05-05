package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ai f2689b;

    public interface b {
        <T extends ae> T a(Class<T> cls);
    }

    static class e {
        void a(ae aeVar) {
        }

        e() {
        }
    }

    static abstract class c extends e implements b {
        public abstract <T extends ae> T a(String str, Class<T> cls);

        c() {
        }

        public <T extends ae> T a(Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ah(aj ajVar) {
        b bVarA;
        ai viewModelStore = ajVar.getViewModelStore();
        if (ajVar instanceof h) {
            bVarA = ((h) ajVar).getDefaultViewModelProviderFactory();
        } else {
            bVarA = d.a();
        }
        this(viewModelStore, bVarA);
    }

    public ah(ai aiVar, b bVar) {
        this.f2688a = bVar;
        this.f2689b = aiVar;
    }

    public <T extends ae> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) a("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <T extends ae> T a(String str, Class<T> cls) {
        T t;
        T t2 = (T) this.f2689b.a(str);
        if (cls.isInstance(t2)) {
            Object obj = this.f2688a;
            if (obj instanceof e) {
                ((e) obj).a(t2);
            }
            return t2;
        }
        b bVar = this.f2688a;
        if (bVar instanceof c) {
            t = (T) ((c) bVar).a(str, cls);
        } else {
            t = (T) bVar.a(cls);
        }
        this.f2689b.a(str, t);
        return t;
    }

    public static class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static d f2692a;

        static d a() {
            if (f2692a == null) {
                f2692a = new d();
            }
            return f2692a;
        }

        @Override // androidx.lifecycle.ah.b
        public <T extends ae> T a(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    public static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f2690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Application f2691b;

        public static a a(Application application) {
            if (f2690a == null) {
                f2690a = new a(application);
            }
            return f2690a;
        }

        public a(Application application) {
            this.f2691b = application;
        }

        @Override // androidx.lifecycle.ah.d, androidx.lifecycle.ah.b
        public <T extends ae> T a(Class<T> cls) {
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                try {
                    return cls.getConstructor(Application.class).newInstance(this.f2691b);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e2);
                } catch (NoSuchMethodException e3) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e4);
                }
            }
            return (T) super.a(cls);
        }
    }
}

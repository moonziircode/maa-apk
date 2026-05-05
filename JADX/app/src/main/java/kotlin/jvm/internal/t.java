package kotlin.jvm.internal;

import com.karumi.dexter.BuildConfig;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;

/* JADX INFO: loaded from: classes2.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u f17402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final KClass[] f17403b;

    static {
        u uVar = null;
        try {
            uVar = (u) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (uVar == null) {
            uVar = new u();
        }
        f17402a = uVar;
        f17403b = new KClass[0];
    }

    public static KDeclarationContainer a(Class cls) {
        return f17402a.a(cls, BuildConfig.FLAVOR);
    }

    public static KClass b(Class cls) {
        return f17402a.a(cls);
    }

    public static String a(Lambda lambda) {
        return f17402a.a(lambda);
    }

    public static String a(FunctionBase functionBase) {
        return f17402a.a(functionBase);
    }

    public static KFunction a(i iVar) {
        return f17402a.a(iVar);
    }

    public static KProperty1 a(q qVar) {
        return f17402a.a(qVar);
    }

    public static KMutableProperty1 a(m mVar) {
        return f17402a.a(mVar);
    }
}

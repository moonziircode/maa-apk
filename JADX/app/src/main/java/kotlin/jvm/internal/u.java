package kotlin.jvm.internal;

import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;

/* JADX INFO: loaded from: classes2.dex */
public class u {
    public KFunction a(i iVar) {
        return iVar;
    }

    public KMutableProperty1 a(m mVar) {
        return mVar;
    }

    public KProperty1 a(q qVar) {
        return qVar;
    }

    public KDeclarationContainer a(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    public KClass a(Class cls) {
        return new ClassReference(cls);
    }

    public String a(Lambda lambda) {
        return a((FunctionBase) lambda);
    }

    public String a(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}

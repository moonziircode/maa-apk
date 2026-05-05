package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.e;
import com.karumi.dexter.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;

/* JADX INFO: renamed from: androidx.navigation.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B!\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/navigation/NavArgsLazy;", "Args", "Landroidx/navigation/NavArgs;", "Lkotlin/Lazy;", "navArgsClass", "Lkotlin/reflect/KClass;", "argumentProducer", "Lkotlin/Function0;", "Landroid/os/Bundle;", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)V", "cached", "Landroidx/navigation/NavArgs;", "value", "getValue", "()Landroidx/navigation/NavArgs;", "isInitialized", BuildConfig.FLAVOR, "navigation-common-ktx_release"}, k = 1, mv = {1, 1, 15})
public final class NavArgsLazy<Args extends e> implements Lazy<Args> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Args f2790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClass<Args> f2791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function0<Bundle> f2792c;

    public NavArgsLazy(KClass<Args> kClass, Function0<Bundle> function0) {
        kotlin.jvm.internal.j.c(kClass, "navArgsClass");
        kotlin.jvm.internal.j.c(function0, "argumentProducer");
        this.f2791b = kClass;
        this.f2792c = function0;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Args b() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Args args = this.f2790a;
        if (args != null) {
            return args;
        }
        Bundle bundleA = this.f2792c.a();
        Method method = g.b().get(this.f2791b);
        if (method == null) {
            Class clsA = kotlin.jvm.a.a(this.f2791b);
            Class<Bundle>[] clsArrA = g.a();
            method = clsA.getMethod("fromBundle", (Class[]) Arrays.copyOf(clsArrA, clsArrA.length));
            g.b().put(this.f2791b, method);
            kotlin.jvm.internal.j.a((Object) method, "navArgsClass.java.getMet…hod\n                    }");
        }
        Object objInvoke = method.invoke(null, bundleA);
        if (objInvoke == null) {
            throw new TypeCastException("null cannot be cast to non-null type Args");
        }
        Args args2 = (Args) objInvoke;
        this.f2790a = args2;
        return args2;
    }
}

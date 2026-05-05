package androidx.lifecycle;

import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import com.karumi.dexter.BuildConfig;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;

/* JADX INFO: renamed from: androidx.lifecycle.ag, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0012\u0010\f\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/ViewModelLazy;", "VM", "Landroidx/lifecycle/ViewModel;", "Lkotlin/Lazy;", "viewModelClass", "Lkotlin/reflect/KClass;", "storeProducer", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelStore;", "factoryProducer", "Landroidx/lifecycle/ViewModelProvider$Factory;", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "cached", "Landroidx/lifecycle/ViewModel;", "value", "getValue", "()Landroidx/lifecycle/ViewModel;", "isInitialized", BuildConfig.FLAVOR, "lifecycle-viewmodel-ktx_release"}, k = 1, mv = {1, 4, 1})
public final class ViewModelLazy<VM extends ae> implements Lazy<VM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VM f2684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClass<VM> f2685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function0<ai> f2686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function0<ah.b> f2687d;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(KClass<VM> kClass, Function0<? extends ai> function0, Function0<? extends ah.b> function02) {
        kotlin.jvm.internal.j.d(kClass, "viewModelClass");
        kotlin.jvm.internal.j.d(function0, "storeProducer");
        kotlin.jvm.internal.j.d(function02, "factoryProducer");
        this.f2685b = kClass;
        this.f2686c = function0;
        this.f2687d = function02;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public VM b() {
        VM vm = this.f2684a;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new ah(this.f2686c.a(), this.f2687d.a()).a(kotlin.jvm.a.a(this.f2685b));
        this.f2684a = vm2;
        kotlin.jvm.internal.j.b(vm2, "ViewModelProvider(store,…ed = it\n                }");
        return vm2;
    }
}

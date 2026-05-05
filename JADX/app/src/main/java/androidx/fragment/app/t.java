package androidx.fragment.app;

import android.os.Bundle;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aT\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000628\u0010\u0007\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¨\u0006\u000e"}, d2 = {"setFragmentResultListener", BuildConfig.FLAVOR, "Landroidx/fragment/app/FragmentResultOwner;", "requestKey", BuildConfig.FLAVOR, "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "listener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "resultKey", "Landroid/os/Bundle;", "bundle", "fragment-ktx_release"}, k = 2, mv = {1, 1, 16})
public final class t {
    public static final void a(s sVar, String str, androidx.lifecycle.p pVar, Function2<? super String, ? super Bundle, kotlin.v> function2) {
        kotlin.jvm.internal.j.c(sVar, "$this$setFragmentResultListener");
        kotlin.jvm.internal.j.c(str, "requestKey");
        kotlin.jvm.internal.j.c(pVar, "lifecycleOwner");
        sVar.a(str, pVar, function2 == null ? null : new u(function2));
    }
}

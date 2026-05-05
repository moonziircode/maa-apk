package id.anteraja.maa.utils;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.e;
import com.google.android.material.snackbar.Snackbar;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0004\u001a%\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\u000b\u001a%\u0010\u0006\u001a\u00020\u0007*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\f\u001a\u0012\u0010\r\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\r\u001a\u00020\u000e*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010\u000f\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001\u001a6\u0010\u000f\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u0015\u001a\u001a\u0010\u000f\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0001\u001a8\u0010\u000f\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u0015¨\u0006\u0019"}, d2 = {"checkSelfPermissionCompat", BuildConfig.FLAVOR, "Landroidx/appcompat/app/AppCompatActivity;", "permission", BuildConfig.FLAVOR, "Landroidx/fragment/app/Fragment;", "requestPermissionsCompat", BuildConfig.FLAVOR, "permissionsArray", BuildConfig.FLAVOR, "requestCode", "(Landroidx/appcompat/app/AppCompatActivity;[Ljava/lang/String;I)V", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;I)V", "shouldShowRequestPermissionRationaleCompat", BuildConfig.FLAVOR, "showSnackbar", "Landroid/view/View;", "msgId", "length", "actionMessageId", "action", "Lkotlin/Function1;", "msg", "actionMessage", BuildConfig.FLAVOR, "app_release"}, k = 2, mv = {1, 1, 15})
public final class a {
    public static final int a(e eVar, String str) {
        j.c(eVar, "$this$checkSelfPermissionCompat");
        j.c(str, "permission");
        return androidx.core.content.a.b(eVar.requireActivity(), str);
    }

    public static final boolean b(e eVar, String str) {
        j.c(eVar, "$this$shouldShowRequestPermissionRationaleCompat");
        j.c(str, "permission");
        return androidx.core.app.a.a((Activity) eVar.requireActivity(), str);
    }

    public static final void a(e eVar, String[] strArr, int i) {
        j.c(eVar, "$this$requestPermissionsCompat");
        j.c(strArr, "permissionsArray");
        androidx.core.app.a.a(eVar.requireActivity(), strArr, i);
    }

    public static final void a(View view, String str, int i, CharSequence charSequence, Function1<? super View, v> function1) {
        j.c(view, "$this$showSnackbar");
        j.c(str, "msg");
        j.c(function1, "action");
        Snackbar snackbarA = Snackbar.a(view, str, i);
        j.a((Object) snackbarA, "Snackbar.make(this, msg, length)");
        if (charSequence != null) {
            snackbarA.a(charSequence, new ViewOnClickListenerC0252a(view, function1)).e();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.e.a$a, reason: collision with other inner class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class ViewOnClickListenerC0252a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f16772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f16773b;

        ViewOnClickListenerC0252a(View view, Function1 function1) {
            this.f16772a = view;
            this.f16773b = function1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f16773b.a(this.f16772a);
        }
    }
}

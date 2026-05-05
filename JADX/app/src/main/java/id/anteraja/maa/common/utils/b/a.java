package id.anteraja.maa.common.utils.b;

import android.util.DisplayMetrics;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"getAspectRatio", BuildConfig.FLAVOR, "Landroid/util/DisplayMetrics;", "showToast", BuildConfig.FLAVOR, "Landroid/content/Context;", "message", BuildConfig.FLAVOR, "common_release"}, k = 2, mv = {1, 1, 15})
public final class a {
    public static final int a(DisplayMetrics displayMetrics) {
        j.c(displayMetrics, "$this$getAspectRatio");
        double dMax = ((double) Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)) / ((double) Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return Math.abs(dMax - 1.3333333333333333d) <= Math.abs(dMax - 1.7777777777777777d) ? 0 : 1;
    }
}

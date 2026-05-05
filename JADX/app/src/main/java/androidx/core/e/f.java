package androidx.core.e;

import android.os.Build;
import android.text.TextUtils;
import com.karumi.dexter.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Locale f2031a = new Locale(BuildConfig.FLAVOR, BuildConfig.FLAVOR);

    public static int a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
        if (locale == null || locale.equals(f2031a)) {
            return 0;
        }
        String strA = b.a(locale);
        if (strA == null) {
            return b(locale);
        }
        return (strA.equalsIgnoreCase("Arab") || strA.equalsIgnoreCase("Hebr")) ? 1 : 0;
    }

    private static int b(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return (directionality == 1 || directionality == 2) ? 1 : 0;
    }
}

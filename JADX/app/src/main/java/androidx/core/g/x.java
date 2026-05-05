package androidx.core.g;

import android.os.Build;
import android.view.ViewGroup;
import androidx.core.a;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static boolean a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 21) {
            return viewGroup.isTransitionGroup();
        }
        Boolean bool = (Boolean) viewGroup.getTag(a.c.M);
        return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && v.o(viewGroup) == null) ? false : true;
    }
}

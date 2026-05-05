package androidx.navigation;

import android.view.View;
import androidx.navigation.y;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static j a(View view) {
        j jVarB = b(view);
        if (jVarB != null) {
            return jVarB;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    public static void a(View view, j jVar) {
        view.setTag(y.a.f2873a, jVar);
    }

    private static j b(View view) {
        while (view != null) {
            j jVarC = c(view);
            if (jVarC != null) {
                return jVarC;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private static j c(View view) {
        Object tag = view.getTag(y.a.f2873a);
        if (tag instanceof WeakReference) {
            return (j) ((WeakReference) tag).get();
        }
        if (tag instanceof j) {
            return (j) tag;
        }
        return null;
    }
}

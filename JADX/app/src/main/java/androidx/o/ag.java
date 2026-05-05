package androidx.o;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ag extends af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2887a = true;

    ag() {
    }

    @Override // androidx.o.ai
    public void a(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.a(view, i);
        } else if (f2887a) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f2887a = false;
            }
        }
    }
}

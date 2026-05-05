package androidx.o;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ad extends ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2882a = true;

    @Override // androidx.o.ai
    public void b(View view) {
    }

    @Override // androidx.o.ai
    public void c(View view) {
    }

    ad() {
    }

    @Override // androidx.o.ai
    public void a(View view, float f) {
        if (f2882a) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f2882a = false;
            }
        }
        view.setAlpha(f);
    }

    @Override // androidx.o.ai
    public float a(View view) {
        if (f2882a) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f2882a = false;
            }
        }
        return view.getAlpha();
    }
}

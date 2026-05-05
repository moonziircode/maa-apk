package androidx.o;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class af extends ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2886a = true;

    af() {
    }

    @Override // androidx.o.ai
    public void a(View view, int i, int i2, int i3, int i4) {
        if (f2886a) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f2886a = false;
            }
        }
    }
}

package androidx.o;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ae extends ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2883a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2884b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f2885c = true;

    ae() {
    }

    @Override // androidx.o.ai
    public void a(View view, Matrix matrix) {
        if (f2884b) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f2884b = false;
            }
        }
    }

    @Override // androidx.o.ai
    public void b(View view, Matrix matrix) {
        if (f2885c) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f2885c = false;
            }
        }
    }
}

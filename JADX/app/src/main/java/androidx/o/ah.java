package androidx.o;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ah extends ag {
    ah() {
    }

    @Override // androidx.o.ad, androidx.o.ai
    public void a(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // androidx.o.ad, androidx.o.ai
    public float a(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.o.ag, androidx.o.ai
    public void a(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // androidx.o.af, androidx.o.ai
    public void a(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // androidx.o.ae, androidx.o.ai
    public void a(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.o.ae, androidx.o.ai
    public void b(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}

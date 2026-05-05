package androidx.camera.view;

import android.view.OrientationEventListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1668a;

    public abstract void a(int i);

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        if (i == -1) {
            return;
        }
        int i2 = (i >= 315 || i < 45) ? 0 : i >= 225 ? 1 : i >= 135 ? 2 : 3;
        if (this.f1668a != i2) {
            this.f1668a = i2;
            a(i2);
        }
    }
}

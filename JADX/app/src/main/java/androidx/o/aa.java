package androidx.o;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes.dex */
class aa implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewOverlay f2878a;

    aa(View view) {
        this.f2878a = view.getOverlay();
    }

    @Override // androidx.o.ab
    public void a(Drawable drawable) {
        this.f2878a.add(drawable);
    }

    @Override // androidx.o.ab
    public void b(Drawable drawable) {
        this.f2878a.remove(drawable);
    }
}

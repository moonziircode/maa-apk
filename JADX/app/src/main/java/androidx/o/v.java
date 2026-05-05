package androidx.o;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: loaded from: classes.dex */
class v implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f2981a;

    v(ViewGroup viewGroup) {
        this.f2981a = viewGroup.getOverlay();
    }

    @Override // androidx.o.ab
    public void a(Drawable drawable) {
        this.f2981a.add(drawable);
    }

    @Override // androidx.o.ab
    public void b(Drawable drawable) {
        this.f2981a.remove(drawable);
    }

    @Override // androidx.o.w
    public void a(View view) {
        this.f2981a.add(view);
    }

    @Override // androidx.o.w
    public void b(View view) {
        this.f2981a.remove(view);
    }
}

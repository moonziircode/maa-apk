package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class d extends ViewPager2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayoutManager f3380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewPager2.g f3381b;

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void b(int i) {
    }

    d(LinearLayoutManager linearLayoutManager) {
        this.f3380a = linearLayoutManager;
    }

    ViewPager2.g a() {
        return this.f3381b;
    }

    void a(ViewPager2.g gVar) {
        this.f3381b = gVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i, float f, int i2) {
        if (this.f3381b == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.f3380a.y(); i3++) {
            View viewI = this.f3380a.i(i3);
            if (viewI == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.f3380a.y())));
            }
            this.f3381b.a(viewI, (this.f3380a.d(viewI) - i) + f2);
        }
    }
}

package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class b extends ViewPager2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ViewPager2.e> f3376a;

    b(int i) {
        this.f3376a = new ArrayList(i);
    }

    void a(ViewPager2.e eVar) {
        this.f3376a.add(eVar);
    }

    void b(ViewPager2.e eVar) {
        this.f3376a.remove(eVar);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i, float f, int i2) {
        try {
            Iterator<ViewPager2.e> it = this.f3376a.iterator();
            while (it.hasNext()) {
                it.next().a(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            a(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void b(int i) {
        try {
            Iterator<ViewPager2.e> it = this.f3376a.iterator();
            while (it.hasNext()) {
                it.next().b(i);
            }
        } catch (ConcurrentModificationException e) {
            a(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i) {
        try {
            Iterator<ViewPager2.e> it = this.f3376a.iterator();
            while (it.hasNext()) {
                it.next().a(i);
            }
        } catch (ConcurrentModificationException e) {
            a(e);
        }
    }

    private void a(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}

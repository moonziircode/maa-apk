package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class e extends RecyclerView.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager2.e f3382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewPager2 f3383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView f3384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayoutManager f3385d;
    private int e;
    private int f;
    private a g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    e(ViewPager2 viewPager2) {
        this.f3383b = viewPager2;
        RecyclerView recyclerView = viewPager2.f3353d;
        this.f3384c = recyclerView;
        this.f3385d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.g = new a();
        f();
    }

    private void f() {
        this.e = 0;
        this.f = 0;
        this.g.a();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.m = false;
        this.l = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        boolean z = true;
        if ((this.e != 1 || this.f != 1) && i == 1) {
            a(false);
            return;
        }
        if (h() && i == 2) {
            if (this.k) {
                a(2);
                this.j = true;
                return;
            }
            return;
        }
        if (h() && i == 0) {
            g();
            if (!this.k) {
                if (this.g.f3386a != -1) {
                    a(this.g.f3386a, 0.0f, 0);
                }
            } else if (this.g.f3388c != 0) {
                z = false;
            } else if (this.h != this.g.f3386a) {
                b(this.g.f3386a);
            }
            if (z) {
                a(0);
                f();
            }
        }
        if (this.e == 2 && i == 0 && this.l) {
            g();
            if (this.g.f3388c == 0) {
                if (this.i != this.g.f3386a) {
                    b(this.g.f3386a == -1 ? 0 : this.g.f3386a);
                }
                a(0);
                f();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.k = r4
            r3.g()
            boolean r0 = r3.j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L3f
            r3.j = r2
            if (r6 > 0) goto L22
            if (r6 != 0) goto L20
            if (r5 >= 0) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f3383b
            boolean r6 = r6.b()
            if (r5 != r6) goto L20
            goto L22
        L20:
            r5 = 0
            goto L23
        L22:
            r5 = 1
        L23:
            if (r5 == 0) goto L31
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3388c
            if (r5 == 0) goto L31
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3386a
            int r5 = r5 + r4
            goto L35
        L31:
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3386a
        L35:
            r3.i = r5
            int r6 = r3.h
            if (r6 == r5) goto L4d
            r3.b(r5)
            goto L4d
        L3f:
            int r5 = r3.e
            if (r5 != 0) goto L4d
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3386a
            if (r5 != r1) goto L4a
            r5 = 0
        L4a:
            r3.b(r5)
        L4d:
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3386a
            if (r5 != r1) goto L55
            r5 = 0
            goto L59
        L55:
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3386a
        L59:
            androidx.viewpager2.widget.e$a r6 = r3.g
            float r6 = r6.f3387b
            androidx.viewpager2.widget.e$a r0 = r3.g
            int r0 = r0.f3388c
            r3.a(r5, r6, r0)
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3386a
            int r6 = r3.i
            if (r5 == r6) goto L6e
            if (r6 != r1) goto L7e
        L6e:
            androidx.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.f3388c
            if (r5 != 0) goto L7e
            int r5 = r3.f
            if (r5 == r4) goto L7e
            r3.a(r2)
            r3.f()
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.e.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private void g() {
        int top;
        a aVar = this.g;
        aVar.f3386a = this.f3385d.o();
        if (aVar.f3386a == -1) {
            aVar.a();
            return;
        }
        View viewC = this.f3385d.c(aVar.f3386a);
        if (viewC == null) {
            aVar.a();
            return;
        }
        int iN = this.f3385d.n(viewC);
        int iO = this.f3385d.o(viewC);
        int iL = this.f3385d.l(viewC);
        int iM = this.f3385d.m(viewC);
        ViewGroup.LayoutParams layoutParams = viewC.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iN += marginLayoutParams.leftMargin;
            iO += marginLayoutParams.rightMargin;
            iL += marginLayoutParams.topMargin;
            iM += marginLayoutParams.bottomMargin;
        }
        int height = viewC.getHeight() + iL + iM;
        int width = viewC.getWidth() + iN + iO;
        if (this.f3385d.h() == 0) {
            top = (viewC.getLeft() - iN) - this.f3384c.getPaddingLeft();
            if (this.f3383b.b()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewC.getTop() - iL) - this.f3384c.getPaddingTop();
        }
        aVar.f3388c = -top;
        if (aVar.f3388c < 0) {
            if (new androidx.viewpager2.widget.a(this.f3385d).a()) {
                throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
            }
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f3388c)));
        }
        aVar.f3387b = height == 0 ? 0.0f : aVar.f3388c / height;
    }

    private void a(boolean z) {
        this.m = z;
        this.e = z ? 4 : 1;
        int i = this.i;
        if (i != -1) {
            this.h = i;
            this.i = -1;
        } else if (this.h == -1) {
            this.h = i();
        }
        a(1);
    }

    void a() {
        this.l = true;
    }

    void a(int i, boolean z) {
        this.e = z ? 2 : 3;
        this.m = false;
        boolean z2 = this.i != i;
        this.i = i;
        a(2);
        if (z2) {
            b(i);
        }
    }

    void a(ViewPager2.e eVar) {
        this.f3382a = eVar;
    }

    int b() {
        return this.f;
    }

    boolean c() {
        return this.f == 0;
    }

    boolean d() {
        return this.m;
    }

    private boolean h() {
        int i = this.e;
        return i == 1 || i == 4;
    }

    double e() {
        g();
        return ((double) this.g.f3386a) + ((double) this.g.f3387b);
    }

    private void a(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        ViewPager2.e eVar = this.f3382a;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    private void b(int i) {
        ViewPager2.e eVar = this.f3382a;
        if (eVar != null) {
            eVar.b(i);
        }
    }

    private void a(int i, float f, int i2) {
        ViewPager2.e eVar = this.f3382a;
        if (eVar != null) {
            eVar.a(i, f, i2);
        }
    }

    private int i() {
        return this.f3385d.o();
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f3387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3388c;

        a() {
        }

        void a() {
            this.f3386a = -1;
            this.f3387b = 0.0f;
            this.f3388c = 0;
        }
    }
}

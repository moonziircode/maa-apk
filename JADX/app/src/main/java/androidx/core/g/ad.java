package androidx.core.g;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f2058a = new a().a().h().g().f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f2059b;

    private ad(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f2059b = new i(this, windowInsets);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2059b = new h(this, windowInsets);
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f2059b = new g(this, windowInsets);
        } else if (Build.VERSION.SDK_INT >= 20) {
            this.f2059b = new f(this, windowInsets);
        } else {
            this.f2059b = new e(this);
        }
    }

    public ad(ad adVar) {
        if (adVar != null) {
            e eVar = adVar.f2059b;
            if (Build.VERSION.SDK_INT >= 29 && (eVar instanceof i)) {
                this.f2059b = new i(this, (i) eVar);
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && (eVar instanceof h)) {
                this.f2059b = new h(this, (h) eVar);
                return;
            }
            if (Build.VERSION.SDK_INT >= 21 && (eVar instanceof g)) {
                this.f2059b = new g(this, (g) eVar);
                return;
            } else if (Build.VERSION.SDK_INT >= 20 && (eVar instanceof f)) {
                this.f2059b = new f(this, (f) eVar);
                return;
            } else {
                this.f2059b = new e(this);
                return;
            }
        }
        this.f2059b = new e(this);
    }

    public static ad a(WindowInsets windowInsets) {
        return new ad((WindowInsets) androidx.core.f.f.a(windowInsets));
    }

    public int a() {
        return i().f2121b;
    }

    public int b() {
        return i().f2122c;
    }

    public int c() {
        return i().f2123d;
    }

    public int d() {
        return i().e;
    }

    public boolean e() {
        return this.f2059b.b();
    }

    public ad f() {
        return this.f2059b.c();
    }

    @Deprecated
    public ad a(int i2, int i3, int i4, int i5) {
        return new a(this).a(androidx.core.graphics.b.a(i2, i3, i4, i5)).a();
    }

    public ad g() {
        return this.f2059b.d();
    }

    public ad h() {
        return this.f2059b.f();
    }

    public androidx.core.graphics.b i() {
        return this.f2059b.g();
    }

    public androidx.core.graphics.b j() {
        return this.f2059b.i();
    }

    public ad b(int i2, int i3, int i4, int i5) {
        return this.f2059b.a(i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ad) {
            return androidx.core.f.c.a(this.f2059b, ((ad) obj).f2059b);
        }
        return false;
    }

    public int hashCode() {
        e eVar = this.f2059b;
        if (eVar == null) {
            return 0;
        }
        return eVar.hashCode();
    }

    public WindowInsets k() {
        e eVar = this.f2059b;
        if (eVar instanceof f) {
            return ((f) eVar).f2068b;
        }
        return null;
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ad f2067a;

        boolean a() {
            return false;
        }

        boolean b() {
            return false;
        }

        androidx.core.g.c e() {
            return null;
        }

        e(ad adVar) {
            this.f2067a = adVar;
        }

        ad c() {
            return this.f2067a;
        }

        ad d() {
            return this.f2067a;
        }

        ad f() {
            return this.f2067a;
        }

        androidx.core.graphics.b g() {
            return androidx.core.graphics.b.f2120a;
        }

        androidx.core.graphics.b h() {
            return androidx.core.graphics.b.f2120a;
        }

        androidx.core.graphics.b i() {
            return g();
        }

        ad a(int i, int i2, int i3, int i4) {
            return ad.f2058a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return a() == eVar.a() && b() == eVar.b() && androidx.core.f.c.a(g(), eVar.g()) && androidx.core.f.c.a(h(), eVar.h()) && androidx.core.f.c.a(e(), eVar.e());
        }

        public int hashCode() {
            return androidx.core.f.c.a(Boolean.valueOf(a()), Boolean.valueOf(b()), g(), h(), e());
        }
    }

    private static class f extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsets f2068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.core.graphics.b f2069c;

        f(ad adVar, WindowInsets windowInsets) {
            super(adVar);
            this.f2069c = null;
            this.f2068b = windowInsets;
        }

        f(ad adVar, f fVar) {
            this(adVar, new WindowInsets(fVar.f2068b));
        }

        @Override // androidx.core.g.ad.e
        boolean a() {
            return this.f2068b.isRound();
        }

        @Override // androidx.core.g.ad.e
        final androidx.core.graphics.b g() {
            if (this.f2069c == null) {
                this.f2069c = androidx.core.graphics.b.a(this.f2068b.getSystemWindowInsetLeft(), this.f2068b.getSystemWindowInsetTop(), this.f2068b.getSystemWindowInsetRight(), this.f2068b.getSystemWindowInsetBottom());
            }
            return this.f2069c;
        }

        @Override // androidx.core.g.ad.e
        ad a(int i, int i2, int i3, int i4) {
            a aVar = new a(ad.a(this.f2068b));
            aVar.a(ad.a(g(), i, i2, i3, i4));
            aVar.b(ad.a(h(), i, i2, i3, i4));
            return aVar.a();
        }
    }

    private static class g extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.core.graphics.b f2070c;

        g(ad adVar, WindowInsets windowInsets) {
            super(adVar, windowInsets);
            this.f2070c = null;
        }

        g(ad adVar, g gVar) {
            super(adVar, gVar);
            this.f2070c = null;
        }

        @Override // androidx.core.g.ad.e
        boolean b() {
            return this.f2068b.isConsumed();
        }

        @Override // androidx.core.g.ad.e
        ad d() {
            return ad.a(this.f2068b.consumeStableInsets());
        }

        @Override // androidx.core.g.ad.e
        ad c() {
            return ad.a(this.f2068b.consumeSystemWindowInsets());
        }

        @Override // androidx.core.g.ad.e
        final androidx.core.graphics.b h() {
            if (this.f2070c == null) {
                this.f2070c = androidx.core.graphics.b.a(this.f2068b.getStableInsetLeft(), this.f2068b.getStableInsetTop(), this.f2068b.getStableInsetRight(), this.f2068b.getStableInsetBottom());
            }
            return this.f2070c;
        }
    }

    private static class h extends g {
        h(ad adVar, WindowInsets windowInsets) {
            super(adVar, windowInsets);
        }

        h(ad adVar, h hVar) {
            super(adVar, hVar);
        }

        @Override // androidx.core.g.ad.e
        androidx.core.g.c e() {
            return androidx.core.g.c.a(this.f2068b.getDisplayCutout());
        }

        @Override // androidx.core.g.ad.e
        ad f() {
            return ad.a(this.f2068b.consumeDisplayCutout());
        }

        @Override // androidx.core.g.ad.e
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof h) {
                return Objects.equals(this.f2068b, ((h) obj).f2068b);
            }
            return false;
        }

        @Override // androidx.core.g.ad.e
        public int hashCode() {
            return this.f2068b.hashCode();
        }
    }

    private static class i extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.core.graphics.b f2071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.b f2072d;
        private androidx.core.graphics.b e;

        i(ad adVar, WindowInsets windowInsets) {
            super(adVar, windowInsets);
            this.f2071c = null;
            this.f2072d = null;
            this.e = null;
        }

        i(ad adVar, i iVar) {
            super(adVar, iVar);
            this.f2071c = null;
            this.f2072d = null;
            this.e = null;
        }

        @Override // androidx.core.g.ad.e
        androidx.core.graphics.b i() {
            if (this.f2072d == null) {
                this.f2072d = androidx.core.graphics.b.a(this.f2068b.getMandatorySystemGestureInsets());
            }
            return this.f2072d;
        }

        @Override // androidx.core.g.ad.f, androidx.core.g.ad.e
        ad a(int i, int i2, int i3, int i4) {
            return ad.a(this.f2068b.inset(i, i2, i3, i4));
        }
    }

    static androidx.core.graphics.b a(androidx.core.graphics.b bVar, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, bVar.f2121b - i2);
        int iMax2 = Math.max(0, bVar.f2122c - i3);
        int iMax3 = Math.max(0, bVar.f2123d - i4);
        int iMax4 = Math.max(0, bVar.e - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? bVar : androidx.core.graphics.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f2060a;

        public a() {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f2060a = new d();
            } else if (Build.VERSION.SDK_INT >= 20) {
                this.f2060a = new c();
            } else {
                this.f2060a = new b();
            }
        }

        public a(ad adVar) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f2060a = new d(adVar);
            } else if (Build.VERSION.SDK_INT >= 20) {
                this.f2060a = new c(adVar);
            } else {
                this.f2060a = new b(adVar);
            }
        }

        public a a(androidx.core.graphics.b bVar) {
            this.f2060a.a(bVar);
            return this;
        }

        public a b(androidx.core.graphics.b bVar) {
            this.f2060a.b(bVar);
            return this;
        }

        public ad a() {
            return this.f2060a.a();
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ad f2061a;

        void a(androidx.core.graphics.b bVar) {
        }

        void b(androidx.core.graphics.b bVar) {
        }

        b() {
            this(new ad((ad) null));
        }

        b(ad adVar) {
            this.f2061a = adVar;
        }

        ad a() {
            return this.f2061a;
        }
    }

    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Field f2062a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static boolean f2063b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Constructor<WindowInsets> f2064c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f2065d = false;
        private WindowInsets e;

        c() {
            this.e = b();
        }

        c(ad adVar) {
            this.e = adVar.k();
        }

        @Override // androidx.core.g.ad.b
        void a(androidx.core.graphics.b bVar) {
            WindowInsets windowInsets = this.e;
            if (windowInsets != null) {
                this.e = windowInsets.replaceSystemWindowInsets(bVar.f2121b, bVar.f2122c, bVar.f2123d, bVar.e);
            }
        }

        @Override // androidx.core.g.ad.b
        ad a() {
            return ad.a(this.e);
        }

        private static WindowInsets b() {
            if (!f2063b) {
                try {
                    f2062a = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f2063b = true;
            }
            Field field = f2062a;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
                }
            }
            if (!f2065d) {
                try {
                    f2064c = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f2065d = true;
            }
            Constructor<WindowInsets> constructor = f2064c;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            return null;
        }
    }

    private static class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WindowInsets.Builder f2066a;

        d() {
            this.f2066a = new WindowInsets.Builder();
        }

        d(ad adVar) {
            WindowInsets.Builder builder;
            WindowInsets windowInsetsK = adVar.k();
            if (windowInsetsK != null) {
                builder = new WindowInsets.Builder(windowInsetsK);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f2066a = builder;
        }

        @Override // androidx.core.g.ad.b
        void a(androidx.core.graphics.b bVar) {
            this.f2066a.setSystemWindowInsets(bVar.a());
        }

        @Override // androidx.core.g.ad.b
        void b(androidx.core.graphics.b bVar) {
            this.f2066a.setStableInsets(bVar.a());
        }

        @Override // androidx.core.g.ad.b
        ad a() {
            return ad.a(this.f2066a.build());
        }
    }
}

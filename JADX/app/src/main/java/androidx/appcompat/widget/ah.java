package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.c.a;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ah {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ah f601b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakHashMap<Context, androidx.b.h<ColorStateList>> f603d;
    private androidx.b.g<String, d> e;
    private androidx.b.h<String> f;
    private final WeakHashMap<Context, androidx.b.d<WeakReference<Drawable.ConstantState>>> g = new WeakHashMap<>(0);
    private TypedValue h;
    private boolean i;
    private e j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PorterDuff.Mode f600a = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f602c = new c(6);

    private interface d {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    interface e {
        ColorStateList a(Context context, int i);

        PorterDuff.Mode a(int i);

        Drawable a(ah ahVar, Context context, int i);

        boolean a(Context context, int i, Drawable drawable);

        boolean b(Context context, int i, Drawable drawable);
    }

    public static synchronized ah a() {
        if (f601b == null) {
            ah ahVar = new ah();
            f601b = ahVar;
            a(ahVar);
        }
        return f601b;
    }

    private static void a(ah ahVar) {
        if (Build.VERSION.SDK_INT < 24) {
            ahVar.a("vector", new f());
            ahVar.a("animated-vector", new b());
            ahVar.a("animated-selector", new a());
        }
    }

    public synchronized void a(e eVar) {
        this.j = eVar;
    }

    public synchronized Drawable a(Context context, int i) {
        return a(context, i, false);
    }

    synchronized Drawable a(Context context, int i, boolean z) {
        Drawable drawableD;
        b(context);
        drawableD = d(context, i);
        if (drawableD == null) {
            drawableD = c(context, i);
        }
        if (drawableD == null) {
            drawableD = androidx.core.content.a.a(context, i);
        }
        if (drawableD != null) {
            drawableD = a(context, i, z, drawableD);
        }
        if (drawableD != null) {
            z.b(drawableD);
        }
        return drawableD;
    }

    public synchronized void a(Context context) {
        androidx.b.d<WeakReference<Drawable.ConstantState>> dVar = this.g.get(context);
        if (dVar != null) {
            dVar.d();
        }
    }

    private static long a(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable c(Context context, int i) {
        if (this.h == null) {
            this.h = new TypedValue();
        }
        TypedValue typedValue = this.h;
        context.getResources().getValue(i, typedValue, true);
        long jA = a(typedValue);
        Drawable drawableA = a(context, jA);
        if (drawableA != null) {
            return drawableA;
        }
        e eVar = this.j;
        Drawable drawableA2 = eVar == null ? null : eVar.a(this, context, i);
        if (drawableA2 != null) {
            drawableA2.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jA, drawableA2);
        }
        return drawableA2;
    }

    private Drawable a(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList colorStateListB = b(context, i);
        if (colorStateListB != null) {
            if (z.c(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable drawableG = androidx.core.graphics.drawable.a.g(drawable);
            androidx.core.graphics.drawable.a.a(drawableG, colorStateListB);
            PorterDuff.Mode modeA = a(i);
            if (modeA == null) {
                return drawableG;
            }
            androidx.core.graphics.drawable.a.a(drawableG, modeA);
            return drawableG;
        }
        e eVar = this.j;
        if ((eVar == null || !eVar.a(context, i, drawable)) && !a(context, i, drawable) && z) {
            return null;
        }
        return drawable;
    }

    private Drawable d(Context context, int i) {
        int next;
        androidx.b.g<String, d> gVar = this.e;
        if (gVar == null || gVar.isEmpty()) {
            return null;
        }
        androidx.b.h<String> hVar = this.f;
        if (hVar != null) {
            String strA = hVar.a(i);
            if ("appcompat_skip_skip".equals(strA) || (strA != null && this.e.get(strA) == null)) {
                return null;
            }
        } else {
            this.f = new androidx.b.h<>();
        }
        if (this.h == null) {
            this.h = new TypedValue();
        }
        TypedValue typedValue = this.h;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long jA = a(typedValue);
        Drawable drawableA = a(context, jA);
        if (drawableA != null) {
            return drawableA;
        }
        if (typedValue.string != null && typedValue.string.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f.c(i, name);
                d dVar = this.e.get(name);
                if (dVar != null) {
                    drawableA = dVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableA != null) {
                    drawableA.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jA, drawableA);
                }
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (drawableA == null) {
            this.f.c(i, "appcompat_skip_skip");
        }
        return drawableA;
    }

    private synchronized Drawable a(Context context, long j) {
        androidx.b.d<WeakReference<Drawable.ConstantState>> dVar = this.g.get(context);
        if (dVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceA = dVar.a(j);
        if (weakReferenceA != null) {
            Drawable.ConstantState constantState = weakReferenceA.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            dVar.b(j);
        }
        return null;
    }

    private synchronized boolean a(Context context, long j, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        androidx.b.d<WeakReference<Drawable.ConstantState>> dVar = this.g.get(context);
        if (dVar == null) {
            dVar = new androidx.b.d<>();
            this.g.put(context, dVar);
        }
        dVar.b(j, new WeakReference<>(constantState));
        return true;
    }

    synchronized Drawable a(Context context, ax axVar, int i) {
        Drawable drawableD = d(context, i);
        if (drawableD == null) {
            drawableD = axVar.a(i);
        }
        if (drawableD == null) {
            return null;
        }
        return a(context, i, false, drawableD);
    }

    boolean a(Context context, int i, Drawable drawable) {
        e eVar = this.j;
        return eVar != null && eVar.b(context, i, drawable);
    }

    private void a(String str, d dVar) {
        if (this.e == null) {
            this.e = new androidx.b.g<>();
        }
        this.e.put(str, dVar);
    }

    PorterDuff.Mode a(int i) {
        e eVar = this.j;
        if (eVar == null) {
            return null;
        }
        return eVar.a(i);
    }

    synchronized ColorStateList b(Context context, int i) {
        ColorStateList colorStateListE;
        colorStateListE = e(context, i);
        if (colorStateListE == null) {
            e eVar = this.j;
            colorStateListE = eVar == null ? null : eVar.a(context, i);
            if (colorStateListE != null) {
                a(context, i, colorStateListE);
            }
        }
        return colorStateListE;
    }

    private ColorStateList e(Context context, int i) {
        androidx.b.h<ColorStateList> hVar;
        WeakHashMap<Context, androidx.b.h<ColorStateList>> weakHashMap = this.f603d;
        if (weakHashMap == null || (hVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return hVar.a(i);
    }

    private void a(Context context, int i, ColorStateList colorStateList) {
        if (this.f603d == null) {
            this.f603d = new WeakHashMap<>();
        }
        androidx.b.h<ColorStateList> hVar = this.f603d.get(context);
        if (hVar == null) {
            hVar = new androidx.b.h<>();
            this.f603d.put(context, hVar);
        }
        hVar.c(i, colorStateList);
    }

    private static class c extends androidx.b.e<Integer, PorterDuffColorFilter> {
        public c(int i) {
            super(i);
        }

        PorterDuffColorFilter a(int i, PorterDuff.Mode mode) {
            return a(Integer.valueOf(b(i, mode)));
        }

        PorterDuffColorFilter a(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return a(Integer.valueOf(b(i, mode)), porterDuffColorFilter);
        }

        private static int b(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }
    }

    static void a(Drawable drawable, aq aqVar, int[] iArr) {
        if (z.c(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if (aqVar.f640d || aqVar.f639c) {
            drawable.setColorFilter(a(aqVar.f640d ? aqVar.f637a : null, aqVar.f639c ? aqVar.f638b : f600a, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    private static PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return a(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized PorterDuffColorFilter a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        c cVar = f602c;
        porterDuffColorFilterA = cVar.a(i, mode);
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i, mode);
            cVar.a(i, mode, porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    private void b(Context context) {
        if (this.i) {
            return;
        }
        this.i = true;
        Drawable drawableA = a(context, a.C0015a.f328a);
        if (drawableA == null || !a(drawableA)) {
            this.i = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static boolean a(Drawable drawable) {
        return (drawable instanceof androidx.p.a.a.i) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private static class f implements d {
        f() {
        }

        @Override // androidx.appcompat.widget.ah.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.p.a.a.i.a(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    private static class b implements d {
        b() {
        }

        @Override // androidx.appcompat.widget.ah.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.p.a.a.c.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    static class a implements d {
        a() {
        }

        @Override // androidx.appcompat.widget.ah.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.appcompat.b.a.a.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }
}

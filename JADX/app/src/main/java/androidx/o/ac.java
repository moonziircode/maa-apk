package androidx.o;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Property<View, Float> f2879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Rect> f2880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ai f2881c;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f2881c = new ah();
        } else if (Build.VERSION.SDK_INT >= 23) {
            f2881c = new ag();
        } else if (Build.VERSION.SDK_INT >= 22) {
            f2881c = new af();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f2881c = new ae();
        } else if (Build.VERSION.SDK_INT >= 19) {
            f2881c = new ad();
        } else {
            f2881c = new ai();
        }
        f2879a = new Property<View, Float>(Float.class, "translationAlpha") { // from class: androidx.o.ac.1
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(View view) {
                return Float.valueOf(ac.c(view));
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void set(View view, Float f) {
                ac.a(view, f.floatValue());
            }
        };
        f2880b = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: androidx.o.ac.2
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Rect get(View view) {
                return androidx.core.g.v.B(view);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void set(View view, Rect rect) {
                androidx.core.g.v.a(view, rect);
            }
        };
    }

    static ab a(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new aa(view);
        }
        return z.d(view);
    }

    static am b(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new al(view);
        }
        return new ak(view.getWindowToken());
    }

    static void a(View view, float f) {
        f2881c.a(view, f);
    }

    static float c(View view) {
        return f2881c.a(view);
    }

    static void d(View view) {
        f2881c.b(view);
    }

    static void e(View view) {
        f2881c.c(view);
    }

    static void a(View view, int i) {
        f2881c.a(view, i);
    }

    static void a(View view, Matrix matrix) {
        f2881c.a(view, matrix);
    }

    static void b(View view, Matrix matrix) {
        f2881c.b(view, matrix);
    }

    static void a(View view, int i, int i2, int i3, int i4) {
        f2881c.a(view, i, i2, i3, i4);
    }
}

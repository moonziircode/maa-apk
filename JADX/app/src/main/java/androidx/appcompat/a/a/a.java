package androidx.appcompat.a.a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.ah;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f178a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<Context, SparseArray<C0009a>> f179b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f180c = new Object();

    public static ColorStateList a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList colorStateListD = d(context, i);
        if (colorStateListD != null) {
            return colorStateListD;
        }
        ColorStateList colorStateListC = c(context, i);
        if (colorStateListC != null) {
            a(context, i, colorStateListC);
            return colorStateListC;
        }
        return androidx.core.content.a.b(context, i);
    }

    public static Drawable b(Context context, int i) {
        return ah.a().a(context, i);
    }

    private static ColorStateList c(Context context, int i) {
        if (e(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return androidx.core.content.b.a.a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    private static ColorStateList d(Context context, int i) {
        C0009a c0009a;
        synchronized (f180c) {
            SparseArray<C0009a> sparseArray = f179b.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (c0009a = sparseArray.get(i)) != null) {
                if (c0009a.f182b.equals(context.getResources().getConfiguration())) {
                    return c0009a.f181a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    private static void a(Context context, int i, ColorStateList colorStateList) {
        synchronized (f180c) {
            WeakHashMap<Context, SparseArray<C0009a>> weakHashMap = f179b;
            SparseArray<C0009a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i, new C0009a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    private static boolean e(Context context, int i) {
        Resources resources = context.getResources();
        TypedValue typedValueA = a();
        resources.getValue(i, typedValueA, true);
        return typedValueA.type >= 28 && typedValueA.type <= 31;
    }

    private static TypedValue a() {
        ThreadLocal<TypedValue> threadLocal = f178a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: androidx.appcompat.a.a.a$a, reason: collision with other inner class name */
    private static class C0009a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ColorStateList f181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f182b;

        C0009a(ColorStateList colorStateList, Configuration configuration) {
            this.f181a = colorStateList;
            this.f182b = configuration;
        }
    }
}

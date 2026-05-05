package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.b.c;
import androidx.core.content.b.f;
import androidx.core.d.b;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f2128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final androidx.b.e<String, Typeface> f2129b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f2128a = new i();
        } else if (Build.VERSION.SDK_INT >= 28) {
            f2128a = new h();
        } else if (Build.VERSION.SDK_INT >= 26) {
            f2128a = new g();
        } else if (Build.VERSION.SDK_INT >= 24 && f.a()) {
            f2128a = new f();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f2128a = new e();
        } else {
            f2128a = new j();
        }
        f2129b = new androidx.b.e<>(16);
    }

    public static Typeface a(Resources resources, int i, int i2) {
        return f2129b.a(b(resources, i, i2));
    }

    private static String b(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    public static Typeface a(Context context, c.a aVar, Resources resources, int i, int i2, f.a aVar2, Handler handler, boolean z) {
        Typeface typefaceA;
        if (aVar instanceof c.d) {
            c.d dVar = (c.d) aVar;
            boolean z2 = false;
            if (!z ? aVar2 == null : dVar.b() == 0) {
                z2 = true;
            }
            typefaceA = androidx.core.d.b.a(context, dVar.a(), aVar2, handler, z2, z ? dVar.c() : -1, i2);
        } else {
            typefaceA = f2128a.a(context, (c.b) aVar, resources, i2);
            if (aVar2 != null) {
                if (typefaceA != null) {
                    aVar2.a(typefaceA, handler);
                } else {
                    aVar2.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f2129b.a(b(resources, i, i2), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface a(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceA = f2128a.a(context, resources, i, str, i2);
        if (typefaceA != null) {
            f2129b.a(b(resources, i, i2), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b.C0041b[] c0041bArr, int i) {
        return f2128a.a(context, cancellationSignal, c0041bArr, i);
    }

    private static Typeface b(Context context, Typeface typeface, int i) {
        j jVar = f2128a;
        c.b bVarA = jVar.a(typeface);
        if (bVarA == null) {
            return null;
        }
        return jVar.a(context, bVarA, context.getResources(), i);
    }

    public static Typeface a(Context context, Typeface typeface, int i) {
        Typeface typefaceB;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (typefaceB = b(context, typeface, i)) == null) ? Typeface.create(typeface, i) : typefaceB;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }
}

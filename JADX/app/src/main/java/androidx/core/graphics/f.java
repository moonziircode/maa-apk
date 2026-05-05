package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.b.c;
import androidx.core.d.b;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f2151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Constructor<?> f2152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f2153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f2154d;

    f() {
    }

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        f2152b = constructor;
        f2151a = cls;
        f2153c = method2;
        f2154d = method;
    }

    public static boolean a() {
        Method method = f2153c;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object b() {
        try {
            return f2152b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private static boolean a(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f2153c.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface a(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f2151a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f2154d.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.j
    public Typeface a(Context context, CancellationSignal cancellationSignal, b.C0041b[] c0041bArr, int i) {
        Object objB = b();
        if (objB == null) {
            return null;
        }
        androidx.b.g gVar = new androidx.b.g();
        for (b.C0041b c0041b : c0041bArr) {
            Uri uriA = c0041b.a();
            ByteBuffer byteBufferA = (ByteBuffer) gVar.get(uriA);
            if (byteBufferA == null) {
                byteBufferA = k.a(context, cancellationSignal, uriA);
                gVar.put(uriA, byteBufferA);
            }
            if (byteBufferA == null || !a(objB, byteBufferA, c0041b.b(), c0041b.c(), c0041b.d())) {
                return null;
            }
        }
        Typeface typefaceA = a(objB);
        if (typefaceA == null) {
            return null;
        }
        return Typeface.create(typefaceA, i);
    }

    @Override // androidx.core.graphics.j
    public Typeface a(Context context, c.b bVar, Resources resources, int i) {
        Object objB = b();
        if (objB == null) {
            return null;
        }
        for (c.C0039c c0039c : bVar.a()) {
            ByteBuffer byteBufferA = k.a(context, resources, c0039c.f());
            if (byteBufferA == null || !a(objB, byteBufferA, c0039c.e(), c0039c.b(), c0039c.c())) {
                return null;
            }
        }
        return a(objB);
    }
}

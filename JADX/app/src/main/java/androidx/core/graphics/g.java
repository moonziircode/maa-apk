package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.content.b.c;
import androidx.core.d.b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Class<?> f2155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Constructor<?> f2156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Method f2157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Method f2158d;
    protected final Method e;
    protected final Method f;
    protected final Method g;

    public g() throws NoSuchMethodException {
        Method methodF;
        Constructor<?> constructorA;
        Method methodB;
        Method methodC;
        Method methodD;
        Method methodE;
        Class<?> cls = null;
        try {
            Class<?> clsA = a();
            constructorA = a(clsA);
            methodB = b(clsA);
            methodC = c(clsA);
            methodD = d(clsA);
            methodE = e(clsA);
            methodF = f(clsA);
            cls = clsA;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            methodF = null;
            constructorA = null;
            methodB = null;
            methodC = null;
            methodD = null;
            methodE = null;
        }
        this.f2155a = cls;
        this.f2156b = constructorA;
        this.f2157c = methodB;
        this.f2158d = methodC;
        this.e = methodD;
        this.f = methodE;
        this.g = methodF;
    }

    private boolean b() {
        if (this.f2157c == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f2157c != null;
    }

    private Object c() {
        try {
            return this.f2156b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private boolean a(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f2157c.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean a(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f2158d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    protected Typeface a(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f2155a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.g.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    private boolean b(Object obj) {
        try {
            return ((Boolean) this.e.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private void c(Object obj) {
        try {
            this.f.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    @Override // androidx.core.graphics.e, androidx.core.graphics.j
    public Typeface a(Context context, c.b bVar, Resources resources, int i) {
        if (!b()) {
            return super.a(context, bVar, resources, i);
        }
        Object objC = c();
        if (objC == null) {
            return null;
        }
        for (c.C0039c c0039c : bVar.a()) {
            if (!a(context, objC, c0039c.a(), c0039c.e(), c0039c.b(), c0039c.c() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0039c.d()))) {
                c(objC);
                return null;
            }
        }
        if (b(objC)) {
            return a(objC);
        }
        return null;
    }

    @Override // androidx.core.graphics.e, androidx.core.graphics.j
    public Typeface a(Context context, CancellationSignal cancellationSignal, b.C0041b[] c0041bArr, int i) {
        Typeface typefaceA;
        if (c0041bArr.length < 1) {
            return null;
        }
        if (!b()) {
            b.C0041b c0041bA = a(c0041bArr, i);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c0041bA.a(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c0041bA.c()).setItalic(c0041bA.d()).build();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapA = androidx.core.d.b.a(context, c0041bArr, cancellationSignal);
        Object objC = c();
        if (objC == null) {
            return null;
        }
        boolean z = false;
        for (b.C0041b c0041b : c0041bArr) {
            ByteBuffer byteBuffer = mapA.get(c0041b.a());
            if (byteBuffer != null) {
                if (!a(objC, byteBuffer, c0041b.b(), c0041b.c(), c0041b.d() ? 1 : 0)) {
                    c(objC);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            c(objC);
            return null;
        }
        if (b(objC) && (typefaceA = a(objC)) != null) {
            return Typeface.create(typefaceA, i);
        }
        return null;
    }

    @Override // androidx.core.graphics.j
    public Typeface a(Context context, Resources resources, int i, String str, int i2) {
        if (!b()) {
            return super.a(context, resources, i, str, i2);
        }
        Object objC = c();
        if (objC == null) {
            return null;
        }
        if (!a(context, objC, str, 0, -1, -1, null)) {
            c(objC);
            return null;
        }
        if (b(objC)) {
            return a(objC);
        }
        return null;
    }

    protected Class<?> a() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor<?> a(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    protected Method b(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, FontVariationAxis[].class);
    }

    protected Method c(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
    }

    protected Method d(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", new Class[0]);
    }

    protected Method e(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    protected Method f(Class<?> cls) throws NoSuchMethodException {
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), Integer.TYPE, Integer.TYPE);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}

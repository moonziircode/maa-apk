package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.b.c;
import androidx.core.d.b;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Long, c.b> f2159a = new ConcurrentHashMap<>();

    private interface a<T> {
        boolean a(T t);

        int b(T t);
    }

    j() {
    }

    private static <T> T a(T[] tArr, int i, a<T> aVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Reader.READ_DONE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(aVar.b(t2) - i2) * 2) + (aVar.a(t2) == z ? 0 : 1);
            if (t == null || i3 > iAbs) {
                t = t2;
                i3 = iAbs;
            }
        }
        return t;
    }

    private static long b(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    protected b.C0041b a(b.C0041b[] c0041bArr, int i) {
        return (b.C0041b) a(c0041bArr, i, new a<b.C0041b>() { // from class: androidx.core.graphics.j.1
            @Override // androidx.core.graphics.j.a
            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public int b(b.C0041b c0041b) {
                return c0041b.c();
            }

            @Override // androidx.core.graphics.j.a
            /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public boolean a(b.C0041b c0041b) {
                return c0041b.d();
            }
        });
    }

    protected Typeface a(Context context, InputStream inputStream) {
        File fileA = k.a(context);
        if (fileA == null) {
            return null;
        }
        try {
            if (k.a(fileA, inputStream)) {
                return Typeface.createFromFile(fileA.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileA.delete();
        }
    }

    public Typeface a(Context context, CancellationSignal cancellationSignal, b.C0041b[] c0041bArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (c0041bArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(a(c0041bArr, i).a());
            try {
                Typeface typefaceA = a(context, inputStreamOpenInputStream);
                k.a(inputStreamOpenInputStream);
                return typefaceA;
            } catch (IOException unused) {
                k.a(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                k.a(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private c.C0039c a(c.b bVar, int i) {
        return (c.C0039c) a(bVar.a(), i, new a<c.C0039c>() { // from class: androidx.core.graphics.j.2
            @Override // androidx.core.graphics.j.a
            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public int b(c.C0039c c0039c) {
                return c0039c.b();
            }

            @Override // androidx.core.graphics.j.a
            /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public boolean a(c.C0039c c0039c) {
                return c0039c.c();
            }
        });
    }

    public Typeface a(Context context, c.b bVar, Resources resources, int i) {
        c.C0039c c0039cA = a(bVar, i);
        if (c0039cA == null) {
            return null;
        }
        Typeface typefaceA = d.a(context, resources, c0039cA.f(), c0039cA.a(), i);
        a(typefaceA, bVar);
        return typefaceA;
    }

    public Typeface a(Context context, Resources resources, int i, String str, int i2) {
        File fileA = k.a(context);
        if (fileA == null) {
            return null;
        }
        try {
            if (k.a(fileA, resources, i)) {
                return Typeface.createFromFile(fileA.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileA.delete();
        }
    }

    c.b a(Typeface typeface) {
        long jB = b(typeface);
        if (jB == 0) {
            return null;
        }
        return this.f2159a.get(Long.valueOf(jB));
    }

    private void a(Typeface typeface, c.b bVar) {
        long jB = b(typeface);
        if (jB != 0) {
            this.f2159a.put(Long.valueOf(jB), bVar);
        }
    }
}

package androidx.camera.camera2.b.a.a;

import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.a.ai;
import androidx.camera.camera2.b.a.a.b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class f implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1355a;

    @Override // androidx.camera.camera2.b.a.a.b.a
    public Object c() {
        return null;
    }

    f(Surface surface) {
        this.f1355a = new a(surface);
    }

    f(Object obj) {
        this.f1355a = obj;
    }

    @Override // androidx.camera.camera2.b.a.a.b.a
    public String a() {
        return ((a) this.f1355a).e;
    }

    @Override // androidx.camera.camera2.b.a.a.b.a
    public Surface b() {
        List<Surface> list = ((a) this.f1355a).f1356a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return Objects.equals(this.f1355a, ((f) obj).f1355a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1355a.hashCode();
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Surface> f1356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Size f1357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f1358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f1359d;
        String e;
        boolean f = false;

        a(Surface surface) {
            androidx.core.f.f.a(surface, "Surface must not be null");
            this.f1356a = Collections.singletonList(surface);
            this.f1357b = a(surface);
            this.f1358c = b(surface);
            this.f1359d = c(surface);
        }

        private static Size a(Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", Surface.class);
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke(null, surface);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                ai.d("OutputConfigCompat", "Unable to retrieve surface size.", e);
                return null;
            }
        }

        private static int b(Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", Surface.class);
                if (Build.VERSION.SDK_INT < 22) {
                    declaredMethod.setAccessible(true);
                }
                return ((Integer) declaredMethod.invoke(null, surface)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                ai.d("OutputConfigCompat", "Unable to retrieve surface format.", e);
                return 0;
            }
        }

        private static int c(Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod("getGenerationId", new Class[0]).invoke(surface, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                ai.d("OutputConfigCompat", "Unable to retrieve surface generation id.", e);
                return -1;
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f1357b.equals(aVar.f1357b) || this.f1358c != aVar.f1358c || this.f1359d != aVar.f1359d || this.f != aVar.f || !Objects.equals(this.e, aVar.e)) {
                return false;
            }
            int iMin = Math.min(this.f1356a.size(), aVar.f1356a.size());
            for (int i = 0; i < iMin; i++) {
                if (this.f1356a.get(i) != aVar.f1356a.get(i)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = this.f1356a.hashCode() ^ 31;
            int i = this.f1359d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.f1357b.hashCode() ^ ((i << 5) - i);
            int i2 = this.f1358c ^ ((iHashCode2 << 5) - iHashCode2);
            int i3 = (this.f ? 1 : 0) ^ ((i2 << 5) - i2);
            int i4 = (i3 << 5) - i3;
            String str = this.e;
            return (str == null ? 0 : str.hashCode()) ^ i4;
        }
    }
}

package androidx.camera.a.a;

import android.util.Pair;
import android.util.Size;
import androidx.camera.a.a.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface af extends au {
    public static final y.a<Integer> h_ = y.a.a("camerax.core.imageOutput.targetAspectRatio", androidx.camera.a.c.class);
    public static final y.a<Integer> i_ = y.a.a("camerax.core.imageOutput.targetRotation", Integer.TYPE);
    public static final y.a<Size> j_ = y.a.a("camerax.core.imageOutput.targetResolution", Size.class);
    public static final y.a<Size> l = y.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
    public static final y.a<Size> k_ = y.a.a("camerax.core.imageOutput.maxResolution", Size.class);
    public static final y.a<List<Pair<Integer, Size[]>>> n = y.a.a("camerax.core.imageOutput.supportedResolutions", List.class);

    public interface a<B> {
        B d(int i);

        B d(Size size);
    }

    Size a(Size size);

    List<Pair<Integer, Size[]>> a(List<Pair<Integer, Size[]>> list);

    int a_(int i);

    Size b(Size size);

    Size c(Size size);

    boolean h();

    int i();

    /* JADX INFO: renamed from: androidx.camera.a.a.af$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Size $default$a(af _this, Size size) {
            return (Size) _this.a(af.j_, size);
        }

        public static Size $default$b(af _this, Size size) {
            return (Size) _this.a(af.l, size);
        }

        public static Size $default$c(af _this, Size size) {
            return (Size) _this.a(af.k_, size);
        }

        public static List $default$a(af _this, List list) {
            return (List) _this.a(af.n, list);
        }
    }
}

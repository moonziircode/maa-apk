package androidx.camera.a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class ay {

    public enum b {
        PRIV,
        YUV,
        JPEG,
        RAW
    }

    public abstract b a();

    public abstract a b();

    ay() {
    }

    public static ay a(b bVar, a aVar) {
        return new c(bVar, aVar);
    }

    public final boolean a(ay ayVar) {
        return ayVar.b().a() <= b().a() && ayVar.a() == a();
    }

    public enum a {
        ANALYSIS(0),
        PREVIEW(1),
        RECORD(2),
        MAXIMUM(3),
        NOT_SUPPORT(4);

        final int f;

        a(int i) {
            this.f = i;
        }

        int a() {
            return this.f;
        }
    }
}

package androidx.camera.a.a;

import android.util.Size;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class d extends az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f1020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f1021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f1022c;

    d(Size size, Size size2, Size size3) {
        Objects.requireNonNull(size, "Null analysisSize");
        this.f1020a = size;
        Objects.requireNonNull(size2, "Null previewSize");
        this.f1021b = size2;
        Objects.requireNonNull(size3, "Null recordSize");
        this.f1022c = size3;
    }

    @Override // androidx.camera.a.a.az
    public Size a() {
        return this.f1020a;
    }

    @Override // androidx.camera.a.a.az
    public Size b() {
        return this.f1021b;
    }

    @Override // androidx.camera.a.a.az
    public Size c() {
        return this.f1022c;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f1020a + ", previewSize=" + this.f1021b + ", recordSize=" + this.f1022c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof az)) {
            return false;
        }
        az azVar = (az) obj;
        return this.f1020a.equals(azVar.a()) && this.f1021b.equals(azVar.b()) && this.f1022c.equals(azVar.c());
    }

    public int hashCode() {
        return ((((this.f1020a.hashCode() ^ 1000003) * 1000003) ^ this.f1021b.hashCode()) * 1000003) ^ this.f1022c.hashCode();
    }
}

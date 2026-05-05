package androidx.camera.a.a;

import androidx.camera.a.a.ay;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class c extends ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ay.b f1018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ay.a f1019b;

    c(ay.b bVar, ay.a aVar) {
        Objects.requireNonNull(bVar, "Null configType");
        this.f1018a = bVar;
        Objects.requireNonNull(aVar, "Null configSize");
        this.f1019b = aVar;
    }

    @Override // androidx.camera.a.a.ay
    public ay.b a() {
        return this.f1018a;
    }

    @Override // androidx.camera.a.a.ay
    public ay.a b() {
        return this.f1019b;
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f1018a + ", configSize=" + this.f1019b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ay)) {
            return false;
        }
        ay ayVar = (ay) obj;
        return this.f1018a.equals(ayVar.a()) && this.f1019b.equals(ayVar.b());
    }

    public int hashCode() {
        return ((this.f1018a.hashCode() ^ 1000003) * 1000003) ^ this.f1019b.hashCode();
    }
}

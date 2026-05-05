package androidx.camera.lifecycle;

import androidx.camera.a.b.c;
import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.lifecycle.p;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class a extends LifecycleCameraRepository.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f1609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.b f1610b;

    a(p pVar, c.b bVar) {
        Objects.requireNonNull(pVar, "Null lifecycleOwner");
        this.f1609a = pVar;
        Objects.requireNonNull(bVar, "Null cameraId");
        this.f1610b = bVar;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public p a() {
        return this.f1609a;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public c.b b() {
        return this.f1610b;
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f1609a + ", cameraId=" + this.f1610b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifecycleCameraRepository.a)) {
            return false;
        }
        LifecycleCameraRepository.a aVar = (LifecycleCameraRepository.a) obj;
        return this.f1609a.equals(aVar.a()) && this.f1610b.equals(aVar.b());
    }

    public int hashCode() {
        return ((this.f1609a.hashCode() ^ 1000003) * 1000003) ^ this.f1610b.hashCode();
    }
}

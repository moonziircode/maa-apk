package androidx.camera.a;

import android.view.Surface;
import androidx.camera.a.au;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class e extends au.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f1218b;

    e(int i, Surface surface) {
        this.f1217a = i;
        Objects.requireNonNull(surface, "Null surface");
        this.f1218b = surface;
    }

    @Override // androidx.camera.a.au.b
    public int a() {
        return this.f1217a;
    }

    @Override // androidx.camera.a.au.b
    public Surface b() {
        return this.f1218b;
    }

    public String toString() {
        return "Result{resultCode=" + this.f1217a + ", surface=" + this.f1218b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof au.b)) {
            return false;
        }
        au.b bVar = (au.b) obj;
        return this.f1217a == bVar.a() && this.f1218b.equals(bVar.b());
    }

    public int hashCode() {
        return ((this.f1217a ^ 1000003) * 1000003) ^ this.f1218b.hashCode();
    }
}

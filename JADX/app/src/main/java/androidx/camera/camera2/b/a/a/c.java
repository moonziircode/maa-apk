package androidx.camera.camera2.b.a.a;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class c extends f {
    c(Surface surface) {
        this(new a(new OutputConfiguration(surface)));
    }

    c(Object obj) {
        super(obj);
    }

    static c a(OutputConfiguration outputConfiguration) {
        return new c(new a(outputConfiguration));
    }

    @Override // androidx.camera.camera2.b.a.a.f, androidx.camera.camera2.b.a.a.b.a
    public String a() {
        return ((a) this.f1355a).f1351b;
    }

    @Override // androidx.camera.camera2.b.a.a.f, androidx.camera.camera2.b.a.a.b.a
    public Surface b() {
        return ((OutputConfiguration) c()).getSurface();
    }

    @Override // androidx.camera.camera2.b.a.a.f, androidx.camera.camera2.b.a.a.b.a
    public Object c() {
        androidx.core.f.f.a(this.f1355a instanceof a);
        return ((a) this.f1355a).f1350a;
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f1350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f1351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1352c;

        a(OutputConfiguration outputConfiguration) {
            this.f1350a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f1350a, aVar.f1350a) && this.f1352c == aVar.f1352c && Objects.equals(this.f1351b, aVar.f1351b);
        }

        public int hashCode() {
            int iHashCode = this.f1350a.hashCode() ^ 31;
            int i = (this.f1352c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i2 = (i << 5) - i;
            String str = this.f1351b;
            return (str == null ? 0 : str.hashCode()) ^ i2;
        }
    }
}

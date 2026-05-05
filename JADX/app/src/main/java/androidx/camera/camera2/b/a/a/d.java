package androidx.camera.camera2.b.a.a;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class d extends c {
    d(Surface surface) {
        this(new a(new OutputConfiguration(surface)));
    }

    d(Object obj) {
        super(obj);
    }

    static d b(OutputConfiguration outputConfiguration) {
        return new d(new a(outputConfiguration));
    }

    @Override // androidx.camera.camera2.b.a.a.c, androidx.camera.camera2.b.a.a.f, androidx.camera.camera2.b.a.a.b.a
    public String a() {
        return ((a) this.f1355a).f1354b;
    }

    @Override // androidx.camera.camera2.b.a.a.c, androidx.camera.camera2.b.a.a.f, androidx.camera.camera2.b.a.a.b.a
    public Object c() {
        androidx.core.f.f.a(this.f1355a instanceof a);
        return ((a) this.f1355a).f1353a;
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f1353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f1354b;

        a(OutputConfiguration outputConfiguration) {
            this.f1353a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f1353a, aVar.f1353a) && Objects.equals(this.f1354b, aVar.f1354b);
        }

        public int hashCode() {
            int iHashCode = this.f1353a.hashCode() ^ 31;
            int i = (iHashCode << 5) - iHashCode;
            String str = this.f1354b;
            return (str == null ? 0 : str.hashCode()) ^ i;
        }
    }
}

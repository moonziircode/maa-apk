package androidx.camera.camera2.b.a.a;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1347a;

    private interface b {
        Object a();
    }

    private a(b bVar) {
        this.f1347a = bVar;
    }

    public static a a(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 23) {
            return new a(new C0029a(obj));
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f1347a.equals(((a) obj).f1347a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1347a.hashCode();
    }

    public String toString() {
        return this.f1347a.toString();
    }

    public Object a() {
        return this.f1347a.a();
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.b.a.a.a$a, reason: collision with other inner class name */
    private static final class C0029a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputConfiguration f1348a;

        C0029a(Object obj) {
            this.f1348a = (InputConfiguration) obj;
        }

        @Override // androidx.camera.camera2.b.a.a.a.b
        public Object a() {
            return this.f1348a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f1348a, ((b) obj).a());
            }
            return false;
        }

        public int hashCode() {
            return this.f1348a.hashCode();
        }

        public String toString() {
            return this.f1348a.toString();
        }
    }
}

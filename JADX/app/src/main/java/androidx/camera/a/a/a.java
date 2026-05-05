package androidx.camera.a.a;

import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class a extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f842b;

    a(Executor executor, Handler handler) {
        Objects.requireNonNull(executor, "Null cameraExecutor");
        this.f841a = executor;
        Objects.requireNonNull(handler, "Null schedulerHandler");
        this.f842b = handler;
    }

    @Override // androidx.camera.a.a.s
    public Executor a() {
        return this.f841a;
    }

    @Override // androidx.camera.a.a.s
    public Handler b() {
        return this.f842b;
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f841a + ", schedulerHandler=" + this.f842b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f841a.equals(sVar.a()) && this.f842b.equals(sVar.b());
    }

    public int hashCode() {
        return ((this.f841a.hashCode() ^ 1000003) * 1000003) ^ this.f842b.hashCode();
    }
}

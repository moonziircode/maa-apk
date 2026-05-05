package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f3263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3264b = new b();

    private c(d dVar) {
        this.f3263a = dVar;
    }

    public b a() {
        return this.f3264b;
    }

    public void a(Bundle bundle) {
        i lifecycle = this.f3263a.getLifecycle();
        if (lifecycle.a() != i.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(this.f3263a));
        this.f3264b.a(lifecycle, bundle);
    }

    public void b(Bundle bundle) {
        this.f3264b.a(bundle);
    }

    public static c a(d dVar) {
        return new c(dVar);
    }
}

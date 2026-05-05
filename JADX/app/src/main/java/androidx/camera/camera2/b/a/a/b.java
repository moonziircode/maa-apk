package androidx.camera.camera2.b.a.a;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1349a;

    interface a {
        String a();

        Surface b();

        Object c();
    }

    public b(Surface surface) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1349a = new e(surface);
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1349a = new d(surface);
        } else if (Build.VERSION.SDK_INT >= 24) {
            this.f1349a = new c(surface);
        } else {
            this.f1349a = new f(surface);
        }
    }

    private b(a aVar) {
        this.f1349a = aVar;
    }

    public static b a(Object obj) {
        a aVarA;
        if (obj == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            aVarA = e.c((OutputConfiguration) obj);
        } else if (Build.VERSION.SDK_INT >= 26) {
            aVarA = d.b((OutputConfiguration) obj);
        } else {
            aVarA = Build.VERSION.SDK_INT >= 24 ? c.a((OutputConfiguration) obj) : null;
        }
        if (aVarA == null) {
            return null;
        }
        return new b(aVarA);
    }

    public String a() {
        return this.f1349a.a();
    }

    public Surface b() {
        return this.f1349a.b();
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f1349a.equals(((b) obj).f1349a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1349a.hashCode();
    }

    public Object c() {
        return this.f1349a.c();
    }
}

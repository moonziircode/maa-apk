package androidx.core.c;

import android.os.Build;
import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f1915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f1916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1917d;

    public interface a {
        void a();
    }

    public boolean a() {
        boolean z;
        synchronized (this) {
            z = this.f1914a;
        }
        return z;
    }

    public void b() {
        synchronized (this) {
            if (this.f1914a) {
                return;
            }
            this.f1914a = true;
            this.f1917d = true;
            a aVar = this.f1915b;
            Object obj = this.f1916c;
            if (aVar != null) {
                try {
                    aVar.a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f1917d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null && Build.VERSION.SDK_INT >= 16) {
                ((CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.f1917d = false;
                notifyAll();
            }
        }
    }

    public void a(a aVar) {
        synchronized (this) {
            c();
            if (this.f1915b == aVar) {
                return;
            }
            this.f1915b = aVar;
            if (this.f1914a && aVar != null) {
                aVar.a();
            }
        }
    }

    private void c() {
        while (this.f1917d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}

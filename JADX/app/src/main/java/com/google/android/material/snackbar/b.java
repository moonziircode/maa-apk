package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f8769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8770b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f8771c = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.b.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b.this.a((C0188b) message.obj);
            return true;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0188b f8772d;
    private C0188b e;

    interface a {
        void a();

        void a(int i);
    }

    static b a() {
        if (f8769a == null) {
            f8769a = new b();
        }
        return f8769a;
    }

    private b() {
    }

    public void a(int i, a aVar) {
        synchronized (this.f8770b) {
            if (f(aVar)) {
                this.f8772d.f8775b = i;
                this.f8771c.removeCallbacksAndMessages(this.f8772d);
                b(this.f8772d);
                return;
            }
            if (g(aVar)) {
                this.e.f8775b = i;
            } else {
                this.e = new C0188b(i, aVar);
            }
            C0188b c0188b = this.f8772d;
            if (c0188b == null || !a(c0188b, 4)) {
                this.f8772d = null;
                b();
            }
        }
    }

    public void a(a aVar, int i) {
        synchronized (this.f8770b) {
            if (f(aVar)) {
                a(this.f8772d, i);
            } else if (g(aVar)) {
                a(this.e, i);
            }
        }
    }

    public void a(a aVar) {
        synchronized (this.f8770b) {
            if (f(aVar)) {
                this.f8772d = null;
                if (this.e != null) {
                    b();
                }
            }
        }
    }

    public void b(a aVar) {
        synchronized (this.f8770b) {
            if (f(aVar)) {
                b(this.f8772d);
            }
        }
    }

    public void c(a aVar) {
        synchronized (this.f8770b) {
            if (f(aVar) && !this.f8772d.f8776c) {
                this.f8772d.f8776c = true;
                this.f8771c.removeCallbacksAndMessages(this.f8772d);
            }
        }
    }

    public void d(a aVar) {
        synchronized (this.f8770b) {
            if (f(aVar) && this.f8772d.f8776c) {
                this.f8772d.f8776c = false;
                b(this.f8772d);
            }
        }
    }

    public boolean e(a aVar) {
        boolean z;
        synchronized (this.f8770b) {
            z = f(aVar) || g(aVar);
        }
        return z;
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.b$b, reason: collision with other inner class name */
    private static class C0188b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a> f8774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8776c;

        C0188b(int i, a aVar) {
            this.f8774a = new WeakReference<>(aVar);
            this.f8775b = i;
        }

        boolean a(a aVar) {
            return aVar != null && this.f8774a.get() == aVar;
        }
    }

    private void b() {
        C0188b c0188b = this.e;
        if (c0188b != null) {
            this.f8772d = c0188b;
            this.e = null;
            a aVar = c0188b.f8774a.get();
            if (aVar != null) {
                aVar.a();
            } else {
                this.f8772d = null;
            }
        }
    }

    private boolean a(C0188b c0188b, int i) {
        a aVar = c0188b.f8774a.get();
        if (aVar == null) {
            return false;
        }
        this.f8771c.removeCallbacksAndMessages(c0188b);
        aVar.a(i);
        return true;
    }

    private boolean f(a aVar) {
        C0188b c0188b = this.f8772d;
        return c0188b != null && c0188b.a(aVar);
    }

    private boolean g(a aVar) {
        C0188b c0188b = this.e;
        return c0188b != null && c0188b.a(aVar);
    }

    private void b(C0188b c0188b) {
        if (c0188b.f8775b == -2) {
            return;
        }
        int i = 2750;
        if (c0188b.f8775b > 0) {
            i = c0188b.f8775b;
        } else if (c0188b.f8775b == -1) {
            i = 1500;
        }
        this.f8771c.removeCallbacksAndMessages(c0188b);
        Handler handler = this.f8771c;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0188b), i);
    }

    void a(C0188b c0188b) {
        synchronized (this.f8770b) {
            if (this.f8772d == c0188b || this.e == c0188b) {
                a(c0188b, 2);
            }
        }
    }
}

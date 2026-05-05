package com.androidadvance.topsnackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f3698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3699b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f3700c = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.androidadvance.topsnackbar.c.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            c.this.b((b) message.obj);
            return true;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f3701d;
    private b e;

    interface a {
        void a();

        void a(int i);
    }

    static c a() {
        if (f3698a == null) {
            f3698a = new c();
        }
        return f3698a;
    }

    private c() {
    }

    public void a(int i, a aVar) {
        synchronized (this.f3699b) {
            if (!f(aVar)) {
                if (!g(aVar)) {
                    this.e = new b(i, aVar);
                } else {
                    this.e.f3704b = i;
                }
                b bVar = this.f3701d;
                if (bVar == null || !a(bVar, 4)) {
                    this.f3701d = null;
                    b();
                    return;
                }
                return;
            }
            this.f3701d.f3704b = i;
            this.f3700c.removeCallbacksAndMessages(this.f3701d);
            a(this.f3701d);
        }
    }

    public void a(a aVar, int i) {
        synchronized (this.f3699b) {
            if (f(aVar)) {
                a(this.f3701d, i);
            } else if (g(aVar)) {
                a(this.e, i);
            }
        }
    }

    public void a(a aVar) {
        synchronized (this.f3699b) {
            if (f(aVar)) {
                this.f3701d = null;
                if (this.e != null) {
                    b();
                }
            }
        }
    }

    public void b(a aVar) {
        synchronized (this.f3699b) {
            if (f(aVar)) {
                a(this.f3701d);
            }
        }
    }

    public void c(a aVar) {
        synchronized (this.f3699b) {
            if (f(aVar)) {
                this.f3700c.removeCallbacksAndMessages(this.f3701d);
            }
        }
    }

    public void d(a aVar) {
        synchronized (this.f3699b) {
            if (f(aVar)) {
                a(this.f3701d);
            }
        }
    }

    public boolean e(a aVar) {
        boolean z;
        synchronized (this.f3699b) {
            z = f(aVar) || g(aVar);
        }
        return z;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<a> f3703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3704b;

        b(int i, a aVar) {
            this.f3703a = new WeakReference<>(aVar);
            this.f3704b = i;
        }

        boolean a(a aVar) {
            return aVar != null && this.f3703a.get() == aVar;
        }
    }

    private void b() {
        b bVar = this.e;
        if (bVar != null) {
            this.f3701d = bVar;
            this.e = null;
            a aVar = (a) bVar.f3703a.get();
            if (aVar != null) {
                aVar.a();
            } else {
                this.f3701d = null;
            }
        }
    }

    private boolean a(b bVar, int i) {
        a aVar = (a) bVar.f3703a.get();
        if (aVar == null) {
            return false;
        }
        aVar.a(i);
        return true;
    }

    private boolean f(a aVar) {
        b bVar = this.f3701d;
        return bVar != null && bVar.a(aVar);
    }

    private boolean g(a aVar) {
        b bVar = this.e;
        return bVar != null && bVar.a(aVar);
    }

    private void a(b bVar) {
        if (bVar.f3704b == -2) {
            return;
        }
        int i = 2750;
        if (bVar.f3704b > 0) {
            i = bVar.f3704b;
        } else if (bVar.f3704b == -1) {
            i = 1500;
        }
        this.f3700c.removeCallbacksAndMessages(bVar);
        Handler handler = this.f3700c;
        handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(b bVar) {
        synchronized (this.f3699b) {
            if (this.f3701d == bVar || this.e == bVar) {
                a(bVar, 2);
            }
        }
    }
}

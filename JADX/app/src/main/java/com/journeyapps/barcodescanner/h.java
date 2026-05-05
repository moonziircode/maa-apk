package com.journeyapps.barcodescanner;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.google.c.b.a.f;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11036a = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.journeyapps.barcodescanner.a.c f11037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f11038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f11039d;
    private e e;
    private Handler f;
    private Rect g;
    private boolean h = false;
    private final Object i = new Object();
    private final Handler.Callback j = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.h.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == f.b.e) {
                h.this.b((p) message.obj);
                return true;
            }
            if (message.what != f.b.i) {
                return true;
            }
            h.this.c();
            return true;
        }
    };
    private final com.journeyapps.barcodescanner.a.l k = new com.journeyapps.barcodescanner.a.l() { // from class: com.journeyapps.barcodescanner.h.2
        @Override // com.journeyapps.barcodescanner.a.l
        public void a(p pVar) {
            synchronized (h.this.i) {
                if (h.this.h) {
                    h.this.f11039d.obtainMessage(f.b.e, pVar).sendToTarget();
                }
            }
        }

        @Override // com.journeyapps.barcodescanner.a.l
        public void a(Exception exc) {
            synchronized (h.this.i) {
                if (h.this.h) {
                    h.this.f11039d.obtainMessage(f.b.i).sendToTarget();
                }
            }
        }
    };

    public h(com.journeyapps.barcodescanner.a.c cVar, e eVar, Handler handler) {
        q.a();
        this.f11037b = cVar;
        this.e = eVar;
        this.f = handler;
    }

    public void a(e eVar) {
        this.e = eVar;
    }

    public void a(Rect rect) {
        this.g = rect;
    }

    public void a() {
        q.a();
        HandlerThread handlerThread = new HandlerThread(f11036a);
        this.f11038c = handlerThread;
        handlerThread.start();
        this.f11039d = new Handler(this.f11038c.getLooper(), this.j);
        this.h = true;
        c();
    }

    public void b() {
        q.a();
        synchronized (this.i) {
            this.h = false;
            this.f11039d.removeCallbacksAndMessages(null);
            this.f11038c.quit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f11037b.a(this.k);
    }

    protected com.google.c.i a(p pVar) {
        if (this.g == null) {
            return null;
        }
        return pVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(p pVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        pVar.a(this.g);
        com.google.c.i iVarA = a(pVar);
        com.google.c.o oVarA = iVarA != null ? this.e.a(iVarA) : null;
        if (oVarA != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d(f11036a, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.f != null) {
                Message messageObtain = Message.obtain(this.f, f.b.g, new b(oVarA, pVar));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.f;
            if (handler != null) {
                Message.obtain(handler, f.b.f).sendToTarget();
            }
        }
        if (this.f != null) {
            Message.obtain(this.f, f.b.h, b.a(this.e.a(), pVar)).sendToTarget();
        }
        c();
    }
}

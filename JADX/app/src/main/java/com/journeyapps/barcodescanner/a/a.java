package com.journeyapps.barcodescanner.a;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10969a = "a";
    private static final Collection<String> h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f10972d;
    private final Camera e;
    private Handler f;
    private int g = 1;
    private final Handler.Callback i;
    private final Camera.AutoFocusCallback j;

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a.a$2, reason: invalid class name */
    class AnonymousClass2 implements Camera.AutoFocusCallback {
        AnonymousClass2() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            a.this.f.post(new Runnable() { // from class: com.journeyapps.barcodescanner.a.-$$Lambda$a$2$U2TI4oG7ogwCkBnEnlQB12xmD_A
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            a.this.f10971c = false;
            a.this.c();
        }
    }

    public a(Camera camera, e eVar) {
        Handler.Callback callback = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.a.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != a.this.g) {
                    return false;
                }
                a.this.d();
                return true;
            }
        };
        this.i = callback;
        this.j = new AnonymousClass2();
        this.f = new Handler(callback);
        this.e = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z = eVar.f() && h.contains(focusMode);
        this.f10972d = z;
        Log.i(f10969a, "Current focus mode '" + focusMode + "'; use auto focus? " + z);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        if (!this.f10970b && !this.f.hasMessages(this.g)) {
            Handler handler = this.f;
            handler.sendMessageDelayed(handler.obtainMessage(this.g), 2000L);
        }
    }

    public void a() {
        this.f10970b = false;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.f10972d || this.f10970b || this.f10971c) {
            return;
        }
        try {
            this.e.autoFocus(this.j);
            this.f10971c = true;
        } catch (RuntimeException e) {
            Log.w(f10969a, "Unexpected exception while focusing", e);
            c();
        }
    }

    private void e() {
        this.f.removeMessages(this.g);
    }

    public void b() {
        this.f10970b = true;
        this.f10971c = false;
        e();
        if (this.f10972d) {
            try {
                this.e.cancelAutoFocus();
            } catch (RuntimeException e) {
                Log.w(f10969a, "Unexpected exception while cancelling focusing", e);
            }
        }
    }
}

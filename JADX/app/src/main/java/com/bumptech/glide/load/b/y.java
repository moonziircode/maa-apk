package com.bumptech.glide.load.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f4165b = new Handler(Looper.getMainLooper(), new a());

    y() {
    }

    synchronized void a(v<?> vVar, boolean z) {
        if (this.f4164a || z) {
            this.f4165b.obtainMessage(1, vVar).sendToTarget();
        } else {
            this.f4164a = true;
            vVar.f();
            this.f4164a = false;
        }
    }

    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((v) message.obj).f();
            return true;
        }
    }
}

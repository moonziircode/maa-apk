package com.google.c.b.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f9176a = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9177b;
    private Runnable f;
    private boolean g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9179d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BroadcastReceiver f9178c = new a();
    private Handler e = new Handler();

    public e(Context context, Runnable runnable) {
        this.f9177b = context;
        this.f = runnable;
    }

    public void a() {
        f();
        if (this.g) {
            this.e.postDelayed(this.f, 300000L);
        }
    }

    public void b() {
        e();
        a();
    }

    public void c() {
        f();
        d();
    }

    private void d() {
        if (this.f9179d) {
            this.f9177b.unregisterReceiver(this.f9178c);
            this.f9179d = false;
        }
    }

    private void e() {
        if (this.f9179d) {
            return;
        }
        this.f9177b.registerReceiver(this.f9178c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.f9179d = true;
    }

    private void f() {
        this.e.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        this.g = z;
        if (this.f9179d) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                final boolean z = intent.getIntExtra("plugged", -1) <= 0;
                e.this.e.post(new Runnable() { // from class: com.google.c.b.a.-$$Lambda$e$a$DWTZH7AwMd4SVa_O3mTsxMSeXG8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(z);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z) {
            e.this.a(z);
        }
    }
}

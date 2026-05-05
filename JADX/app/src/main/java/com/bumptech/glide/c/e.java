package com.bumptech.glide.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.bumptech.glide.c.c;

/* JADX INFO: loaded from: classes.dex */
final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c.a f3773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f3774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3776d;
    private final BroadcastReceiver e = new BroadcastReceiver() { // from class: com.bumptech.glide.c.e.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = e.this.f3774b;
            e eVar = e.this;
            eVar.f3774b = eVar.a(context);
            if (z != e.this.f3774b) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f3774b);
                }
                e.this.f3773a.a(e.this.f3774b);
            }
        }
    };

    @Override // com.bumptech.glide.c.i
    public void g() {
    }

    e(Context context, c.a aVar) {
        this.f3775c = context.getApplicationContext();
        this.f3773a = aVar;
    }

    private void a() {
        if (this.f3776d) {
            return;
        }
        this.f3774b = a(this.f3775c);
        try {
            this.f3775c.registerReceiver(this.e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f3776d = true;
        } catch (SecurityException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e);
            }
        }
    }

    private void b() {
        if (this.f3776d) {
            this.f3775c.unregisterReceiver(this.e);
            this.f3776d = false;
        }
    }

    boolean a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) com.bumptech.glide.h.j.a((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.c.i
    public void e() {
        a();
    }

    @Override // com.bumptech.glide.c.i
    public void f() {
        b();
    }
}

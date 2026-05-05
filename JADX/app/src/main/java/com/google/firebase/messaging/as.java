package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class as implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ExecutorService f10261a = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.google.android.gms.common.util.a.a("firebase-iid-executor"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PowerManager.WakeLock f10263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f10264d;

    static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private as f10265a;

        public a(as asVar) {
            this.f10265a = asVar;
        }

        public void a() {
            if (as.d()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.f10265a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            as asVar = this.f10265a;
            if (asVar != null && asVar.c()) {
                if (as.d()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f10265a.f10264d.a(this.f10265a, 0L);
                this.f10265a.b().unregisterReceiver(this);
                this.f10265a = null;
            }
        }
    }

    public as(FirebaseMessaging firebaseMessaging, long j) {
        this.f10264d = firebaseMessaging;
        this.f10262b = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f10263c = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean d() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    boolean a() throws IOException {
        try {
            if (this.f10264d.h() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e) {
            if (!aa.b(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 52);
            sb.append("Token retrieval failed: ");
            sb.append(message);
            sb.append(". Will retry token retrieval");
            Log.w("FirebaseMessaging", sb.toString());
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    Context b() {
        return this.f10264d.f();
    }

    boolean c() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ao.a().a(b())) {
            this.f10263c.acquire();
        }
        try {
            try {
                this.f10264d.a(true);
                if (!this.f10264d.e()) {
                    this.f10264d.a(false);
                    if (!ao.a().a(b())) {
                        return;
                    }
                } else if (!ao.a().b(b()) || c()) {
                    if (a()) {
                        this.f10264d.a(false);
                    } else {
                        this.f10264d.a(this.f10262b);
                    }
                    if (!ao.a().a(b())) {
                        return;
                    }
                } else {
                    new a(this).a();
                    if (!ao.a().a(b())) {
                        return;
                    }
                }
            } catch (IOException e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 93);
                sb.append("Topic sync or token retrieval failed on hard failure exceptions: ");
                sb.append(message);
                sb.append(". Won't retry the operation.");
                Log.e("FirebaseMessaging", sb.toString());
                this.f10264d.a(false);
                if (!ao.a().a(b())) {
                    return;
                }
            }
            this.f10263c.release();
        } catch (Throwable th) {
            if (ao.a().a(b())) {
                this.f10263c.release();
            }
            throw th;
        }
    }
}

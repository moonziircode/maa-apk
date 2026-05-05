package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.firebase.messaging.bc;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class bc implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f10296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f10297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<a> f10298d;
    private az e;
    private boolean f;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f10299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.j.m<Void> f10300b = new com.google.android.gms.j.m<>();

        a(Intent intent) {
            this.f10299a = intent;
        }

        com.google.android.gms.j.l<Void> a() {
            return this.f10300b.a();
        }

        void a(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable(this) { // from class: com.google.firebase.messaging.bd

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final bc.a f10301a;

                {
                    this.f10301a = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.f10301a.c();
                }
            }, 9000L, TimeUnit.MILLISECONDS);
            a().a(scheduledExecutorService, new com.google.android.gms.j.f(scheduledFutureSchedule) { // from class: com.google.firebase.messaging.be

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final ScheduledFuture f10302a;

                {
                    this.f10302a = scheduledFutureSchedule;
                }

                @Override // com.google.android.gms.j.f
                public void onComplete(com.google.android.gms.j.l lVar) {
                    this.f10302a.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            this.f10300b.b((Void) null);
        }

        final /* synthetic */ void c() {
            String action = this.f10299a.getAction();
            StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
            sb.append("Service took too long to process intent: ");
            sb.append(action);
            sb.append(" App may get closed.");
            Log.w("FirebaseMessaging", sb.toString());
            b();
        }
    }

    bc(Context context, String str) {
        this(context, "com.google.firebase.MESSAGING_EVENT", new ScheduledThreadPoolExecutor(0, new com.google.android.gms.common.util.a.a("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private synchronized void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "flush queue called");
        }
        while (!this.f10298d.isEmpty()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "found intent to be delivered");
            }
            az azVar = this.e;
            if (azVar == null || !azVar.isBinderAlive()) {
                b();
                return;
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
            }
            this.e.a(this.f10298d.poll());
        }
    }

    private void b() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            boolean z = this.f;
            StringBuilder sb = new StringBuilder(39);
            sb.append("binder is dead. start connection? ");
            sb.append(!z);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f) {
            return;
        }
        this.f = true;
        try {
            if (com.google.android.gms.common.b.a.a().a(this.f10295a, this.f10296b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e);
        }
        this.f = false;
        c();
    }

    private void c() {
        while (!this.f10298d.isEmpty()) {
            this.f10298d.poll().b();
        }
    }

    synchronized com.google.android.gms.j.l<Void> a(Intent intent) {
        a aVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
        }
        aVar = new a(intent);
        aVar.a(this.f10297c);
        this.f10298d.add(aVar);
        a();
        return aVar.a();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            String strValueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 20);
            sb.append("onServiceConnected: ");
            sb.append(strValueOf);
            Log.d("FirebaseMessaging", sb.toString());
        }
        this.f = false;
        if (iBinder instanceof az) {
            this.e = (az) iBinder;
            a();
            return;
        }
        String strValueOf2 = String.valueOf(iBinder);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 28);
        sb2.append("Invalid service connection: ");
        sb2.append(strValueOf2);
        Log.e("FirebaseMessaging", sb2.toString());
        c();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            String strValueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23);
            sb.append("onServiceDisconnected: ");
            sb.append(strValueOf);
            Log.d("FirebaseMessaging", sb.toString());
        }
        a();
    }

    bc(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f10298d = new ArrayDeque();
        this.f = false;
        Context applicationContext = context.getApplicationContext();
        this.f10295a = applicationContext;
        this.f10296b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f10297c = scheduledExecutorService;
    }
}

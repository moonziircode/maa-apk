package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.firebase.messaging.az;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Binder f10307b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10309d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ExecutorService f10306a = p.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f10308c = new Object();
    private int e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.j.l<Void> d(final Intent intent) {
        if (b(intent)) {
            return com.google.android.gms.j.o.a((Object) null);
        }
        final com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        this.f10306a.execute(new Runnable(this, intent, mVar) { // from class: com.google.firebase.messaging.e

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final d f10311a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f10312b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final com.google.android.gms.j.m f10313c;

            {
                this.f10311a = this;
                this.f10312b = intent;
                this.f10313c = mVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f10311a.a(this.f10312b, this.f10313c);
            }
        });
        return mVar.a();
    }

    private void e(Intent intent) {
        if (intent != null) {
            ay.b(intent);
        }
        synchronized (this.f10308c) {
            int i = this.e - 1;
            this.e = i;
            if (i == 0) {
                a(this.f10309d);
            }
        }
    }

    protected Intent a(Intent intent) {
        return intent;
    }

    final /* synthetic */ void a(Intent intent, com.google.android.gms.j.l lVar) {
        e(intent);
    }

    final /* synthetic */ void a(Intent intent, com.google.android.gms.j.m mVar) {
        try {
            c(intent);
        } finally {
            mVar.a((Object) null);
        }
    }

    boolean a(int i) {
        return stopSelfResult(i);
    }

    public boolean b(Intent intent) {
        return false;
    }

    public abstract void c(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.f10307b == null) {
            this.f10307b = new az(new az.a() { // from class: com.google.firebase.messaging.d.1
                @Override // com.google.firebase.messaging.az.a
                public com.google.android.gms.j.l<Void> a(Intent intent2) {
                    return d.this.d(intent2);
                }
            });
        }
        return this.f10307b;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f10306a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.f10308c) {
            this.f10309d = i2;
            this.e++;
        }
        Intent intentA = a(intent);
        if (intentA == null) {
            e(intent);
            return 2;
        }
        com.google.android.gms.j.l<Void> lVarD = d(intentA);
        if (lVarD.a()) {
            e(intent);
            return 2;
        }
        lVarD.a(f.f10314a, new com.google.android.gms.j.f(this, intent) { // from class: com.google.firebase.messaging.g

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final d f10315a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f10316b;

            {
                this.f10315a = this;
                this.f10316b = intent;
            }

            @Override // com.google.android.gms.j.f
            public void onComplete(com.google.android.gms.j.l lVar) {
                this.f10315a.a(this.f10316b, lVar);
            }
        });
        return 3;
    }
}

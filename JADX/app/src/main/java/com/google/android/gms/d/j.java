package com.google.android.gms.d;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class j implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f5285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Messenger f5286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    s f5287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Queue<u<?>> f5288d;
    final SparseArray<u<?>> e;
    final /* synthetic */ i f;

    private j(i iVar) {
        this.f = iVar;
        this.f5285a = 0;
        this.f5286b = new Messenger(new com.google.android.gms.f.e.e(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.android.gms.d.m

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final j f5290a;

            {
                this.f5290a = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f5290a.a(message);
            }
        }));
        this.f5288d = new ArrayDeque();
        this.e = new SparseArray<>();
    }

    final synchronized boolean a(u<?> uVar) {
        int i = this.f5285a;
        if (i == 0) {
            this.f5288d.add(uVar);
            com.google.android.gms.common.internal.q.a(this.f5285a == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.f5285a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (!com.google.android.gms.common.b.a.a().a(this.f.f5282b, intent, this, 1)) {
                a(0, "Unable to bind to service");
            } else {
                this.f.f5283c.schedule(new Runnable(this) { // from class: com.google.android.gms.d.l

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private final j f5289a;

                    {
                        this.f5289a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5289a.c();
                    }
                }, 30L, TimeUnit.SECONDS);
            }
            return true;
        }
        if (i == 1) {
            this.f5288d.add(uVar);
            return true;
        }
        if (i == 2) {
            this.f5288d.add(uVar);
            a();
            return true;
        }
        if (i != 3 && i != 4) {
            int i2 = this.f5285a;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown state: ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
        return false;
    }

    final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        synchronized (this) {
            u<?> uVar = this.e.get(i);
            if (uVar == null) {
                StringBuilder sb2 = new StringBuilder(50);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            this.e.remove(i);
            b();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                uVar.a(new t(4, "Not supported by GmsCore"));
            } else {
                uVar.a(data);
            }
            return true;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f.f5283c.execute(new Runnable(this, iBinder) { // from class: com.google.android.gms.d.o

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final j f5292a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final IBinder f5293b;

            {
                this.f5292a = this;
                this.f5293b = iBinder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                j jVar = this.f5292a;
                IBinder iBinder2 = this.f5293b;
                synchronized (jVar) {
                    try {
                        if (iBinder2 == null) {
                            jVar.a(0, "Null service connection");
                            return;
                        }
                        try {
                            jVar.f5287c = new s(iBinder2);
                            jVar.f5285a = 2;
                            jVar.a();
                        } catch (RemoteException e) {
                            jVar.a(0, e.getMessage());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    final void a() {
        this.f.f5283c.execute(new Runnable(this) { // from class: com.google.android.gms.d.n

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final j f5291a;

            {
                this.f5291a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final u<?> uVarPoll;
                final j jVar = this.f5291a;
                while (true) {
                    synchronized (jVar) {
                        if (jVar.f5285a != 2) {
                            return;
                        }
                        if (jVar.f5288d.isEmpty()) {
                            jVar.b();
                            return;
                        } else {
                            uVarPoll = jVar.f5288d.poll();
                            jVar.e.put(uVarPoll.f5300a, uVarPoll);
                            jVar.f.f5283c.schedule(new Runnable(jVar, uVarPoll) { // from class: com.google.android.gms.d.p

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                private final j f5294a;

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                private final u f5295b;

                                {
                                    this.f5294a = jVar;
                                    this.f5295b = uVarPoll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f5294a.a(this.f5295b.f5300a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        String strValueOf = String.valueOf(uVarPoll);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 8);
                        sb.append("Sending ");
                        sb.append(strValueOf);
                        Log.d("MessengerIpcClient", sb.toString());
                    }
                    Context context = jVar.f.f5282b;
                    Messenger messenger = jVar.f5286b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = uVarPoll.f5302c;
                    messageObtain.arg1 = uVarPoll.f5300a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", uVarPoll.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", uVarPoll.f5303d);
                    messageObtain.setData(bundle);
                    try {
                        jVar.f5287c.a(messageObtain);
                    } catch (RemoteException e) {
                        jVar.a(2, e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f.f5283c.execute(new Runnable(this) { // from class: com.google.android.gms.d.q

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final j f5296a;

            {
                this.f5296a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f5296a.a(2, "Service disconnected");
            }
        });
    }

    final synchronized void a(int i, String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", strValueOf.length() != 0 ? "Disconnected: ".concat(strValueOf) : new String("Disconnected: "));
        }
        int i2 = this.f5285a;
        if (i2 == 0) {
            throw new IllegalStateException();
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                this.f5285a = 4;
                return;
            } else {
                if (i2 == 4) {
                    return;
                }
                int i3 = this.f5285a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i3);
                throw new IllegalStateException(sb.toString());
            }
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.f5285a = 4;
        com.google.android.gms.common.b.a.a().a(this.f.f5282b, this);
        t tVar = new t(i, str);
        Iterator<u<?>> it = this.f5288d.iterator();
        while (it.hasNext()) {
            it.next().a(tVar);
        }
        this.f5288d.clear();
        for (int i4 = 0; i4 < this.e.size(); i4++) {
            this.e.valueAt(i4).a(tVar);
        }
        this.e.clear();
    }

    final synchronized void b() {
        if (this.f5285a == 2 && this.f5288d.isEmpty() && this.e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.f5285a = 3;
            com.google.android.gms.common.b.a.a().a(this.f.f5282b, this);
        }
    }

    final synchronized void c() {
        if (this.f5285a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void a(int i) {
        u<?> uVar = this.e.get(i);
        if (uVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            Log.w("MessengerIpcClient", sb.toString());
            this.e.remove(i);
            uVar.a(new t(3, "Timed out waiting for response"));
            b();
        }
    }
}

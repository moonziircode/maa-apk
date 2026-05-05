package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.internal.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class am implements ServiceConnection, ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<ServiceConnection, ServiceConnection> f5121a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5122b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f5124d;
    private final i.a e;
    private ComponentName f;
    private final /* synthetic */ ak g;

    public am(ak akVar, i.a aVar) {
        this.g = akVar;
        this.e = aVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.f5116a) {
            this.g.f5118c.removeMessages(1, this.e);
            this.f5124d = iBinder;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.f5121a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceConnected(componentName, iBinder);
            }
            this.f5122b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.f5116a) {
            this.g.f5118c.removeMessages(1, this.e);
            this.f5124d = null;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.f5121a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected(componentName);
            }
            this.f5122b = 2;
        }
    }

    public final void a(String str) {
        this.f5122b = 3;
        boolean zA = this.g.f5119d.a(this.g.f5117b, str, this.e.a(this.g.f5117b), this, this.e.c());
        this.f5123c = zA;
        if (!zA) {
            this.f5122b = 2;
            try {
                this.g.f5119d.a(this.g.f5117b, this);
            } catch (IllegalArgumentException unused) {
            }
        } else {
            this.g.f5118c.sendMessageDelayed(this.g.f5118c.obtainMessage(1, this.e), this.g.f);
        }
    }

    public final void b(String str) {
        this.g.f5118c.removeMessages(1, this.e);
        this.g.f5119d.a(this.g.f5117b, this);
        this.f5123c = false;
        this.f5122b = 2;
    }

    public final void a(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f5121a.put(serviceConnection, serviceConnection2);
    }

    public final void a(ServiceConnection serviceConnection, String str) {
        this.f5121a.remove(serviceConnection);
    }

    public final boolean a() {
        return this.f5123c;
    }

    public final int b() {
        return this.f5122b;
    }

    public final boolean a(ServiceConnection serviceConnection) {
        return this.f5121a.containsKey(serviceConnection);
    }

    public final boolean c() {
        return this.f5121a.isEmpty();
    }

    public final IBinder d() {
        return this.f5124d;
    }

    public final ComponentName e() {
        return this.f;
    }
}

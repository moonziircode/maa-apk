package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import com.google.android.gms.common.internal.i;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class ak extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f5118c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<i.a, am> f5116a = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.b.a f5119d = com.google.android.gms.common.b.a.a();
    private final long e = 5000;
    private final long f = 300000;

    ak(Context context) {
        this.f5117b = context.getApplicationContext();
        this.f5118c = new com.google.android.gms.f.f.i(context.getMainLooper(), new al(this));
    }

    @Override // com.google.android.gms.common.internal.i
    protected final boolean a(i.a aVar, ServiceConnection serviceConnection, String str) {
        boolean zA;
        q.a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f5116a) {
            am amVar = this.f5116a.get(aVar);
            if (amVar == null) {
                amVar = new am(this, aVar);
                amVar.a(serviceConnection, serviceConnection, str);
                amVar.a(str);
                this.f5116a.put(aVar, amVar);
            } else {
                this.f5118c.removeMessages(0, aVar);
                if (amVar.a(serviceConnection)) {
                    String strValueOf = String.valueOf(aVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(strValueOf);
                    throw new IllegalStateException(sb.toString());
                }
                amVar.a(serviceConnection, serviceConnection, str);
                int iB = amVar.b();
                if (iB == 1) {
                    serviceConnection.onServiceConnected(amVar.e(), amVar.d());
                } else if (iB == 2) {
                    amVar.a(str);
                }
            }
            zA = amVar.a();
        }
        return zA;
    }

    @Override // com.google.android.gms.common.internal.i
    protected final void b(i.a aVar, ServiceConnection serviceConnection, String str) {
        q.a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f5116a) {
            am amVar = this.f5116a.get(aVar);
            if (amVar == null) {
                String strValueOf = String.valueOf(aVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(strValueOf);
                throw new IllegalStateException(sb.toString());
            }
            if (!amVar.a(serviceConnection)) {
                String strValueOf2 = String.valueOf(aVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(strValueOf2);
                throw new IllegalStateException(sb2.toString());
            }
            amVar.a(serviceConnection, str);
            if (amVar.c()) {
                this.f5118c.sendMessageDelayed(this.f5118c.obtainMessage(0, aVar), this.e);
            }
        }
    }
}

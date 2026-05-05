package com.google.android.gms.common.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.google.android.gms.common.internal.ao;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.common.util.e;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f5070a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile a f5071b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f5072c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<ServiceConnection, ServiceConnection> f5073d = new ConcurrentHashMap<>();

    public static a a() {
        if (f5071b == null) {
            synchronized (f5070a) {
                if (f5071b == null) {
                    f5071b = new a();
                }
            }
        }
        return (a) q.a(f5071b);
    }

    private a() {
    }

    public final boolean a(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        return a(context, str, intent, serviceConnection, i, true);
    }

    private final boolean a(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, boolean z) {
        ComponentName component = intent.getComponent();
        if (component == null ? false : e.a(context, component.getPackageName())) {
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
            return false;
        }
        if (a(serviceConnection)) {
            ServiceConnection serviceConnectionPutIfAbsent = this.f5073d.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnectionPutIfAbsent != null && serviceConnection != serviceConnectionPutIfAbsent) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
            }
            try {
                boolean zBindService = context.bindService(intent, serviceConnection, i);
                return !zBindService ? zBindService : zBindService;
            } finally {
                this.f5073d.remove(serviceConnection, serviceConnection);
            }
        }
        return context.bindService(intent, serviceConnection, i);
    }

    public boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return a(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    public void a(Context context, ServiceConnection serviceConnection) {
        if (a(serviceConnection) && this.f5073d.containsKey(serviceConnection)) {
            try {
                try {
                    context.unbindService(this.f5073d.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException unused) {
                }
            } finally {
                this.f5073d.remove(serviceConnection);
            }
        } else {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException unused2) {
            }
        }
    }

    private static boolean a(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof ao);
    }
}

package com.google.android.gms.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.f;
import com.google.android.gms.common.g;
import com.google.android.gms.common.h;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.f.a.e;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.gms.common.a f4882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f4883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f4885d = new Object();
    private b e;
    private final Context f;
    private final boolean g;
    private final long h;

    /* JADX INFO: renamed from: com.google.android.gms.a.a.a$a, reason: collision with other inner class name */
    public static final class C0122a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4887b;

        public C0122a(String str, boolean z) {
            this.f4886a = str;
            this.f4887b = z;
        }

        public final String a() {
            return this.f4886a;
        }

        public final boolean b() {
            return this.f4887b;
        }

        public final String toString() {
            String str = this.f4886a;
            boolean z = this.f4887b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z);
            return sb.toString();
        }
    }

    static class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CountDownLatch f4888a = new CountDownLatch(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f4889b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference<a> f4890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f4891d;

        public b(a aVar, long j) {
            this.f4890c = new WeakReference<>(aVar);
            this.f4891d = j;
            start();
        }

        private final void a() {
            a aVar = this.f4890c.get();
            if (aVar != null) {
                aVar.b();
                this.f4889b = true;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (this.f4888a.await(this.f4891d, TimeUnit.MILLISECONDS)) {
                    return;
                }
                a();
            } catch (InterruptedException unused) {
                a();
            }
        }
    }

    private a(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        q.a(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f = context;
        this.f4884c = false;
        this.h = j;
        this.g = z2;
    }

    public static C0122a a(Context context) throws IllegalStateException, IOException, g, h {
        c cVar = new c(context);
        boolean zA = cVar.a("gads:ad_id_app_context:enabled", false);
        float fA = cVar.a("gads:ad_id_app_context:ping_ratio", 0.0f);
        String strA = cVar.a("gads:ad_id_use_shared_preference:experiment_id", BuildConfig.FLAVOR);
        a aVar = new a(context, -1L, zA, cVar.a("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.b(false);
            C0122a c0122aA = aVar.a();
            aVar.a(c0122aA, zA, fA, SystemClock.elapsedRealtime() - jElapsedRealtime, strA, null);
            return c0122aA;
        } finally {
        }
    }

    private static com.google.android.gms.common.a a(Context context, boolean z) throws IOException, g, h {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int iB = f.b().b(context, 12451000);
            if (iB != 0 && iB != 2) {
                throw new IOException("Google Play services not available");
            }
            String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
            com.google.android.gms.common.a aVar = new com.google.android.gms.common.a();
            Intent intent = new Intent(str);
            intent.setPackage("com.google.android.gms");
            try {
                if (com.google.android.gms.common.b.a.a().a(context, intent, aVar, 1)) {
                    return aVar;
                }
                throw new IOException("Connection failure");
            } catch (Throwable th) {
                throw new IOException(th);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new g(9);
        }
    }

    private static e a(Context context, com.google.android.gms.common.a aVar) throws IOException {
        try {
            return com.google.android.gms.f.a.f.a(aVar.a(10000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    public static void a(boolean z) {
    }

    private final boolean a(C0122a c0122a, boolean z, float f, long j, String str, Throwable th) {
        if (Math.random() > f) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", z ? "1" : "0");
        if (c0122a != null) {
            map.put("limit_ad_tracking", c0122a.b() ? "1" : "0");
        }
        if (c0122a != null && c0122a.a() != null) {
            map.put("ad_id_size", Integer.toString(c0122a.a().length()));
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            map.put("experiment_id", str);
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j));
        new com.google.android.gms.a.a.b(this, map).start();
        return true;
    }

    private final void b(boolean z) throws IllegalStateException, IOException, g, h {
        q.c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4884c) {
                b();
            }
            com.google.android.gms.common.a aVarA = a(this.f, this.g);
            this.f4882a = aVarA;
            this.f4883b = a(this.f, aVarA);
            this.f4884c = true;
            if (z) {
                c();
            }
        }
    }

    private final void c() {
        synchronized (this.f4885d) {
            b bVar = this.e;
            if (bVar != null) {
                bVar.f4888a.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.h > 0) {
                this.e = new b(this, this.h);
            }
        }
    }

    public C0122a a() throws IOException {
        C0122a c0122a;
        q.c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4884c) {
                q.a(this.f4882a);
                q.a(this.f4883b);
                c0122a = new C0122a(this.f4883b.a(), this.f4883b.a(true));
            } else {
                synchronized (this.f4885d) {
                    b bVar = this.e;
                    if (bVar == null || !bVar.f4889b) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    b(false);
                    if (!this.f4884c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    q.a(this.f4882a);
                    q.a(this.f4883b);
                    try {
                        c0122a = new C0122a(this.f4883b.a(), this.f4883b.a(true));
                    } catch (RemoteException e) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e2) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e2);
                }
            }
        }
        c();
        return c0122a;
    }

    public final void b() {
        q.c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f == null || this.f4882a == null) {
                return;
            }
            try {
                if (this.f4884c) {
                    com.google.android.gms.common.b.a.a().a(this.f, this.f4882a);
                }
            } catch (Throwable th) {
                Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
            }
            this.f4884c = false;
            this.f4883b = null;
            this.f4882a = null;
        }
    }

    protected void finalize() throws Throwable {
        b();
        super.finalize();
    }
}

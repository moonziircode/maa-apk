package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.au;
import com.google.android.gms.common.internal.av;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile av f5217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5218b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f5219c;

    static synchronized void a(Context context) {
        if (f5219c != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f5219c = context.getApplicationContext();
        }
    }

    static z a(String str, r rVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return b(str, rVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    private static z b(final String str, final r rVar, final boolean z, boolean z2) {
        try {
            if (f5217a == null) {
                com.google.android.gms.common.internal.q.a(f5219c);
                synchronized (f5218b) {
                    if (f5217a == null) {
                        f5217a = au.a(DynamiteModule.a(f5219c, DynamiteModule.e, "com.google.android.gms.googlecertificates").a("com.google.android.gms.common.GoogleCertificatesImpl"));
                    }
                }
            }
            com.google.android.gms.common.internal.q.a(f5219c);
            try {
                if (f5217a.a(new x(str, rVar, z, z2), com.google.android.gms.e.d.a(f5219c.getPackageManager()))) {
                    return z.a();
                }
                return z.a((Callable<String>) new Callable(z, str, rVar) { // from class: com.google.android.gms.common.s

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private final boolean f5221a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final String f5222b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final r f5223c;

                    {
                        this.f5221a = z;
                        this.f5222b = str;
                        this.f5223c = rVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z3 = this.f5221a;
                        String str2 = this.f5222b;
                        r rVar2 = this.f5223c;
                        return z.a(str2, rVar2, z3, !z3 && q.b(str2, rVar2, true, false).f5259a);
                    }
                });
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return z.a("module call", e);
            }
        } catch (DynamiteModule.a e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            String strValueOf = String.valueOf(e2.getMessage());
            return z.a(strValueOf.length() != 0 ? "module init: ".concat(strValueOf) : new String("module init: "), e2);
        }
    }
}

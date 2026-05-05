package com.google.android.gms.common;

import android.util.Log;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z f5258b = new z(true, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f5259a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Throwable f5261d;

    z(boolean z, String str, Throwable th) {
        this.f5259a = z;
        this.f5260c = str;
        this.f5261d = th;
    }

    static z a() {
        return f5258b;
    }

    static z a(Callable<String> callable) {
        return new ab(callable);
    }

    static z a(String str) {
        return new z(false, str, null);
    }

    static z a(String str, Throwable th) {
        return new z(false, str, th);
    }

    String b() {
        return this.f5260c;
    }

    final void c() {
        if (this.f5259a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f5261d != null) {
            Log.d("GoogleCertificatesRslt", b(), this.f5261d);
        } else {
            Log.d("GoogleCertificatesRslt", b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str, r rVar, boolean z, boolean z2) {
        String str2 = z2 ? "debug cert rejected" : "not allowed";
        StringBuilder sb = new StringBuilder(14);
        sb.append("12451009.false");
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", str2, str, com.google.android.gms.common.util.k.a(((MessageDigest) com.google.android.gms.common.internal.q.a(com.google.android.gms.common.util.a.a("SHA-1"))).digest(rVar.c())), Boolean.valueOf(z), sb.toString());
    }
}

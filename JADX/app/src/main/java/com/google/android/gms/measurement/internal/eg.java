package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
public final class eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ey f7753a;

    eg(jw jwVar) {
        this.f7753a = jwVar.m();
    }

    final boolean a() {
        try {
            com.google.android.gms.common.c.b bVarA = com.google.android.gms.common.c.c.a(this.f7753a.O_());
            if (bVarA != null) {
                return bVarA.b("com.android.vending", 128).versionCode >= 80837300;
            }
            this.f7753a.y_().h().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.f7753a.y_().h().a("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}

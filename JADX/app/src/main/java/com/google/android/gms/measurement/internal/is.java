package com.google.android.gms.measurement.internal;

import android.util.Pair;
import com.google.android.gms.a.a.a;
import com.karumi.dexter.BuildConfig;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class is extends jm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dy f8047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dy f8048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dy f8049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dy f8050d;
    public final dy e;
    private String g;
    private boolean h;
    private long i;

    is(jw jwVar) {
        super(jwVar);
        ec ecVarM = this.s.m();
        ecVarM.getClass();
        this.f8047a = new dy(ecVarM, "last_delete_stale", 0L);
        ec ecVarM2 = this.s.m();
        ecVarM2.getClass();
        this.f8048b = new dy(ecVarM2, "backoff", 0L);
        ec ecVarM3 = this.s.m();
        ecVarM3.getClass();
        this.f8049c = new dy(ecVarM3, "last_upload", 0L);
        ec ecVarM4 = this.s.m();
        ecVarM4.getClass();
        this.f8050d = new dy(ecVarM4, "last_upload_attempt", 0L);
        ec ecVarM5 = this.s.m();
        ecVarM5.getClass();
        this.e = new dy(ecVarM5, "midnight_offset", 0L);
    }

    @Deprecated
    final Pair<String, Boolean> a(String str) {
        u_();
        long jB = this.s.c().b();
        String str2 = this.g;
        if (str2 != null && jB < this.i) {
            return new Pair<>(str2, Boolean.valueOf(this.h));
        }
        this.i = jB + this.s.f().c(str, da.f7676a);
        com.google.android.gms.a.a.a.a(true);
        try {
            a.C0122a c0122aA = com.google.android.gms.a.a.a.a(this.s.O_());
            this.g = BuildConfig.FLAVOR;
            String strA = c0122aA.a();
            if (strA != null) {
                this.g = strA;
            }
            this.h = c0122aA.b();
        } catch (Exception e) {
            this.s.y_().J_().a("Unable to get advertising id", e);
            this.g = BuildConfig.FLAVOR;
        }
        com.google.android.gms.a.a.a.a(false);
        return new Pair<>(this.g, Boolean.valueOf(this.h));
    }

    final Pair<String, Boolean> a(String str, h hVar) {
        return hVar.d() ? a(str) : new Pair<>(BuildConfig.FLAVOR, false);
    }

    @Deprecated
    final String b(String str) {
        u_();
        String str2 = (String) a(str).first;
        MessageDigest messageDigestE = kd.e("MD5");
        if (messageDigestE == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestE.digest(str2.getBytes())));
    }

    @Override // com.google.android.gms.measurement.internal.jm
    protected final boolean m() {
        return false;
    }
}

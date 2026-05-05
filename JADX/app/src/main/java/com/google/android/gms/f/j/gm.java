package com.google.android.gms.f.j;

import android.content.Context;
import android.net.Uri;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class gm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f5978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Uri f5979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f5980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f5981d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;
    final gt<Context, Boolean> i;

    public gm(Uri uri) {
        this(null, uri, BuildConfig.FLAVOR, BuildConfig.FLAVOR, false, false, false, false, null);
    }

    private gm(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, gt<Context, Boolean> gtVar) {
        this.f5978a = null;
        this.f5979b = uri;
        this.f5980c = BuildConfig.FLAVOR;
        this.f5981d = BuildConfig.FLAVOR;
        this.e = z;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = null;
    }

    public final gm a() {
        if (this.f5980c.isEmpty()) {
            return new gm(null, this.f5979b, this.f5980c, this.f5981d, true, false, false, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final gp<Double> a(String str, double d2) {
        return new gk(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final gp<Long> a(String str, long j) {
        return new gi(this, str, Long.valueOf(j), true);
    }

    public final gp<String> a(String str, String str2) {
        return new gl(this, str, str2, true);
    }

    public final gp<Boolean> a(String str, boolean z) {
        return new gj(this, str, Boolean.valueOf(z), true);
    }
}

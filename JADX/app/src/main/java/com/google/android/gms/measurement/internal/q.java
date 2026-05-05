package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f8176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f8177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f8178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f8179d;
    final long e;
    final long f;
    final long g;
    final Long h;
    final Long i;
    final Long j;
    final Boolean k;

    q(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(str2);
        com.google.android.gms.common.internal.q.b(j >= 0);
        com.google.android.gms.common.internal.q.b(j2 >= 0);
        com.google.android.gms.common.internal.q.b(j3 >= 0);
        com.google.android.gms.common.internal.q.b(j5 >= 0);
        this.f8176a = str;
        this.f8177b = str2;
        this.f8178c = j;
        this.f8179d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = l;
        this.i = l2;
        this.j = l3;
        this.k = bool;
    }

    final q a(long j) {
        return new q(this.f8176a, this.f8177b, this.f8178c, this.f8179d, this.e, j, this.g, this.h, this.i, this.j, this.k);
    }

    final q a(long j, long j2) {
        return new q(this.f8176a, this.f8177b, this.f8178c, this.f8179d, this.e, this.f, j, Long.valueOf(j2), this.i, this.j, this.k);
    }

    final q a(Long l, Long l2, Boolean bool) {
        return new q(this.f8176a, this.f8177b, this.f8178c, this.f8179d, this.e, this.f, this.g, this.h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }
}

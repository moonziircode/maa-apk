package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f7735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ec f7736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7738d;
    private final long e;

    /* synthetic */ ea(ec ecVar, String str, long j, dz dzVar) {
        this.f7736b = ecVar;
        com.google.android.gms.common.internal.q.a("health_monitor");
        com.google.android.gms.common.internal.q.b(j > 0);
        this.f7735a = "health_monitor:start";
        this.f7737c = "health_monitor:count";
        this.f7738d = "health_monitor:value";
        this.e = j;
    }

    private final long b() {
        return this.f7736b.b().getLong(this.f7735a, 0L);
    }

    private final void c() {
        this.f7736b.u_();
        long jA = this.f7736b.s.c().a();
        SharedPreferences.Editor editorEdit = this.f7736b.b().edit();
        editorEdit.remove(this.f7737c);
        editorEdit.remove(this.f7738d);
        editorEdit.putLong(this.f7735a, jA);
        editorEdit.apply();
    }

    public final Pair<String, Long> a() {
        long jAbs;
        this.f7736b.u_();
        this.f7736b.u_();
        long jB = b();
        if (jB == 0) {
            c();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jB - this.f7736b.s.c().a());
        }
        long j = this.e;
        if (jAbs < j) {
            return null;
        }
        if (jAbs > j + j) {
            c();
            return null;
        }
        String string = this.f7736b.b().getString(this.f7738d, null);
        long j2 = this.f7736b.b().getLong(this.f7737c, 0L);
        c();
        return (string == null || j2 <= 0) ? ec.f7743a : new Pair<>(string, Long.valueOf(j2));
    }

    public final void a(String str, long j) {
        this.f7736b.u_();
        if (b() == 0) {
            c();
        }
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        long j2 = this.f7736b.b().getLong(this.f7737c, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = this.f7736b.b().edit();
            editorEdit.putString(this.f7738d, str);
            editorEdit.putLong(this.f7737c, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = this.f7736b.s.u().h().nextLong();
        long j3 = j2 + 1;
        long j4 = Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = this.f7736b.b().edit();
        if ((jNextLong & Long.MAX_VALUE) < j4) {
            editorEdit2.putString(this.f7738d, str);
        }
        editorEdit2.putLong(this.f7737c, j3);
        editorEdit2.apply();
    }
}

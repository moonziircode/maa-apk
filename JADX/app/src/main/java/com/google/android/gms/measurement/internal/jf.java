package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.f.j.mz;

/* JADX INFO: loaded from: classes.dex */
final class jf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jg f8077a;

    jf(jg jgVar) {
        this.f8077a = jgVar;
    }

    final void a() {
        this.f8077a.u_();
        if (this.f8077a.s.m().a(this.f8077a.s.c().a())) {
            this.f8077a.s.m().g.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.f8077a.s.y_().h().a("Detected application was in foreground");
                b(this.f8077a.s.c().a(), false);
            }
        }
    }

    final void a(long j, boolean z) {
        this.f8077a.u_();
        this.f8077a.d();
        if (this.f8077a.s.m().a(j)) {
            this.f8077a.s.m().g.a(true);
        }
        this.f8077a.s.m().j.a(j);
        if (this.f8077a.s.m().g.a()) {
            b(j, z);
        }
    }

    final void b(long j, boolean z) {
        this.f8077a.u_();
        if (this.f8077a.s.D()) {
            this.f8077a.s.m().j.a(j);
            this.f8077a.s.y_().h().a("Session started, time", Long.valueOf(this.f8077a.s.c().b()));
            Long lValueOf = Long.valueOf(j / 1000);
            this.f8077a.s.p().a("auto", "_sid", lValueOf, j);
            this.f8077a.s.m().g.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            if (this.f8077a.s.f().e(null, da.ae) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.f8077a.s.p().a("auto", "_s", j, bundle);
            mz.c();
            if (this.f8077a.s.f().e(null, da.ai)) {
                String strA = this.f8077a.s.m().o.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                this.f8077a.s.p().a("auto", "_ssr", j, bundle2);
            }
        }
    }
}

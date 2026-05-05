package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cd extends de {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f7650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Integer> f7651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7652c;

    public cd(ey eyVar) {
        super(eyVar);
        this.f7651b = new androidx.b.a();
        this.f7650a = new androidx.b.a();
    }

    private final void a(long j, hk hkVar) {
        if (hkVar == null) {
            this.s.y_().h().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.s.y_().h().a("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        kd.a(hkVar, bundle, true);
        this.s.p().c("am", "_xa", bundle);
    }

    static /* synthetic */ void a(cd cdVar, String str, long j) {
        cdVar.u_();
        com.google.android.gms.common.internal.q.a(str);
        if (cdVar.f7651b.isEmpty()) {
            cdVar.f7652c = j;
        }
        Integer num = cdVar.f7651b.get(str);
        if (num != null) {
            cdVar.f7651b.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (cdVar.f7651b.size() >= 100) {
            cdVar.s.y_().i().a("Too many ads visible");
        } else {
            cdVar.f7651b.put(str, 1);
            cdVar.f7650a.put(str, Long.valueOf(j));
        }
    }

    private final void a(String str, long j, hk hkVar) {
        if (hkVar == null) {
            this.s.y_().h().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.s.y_().h().a("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        kd.a(hkVar, bundle, true);
        this.s.p().c("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(long j) {
        Iterator<String> it = this.f7650a.keySet().iterator();
        while (it.hasNext()) {
            this.f7650a.put(it.next(), Long.valueOf(j));
        }
        if (this.f7650a.isEmpty()) {
            return;
        }
        this.f7652c = j;
    }

    static /* synthetic */ void b(cd cdVar, String str, long j) {
        cdVar.u_();
        com.google.android.gms.common.internal.q.a(str);
        Integer num = cdVar.f7651b.get(str);
        if (num == null) {
            cdVar.s.y_().K_().a("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        hk hkVarA = cdVar.s.r().a(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            cdVar.f7651b.put(str, Integer.valueOf(iIntValue));
            return;
        }
        cdVar.f7651b.remove(str);
        Long l = cdVar.f7650a.get(str);
        if (l == null) {
            cdVar.s.y_().K_().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = l.longValue();
            cdVar.f7650a.remove(str);
            cdVar.a(str, j - jLongValue, hkVarA);
        }
        if (cdVar.f7651b.isEmpty()) {
            long j2 = cdVar.f7652c;
            if (j2 == 0) {
                cdVar.s.y_().K_().a("First ad exposure time was never set");
            } else {
                cdVar.a(j - j2, hkVarA);
                cdVar.f7652c = 0L;
            }
        }
    }

    public final void a(long j) {
        hk hkVarA = this.s.r().a(false);
        for (String str : this.f7650a.keySet()) {
            a(str, j - this.f7650a.get(str).longValue(), hkVarA);
        }
        if (!this.f7650a.isEmpty()) {
            a(j - this.f7652c, hkVarA);
        }
        b(j);
    }

    public final void a(String str, long j) {
        if (str == null || str.length() == 0) {
            this.s.y_().K_().a("Ad unit id must be a non-empty string");
        } else {
            this.s.z_().b(new a(this, str, j));
        }
    }

    public final void b(String str, long j) {
        if (str == null || str.length() == 0) {
            this.s.y_().K_().a("Ad unit id must be a non-empty string");
        } else {
            this.s.z_().b(new ab(this, str, j));
        }
    }
}

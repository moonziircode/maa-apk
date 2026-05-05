package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.f.j.oo;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class fr extends dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jw f7845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f7846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7847c;

    public fr(jw jwVar, String str) {
        com.google.android.gms.common.internal.q.a(jwVar);
        this.f7845a = jwVar;
        this.f7847c = null;
    }

    private final void a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.f7845a.y_().K_().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.f7846b == null) {
                    this.f7846b = Boolean.valueOf("com.google.android.gms".equals(this.f7847c) || com.google.android.gms.common.util.p.a(this.f7845a.O_(), Binder.getCallingUid()) || com.google.android.gms.common.k.a(this.f7845a.O_()).a(Binder.getCallingUid()));
                }
                if (this.f7846b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                this.f7845a.y_().K_().a("Measurement Service called with invalid calling package. appId", dn.a(str));
                throw e;
            }
        }
        if (this.f7847c == null && com.google.android.gms.common.j.a(this.f7845a.O_(), Binder.getCallingUid(), str)) {
            this.f7847c = str;
        }
        if (str.equals(this.f7847c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    private final void b(kk kkVar, boolean z) {
        com.google.android.gms.common.internal.q.a(kkVar);
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        a(kkVar.f8140a, false);
        this.f7845a.r().a(kkVar.f8141b, kkVar.q, kkVar.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(u uVar, kk kkVar) {
        this.f7845a.s();
        this.f7845a.a(uVar, kkVar);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final String a(kk kkVar) {
        b(kkVar, false);
        return this.f7845a.b(kkVar);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<jz> a(kk kkVar, boolean z) {
        b(kkVar, false);
        String str = kkVar.f8140a;
        com.google.android.gms.common.internal.q.a(str);
        try {
            List<kb> list = (List) this.f7845a.z_().a(new fo(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (kb kbVar : list) {
                if (z || !kd.h(kbVar.f8122c)) {
                    arrayList.add(new jz(kbVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f7845a.y_().K_().a("Failed to get user properties. appId", dn.a(kkVar.f8140a), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<c> a(String str, String str2, kk kkVar) {
        b(kkVar, false);
        String str3 = kkVar.f8140a;
        com.google.android.gms.common.internal.q.a(str3);
        try {
            return (List) this.f7845a.z_().a(new fe(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f7845a.y_().K_().a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<c> a(String str, String str2, String str3) {
        a(str, true);
        try {
            return (List) this.f7845a.z_().a(new ff(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f7845a.y_().K_().a("Failed to get conditional user properties as", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<jz> a(String str, String str2, String str3, boolean z) {
        a(str, true);
        try {
            List<kb> list = (List) this.f7845a.z_().a(new fd(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (kb kbVar : list) {
                if (z || !kd.h(kbVar.f8122c)) {
                    arrayList.add(new jz(kbVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f7845a.y_().K_().a("Failed to get user properties as. appId", dn.a(str), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<jz> a(String str, String str2, boolean z, kk kkVar) {
        b(kkVar, false);
        String str3 = kkVar.f8140a;
        com.google.android.gms.common.internal.q.a(str3);
        try {
            List<kb> list = (List) this.f7845a.z_().a(new fc(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (kb kbVar : list) {
                if (z || !kd.h(kbVar.f8122c)) {
                    arrayList.add(new jz(kbVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f7845a.y_().K_().a("Failed to query user properties. appId", dn.a(kkVar.f8140a), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(long j, String str, String str2, String str3) {
        a(new fq(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(final Bundle bundle, kk kkVar) {
        b(kkVar, false);
        final String str = kkVar.f8140a;
        com.google.android.gms.common.internal.q.a(str);
        a(new Runnable() { // from class: com.google.android.gms.measurement.internal.ez
            @Override // java.lang.Runnable
            public final void run() {
                this.f7791a.a(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(c cVar) {
        com.google.android.gms.common.internal.q.a(cVar);
        com.google.android.gms.common.internal.q.a(cVar.f7645c);
        com.google.android.gms.common.internal.q.a(cVar.f7643a);
        a(cVar.f7643a, true);
        a(new fb(this, new c(cVar)));
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(c cVar, kk kkVar) {
        com.google.android.gms.common.internal.q.a(cVar);
        com.google.android.gms.common.internal.q.a(cVar.f7645c);
        b(kkVar, false);
        c cVar2 = new c(cVar);
        cVar2.f7643a = kkVar.f8140a;
        a(new fa(this, cVar2, kkVar));
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(jz jzVar, kk kkVar) {
        com.google.android.gms.common.internal.q.a(jzVar);
        b(kkVar, false);
        a(new fn(this, jzVar, kkVar));
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(u uVar, kk kkVar) {
        com.google.android.gms.common.internal.q.a(uVar);
        b(kkVar, false);
        a(new fk(this, uVar, kkVar));
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(u uVar, String str, String str2) {
        com.google.android.gms.common.internal.q.a(uVar);
        com.google.android.gms.common.internal.q.a(str);
        a(str, true);
        a(new fl(this, uVar, str));
    }

    final void a(Runnable runnable) {
        com.google.android.gms.common.internal.q.a(runnable);
        if (this.f7845a.z_().d()) {
            runnable.run();
        } else {
            this.f7845a.z_().b(runnable);
        }
    }

    public final /* synthetic */ void a(String str, Bundle bundle) {
        k kVarG = this.f7845a.g();
        kVarG.u_();
        kVarG.v();
        byte[] bArrAk = kVarG.f.q().a(new p(kVarG.s, BuildConfig.FLAVOR, str, "dep", 0L, 0L, bundle)).ak();
        kVarG.s.y_().h().a("Saving default event parameters, appId, data size", kVarG.s.j().a(str), Integer.valueOf(bArrAk.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrAk);
        try {
            if (kVarG.w_().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                kVarG.s.y_().K_().a("Failed to insert default event parameters (got -1). appId", dn.a(str));
            }
        } catch (SQLiteException e) {
            kVarG.s.y_().K_().a("Error storing default event parameters. appId", dn.a(str), e);
        }
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final byte[] a(u uVar, String str) {
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(uVar);
        a(str, true);
        this.f7845a.y_().J_().a("Log and bundle. event", this.f7845a.h().a(uVar.f8183a));
        long jC = this.f7845a.c().c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f7845a.z_().b(new fm(this, uVar, str)).get();
            if (bArr == null) {
                this.f7845a.y_().K_().a("Log and bundle returned null. appId", dn.a(str));
                bArr = new byte[0];
            }
            this.f7845a.y_().J_().a("Log and bundle processed. event, size, time_ms", this.f7845a.h().a(uVar.f8183a), Integer.valueOf(bArr.length), Long.valueOf((this.f7845a.c().c() / 1000000) - jC));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f7845a.y_().K_().a("Failed to log and bundle. appId, event, error", dn.a(str), this.f7845a.h().a(uVar.f8183a), e);
            return null;
        }
    }

    final u b(u uVar, kk kkVar) {
        s sVar;
        if ("_cmp".equals(uVar.f8183a) && (sVar = uVar.f8184b) != null && sVar.a() != 0) {
            String strD = uVar.f8184b.d("_cis");
            if ("referrer broadcast".equals(strD) || "referrer API".equals(strD)) {
                this.f7845a.y_().g().a("Event has been filtered ", uVar.toString());
                return new u("_cmpx", uVar.f8184b, uVar.f8185c, uVar.f8186d);
            }
        }
        return uVar;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void b(kk kkVar) {
        b(kkVar, false);
        a(new fp(this, kkVar));
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void c(kk kkVar) {
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        a(kkVar.f8140a, false);
        a(new fh(this, kkVar));
    }

    final void c(u uVar, kk kkVar) {
        if (!this.f7845a.l().f(kkVar.f8140a)) {
            d(uVar, kkVar);
            return;
        }
        this.f7845a.y_().h().a("EES config found for", kkVar.f8140a);
        ep epVarL = this.f7845a.l();
        String str = kkVar.f8140a;
        oo.c();
        com.google.android.gms.f.j.bc bcVarA = null;
        if (epVarL.s.f().e(null, da.av) && !TextUtils.isEmpty(str)) {
            bcVarA = epVarL.f7766a.a(str);
        }
        if (bcVarA == null) {
            this.f7845a.y_().h().a("EES not loaded for", kkVar.f8140a);
            d(uVar, kkVar);
            return;
        }
        try {
            Map<String, Object> mapA = jy.a(uVar.f8184b.b(), true);
            String strA = fw.a(uVar.f8183a);
            if (strA == null) {
                strA = uVar.f8183a;
            }
            if (bcVarA.a(new com.google.android.gms.f.j.b(strA, uVar.f8186d, mapA))) {
                if (bcVarA.d()) {
                    this.f7845a.y_().h().a("EES edited event", uVar.f8183a);
                    d(jy.a(bcVarA.a().b()), kkVar);
                } else {
                    d(uVar, kkVar);
                }
                if (bcVarA.c()) {
                    for (com.google.android.gms.f.j.b bVar : bcVarA.a().c()) {
                        this.f7845a.y_().h().a("EES logging created event", bVar.c());
                        d(jy.a(bVar), kkVar);
                    }
                    return;
                }
                return;
            }
        } catch (com.google.android.gms.f.j.bx unused) {
            this.f7845a.y_().K_().a("EES error. appId, eventName", kkVar.f8141b, uVar.f8183a);
        }
        this.f7845a.y_().h().a("EES was not applied to event", uVar.f8183a);
        d(uVar, kkVar);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void d(kk kkVar) {
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        com.google.android.gms.common.internal.q.a(kkVar.v);
        fj fjVar = new fj(this, kkVar);
        com.google.android.gms.common.internal.q.a(fjVar);
        if (this.f7845a.z_().d()) {
            fjVar.run();
        } else {
            this.f7845a.z_().c(fjVar);
        }
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void e(kk kkVar) {
        b(kkVar, false);
        a(new fi(this, kkVar));
    }
}

package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ir extends ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final iq f8043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private dd f8044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Boolean f8045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f8046d;
    private final jh e;
    private final List<Runnable> f;
    private final n g;

    protected ir(ey eyVar) {
        super(eyVar);
        this.f = new ArrayList();
        this.e = new jh(eyVar.c());
        this.f8043a = new iq(this);
        this.f8046d = new ia(this, eyVar);
        this.g = new ic(this, eyVar);
    }

    static /* synthetic */ void a(ir irVar, ComponentName componentName) {
        irVar.u_();
        if (irVar.f8044b != null) {
            irVar.f8044b = null;
            irVar.s.y_().h().a("Disconnected from device MeasurementService", componentName);
            irVar.u_();
            irVar.g();
        }
    }

    private final void a(Runnable runnable) throws IllegalStateException {
        u_();
        if (q()) {
            runnable.run();
            return;
        }
        int size = this.f.size();
        this.s.f();
        if (size >= 1000) {
            this.s.y_().K_().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.f.add(runnable);
        this.g.a(60000L);
        g();
    }

    private final kk b(boolean z) {
        Pair<String, Long> pairA;
        this.s.D_();
        df dfVarH = this.s.h();
        String string = null;
        if (z) {
            dn dnVarY_ = this.s.y_();
            if (dnVarY_.s.m().f7744b != null && (pairA = dnVarY_.s.m().f7744b.a()) != null && pairA != ec.f7743a) {
                String strValueOf = String.valueOf(pairA.second);
                String str = (String) pairA.first;
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length());
                sb.append(strValueOf);
                sb.append(":");
                sb.append(str);
                string = sb.toString();
            }
        }
        return dfVarH.a(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        u_();
        this.s.y_().h().a("Processing queued up service tasks", Integer.valueOf(this.f.size()));
        Iterator<Runnable> it = this.f.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (RuntimeException e) {
                this.s.y_().K_().a("Task exception while flushing queue", e);
            }
        }
        this.f.clear();
        this.g.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        u_();
        this.e.b();
        n nVar = this.f8046d;
        this.s.f();
        nVar.a(da.I.a(null).longValue());
    }

    private final boolean v() {
        this.s.D_();
        return true;
    }

    public final void a(Bundle bundle) {
        u_();
        k();
        a(new hz(this, b(false), bundle));
    }

    public final void a(com.google.android.gms.f.j.bi biVar) {
        u_();
        k();
        a(new hw(this, b(false), biVar));
    }

    public final void a(com.google.android.gms.f.j.bi biVar, u uVar, String str) {
        u_();
        k();
        if (this.s.u().a(12451000) == 0) {
            a(new ib(this, uVar, str, biVar));
        } else {
            this.s.y_().i().a("Not bundling data. Service unavailable or out of date");
            this.s.u().a(biVar, new byte[0]);
        }
    }

    protected final void a(com.google.android.gms.f.j.bi biVar, String str, String str2) {
        u_();
        k();
        a(new ij(this, str, str2, b(false), biVar));
    }

    protected final void a(com.google.android.gms.f.j.bi biVar, String str, String str2, boolean z) {
        u_();
        k();
        a(new hs(this, str, str2, b(false), z, biVar));
    }

    protected final void a(c cVar) {
        com.google.android.gms.common.internal.q.a(cVar);
        u_();
        k();
        this.s.D_();
        a(new ig(this, true, b(true), this.s.i().a(cVar), new c(cVar), cVar));
    }

    protected final void a(dd ddVar) {
        u_();
        com.google.android.gms.common.internal.q.a(ddVar);
        this.f8044b = ddVar;
        u();
        t();
    }

    final void a(dd ddVar, com.google.android.gms.common.internal.a.a aVar, kk kkVar) {
        int size;
        u_();
        k();
        v();
        this.s.f();
        int i = 0;
        int i2 = 100;
        while (i < 1001 && i2 == 100) {
            ArrayList arrayList = new ArrayList();
            List<com.google.android.gms.common.internal.a.a> listA = this.s.i().a(100);
            if (listA != null) {
                arrayList.addAll(listA);
                size = listA.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList.add(aVar);
            }
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                com.google.android.gms.common.internal.a.a aVar2 = (com.google.android.gms.common.internal.a.a) arrayList.get(i3);
                if (aVar2 instanceof u) {
                    try {
                        ddVar.a((u) aVar2, kkVar);
                    } catch (RemoteException e) {
                        this.s.y_().K_().a("Failed to send event to the service", e);
                    }
                } else if (aVar2 instanceof jz) {
                    try {
                        ddVar.a((jz) aVar2, kkVar);
                    } catch (RemoteException e2) {
                        this.s.y_().K_().a("Failed to send user property to the service", e2);
                    }
                } else if (aVar2 instanceof c) {
                    try {
                        ddVar.a((c) aVar2, kkVar);
                    } catch (RemoteException e3) {
                        this.s.y_().K_().a("Failed to send conditional user property to the service", e3);
                    }
                } else {
                    this.s.y_().K_().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i++;
            i2 = size;
        }
    }

    protected final void a(hk hkVar) {
        u_();
        k();
        a(new hy(this, hkVar));
    }

    protected final void a(jz jzVar) {
        u_();
        k();
        v();
        a(new ht(this, b(true), this.s.i().a(jzVar), jzVar));
    }

    protected final void a(u uVar, String str) {
        com.google.android.gms.common.internal.q.a(uVar);
        u_();
        k();
        v();
        a(new Cif(this, true, b(true), this.s.i().a(uVar), uVar, str));
    }

    public final void a(AtomicReference<String> atomicReference) {
        u_();
        k();
        a(new hv(this, atomicReference, b(false)));
    }

    protected final void a(AtomicReference<List<c>> atomicReference, String str, String str2, String str3) {
        u_();
        k();
        a(new ii(this, atomicReference, null, str2, str3, b(false)));
    }

    protected final void a(AtomicReference<List<jz>> atomicReference, String str, String str2, String str3, boolean z) {
        u_();
        k();
        a(new ik(this, atomicReference, null, str2, str3, b(false), z));
    }

    protected final void a(boolean z) {
        u_();
        k();
        if (z) {
            v();
            this.s.i().H_();
        }
        if (r()) {
            a(new ie(this, b(false)));
        }
    }

    final Boolean d() {
        return this.f8045c;
    }

    protected final void f() {
        u_();
        k();
        kk kkVarB = b(true);
        this.s.i().d();
        a(new hx(this, kkVarB));
    }

    final void g() {
        u_();
        k();
        if (q()) {
            return;
        }
        if (s()) {
            this.f8043a.a();
            return;
        }
        if (this.s.f().j()) {
            return;
        }
        this.s.D_();
        List<ResolveInfo> listQueryIntentServices = this.s.O_().getPackageManager().queryIntentServices(new Intent().setClassName(this.s.O_(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            this.s.y_().K_().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextO_ = this.s.O_();
        this.s.D_();
        intent.setComponent(new ComponentName(contextO_, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f8043a.a(intent);
    }

    public final void h() {
        u_();
        k();
        this.f8043a.b();
        try {
            com.google.android.gms.common.b.a.a().a(this.s.O_(), this.f8043a);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f8044b = null;
    }

    @Override // com.google.android.gms.measurement.internal.ef
    protected final boolean j() {
        return false;
    }

    protected final void o() {
        u_();
        k();
        kk kkVarB = b(false);
        v();
        this.s.i().H_();
        a(new hu(this, kkVarB));
    }

    protected final void p() {
        u_();
        k();
        a(new id(this, b(true)));
    }

    public final boolean q() {
        u_();
        k();
        return this.f8044b != null;
    }

    final boolean r() {
        u_();
        k();
        return !s() || this.s.u().d() >= da.ao.a(null).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean s() {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.ir.s():boolean");
    }
}

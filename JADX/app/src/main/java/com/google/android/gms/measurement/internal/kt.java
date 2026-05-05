package com.google.android.gms.measurement.internal;

import com.google.android.gms.f.j.ng;

/* JADX INFO: loaded from: classes.dex */
final class kt extends ks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ku f8157a;
    private final com.google.android.gms.f.j.dk h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    kt(ku kuVar, String str, int i, com.google.android.gms.f.j.dk dkVar) {
        super(str, i);
        this.f8157a = kuVar;
        this.h = dkVar;
    }

    @Override // com.google.android.gms.measurement.internal.ks
    final int a() {
        return this.h.a();
    }

    final boolean a(Long l, Long l2, com.google.android.gms.f.j.fb fbVar, boolean z) {
        ng.c();
        boolean zE = this.f8157a.s.f().e(this.f8154b, da.W);
        boolean zF = this.h.f();
        boolean zG = this.h.g();
        boolean zH = this.h.h();
        boolean z2 = zF || zG || zH;
        Boolean boolA = null;
        boolA = null;
        boolA = null;
        boolA = null;
        boolA = null;
        if (z && !z2) {
            this.f8157a.s.y_().h().a("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f8155c), this.h.i() ? Integer.valueOf(this.h.a()) : null);
            return true;
        }
        com.google.android.gms.f.j.dd ddVarB = this.h.b();
        boolean zF2 = ddVarB.f();
        if (fbVar.i()) {
            if (ddVarB.h()) {
                boolA = a(a(fbVar.b(), ddVarB.c()), zF2);
            } else {
                this.f8157a.s.y_().i().a("No number filter for long property. property", this.f8157a.s.j().c(fbVar.f()));
            }
        } else if (fbVar.h()) {
            if (ddVarB.h()) {
                boolA = a(a(fbVar.a(), ddVarB.c()), zF2);
            } else {
                this.f8157a.s.y_().i().a("No number filter for double property. property", this.f8157a.s.j().c(fbVar.f()));
            }
        } else if (!fbVar.k()) {
            this.f8157a.s.y_().i().a("User property has no value, property", this.f8157a.s.j().c(fbVar.f()));
        } else if (ddVarB.j()) {
            boolA = a(a(fbVar.g(), ddVarB.d(), this.f8157a.s.y_()), zF2);
        } else if (!ddVarB.h()) {
            this.f8157a.s.y_().i().a("No string or number filter defined. property", this.f8157a.s.j().c(fbVar.f()));
        } else if (jy.a(fbVar.g())) {
            boolA = a(a(fbVar.g(), ddVarB.c()), zF2);
        } else {
            this.f8157a.s.y_().i().a("Invalid user property value for Numeric number filter. property, value", this.f8157a.s.j().c(fbVar.f()), fbVar.g());
        }
        this.f8157a.s.y_().h().a("Property filter result", boolA == null ? "null" : boolA);
        if (boolA == null) {
            return false;
        }
        this.f8156d = true;
        if (zH && !boolA.booleanValue()) {
            return true;
        }
        if (!z || this.h.f()) {
            this.e = boolA;
        }
        if (boolA.booleanValue() && z2 && fbVar.j()) {
            long jC = fbVar.c();
            if (l != null) {
                jC = l.longValue();
            }
            if (zE && this.h.f() && !this.h.g() && l2 != null) {
                jC = l2.longValue();
            }
            if (this.h.g()) {
                this.g = Long.valueOf(jC);
            } else {
                this.f = Long.valueOf(jC);
            }
        }
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.ks
    final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.ks
    final boolean c() {
        return true;
    }
}

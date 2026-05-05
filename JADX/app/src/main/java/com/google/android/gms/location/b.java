package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.google.android.gms.common.api.e<a.d.C0128d> {

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends com.google.android.gms.f.h.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.gms.j.m<Void> f7486a;

        public a(com.google.android.gms.j.m<Void> mVar) {
            this.f7486a = mVar;
        }

        @Override // com.google.android.gms.f.h.e
        public final void a(com.google.android.gms.f.h.b bVar) {
            com.google.android.gms.common.api.internal.p.a(bVar.a(), this.f7486a);
        }
    }

    public b(Activity activity) {
        super(activity, (com.google.android.gms.common.api.a<a.d>) f.f7487a, (a.d) null, (com.google.android.gms.common.api.internal.m) new com.google.android.gms.common.api.internal.a());
    }

    public b(Context context) {
        super(context, f.f7487a, (a.d) null, new com.google.android.gms.common.api.internal.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.google.android.gms.f.h.e a(com.google.android.gms.j.m<Boolean> mVar) {
        return new s(this, mVar);
    }

    public com.google.android.gms.j.l<Location> a() {
        return a((com.google.android.gms.common.api.internal.o) new p(this));
    }

    public com.google.android.gms.j.l<Void> a(LocationRequest locationRequest, d dVar, Looper looper) {
        com.google.android.gms.f.h.s sVarA = com.google.android.gms.f.h.s.a(locationRequest);
        com.google.android.gms.common.api.internal.i iVarA = com.google.android.gms.common.api.internal.j.a(dVar, com.google.android.gms.f.h.y.a(looper), d.class.getSimpleName());
        return a(new q(this, iVarA, sVarA, iVarA), new r(this, iVarA.b()));
    }

    public com.google.android.gms.j.l<Void> a(d dVar) {
        return com.google.android.gms.common.api.internal.p.a(a(com.google.android.gms.common.api.internal.j.a(dVar, d.class.getSimpleName())));
    }
}

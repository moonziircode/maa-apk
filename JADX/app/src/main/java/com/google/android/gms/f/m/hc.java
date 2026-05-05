package com.google.android.gms.f.m;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class hc implements gt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.android.datatransport.f<byte[]>> f7329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.android.datatransport.f<byte[]>> f7330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gn f7331c;

    public hc(Context context, gn gnVar) {
        this.f7331c = gnVar;
        com.google.android.datatransport.runtime.q.a(context);
        final com.google.android.datatransport.g gVarA = com.google.android.datatransport.runtime.q.a().a(com.google.android.datatransport.cct.a.f4604c);
        this.f7329a = new com.google.firebase.components.n(new com.google.firebase.e.b(gVarA) { // from class: com.google.android.gms.f.m.gx

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final com.google.android.datatransport.g f7322a;

            {
                this.f7322a = gVarA;
            }

            @Override // com.google.firebase.e.b
            public final Object get() {
                return this.f7322a.a("FIREBASE_ML_SDK", byte[].class, com.google.android.datatransport.b.a("json"), ha.f7327a);
            }
        });
        this.f7330b = new com.google.firebase.components.n(new com.google.firebase.e.b(gVarA) { // from class: com.google.android.gms.f.m.gy

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final com.google.android.datatransport.g f7323a;

            {
                this.f7323a = gVarA;
            }

            @Override // com.google.firebase.e.b
            public final Object get() {
                return this.f7323a.a("FIREBASE_ML_SDK", byte[].class, com.google.android.datatransport.b.a("proto"), gz.f7324a);
            }
        });
    }

    static com.google.android.datatransport.c<byte[]> a(gn gnVar, gv gvVar) {
        int iE = gnVar.e();
        int i = hb.f7328a[gnVar.d().ordinal()];
        return i != 1 ? i != 2 ? com.google.android.datatransport.c.a(gvVar.a(iE, false)) : com.google.android.datatransport.c.b(gvVar.a(iE, false)) : com.google.android.datatransport.c.c(gvVar.a(iE, false));
    }

    @Override // com.google.android.gms.f.m.gt
    public final void a(gv gvVar) {
        if (this.f7331c.e() == 0) {
            this.f7329a.get().a(a(this.f7331c, gvVar));
        } else {
            this.f7330b.get().a(a(this.f7331c, gvVar));
        }
    }
}

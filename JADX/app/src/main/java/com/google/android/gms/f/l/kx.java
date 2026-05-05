package com.google.android.gms.f.l;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class kx implements ko {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.android.datatransport.f<byte[]>> f6886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.android.datatransport.f<byte[]>> f6887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kg f6888c;

    public kx(Context context, kg kgVar) {
        this.f6888c = kgVar;
        com.google.android.datatransport.runtime.q.a(context);
        final com.google.android.datatransport.g gVarA = com.google.android.datatransport.runtime.q.a().a(com.google.android.datatransport.cct.a.f4604c);
        this.f6886a = new com.google.firebase.components.n(new com.google.firebase.e.b(gVarA) { // from class: com.google.android.gms.f.l.ks

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final com.google.android.datatransport.g f6881a;

            {
                this.f6881a = gVarA;
            }

            @Override // com.google.firebase.e.b
            public final Object get() {
                return this.f6881a.a("FIREBASE_ML_SDK", byte[].class, com.google.android.datatransport.b.a("json"), kv.f6884a);
            }
        });
        this.f6887b = new com.google.firebase.components.n(new com.google.firebase.e.b(gVarA) { // from class: com.google.android.gms.f.l.kt

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final com.google.android.datatransport.g f6882a;

            {
                this.f6882a = gVarA;
            }

            @Override // com.google.firebase.e.b
            public final Object get() {
                return this.f6882a.a("FIREBASE_ML_SDK", byte[].class, com.google.android.datatransport.b.a("proto"), ku.f6883a);
            }
        });
    }

    static com.google.android.datatransport.c<byte[]> a(kg kgVar, kq kqVar) {
        int iE = kgVar.e();
        int i = kw.f6885a[kgVar.d().ordinal()];
        return i != 1 ? i != 2 ? com.google.android.datatransport.c.a(kqVar.a(iE, false)) : com.google.android.datatransport.c.b(kqVar.a(iE, false)) : com.google.android.datatransport.c.c(kqVar.a(iE, false));
    }

    @Override // com.google.android.gms.f.l.ko
    public final void a(kq kqVar) {
        if (this.f6888c.e() == 0) {
            this.f6886a.get().a(a(this.f6888c, kqVar));
        } else {
            this.f6887b.get().a(a(this.f6888c, kqVar));
        }
    }
}

package com.google.android.gms.f.k;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ao implements ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.android.datatransport.f<byte[]>> f6322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.android.datatransport.f<byte[]>> f6323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ad f6324c;

    public ao(Context context, ad adVar) {
        this.f6324c = adVar;
        com.google.android.datatransport.runtime.q.a(context);
        final com.google.android.datatransport.g gVarA = com.google.android.datatransport.runtime.q.a().a(com.google.android.datatransport.cct.a.f4604c);
        this.f6322a = new com.google.firebase.components.n(new com.google.firebase.e.b(gVarA) { // from class: com.google.android.gms.f.k.ak

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final com.google.android.datatransport.g f6318a;

            {
                this.f6318a = gVarA;
            }

            @Override // com.google.firebase.e.b
            public final Object get() {
                return this.f6318a.a("FIREBASE_ML_SDK", byte[].class, com.google.android.datatransport.b.a("json"), an.f6321a);
            }
        });
        this.f6323b = new com.google.firebase.components.n(new com.google.firebase.e.b(gVarA) { // from class: com.google.android.gms.f.k.al

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final com.google.android.datatransport.g f6319a;

            {
                this.f6319a = gVarA;
            }

            @Override // com.google.firebase.e.b
            public final Object get() {
                return this.f6319a.a("FIREBASE_ML_SDK", byte[].class, com.google.android.datatransport.b.a("proto"), am.f6320a);
            }
        });
    }
}

package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.f;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class af extends com.google.android.gms.h.a.e implements f.a, f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a.AbstractC0126a<? extends com.google.android.gms.h.e, com.google.android.gms.h.a> f4966a = com.google.android.gms.h.b.f7407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f4968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a.AbstractC0126a<? extends com.google.android.gms.h.e, com.google.android.gms.h.a> f4969d;
    private Set<Scope> e;
    private com.google.android.gms.common.internal.e f;
    private com.google.android.gms.h.e g;
    private ai h;

    public af(Context context, Handler handler, com.google.android.gms.common.internal.e eVar) {
        this(context, handler, eVar, f4966a);
    }

    private af(Context context, Handler handler, com.google.android.gms.common.internal.e eVar, a.AbstractC0126a<? extends com.google.android.gms.h.e, com.google.android.gms.h.a> abstractC0126a) {
        this.f4967b = context;
        this.f4968c = handler;
        this.f = (com.google.android.gms.common.internal.e) com.google.android.gms.common.internal.q.a(eVar, "ClientSettings must not be null");
        this.e = eVar.c();
        this.f4969d = abstractC0126a;
    }

    public final void a(ai aiVar) {
        com.google.android.gms.h.e eVar = this.g;
        if (eVar != null) {
            eVar.a();
        }
        this.f.a(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0126a<? extends com.google.android.gms.h.e, com.google.android.gms.h.a> abstractC0126a = this.f4969d;
        Context context = this.f4967b;
        Looper looper = this.f4968c.getLooper();
        com.google.android.gms.common.internal.e eVar2 = this.f;
        this.g = (com.google.android.gms.h.e) abstractC0126a.a(context, looper, eVar2, eVar2.g(), (f.a) this, (f.b) this);
        this.h = aiVar;
        Set<Scope> set = this.e;
        if (set == null || set.isEmpty()) {
            this.f4968c.post(new ah(this));
        } else {
            this.g.B();
        }
    }

    public final void a() {
        com.google.android.gms.h.e eVar = this.g;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final void a(Bundle bundle) {
        this.g.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final void a(int i) {
        this.g.a();
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void b(com.google.android.gms.common.b bVar) {
        this.h.b(bVar);
    }

    @Override // com.google.android.gms.h.a.e, com.google.android.gms.h.a.d
    public final void a(com.google.android.gms.h.a.n nVar) {
        this.f4968c.post(new ag(this, nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(com.google.android.gms.h.a.n nVar) {
        com.google.android.gms.common.b bVarA = nVar.a();
        if (bVarA.b()) {
            com.google.android.gms.common.internal.ac acVar = (com.google.android.gms.common.internal.ac) com.google.android.gms.common.internal.q.a(nVar.b());
            com.google.android.gms.common.b bVarB = acVar.b();
            if (!bVarB.b()) {
                String strValueOf = String.valueOf(bVarB);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 48);
                sb.append("Sign-in succeeded with resolve account failure: ");
                sb.append(strValueOf);
                Log.wtf("SignInCoordinator", sb.toString(), new Exception());
                this.h.b(bVarB);
                this.g.a();
                return;
            }
            this.h.a(acVar.a(), this.e);
        } else {
            this.h.b(bVarA);
        }
        this.g.a();
    }
}

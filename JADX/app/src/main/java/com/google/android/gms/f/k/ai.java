package com.google.android.gms.f.k;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ah f6314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.mlkit.common.b.n f6315d;
    private final com.google.android.gms.j.l<String> e;
    private final com.google.android.gms.j.l<String> f;
    private final String g;
    private final Map<Object, Long> h = new HashMap();
    private final Map<Object, Object> i = new HashMap();

    public ai(Context context, com.google.mlkit.common.b.n nVar, ah ahVar, final String str) {
        this.f6312a = context.getPackageName();
        this.f6313b = com.google.mlkit.common.b.c.a(context);
        this.f6315d = nVar;
        this.f6314c = ahVar;
        this.g = str;
        this.e = com.google.mlkit.common.b.g.b().a(new Callable(str) { // from class: com.google.android.gms.f.k.af

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f6310a;

            {
                this.f6310a = str;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.android.gms.common.internal.o.a().a(this.f6310a);
            }
        });
        com.google.mlkit.common.b.g gVarB = com.google.mlkit.common.b.g.b();
        nVar.getClass();
        this.f = gVarB.a(ag.a(nVar));
    }
}

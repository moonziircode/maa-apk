package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.j.l;
import com.google.android.gms.j.o;
import com.google.firebase.crashlytics.a.c.g;
import com.google.firebase.crashlytics.a.c.j;
import com.google.firebase.crashlytics.a.c.p;
import com.google.firebase.crashlytics.a.c.r;
import com.google.firebase.crashlytics.a.c.t;
import com.google.firebase.installations.d;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f10076a;

    static c a(com.google.firebase.b bVar, d dVar, com.google.firebase.e.a<com.google.firebase.crashlytics.a.a> aVar, com.google.firebase.e.a<com.google.firebase.analytics.connector.a> aVar2) {
        Context contextA = bVar.a();
        String packageName = contextA.getPackageName();
        com.google.firebase.crashlytics.a.c.a().c("Initializing Firebase Crashlytics " + j.a() + " for " + packageName);
        p pVar = new p(bVar);
        t tVar = new t(contextA, packageName, dVar, pVar);
        com.google.firebase.crashlytics.a.b bVar2 = new com.google.firebase.crashlytics.a.b(aVar);
        a aVar3 = new a(aVar2);
        final j jVar = new j(bVar, tVar, bVar2, pVar, aVar3.a(), aVar3.b(), r.a("Crashlytics Exception Handler"));
        String strB = bVar.c().b();
        String strI = g.i(contextA);
        com.google.firebase.crashlytics.a.c.a().a("Mapping file ID is: " + strI);
        try {
            com.google.firebase.crashlytics.a.c.a aVarA = com.google.firebase.crashlytics.a.c.a.a(contextA, tVar, strB, strI, new com.google.firebase.crashlytics.a.k.a(contextA));
            com.google.firebase.crashlytics.a.c.a().b("Installer package name is: " + aVarA.f9646c);
            ExecutorService executorServiceA = r.a("com.google.firebase.crashlytics.startup");
            final com.google.firebase.crashlytics.a.i.d dVarA = com.google.firebase.crashlytics.a.i.d.a(contextA, strB, tVar, new com.google.firebase.crashlytics.a.f.b(), aVarA.e, aVarA.f, pVar);
            dVarA.a(executorServiceA).a(executorServiceA, (com.google.android.gms.j.c<Void, TContinuationResult>) new com.google.android.gms.j.c<Void, Object>() { // from class: com.google.firebase.crashlytics.c.1
                @Override // com.google.android.gms.j.c
                public Object then(l<Void> lVar) throws Exception {
                    if (lVar.b()) {
                        return null;
                    }
                    com.google.firebase.crashlytics.a.c.a().e("Error fetching settings.", lVar.e());
                    return null;
                }
            });
            final boolean zA = jVar.a(aVarA, dVarA);
            o.a(executorServiceA, new Callable<Void>() { // from class: com.google.firebase.crashlytics.c.2
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Void call() throws Exception {
                    if (!zA) {
                        return null;
                    }
                    jVar.a(dVarA);
                    return null;
                }
            });
            return new c(jVar);
        } catch (PackageManager.NameNotFoundException e) {
            com.google.firebase.crashlytics.a.c.a().e("Error retrieving app package info.", e);
            return null;
        }
    }

    private c(j jVar) {
        this.f10076a = jVar;
    }

    public static c a() {
        c cVar = (c) com.google.firebase.b.d().a(c.class);
        Objects.requireNonNull(cVar, "FirebaseCrashlytics component is not present.");
        return cVar;
    }

    public void a(Throwable th) {
        if (th == null) {
            com.google.firebase.crashlytics.a.c.a().d("A null value was passed to recordException. Ignoring.");
        } else {
            this.f10076a.a(th);
        }
    }

    public void a(String str) {
        this.f10076a.a(str);
    }

    public void a(String str, int i) {
        this.f10076a.a(str, Integer.toString(i));
    }

    public void a(String str, String str2) {
        this.f10076a.a(str, str2);
    }

    public void a(boolean z) {
        this.f10076a.a(Boolean.valueOf(z));
    }
}

package com.google.firebase.crashlytics.a.i;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.j.k;
import com.google.android.gms.j.l;
import com.google.android.gms.j.m;
import com.google.firebase.crashlytics.a.c.ab;
import com.google.firebase.crashlytics.a.c.o;
import com.google.firebase.crashlytics.a.c.p;
import com.google.firebase.crashlytics.a.c.q;
import com.google.firebase.crashlytics.a.c.t;
import com.karumi.dexter.BuildConfig;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.i.a.f f10057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f10058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f10059d;
    private final a e;
    private final com.google.firebase.crashlytics.a.i.b.b f;
    private final p g;
    private final AtomicReference<com.google.firebase.crashlytics.a.i.a.d> h;
    private final AtomicReference<m<com.google.firebase.crashlytics.a.i.a.a>> i;

    d(Context context, com.google.firebase.crashlytics.a.i.a.f fVar, o oVar, f fVar2, a aVar, com.google.firebase.crashlytics.a.i.b.b bVar, p pVar) {
        AtomicReference<com.google.firebase.crashlytics.a.i.a.d> atomicReference = new AtomicReference<>();
        this.h = atomicReference;
        this.i = new AtomicReference<>(new m());
        this.f10056a = context;
        this.f10057b = fVar;
        this.f10059d = oVar;
        this.f10058c = fVar2;
        this.e = aVar;
        this.f = bVar;
        this.g = pVar;
        atomicReference.set(b.a(oVar));
    }

    public static d a(Context context, String str, t tVar, com.google.firebase.crashlytics.a.f.b bVar, String str2, String str3, p pVar) {
        String strG = tVar.g();
        ab abVar = new ab();
        return new d(context, new com.google.firebase.crashlytics.a.i.a.f(str, tVar.f(), tVar.e(), tVar.d(), tVar, com.google.firebase.crashlytics.a.c.g.a(com.google.firebase.crashlytics.a.c.g.i(context), str, str3, str2), str3, str2, q.a(strG).a()), abVar, new f(abVar), new a(context), new com.google.firebase.crashlytics.a.i.b.a(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), pVar);
    }

    @Override // com.google.firebase.crashlytics.a.i.e
    public com.google.firebase.crashlytics.a.i.a.d a() {
        return this.h.get();
    }

    @Override // com.google.firebase.crashlytics.a.i.e
    public l<com.google.firebase.crashlytics.a.i.a.a> b() {
        return this.i.get().a();
    }

    public l<Void> a(Executor executor) {
        return a(c.USE_CACHE, executor);
    }

    public l<Void> a(c cVar, Executor executor) throws Throwable {
        com.google.firebase.crashlytics.a.i.a.e eVarA;
        if (!c() && (eVarA = a(cVar)) != null) {
            this.h.set(eVarA);
            this.i.get().b(eVarA.c());
            return com.google.android.gms.j.o.a((Object) null);
        }
        com.google.firebase.crashlytics.a.i.a.e eVarA2 = a(c.IGNORE_CACHE_EXPIRATION);
        if (eVarA2 != null) {
            this.h.set(eVarA2);
            this.i.get().b(eVarA2.c());
        }
        return this.g.c().a(executor, (k<Void, TContinuationResult>) new k<Void, Void>() { // from class: com.google.firebase.crashlytics.a.i.d.1
            @Override // com.google.android.gms.j.k
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l<Void> then(Void r5) throws Exception {
                JSONObject jSONObjectA = d.this.f.a(d.this.f10057b, true);
                if (jSONObjectA != null) {
                    com.google.firebase.crashlytics.a.i.a.e eVarA3 = d.this.f10058c.a(jSONObjectA);
                    d.this.e.a(eVarA3.d(), jSONObjectA);
                    d.this.a(jSONObjectA, "Loaded settings: ");
                    d dVar = d.this;
                    dVar.a(dVar.f10057b.f);
                    d.this.h.set(eVarA3);
                    ((m) d.this.i.get()).b(eVarA3.c());
                    m mVar = new m();
                    mVar.b(eVarA3.c());
                    d.this.i.set(mVar);
                }
                return com.google.android.gms.j.o.a((Object) null);
            }
        });
    }

    private com.google.firebase.crashlytics.a.i.a.e a(c cVar) throws Throwable {
        com.google.firebase.crashlytics.a.i.a.e eVar = null;
        try {
            if (!c.SKIP_CACHE_LOOKUP.equals(cVar)) {
                JSONObject jSONObjectA = this.e.a();
                if (jSONObjectA != null) {
                    com.google.firebase.crashlytics.a.i.a.e eVarA = this.f10058c.a(jSONObjectA);
                    if (eVarA != null) {
                        a(jSONObjectA, "Loaded cached settings: ");
                        long jA = this.f10059d.a();
                        if (c.IGNORE_CACHE_EXPIRATION.equals(cVar) || !eVarA.a(jA)) {
                            try {
                                com.google.firebase.crashlytics.a.c.a().b("Returning cached settings.");
                                eVar = eVarA;
                            } catch (Exception e) {
                                e = e;
                                eVar = eVarA;
                                com.google.firebase.crashlytics.a.c.a().e("Failed to get cached settings", e);
                            }
                        } else {
                            com.google.firebase.crashlytics.a.c.a().b("Cached settings have expired.");
                        }
                    } else {
                        com.google.firebase.crashlytics.a.c.a().e("Failed to parse cached settings data.", null);
                    }
                } else {
                    com.google.firebase.crashlytics.a.c.a().a("No cached settings data found.");
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, String str) throws JSONException {
        com.google.firebase.crashlytics.a.c.a().a(str + jSONObject.toString());
    }

    private String d() {
        return com.google.firebase.crashlytics.a.c.g.a(this.f10056a).getString("existing_instance_identifier", BuildConfig.FLAVOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        SharedPreferences.Editor editorEdit = com.google.firebase.crashlytics.a.c.g.a(this.f10056a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    boolean c() {
        return !d().equals(this.f10057b.f);
    }
}

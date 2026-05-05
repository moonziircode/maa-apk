package com.google.firebase.remoteconfig;

import android.content.Context;
import com.google.android.gms.j.o;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.util.f f10561a = com.google.android.gms.common.util.i.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Random f10562b = new Random();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, a> f10563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f10564d;
    private final ExecutorService e;
    private final com.google.firebase.b f;
    private final com.google.firebase.installations.d g;
    private final com.google.firebase.abt.c h;
    private final com.google.firebase.e.b<com.google.firebase.analytics.connector.a> i;
    private final String j;
    private Map<String, String> k;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.firebase.analytics.connector.a b() {
        return null;
    }

    i(Context context, com.google.firebase.b bVar, com.google.firebase.installations.d dVar, com.google.firebase.abt.c cVar, com.google.firebase.e.b<com.google.firebase.analytics.connector.a> bVar2) {
        this(context, Executors.newCachedThreadPool(), bVar, dVar, cVar, bVar2, true);
    }

    protected i(Context context, ExecutorService executorService, com.google.firebase.b bVar, com.google.firebase.installations.d dVar, com.google.firebase.abt.c cVar, com.google.firebase.e.b<com.google.firebase.analytics.connector.a> bVar2, boolean z) {
        this.f10563c = new HashMap();
        this.k = new HashMap();
        this.f10564d = context;
        this.e = executorService;
        this.f = bVar;
        this.g = dVar;
        this.h = cVar;
        this.i = bVar2;
        this.j = bVar.c().b();
        if (z) {
            o.a(executorService, new Callable() { // from class: com.google.firebase.remoteconfig.-$$Lambda$aXmqDfEt3ifNr-ifz_6VcFwWAMo
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f$0.a();
                }
            });
        }
    }

    a a() {
        return a("firebase");
    }

    public synchronized a a(String str) {
        com.google.firebase.remoteconfig.internal.a aVarA;
        com.google.firebase.remoteconfig.internal.a aVarA2;
        com.google.firebase.remoteconfig.internal.a aVarA3;
        com.google.firebase.remoteconfig.internal.e eVarA;
        com.google.firebase.remoteconfig.internal.d dVarA;
        aVarA = a(str, "fetch");
        aVarA2 = a(str, "activate");
        aVarA3 = a(str, "defaults");
        eVarA = a(this.f10564d, this.j, str);
        dVarA = a(aVarA2, aVarA3);
        final com.google.firebase.remoteconfig.internal.i iVarA = a(this.f, str, this.i);
        if (iVarA != null) {
            Objects.requireNonNull(iVarA);
            dVarA.a(new com.google.android.gms.common.util.d() { // from class: com.google.firebase.remoteconfig.-$$Lambda$nE2h_vBhGrOYuLM0aAjdR3ECFLI
                @Override // com.google.android.gms.common.util.d
                public final void accept(Object obj, Object obj2) {
                    iVarA.a((String) obj, (com.google.firebase.remoteconfig.internal.b) obj2);
                }
            });
        }
        return a(this.f, str, this.g, this.h, this.e, aVarA, aVarA2, aVarA3, a(str, aVarA, eVarA), dVarA, eVarA);
    }

    synchronized a a(com.google.firebase.b bVar, String str, com.google.firebase.installations.d dVar, com.google.firebase.abt.c cVar, Executor executor, com.google.firebase.remoteconfig.internal.a aVar, com.google.firebase.remoteconfig.internal.a aVar2, com.google.firebase.remoteconfig.internal.a aVar3, com.google.firebase.remoteconfig.internal.c cVar2, com.google.firebase.remoteconfig.internal.d dVar2, com.google.firebase.remoteconfig.internal.e eVar) {
        if (!this.f10563c.containsKey(str)) {
            a aVar4 = new a(this.f10564d, bVar, dVar, a(bVar, str) ? cVar : null, executor, aVar, aVar2, aVar3, cVar2, dVar2, eVar);
            aVar4.f();
            this.f10563c.put(str, aVar4);
        }
        return this.f10563c.get(str);
    }

    private com.google.firebase.remoteconfig.internal.a a(String str, String str2) {
        return com.google.firebase.remoteconfig.internal.a.a(Executors.newCachedThreadPool(), com.google.firebase.remoteconfig.internal.f.a(this.f10564d, String.format("%s_%s_%s_%s.json", "frc", this.j, str, str2)));
    }

    ConfigFetchHttpClient a(String str, String str2, com.google.firebase.remoteconfig.internal.e eVar) {
        return new ConfigFetchHttpClient(this.f10564d, this.f.c().b(), str, str2, eVar.a(), eVar.a());
    }

    synchronized com.google.firebase.remoteconfig.internal.c a(String str, com.google.firebase.remoteconfig.internal.a aVar, com.google.firebase.remoteconfig.internal.e eVar) {
        return new com.google.firebase.remoteconfig.internal.c(this.g, a(this.f) ? this.i : new com.google.firebase.e.b() { // from class: com.google.firebase.remoteconfig.-$$Lambda$i$isEEYrJWJv7B2fDRynVTUJSm9OA
            @Override // com.google.firebase.e.b
            public final Object get() {
                return i.b();
            }
        }, this.e, f10561a, f10562b, aVar, a(this.f.c().a(), str, eVar), eVar, this.k);
    }

    private com.google.firebase.remoteconfig.internal.d a(com.google.firebase.remoteconfig.internal.a aVar, com.google.firebase.remoteconfig.internal.a aVar2) {
        return new com.google.firebase.remoteconfig.internal.d(this.e, aVar, aVar2);
    }

    static com.google.firebase.remoteconfig.internal.e a(Context context, String str, String str2) {
        return new com.google.firebase.remoteconfig.internal.e(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    private static com.google.firebase.remoteconfig.internal.i a(com.google.firebase.b bVar, String str, com.google.firebase.e.b<com.google.firebase.analytics.connector.a> bVar2) {
        if (a(bVar) && str.equals("firebase")) {
            return new com.google.firebase.remoteconfig.internal.i(bVar2);
        }
        return null;
    }

    private static boolean a(com.google.firebase.b bVar, String str) {
        return str.equals("firebase") && a(bVar);
    }

    private static boolean a(com.google.firebase.b bVar) {
        return bVar.b().equals("[DEFAULT]");
    }
}

package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.j.k;
import com.google.android.gms.j.l;
import com.google.android.gms.j.o;
import com.google.firebase.remoteconfig.internal.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f10551a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.b f10553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.abt.c f10554d;
    private final Executor e;
    private final com.google.firebase.remoteconfig.internal.a f;
    private final com.google.firebase.remoteconfig.internal.a g;
    private final com.google.firebase.remoteconfig.internal.a h;
    private final com.google.firebase.remoteconfig.internal.c i;
    private final com.google.firebase.remoteconfig.internal.d j;
    private final com.google.firebase.remoteconfig.internal.e k;
    private final com.google.firebase.installations.d l;

    a(Context context, com.google.firebase.b bVar, com.google.firebase.installations.d dVar, com.google.firebase.abt.c cVar, Executor executor, com.google.firebase.remoteconfig.internal.a aVar, com.google.firebase.remoteconfig.internal.a aVar2, com.google.firebase.remoteconfig.internal.a aVar3, com.google.firebase.remoteconfig.internal.c cVar2, com.google.firebase.remoteconfig.internal.d dVar2, com.google.firebase.remoteconfig.internal.e eVar) {
        this.f10552b = context;
        this.f10553c = bVar;
        this.l = dVar;
        this.f10554d = cVar;
        this.e = executor;
        this.f = aVar;
        this.g = aVar2;
        this.h = aVar3;
        this.i = cVar2;
        this.j = dVar2;
        this.k = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ l a(Void r1) throws Exception {
        return b();
    }

    public l<Boolean> a() {
        return c().a(this.e, new k() { // from class: com.google.firebase.remoteconfig.-$$Lambda$a$wCyE8V9RNZkmKL7UflzOBv3REgM
            @Override // com.google.android.gms.j.k
            public final l then(Object obj) {
                return this.f$0.a((Void) obj);
            }
        });
    }

    public l<Boolean> b() {
        final l<com.google.firebase.remoteconfig.internal.b> lVarB = this.f.b();
        final l<com.google.firebase.remoteconfig.internal.b> lVarB2 = this.g.b();
        return o.b((l<?>[]) new l[]{lVarB, lVarB2}).b(this.e, new com.google.android.gms.j.c() { // from class: com.google.firebase.remoteconfig.-$$Lambda$a$dd8vpcMYeSYyop_KyKG6FXfBmB0
            @Override // com.google.android.gms.j.c
            public final Object then(l lVar) {
                return this.f$0.a(lVarB, lVarB2, lVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ l a(l lVar, l lVar2, l lVar3) throws Exception {
        if (!lVar.b() || lVar.d() == null) {
            return o.a(false);
        }
        com.google.firebase.remoteconfig.internal.b bVar = (com.google.firebase.remoteconfig.internal.b) lVar.d();
        if (lVar2.b() && !a(bVar, (com.google.firebase.remoteconfig.internal.b) lVar2.d())) {
            return o.a(false);
        }
        return this.g.a(bVar).a(this.e, new com.google.android.gms.j.c() { // from class: com.google.firebase.remoteconfig.-$$Lambda$a$lEYZI76yq1UhL1ItQR75qhkuYK4
            @Override // com.google.android.gms.j.c
            public final Object then(l lVar4) {
                return Boolean.valueOf(this.f$0.a((l<com.google.firebase.remoteconfig.internal.b>) lVar4));
            }
        });
    }

    public l<Void> c() {
        return this.i.a().a(new k() { // from class: com.google.firebase.remoteconfig.-$$Lambda$a$akY9ef9Cm5jAG70Sva2rfUDdm_M
            @Override // com.google.android.gms.j.k
            public final l then(Object obj) {
                return a.a((c.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l a(c.a aVar) throws Exception {
        return o.a((Object) null);
    }

    public Map<String, h> d() {
        return this.j.a();
    }

    public e e() {
        return this.k.e();
    }

    void f() {
        this.g.b();
        this.h.b();
        this.f.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(l<com.google.firebase.remoteconfig.internal.b> lVar) {
        if (!lVar.b()) {
            return false;
        }
        this.f.c();
        if (lVar.d() != null) {
            a(lVar.d().c());
            return true;
        }
        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
        return true;
    }

    void a(JSONArray jSONArray) {
        if (this.f10554d == null) {
            return;
        }
        try {
            this.f10554d.a(b(jSONArray));
        } catch (com.google.firebase.abt.a e) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
        } catch (JSONException e2) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e2);
        }
    }

    static List<Map<String, String>> b(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    private static boolean a(com.google.firebase.remoteconfig.internal.b bVar, com.google.firebase.remoteconfig.internal.b bVar2) {
        return bVar2 == null || !bVar.b().equals(bVar2.b());
    }
}

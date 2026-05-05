package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.f.j.cw;
import com.google.firebase.analytics.connector.a;
import com.google.firebase.analytics.connector.internal.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f9538c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.gms.measurement.a.a f9539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<String, Object> f9540b;

    b(com.google.android.gms.measurement.a.a aVar) {
        q.a(aVar);
        this.f9539a = aVar;
        this.f9540b = new ConcurrentHashMap();
    }

    static /* synthetic */ void a(com.google.firebase.c.a aVar) {
        boolean z = ((com.google.firebase.a) aVar.b()).f9520a;
        synchronized (b.class) {
            ((b) q.a(f9538c)).f9539a.a(z);
        }
    }

    private final boolean b(String str) {
        return (str.isEmpty() || !this.f9540b.containsKey(str) || this.f9540b.get(str) == null) ? false : true;
    }

    @Override // com.google.firebase.analytics.connector.a
    public int a(String str) {
        return this.f9539a.a(str);
    }

    @Override // com.google.firebase.analytics.connector.a
    public a.InterfaceC0196a a(final String str, a.b bVar) {
        q.a(bVar);
        if (!com.google.firebase.analytics.connector.internal.b.c(str) || b(str)) {
            return null;
        }
        com.google.android.gms.measurement.a.a aVar = this.f9539a;
        Object dVar = "fiam".equals(str) ? new com.google.firebase.analytics.connector.internal.d(aVar, bVar) : ("crash".equals(str) || "clx".equals(str)) ? new f(aVar, bVar) : null;
        if (dVar == null) {
            return null;
        }
        this.f9540b.put(str, dVar);
        return new a.InterfaceC0196a() { // from class: com.google.firebase.analytics.connector.b.1
        };
    }

    @Override // com.google.firebase.analytics.connector.a
    public List<a.c> a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = this.f9539a.a(str, str2).iterator();
        while (it.hasNext()) {
            arrayList.add(com.google.firebase.analytics.connector.internal.b.a(it.next()));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.connector.a
    public Map<String, Object> a(boolean z) {
        return this.f9539a.a((String) null, (String) null, z);
    }

    @Override // com.google.firebase.analytics.connector.a
    public void a(a.c cVar) {
        if (com.google.firebase.analytics.connector.internal.b.b(cVar)) {
            this.f9539a.a(com.google.firebase.analytics.connector.internal.b.a(cVar));
        }
    }

    @Override // com.google.firebase.analytics.connector.a
    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.c(str) && com.google.firebase.analytics.connector.internal.b.a(str2, bundle) && com.google.firebase.analytics.connector.internal.b.b(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.b.a(str, str2, bundle);
            this.f9539a.b(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.a
    public void a(String str, String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.c(str) && com.google.firebase.analytics.connector.internal.b.a(str, str2)) {
            this.f9539a.a(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.connector.a
    public void b(String str, String str2, Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.b.a(str2, bundle)) {
            this.f9539a.a(str, str2, bundle);
        }
    }

    public static a a(com.google.firebase.b bVar, Context context, com.google.firebase.c.d dVar) {
        q.a(bVar);
        q.a(context);
        q.a(dVar);
        q.a(context.getApplicationContext());
        if (f9538c == null) {
            synchronized (b.class) {
                if (f9538c == null) {
                    Bundle bundle = new Bundle(1);
                    if (bVar.f()) {
                        dVar.a(com.google.firebase.a.class, new Executor() { // from class: com.google.firebase.analytics.connector.d
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                runnable.run();
                            }
                        }, new com.google.firebase.c.b() { // from class: com.google.firebase.analytics.connector.c
                            @Override // com.google.firebase.c.b
                            public final void a(com.google.firebase.c.a aVar) {
                                b.a(aVar);
                            }
                        });
                        bundle.putBoolean("dataCollectionDefaultEnabled", bVar.e());
                    }
                    f9538c = new b(cw.a(context, (String) null, (String) null, (String) null, bundle).b());
                }
            }
        }
        return f9538c;
    }
}

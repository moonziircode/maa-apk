package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.google.firebase.analytics.connector.a;
import com.google.firebase.crashlytics.a.a.d;
import com.google.firebase.crashlytics.a.a.e;
import com.google.firebase.crashlytics.a.a.f;
import com.google.firebase.e.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e.a<com.google.firebase.analytics.connector.a> f9628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.crashlytics.a.a.a f9629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.google.firebase.crashlytics.a.b.b f9630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.google.firebase.crashlytics.a.b.a> f9631d;

    public a(com.google.firebase.e.a<com.google.firebase.analytics.connector.a> aVar) {
        this(aVar, new com.google.firebase.crashlytics.a.b.c(), new f());
    }

    public a(com.google.firebase.e.a<com.google.firebase.analytics.connector.a> aVar, com.google.firebase.crashlytics.a.b.b bVar, com.google.firebase.crashlytics.a.a.a aVar2) {
        this.f9628a = aVar;
        this.f9630c = bVar;
        this.f9631d = new ArrayList();
        this.f9629b = aVar2;
        c();
    }

    public com.google.firebase.crashlytics.a.b.b a() {
        return new com.google.firebase.crashlytics.a.b.b() { // from class: com.google.firebase.crashlytics.-$$Lambda$a$owokq3gqUqb_DbtvaVCMyUzLPSk
            @Override // com.google.firebase.crashlytics.a.b.b
            public final void registerBreadcrumbHandler(com.google.firebase.crashlytics.a.b.a aVar) {
                this.f$0.a(aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.google.firebase.crashlytics.a.b.a aVar) {
        synchronized (this) {
            if (this.f9630c instanceof com.google.firebase.crashlytics.a.b.c) {
                this.f9631d.add(aVar);
            }
            this.f9630c.registerBreadcrumbHandler(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Bundle bundle) {
        this.f9629b.logEvent(str, bundle);
    }

    public com.google.firebase.crashlytics.a.a.a b() {
        return new com.google.firebase.crashlytics.a.a.a() { // from class: com.google.firebase.crashlytics.-$$Lambda$a$lHOsVdVvwT_cxnmceEQHUzR2WfE
            @Override // com.google.firebase.crashlytics.a.a.a
            public final void logEvent(String str, Bundle bundle) {
                this.f$0.a(str, bundle);
            }
        };
    }

    private void c() {
        this.f9628a.a(new a.InterfaceC0220a() { // from class: com.google.firebase.crashlytics.-$$Lambda$a$uGqtOhaQlkkX8-nzqeVSPTGfIk0
            @Override // com.google.firebase.e.a.InterfaceC0220a
            public final void handle(com.google.firebase.e.b bVar) {
                this.f$0.a(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.google.firebase.e.b bVar) {
        com.google.firebase.crashlytics.a.c.a().a("AnalyticsConnector now available.");
        com.google.firebase.analytics.connector.a aVar = (com.google.firebase.analytics.connector.a) bVar.get();
        e eVar = new e(aVar);
        b bVar2 = new b();
        if (a(aVar, bVar2) != null) {
            com.google.firebase.crashlytics.a.c.a().a("Registered Firebase Analytics listener.");
            d dVar = new d();
            com.google.firebase.crashlytics.a.a.c cVar = new com.google.firebase.crashlytics.a.a.c(eVar, 500, TimeUnit.MILLISECONDS);
            synchronized (this) {
                Iterator<com.google.firebase.crashlytics.a.b.a> it = this.f9631d.iterator();
                while (it.hasNext()) {
                    dVar.registerBreadcrumbHandler(it.next());
                }
                bVar2.b(dVar);
                bVar2.a(cVar);
                this.f9630c = dVar;
                this.f9629b = cVar;
            }
            return;
        }
        com.google.firebase.crashlytics.a.c.a().d("Could not register Firebase Analytics listener; a listener is already registered.");
    }

    private static a.InterfaceC0196a a(com.google.firebase.analytics.connector.a aVar, b bVar) {
        a.InterfaceC0196a interfaceC0196aA = aVar.a("clx", bVar);
        if (interfaceC0196aA == null) {
            com.google.firebase.crashlytics.a.c.a().a("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            interfaceC0196aA = aVar.a("crash", bVar);
            if (interfaceC0196aA != null) {
                com.google.firebase.crashlytics.a.c.a().d("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return interfaceC0196aA;
    }
}

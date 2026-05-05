package com.google.firebase.perf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.g;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.remoteconfig.i;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10350a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f10351b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.config.a f10352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.perf.e.c f10353d;
    private Boolean e;
    private final com.google.firebase.b f;
    private final com.google.firebase.e.b<i> g;
    private final com.google.firebase.installations.d h;
    private final com.google.firebase.e.b<g> i;

    public static b a() {
        return (b) com.google.firebase.b.d().a(b.class);
    }

    b(com.google.firebase.b bVar, com.google.firebase.e.b<i> bVar2, com.google.firebase.installations.d dVar, com.google.firebase.e.b<g> bVar3, RemoteConfigManager remoteConfigManager, com.google.firebase.perf.config.a aVar, GaugeManager gaugeManager) {
        this.e = null;
        this.f = bVar;
        this.g = bVar2;
        this.h = dVar;
        this.i = bVar3;
        if (bVar == null) {
            this.e = false;
            this.f10352c = aVar;
            this.f10353d = new com.google.firebase.perf.e.c(new Bundle());
            return;
        }
        com.google.firebase.perf.d.d.a().a(bVar, dVar, bVar3);
        Context contextA = bVar.a();
        com.google.firebase.perf.e.c cVarA = a(contextA);
        this.f10353d = cVarA;
        remoteConfigManager.setFirebaseRemoteConfigProvider(bVar2);
        this.f10352c = aVar;
        aVar.a(cVarA);
        aVar.b(contextA);
        gaugeManager.setApplicationContext(contextA);
        this.e = aVar.c();
        if (b()) {
            f10350a.b(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", com.google.firebase.perf.c.b.a(bVar.c().d(), contextA.getPackageName())));
        }
    }

    public boolean b() {
        Boolean bool = this.e;
        if (bool != null) {
            return bool.booleanValue();
        }
        return com.google.firebase.b.d().e();
    }

    public Map<String, String> c() {
        return new HashMap(this.f10351b);
    }

    private static com.google.firebase.perf.e.c a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            Log.d("isEnabled", "No perf enable meta data found " + e.getMessage());
            bundle = null;
        }
        return bundle != null ? new com.google.firebase.perf.e.c(bundle) : new com.google.firebase.perf.e.c();
    }
}

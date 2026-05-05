package com.google.firebase.crashlytics.a.a;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements b, com.google.firebase.crashlytics.a.b.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.crashlytics.a.b.a f9636a;

    @Override // com.google.firebase.crashlytics.a.a.b
    public void a(String str, Bundle bundle) {
        com.google.firebase.crashlytics.a.b.a aVar = this.f9636a;
        if (aVar != null) {
            try {
                aVar.handleBreadcrumb("$A$:" + b(str, bundle));
            } catch (JSONException unused) {
                com.google.firebase.crashlytics.a.c.a().d("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }

    @Override // com.google.firebase.crashlytics.a.b.b
    public void registerBreadcrumbHandler(com.google.firebase.crashlytics.a.b.a aVar) {
        this.f9636a = aVar;
        com.google.firebase.crashlytics.a.c.a().a("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    private static String b(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }
}

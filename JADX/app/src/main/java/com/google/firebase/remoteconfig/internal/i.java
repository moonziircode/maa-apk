package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.firebase.analytics.connector.a> f10611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f10612b = Collections.synchronizedMap(new HashMap());

    public i(com.google.firebase.e.b<com.google.firebase.analytics.connector.a> bVar) {
        this.f10611a = bVar;
    }

    public void a(String str, b bVar) {
        JSONObject jSONObjectOptJSONObject;
        com.google.firebase.analytics.connector.a aVar = this.f10611a.get();
        if (aVar == null) {
            return;
        }
        JSONObject jSONObjectD = bVar.d();
        if (jSONObjectD.length() < 1) {
            return;
        }
        JSONObject jSONObjectA = bVar.a();
        if (jSONObjectA.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectD.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.f10612b) {
                if (strOptString.equals(this.f10612b.get(str))) {
                    return;
                }
                this.f10612b.put(str, strOptString);
                Bundle bundle = new Bundle();
                bundle.putString("arm_key", str);
                bundle.putString("arm_value", jSONObjectA.optString(str));
                bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                aVar.a("fp", "personalization_assignment", bundle);
                Bundle bundle2 = new Bundle();
                bundle2.putString("_fpid", strOptString);
                aVar.a("fp", "_fpc", bundle2);
            }
        }
    }
}

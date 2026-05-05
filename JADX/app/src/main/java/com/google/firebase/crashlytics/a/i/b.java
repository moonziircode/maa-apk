package com.google.firebase.crashlytics.a.i;

import com.google.firebase.crashlytics.a.c.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class b implements g {
    b() {
    }

    @Override // com.google.firebase.crashlytics.a.i.g
    public com.google.firebase.crashlytics.a.i.a.e a(o oVar, JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        return new com.google.firebase.crashlytics.a.i.a.e(a(oVar, iOptInt2, jSONObject), a(jSONObject.getJSONObject("app")), c(jSONObject.getJSONObject("session")), b(jSONObject.getJSONObject("features")), iOptInt, iOptInt2);
    }

    static com.google.firebase.crashlytics.a.i.a.d a(o oVar) {
        JSONObject jSONObject = new JSONObject();
        return new com.google.firebase.crashlytics.a.i.a.e(a(oVar, 3600L, jSONObject), null, c(jSONObject), b(jSONObject), 0, 3600);
    }

    private static com.google.firebase.crashlytics.a.i.a.a a(JSONObject jSONObject) throws JSONException {
        return new com.google.firebase.crashlytics.a.i.a.a(jSONObject.getString("status"), jSONObject.getString("url"), jSONObject.getString("reports_url"), jSONObject.getString("ndk_reports_url"), jSONObject.optBoolean("update_required", false));
    }

    private static com.google.firebase.crashlytics.a.i.a.b b(JSONObject jSONObject) {
        return new com.google.firebase.crashlytics.a.i.a.b(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false));
    }

    private static com.google.firebase.crashlytics.a.i.a.c c(JSONObject jSONObject) {
        return new com.google.firebase.crashlytics.a.i.a.c(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    private static long a(o oVar, long j, JSONObject jSONObject) {
        if (jSONObject.has("expires_at")) {
            return jSONObject.optLong("expires_at");
        }
        return oVar.a() + (j * 1000);
    }
}

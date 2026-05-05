package com.google.firebase.crashlytics.a.i;

import com.google.firebase.crashlytics.a.c.o;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class h implements g {
    h() {
    }

    @Override // com.google.firebase.crashlytics.a.i.g
    public com.google.firebase.crashlytics.a.i.a.e a(o oVar, JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        return new com.google.firebase.crashlytics.a.i.a.e(a(oVar, iOptInt2, jSONObject), a(jSONObject.getJSONObject("fabric"), jSONObject.getJSONObject("app")), a(), a(jSONObject.getJSONObject("features")), iOptInt, iOptInt2);
    }

    private static com.google.firebase.crashlytics.a.i.a.a a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String string = jSONObject2.getString("status");
        boolean zEquals = "new".equals(string);
        String string2 = jSONObject.getString("bundle_id");
        return new com.google.firebase.crashlytics.a.i.a.a(string, zEquals ? "https://update.crashlytics.com/spi/v1/platforms/android/apps" : String.format(Locale.US, "https://update.crashlytics.com/spi/v1/platforms/android/apps/%s", string2), String.format(Locale.US, "https://reports.crashlytics.com/spi/v1/platforms/android/apps/%s/reports", string2), String.format(Locale.US, "https://reports.crashlytics.com/sdk-api/v1/platforms/android/apps/%s/minidumps", string2), string2, jSONObject.getString("org_id"), jSONObject2.optBoolean("update_required", false), jSONObject2.optInt("report_upload_variant", 0), jSONObject2.optInt("native_report_upload_variant", 0));
    }

    private static com.google.firebase.crashlytics.a.i.a.b a(JSONObject jSONObject) {
        return new com.google.firebase.crashlytics.a.i.a.b(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false));
    }

    private static com.google.firebase.crashlytics.a.i.a.c a() {
        return new com.google.firebase.crashlytics.a.i.a.c(8, 4);
    }

    private static long a(o oVar, long j, JSONObject jSONObject) {
        if (jSONObject.has("expires_at")) {
            return jSONObject.optLong("expires_at");
        }
        return oVar.a() + (j * 1000);
    }
}

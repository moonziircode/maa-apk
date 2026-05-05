package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Date f10574a = new Date(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f10575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f10576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f10577d;
    private JSONArray e;
    private JSONObject f;

    private b(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        this.f10576c = jSONObject;
        this.f10577d = date;
        this.e = jSONArray;
        this.f = jSONObject2;
        this.f10575b = jSONObject3;
    }

    static b a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        return new b(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObjectOptJSONObject);
    }

    public JSONObject a() {
        return this.f10576c;
    }

    public Date b() {
        return this.f10577d;
    }

    public JSONArray c() {
        return this.e;
    }

    public JSONObject d() {
        return this.f;
    }

    public String toString() {
        return this.f10575b.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f10575b.toString().equals(((b) obj).toString());
        }
        return false;
    }

    public int hashCode() {
        return this.f10575b.hashCode();
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f10578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f10579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private JSONArray f10580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONObject f10581d;

        private a() {
            this.f10578a = new JSONObject();
            this.f10579b = b.f10574a;
            this.f10580c = new JSONArray();
            this.f10581d = new JSONObject();
        }

        public a a(JSONObject jSONObject) {
            try {
                this.f10578a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public a a(Date date) {
            this.f10579b = date;
            return this;
        }

        public a a(JSONArray jSONArray) {
            try {
                this.f10580c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public a b(JSONObject jSONObject) {
            try {
                this.f10581d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b a() throws JSONException {
            return new b(this.f10578a, this.f10579b, this.f10580c, this.f10581d);
        }
    }

    public static a e() {
        return new a();
    }
}

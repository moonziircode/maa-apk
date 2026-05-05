package com.google.firebase.crashlytics.a.i;

import com.google.firebase.crashlytics.a.c.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f10061a;

    f(o oVar) {
        this.f10061a = oVar;
    }

    public com.google.firebase.crashlytics.a.i.a.e a(JSONObject jSONObject) throws JSONException {
        return a(jSONObject.getInt("settings_version")).a(this.f10061a, jSONObject);
    }

    private static g a(int i) {
        if (i == 3) {
            return new h();
        }
        return new b();
    }
}

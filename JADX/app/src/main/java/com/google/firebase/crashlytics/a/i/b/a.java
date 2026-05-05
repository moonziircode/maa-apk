package com.google.firebase.crashlytics.a.i.b;

import android.text.TextUtils;
import com.google.firebase.crashlytics.a.c;
import com.google.firebase.crashlytics.a.c.j;
import com.google.firebase.crashlytics.a.i.a.f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.f.b f10050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f10051c;

    boolean a(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    public a(String str, com.google.firebase.crashlytics.a.f.b bVar) {
        this(str, bVar, c.a());
    }

    a(String str, com.google.firebase.crashlytics.a.f.b bVar, c cVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f10051c = cVar;
        this.f10050b = bVar;
        this.f10049a = str;
    }

    protected com.google.firebase.crashlytics.a.f.a a(Map<String, String> map) {
        return this.f10050b.a(this.f10049a, map).a("User-Agent", "Crashlytics Android SDK/" + j.a()).a("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    @Override // com.google.firebase.crashlytics.a.i.b.b
    public JSONObject a(f fVar, boolean z) {
        if (!z) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapA = a(fVar);
            com.google.firebase.crashlytics.a.f.a aVarA = a(a(mapA), fVar);
            this.f10051c.a("Requesting settings from " + this.f10049a);
            this.f10051c.b("Settings query params were: " + mapA);
            return a(aVarA.a());
        } catch (IOException e) {
            this.f10051c.e("Settings request failed.", e);
            return null;
        }
    }

    JSONObject a(com.google.firebase.crashlytics.a.f.c cVar) {
        int iA = cVar.a();
        this.f10051c.b("Settings response code was: " + iA);
        if (a(iA)) {
            return a(cVar.b());
        }
        this.f10051c.e("Settings request failed; (status: " + iA + ") from " + this.f10049a);
        return null;
    }

    private JSONObject a(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            this.f10051c.d("Failed to parse settings JSON from " + this.f10049a, e);
            this.f10051c.d("Settings response " + str);
            return null;
        }
    }

    private Map<String, String> a(f fVar) {
        HashMap map = new HashMap();
        map.put("build_version", fVar.h);
        map.put("display_version", fVar.g);
        map.put("source", Integer.toString(fVar.i));
        String str = fVar.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    private com.google.firebase.crashlytics.a.f.a a(com.google.firebase.crashlytics.a.f.a aVar, f fVar) {
        a(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", fVar.f10045a);
        a(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        a(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", j.a());
        a(aVar, "Accept", "application/json");
        a(aVar, "X-CRASHLYTICS-DEVICE-MODEL", fVar.f10046b);
        a(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", fVar.f10047c);
        a(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", fVar.f10048d);
        a(aVar, "X-CRASHLYTICS-INSTALLATION-ID", fVar.e.a());
        return aVar;
    }

    private void a(com.google.firebase.crashlytics.a.f.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.a(str, str2);
        }
    }
}

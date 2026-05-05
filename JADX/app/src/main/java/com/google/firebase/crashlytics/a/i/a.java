package com.google.firebase.crashlytics.a.i;

import android.content.Context;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10032a;

    public a(Context context) {
        this.f10032a = context;
    }

    private File b() {
        return new File(new com.google.firebase.crashlytics.a.g.c(this.f10032a).a(), "com.crashlytics.settings.json");
    }

    public JSONObject a() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        com.google.firebase.crashlytics.a.c.a().a("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileB = b();
                if (fileB.exists()) {
                    fileInputStream = new FileInputStream(fileB);
                    try {
                        jSONObject = new JSONObject(com.google.firebase.crashlytics.a.c.g.a((InputStream) fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        com.google.firebase.crashlytics.a.c.a().e("Failed to fetch cached settings", e);
                        com.google.firebase.crashlytics.a.c.g.a(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    com.google.firebase.crashlytics.a.c.a().b("Settings file does not exist.");
                    jSONObject = null;
                }
                com.google.firebase.crashlytics.a.c.g.a(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                com.google.firebase.crashlytics.a.c.g.a((Closeable) null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            com.google.firebase.crashlytics.a.c.g.a((Closeable) null, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void a(long j, JSONObject jSONObject) throws Throwable {
        com.google.firebase.crashlytics.a.c.a().b("Writing settings to cache file...");
        if (jSONObject == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                jSONObject.put("expires_at", j);
                FileWriter fileWriter2 = new FileWriter(b());
                try {
                    fileWriter2.write(jSONObject.toString());
                    fileWriter2.flush();
                    com.google.firebase.crashlytics.a.c.g.a(fileWriter2, "Failed to close settings writer.");
                } catch (Exception e) {
                    e = e;
                    fileWriter = fileWriter2;
                    com.google.firebase.crashlytics.a.c.a().e("Failed to cache settings", e);
                    com.google.firebase.crashlytics.a.c.g.a(fileWriter, "Failed to close settings writer.");
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    com.google.firebase.crashlytics.a.c.g.a(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

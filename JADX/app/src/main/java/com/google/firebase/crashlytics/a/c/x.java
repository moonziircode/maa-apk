package com.google.firebase.crashlytics.a.c;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f9764a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f9765b;

    public x(File file) {
        this.f9765b = file;
    }

    void a(String str, Map<String, String> map, boolean z) throws Throwable {
        File fileD = z ? d(str) : c(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strA = a(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileD), f9764a));
                try {
                    bufferedWriter2.write(strA);
                    bufferedWriter2.flush();
                    g.a(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    com.google.firebase.crashlytics.a.c.a().e("Error serializing key/value metadata.", e);
                    g.a(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    g.a(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Map<String, String> a(String str) {
        return a(str, false);
    }

    Map<String, String> a(String str, boolean z) throws Throwable {
        File fileD = z ? d(str) : c(str);
        if (!fileD.exists()) {
            return Collections.emptyMap();
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileD);
                try {
                    Map<String, String> mapE = e(g.a((InputStream) fileInputStream2));
                    g.a(fileInputStream2, "Failed to close user metadata file.");
                    return mapE;
                } catch (Exception e) {
                    e = e;
                    fileInputStream = fileInputStream2;
                    com.google.firebase.crashlytics.a.c.a().e("Error deserializing user metadata.", e);
                    g.a(fileInputStream, "Failed to close user metadata file.");
                    return Collections.emptyMap();
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    g.a(fileInputStream, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public File b(String str) {
        return new File(this.f9765b, str + "user.meta");
    }

    public File c(String str) {
        return new File(this.f9765b, str + "keys.meta");
    }

    public File d(String str) {
        return new File(this.f9765b, str + "internal-keys.meta");
    }

    private static Map<String, String> e(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, a(jSONObject, next));
        }
        return map;
    }

    private static String a(Map<String, String> map) throws JSONException {
        return new JSONObject(map).toString();
    }

    private static String a(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }
}

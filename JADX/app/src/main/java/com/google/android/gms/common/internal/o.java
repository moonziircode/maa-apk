package com.google.android.gms.common.internal;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f5186a = new j("LibraryVersion", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static o f5187b = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f5188c = new ConcurrentHashMap<>();

    public static o a() {
        return f5187b;
    }

    protected o() {
    }

    public String a(String str) throws Throwable {
        String str2;
        q.a(str, (Object) "Please provide a valid libraryName");
        if (this.f5188c.containsKey(str)) {
            return this.f5188c.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        String property = null;
        InputStream inputStream2 = null;
        try {
            try {
                InputStream resourceAsStream = o.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty("version", null);
                        j jVar = f5186a;
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                        sb.append(str);
                        sb.append(" version is ");
                        sb.append(property);
                        jVar.b("LibraryVersion", sb.toString());
                    } else {
                        j jVar2 = f5186a;
                        String strValueOf = String.valueOf(str);
                        jVar2.c("LibraryVersion", strValueOf.length() != 0 ? "Failed to get app version for libraryName: ".concat(strValueOf) : new String("Failed to get app version for libraryName: "));
                    }
                    if (resourceAsStream != null) {
                        com.google.android.gms.common.util.l.a(resourceAsStream);
                    }
                } catch (IOException e) {
                    e = e;
                    str2 = null;
                    inputStream = resourceAsStream;
                    j jVar3 = f5186a;
                    String strValueOf2 = String.valueOf(str);
                    jVar3.a("LibraryVersion", strValueOf2.length() != 0 ? "Failed to get app version for libraryName: ".concat(strValueOf2) : new String("Failed to get app version for libraryName: "), e);
                    if (inputStream != null) {
                        com.google.android.gms.common.util.l.a(inputStream);
                    }
                    property = str2;
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = resourceAsStream;
                    if (inputStream2 != null) {
                        com.google.android.gms.common.util.l.a(inputStream2);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                str2 = null;
            }
            if (property == null) {
                f5186a.a("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                property = "UNKNOWN";
            }
            this.f5188c.put(str, property);
            return property;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

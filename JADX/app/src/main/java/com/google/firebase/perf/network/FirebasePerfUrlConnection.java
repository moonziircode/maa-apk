package com.google.firebase.perf.network;

import com.google.firebase.perf.e.i;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfUrlConnection {
    private FirebasePerfUrlConnection() {
    }

    public static InputStream openStream(URL url) throws IOException {
        return a(new i(url), com.google.firebase.perf.d.d.a(), new com.google.firebase.perf.e.g());
    }

    static InputStream a(i iVar, com.google.firebase.perf.d.d dVar, com.google.firebase.perf.e.g gVar) throws IOException {
        gVar.a();
        long jB = gVar.b();
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            URLConnection uRLConnectionA = iVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, gVar, bVarA).getInputStream();
            }
            if (uRLConnectionA instanceof HttpURLConnection) {
                return new c((HttpURLConnection) uRLConnectionA, gVar, bVarA).getInputStream();
            }
            return uRLConnectionA.getInputStream();
        } catch (IOException e) {
            bVarA.b(jB);
            bVarA.e(gVar.c());
            bVarA.a(iVar.toString());
            h.a(bVarA);
            throw e;
        }
    }

    public static Object getContent(URL url) throws IOException {
        return b(new i(url), com.google.firebase.perf.d.d.a(), new com.google.firebase.perf.e.g());
    }

    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return a(new i(url), clsArr, com.google.firebase.perf.d.d.a(), new com.google.firebase.perf.e.g());
    }

    static Object b(i iVar, com.google.firebase.perf.d.d dVar, com.google.firebase.perf.e.g gVar) throws IOException {
        gVar.a();
        long jB = gVar.b();
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            URLConnection uRLConnectionA = iVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, gVar, bVarA).getContent();
            }
            if (uRLConnectionA instanceof HttpURLConnection) {
                return new c((HttpURLConnection) uRLConnectionA, gVar, bVarA).getContent();
            }
            return uRLConnectionA.getContent();
        } catch (IOException e) {
            bVarA.b(jB);
            bVarA.e(gVar.c());
            bVarA.a(iVar.toString());
            h.a(bVarA);
            throw e;
        }
    }

    static Object a(i iVar, Class[] clsArr, com.google.firebase.perf.d.d dVar, com.google.firebase.perf.e.g gVar) throws IOException {
        gVar.a();
        long jB = gVar.b();
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(dVar);
        try {
            URLConnection uRLConnectionA = iVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, gVar, bVarA).getContent(clsArr);
            }
            if (uRLConnectionA instanceof HttpURLConnection) {
                return new c((HttpURLConnection) uRLConnectionA, gVar, bVarA).getContent(clsArr);
            }
            return uRLConnectionA.getContent(clsArr);
        } catch (IOException e) {
            bVarA.b(jB);
            bVarA.e(gVar.c());
            bVarA.a(iVar.toString());
            h.a(bVarA);
            throw e;
        }
    }

    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new d((HttpsURLConnection) obj, new com.google.firebase.perf.e.g(), com.google.firebase.perf.metrics.b.a(com.google.firebase.perf.d.d.a()));
        }
        return obj instanceof HttpURLConnection ? new c((HttpURLConnection) obj, new com.google.firebase.perf.e.g(), com.google.firebase.perf.metrics.b.a(com.google.firebase.perf.d.d.a())) : obj;
    }
}

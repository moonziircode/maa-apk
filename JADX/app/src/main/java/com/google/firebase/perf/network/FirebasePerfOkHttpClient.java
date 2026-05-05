package com.google.firebase.perf.network;

import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfOkHttpClient {
    private FirebasePerfOkHttpClient() {
    }

    public static Response execute(Call call) throws IOException {
        com.google.firebase.perf.metrics.b bVarA = com.google.firebase.perf.metrics.b.a(com.google.firebase.perf.d.d.a());
        com.google.firebase.perf.e.g gVar = new com.google.firebase.perf.e.g();
        long jB = gVar.b();
        try {
            Response responseB = call.b();
            a(responseB, bVarA, jB, gVar.c());
            return responseB;
        } catch (IOException e) {
            Request q = call.getQ();
            if (q != null) {
                HttpUrl f17695b = q.getF17695b();
                if (f17695b != null) {
                    bVarA.a(f17695b.b().toString());
                }
                if (q.getF17696c() != null) {
                    bVarA.c(q.getF17696c());
                }
            }
            bVarA.b(jB);
            bVarA.e(gVar.c());
            h.a(bVarA);
            throw e;
        }
    }

    public static void enqueue(Call call, Callback callback) {
        com.google.firebase.perf.e.g gVar = new com.google.firebase.perf.e.g();
        call.a(new g(callback, com.google.firebase.perf.d.d.a(), gVar, gVar.b()));
    }

    static void a(Response response, com.google.firebase.perf.metrics.b bVar, long j, long j2) throws IOException {
        Request f17711b = response.getF17711b();
        if (f17711b == null) {
            return;
        }
        bVar.a(f17711b.getF17695b().b().toString());
        bVar.c(f17711b.getF17696c());
        if (f17711b.getE() != null) {
            long jB = f17711b.getE().b();
            if (jB != -1) {
                bVar.a(jB);
            }
        }
        ResponseBody h = response.getH();
        if (h != null) {
            long f17911c = h.getF17911c();
            if (f17911c != -1) {
                bVar.f(f17911c);
            }
            MediaType f17725c = h.getF17725c();
            if (f17725c != null) {
                bVar.d(f17725c.getF18183b());
            }
        }
        bVar.a(response.getCode());
        bVar.b(j);
        bVar.e(j2);
        bVar.d();
    }
}

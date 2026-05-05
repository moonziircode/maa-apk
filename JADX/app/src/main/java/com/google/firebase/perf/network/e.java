package com.google.firebase.perf.network;

import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10523a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpURLConnection f10524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.metrics.b f10525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10526d = -1;
    private long e = -1;
    private final com.google.firebase.perf.e.g f;

    public e(HttpURLConnection httpURLConnection, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.metrics.b bVar) {
        this.f10524b = httpURLConnection;
        this.f10525c = bVar;
        this.f = gVar;
        bVar.a(httpURLConnection.getURL().toString());
    }

    public void a() throws IOException {
        if (this.f10526d == -1) {
            this.f.a();
            long jB = this.f.b();
            this.f10526d = jB;
            this.f10525c.b(jB);
        }
        try {
            this.f10524b.connect();
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public void b() {
        this.f10525c.e(this.f.c());
        this.f10525c.d();
        this.f10524b.disconnect();
    }

    public Object c() throws IOException {
        E();
        this.f10525c.a(this.f10524b.getResponseCode());
        try {
            Object content = this.f10524b.getContent();
            if (content instanceof InputStream) {
                this.f10525c.d(this.f10524b.getContentType());
                return new a((InputStream) content, this.f10525c, this.f);
            }
            this.f10525c.d(this.f10524b.getContentType());
            this.f10525c.f(this.f10524b.getContentLength());
            this.f10525c.e(this.f.c());
            this.f10525c.d();
            return content;
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public Object a(Class[] clsArr) throws IOException {
        E();
        this.f10525c.a(this.f10524b.getResponseCode());
        try {
            Object content = this.f10524b.getContent(clsArr);
            if (content instanceof InputStream) {
                this.f10525c.d(this.f10524b.getContentType());
                return new a((InputStream) content, this.f10525c, this.f);
            }
            this.f10525c.d(this.f10524b.getContentType());
            this.f10525c.f(this.f10524b.getContentLength());
            this.f10525c.e(this.f.c());
            this.f10525c.d();
            return content;
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public InputStream d() throws IOException {
        E();
        this.f10525c.a(this.f10524b.getResponseCode());
        this.f10525c.d(this.f10524b.getContentType());
        try {
            return new a(this.f10524b.getInputStream(), this.f10525c, this.f);
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public long e() {
        E();
        return this.f10524b.getLastModified();
    }

    public OutputStream f() throws IOException {
        try {
            return new b(this.f10524b.getOutputStream(), this.f10525c, this.f);
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public Permission g() throws IOException {
        try {
            return this.f10524b.getPermission();
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public int h() throws IOException {
        E();
        if (this.e == -1) {
            long jC = this.f.c();
            this.e = jC;
            this.f10525c.d(jC);
        }
        try {
            int responseCode = this.f10524b.getResponseCode();
            this.f10525c.a(responseCode);
            return responseCode;
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public String i() throws IOException {
        E();
        if (this.e == -1) {
            long jC = this.f.c();
            this.e = jC;
            this.f10525c.d(jC);
        }
        try {
            String responseMessage = this.f10524b.getResponseMessage();
            this.f10525c.a(this.f10524b.getResponseCode());
            return responseMessage;
        } catch (IOException e) {
            this.f10525c.e(this.f.c());
            h.a(this.f10525c);
            throw e;
        }
    }

    public long j() {
        E();
        return this.f10524b.getExpiration();
    }

    public String a(int i) {
        E();
        return this.f10524b.getHeaderField(i);
    }

    public String a(String str) {
        E();
        return this.f10524b.getHeaderField(str);
    }

    public long a(String str, long j) {
        E();
        return this.f10524b.getHeaderFieldDate(str, j);
    }

    public int a(String str, int i) {
        E();
        return this.f10524b.getHeaderFieldInt(str, i);
    }

    public long b(String str, long j) {
        E();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f10524b.getHeaderFieldLong(str, j);
        }
        return 0L;
    }

    public String b(int i) {
        E();
        return this.f10524b.getHeaderFieldKey(i);
    }

    public Map<String, List<String>> k() {
        E();
        return this.f10524b.getHeaderFields();
    }

    public String l() {
        E();
        return this.f10524b.getContentEncoding();
    }

    public int m() {
        E();
        return this.f10524b.getContentLength();
    }

    public long n() {
        E();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f10524b.getContentLengthLong();
        }
        return 0L;
    }

    public String o() {
        E();
        return this.f10524b.getContentType();
    }

    public long p() {
        E();
        return this.f10524b.getDate();
    }

    public void a(String str, String str2) {
        this.f10524b.addRequestProperty(str, str2);
    }

    public boolean equals(Object obj) {
        return this.f10524b.equals(obj);
    }

    public boolean q() {
        return this.f10524b.getAllowUserInteraction();
    }

    public int r() {
        return this.f10524b.getConnectTimeout();
    }

    public boolean s() {
        return this.f10524b.getDefaultUseCaches();
    }

    public boolean t() {
        return this.f10524b.getDoInput();
    }

    public boolean u() {
        return this.f10524b.getDoOutput();
    }

    public InputStream v() {
        E();
        try {
            this.f10525c.a(this.f10524b.getResponseCode());
        } catch (IOException unused) {
            f10523a.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.f10524b.getErrorStream();
        return errorStream != null ? new a(errorStream, this.f10525c, this.f) : errorStream;
    }

    public long w() {
        return this.f10524b.getIfModifiedSince();
    }

    public boolean x() {
        return this.f10524b.getInstanceFollowRedirects();
    }

    public int y() {
        return this.f10524b.getReadTimeout();
    }

    public String z() {
        return this.f10524b.getRequestMethod();
    }

    public Map<String, List<String>> A() {
        return this.f10524b.getRequestProperties();
    }

    public String b(String str) {
        return this.f10524b.getRequestProperty(str);
    }

    public URL B() {
        return this.f10524b.getURL();
    }

    public boolean C() {
        return this.f10524b.getUseCaches();
    }

    public int hashCode() {
        return this.f10524b.hashCode();
    }

    public void a(boolean z) {
        this.f10524b.setAllowUserInteraction(z);
    }

    public void c(int i) {
        this.f10524b.setChunkedStreamingMode(i);
    }

    public void d(int i) {
        this.f10524b.setConnectTimeout(i);
    }

    public void b(boolean z) {
        this.f10524b.setDefaultUseCaches(z);
    }

    public void c(boolean z) {
        this.f10524b.setDoInput(z);
    }

    public void d(boolean z) {
        this.f10524b.setDoOutput(z);
    }

    public void e(int i) {
        this.f10524b.setFixedLengthStreamingMode(i);
    }

    public void a(long j) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f10524b.setFixedLengthStreamingMode(j);
        }
    }

    public void b(long j) {
        this.f10524b.setIfModifiedSince(j);
    }

    public void e(boolean z) {
        this.f10524b.setInstanceFollowRedirects(z);
    }

    public void f(int i) {
        this.f10524b.setReadTimeout(i);
    }

    public void c(String str) throws ProtocolException {
        this.f10524b.setRequestMethod(str);
    }

    public void b(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.f10525c.b(str2);
        }
        this.f10524b.setRequestProperty(str, str2);
    }

    public void f(boolean z) {
        this.f10524b.setUseCaches(z);
    }

    public String toString() {
        return this.f10524b.toString();
    }

    public boolean D() {
        return this.f10524b.usingProxy();
    }

    private void E() {
        if (this.f10526d == -1) {
            this.f.a();
            long jB = this.f.b();
            this.f10526d = jB;
            this.f10525c.b(jB);
        }
        String strZ = z();
        if (strZ != null) {
            this.f10525c.c(strZ);
        } else if (u()) {
            this.f10525c.c("POST");
        } else {
            this.f10525c.c("GET");
        }
    }
}

package com.google.firebase.perf.network;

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
public final class c extends HttpURLConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f10520a;

    c(HttpURLConnection httpURLConnection, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.metrics.b bVar) {
        super(httpURLConnection.getURL());
        this.f10520a = new e(httpURLConnection, gVar, bVar);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.f10520a.a();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f10520a.b();
    }

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        return this.f10520a.c();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        return this.f10520a.a(clsArr);
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        return this.f10520a.d();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f10520a.e();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        return this.f10520a.f();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.f10520a.g();
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return this.f10520a.h();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return this.f10520a.i();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f10520a.j();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        return this.f10520a.a(i);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f10520a.a(str);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j) {
        return this.f10520a.a(str, j);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i) {
        return this.f10520a.a(str, i);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j) {
        return this.f10520a.b(str, j);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        return this.f10520a.b(i);
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return this.f10520a.k();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f10520a.l();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f10520a.m();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f10520a.n();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f10520a.o();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f10520a.p();
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f10520a.a(str, str2);
    }

    public boolean equals(Object obj) {
        return this.f10520a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f10520a.q();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f10520a.r();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f10520a.s();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f10520a.t();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f10520a.u();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f10520a.v();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f10520a.w();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f10520a.x();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f10520a.y();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f10520a.z();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f10520a.A();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f10520a.b(str);
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f10520a.B();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f10520a.C();
    }

    public int hashCode() {
        return this.f10520a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z) {
        this.f10520a.a(z);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i) {
        this.f10520a.c(i);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f10520a.d(i);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z) {
        this.f10520a.b(z);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z) {
        this.f10520a.c(z);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z) {
        this.f10520a.d(z);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        this.f10520a.e(i);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j) {
        this.f10520a.a(j);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        this.f10520a.b(j);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.f10520a.e(z);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f10520a.f(i);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f10520a.c(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f10520a.b(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z) {
        this.f10520a.f(z);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f10520a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f10520a.D();
    }
}

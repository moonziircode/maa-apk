package com.google.firebase.perf.network;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends HttpsURLConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f10521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpsURLConnection f10522b;

    d(HttpsURLConnection httpsURLConnection, com.google.firebase.perf.e.g gVar, com.google.firebase.perf.metrics.b bVar) {
        super(httpsURLConnection.getURL());
        this.f10522b = httpsURLConnection;
        this.f10521a = new e(httpsURLConnection, gVar, bVar);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.f10521a.a();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f10521a.b();
    }

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        return this.f10521a.c();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        return this.f10521a.a(clsArr);
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        return this.f10521a.d();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f10521a.e();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        return this.f10521a.f();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.f10521a.g();
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return this.f10521a.h();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return this.f10521a.i();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f10521a.j();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        return this.f10521a.a(i);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f10521a.a(str);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j) {
        return this.f10521a.a(str, j);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i) {
        return this.f10521a.a(str, i);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j) {
        return this.f10521a.b(str, j);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        return this.f10521a.b(i);
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return this.f10521a.k();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f10521a.l();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f10521a.m();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f10521a.n();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f10521a.o();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f10521a.p();
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f10521a.a(str, str2);
    }

    public boolean equals(Object obj) {
        return this.f10521a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f10521a.q();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f10521a.r();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f10521a.s();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f10521a.t();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f10521a.u();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f10521a.v();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f10521a.w();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f10521a.x();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f10521a.y();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f10521a.z();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f10521a.A();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f10521a.b(str);
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f10521a.B();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f10521a.C();
    }

    public int hashCode() {
        return this.f10521a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z) {
        this.f10521a.a(z);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i) {
        this.f10521a.c(i);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f10521a.d(i);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z) {
        this.f10521a.b(z);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z) {
        this.f10521a.c(z);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z) {
        this.f10521a.d(z);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        this.f10521a.e(i);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j) {
        this.f10521a.a(j);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        this.f10521a.b(j);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.f10521a.e(z);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f10521a.f(i);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f10521a.c(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f10521a.b(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z) {
        this.f10521a.f(z);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f10521a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f10521a.D();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public String getCipherSuite() {
        return this.f10522b.getCipherSuite();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public HostnameVerifier getHostnameVerifier() {
        return this.f10522b.getHostnameVerifier();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getLocalCertificates() {
        return this.f10522b.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getLocalPrincipal() {
        return this.f10522b.getLocalPrincipal();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        return this.f10522b.getPeerPrincipal();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getServerCertificates() throws SSLPeerUnverifiedException {
        return this.f10522b.getServerCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public SSLSocketFactory getSSLSocketFactory() {
        return this.f10522b.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f10522b.setHostnameVerifier(hostnameVerifier);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f10522b.setSSLSocketFactory(sSLSocketFactory);
    }
}

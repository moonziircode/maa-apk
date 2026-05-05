package com.bumptech.glide.load.c;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g implements com.bumptech.glide.load.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f4218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f4219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4220d;
    private String e;
    private URL f;
    private volatile byte[] g;
    private int h;

    public g(URL url) {
        this(url, h.f4222b);
    }

    public g(String str) {
        this(str, h.f4222b);
    }

    public g(URL url, h hVar) {
        this.f4219c = (URL) com.bumptech.glide.h.j.a(url);
        this.f4220d = null;
        this.f4218b = (h) com.bumptech.glide.h.j.a(hVar);
    }

    public g(String str, h hVar) {
        this.f4219c = null;
        this.f4220d = com.bumptech.glide.h.j.a(str);
        this.f4218b = (h) com.bumptech.glide.h.j.a(hVar);
    }

    public URL a() throws MalformedURLException {
        return d();
    }

    private URL d() throws MalformedURLException {
        if (this.f == null) {
            this.f = new URL(e());
        }
        return this.f;
    }

    private String e() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.f4220d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) com.bumptech.glide.h.j.a(this.f4219c)).toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    public Map<String, String> b() {
        return this.f4218b.a();
    }

    public String c() {
        String str = this.f4220d;
        return str != null ? str : ((URL) com.bumptech.glide.h.j.a(this.f4219c)).toString();
    }

    public String toString() {
        return c();
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f());
    }

    private byte[] f() {
        if (this.g == null) {
            this.g = c().getBytes(f4411a);
        }
        return this.g;
    }

    @Override // com.bumptech.glide.load.g
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f4218b.equals(gVar.f4218b);
    }

    @Override // com.bumptech.glide.load.g
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.f4218b.hashCode();
        }
        return this.h;
    }
}

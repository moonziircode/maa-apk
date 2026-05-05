package com.google.android.gms.f.d;

import android.net.Uri;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f5697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5699d;
    private final boolean e;
    private final boolean f;

    public p(Uri uri) {
        this(null, uri, BuildConfig.FLAVOR, BuildConfig.FLAVOR, false, false);
    }

    private p(String str, Uri uri, String str2, String str3, boolean z, boolean z2) {
        this.f5696a = str;
        this.f5697b = uri;
        this.f5698c = str2;
        this.f5699d = str3;
        this.e = z;
        this.f = z2;
    }

    public final <T> f<T> a(String str, T t, o<T> oVar) {
        return f.b(this, str, t, oVar);
    }

    public final f<String> a(String str, String str2) {
        return f.b(this, str, (String) null);
    }

    public final f<Boolean> a(String str, boolean z) {
        return f.b(this, str, false);
    }

    public final p a(String str) {
        boolean z = this.e;
        if (z) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        return new p(this.f5696a, this.f5697b, str, this.f5699d, z, this.f);
    }

    public final p b(String str) {
        return new p(this.f5696a, this.f5697b, this.f5698c, str, this.e, this.f);
    }
}

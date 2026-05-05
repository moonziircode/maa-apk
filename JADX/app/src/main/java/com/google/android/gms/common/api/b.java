package com.google.android.gms.common.api;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class b extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    protected final Status f4940a;

    public b(Status status) {
        int iF = status.f();
        String strB = status.b() != null ? status.b() : BuildConfig.FLAVOR;
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 13);
        sb.append(iF);
        sb.append(": ");
        sb.append(strB);
        super(sb.toString());
        this.f4940a = status;
    }

    public int a() {
        return this.f4940a.f();
    }

    @Deprecated
    public String b() {
        return this.f4940a.b();
    }
}

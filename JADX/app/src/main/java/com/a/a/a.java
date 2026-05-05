package com.a.a;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class a extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f3576b;

    public a() {
    }

    public a(k kVar) {
        super(kVar);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f3576b != null ? "User needs to (re)enter credentials." : super.getMessage();
    }
}

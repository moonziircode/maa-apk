package com.google.firebase.remoteconfig.internal;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class h implements com.google.firebase.remoteconfig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10610b;

    h(String str, int i) {
        this.f10609a = str;
        this.f10610b = i;
    }

    @Override // com.google.firebase.remoteconfig.h
    public long a() {
        if (this.f10610b == 0) {
            return 0L;
        }
        String strG = g();
        try {
            return Long.valueOf(strG).longValue();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strG, "long"), e);
        }
    }

    @Override // com.google.firebase.remoteconfig.h
    public double b() {
        if (this.f10610b == 0) {
            return 0.0d;
        }
        String strG = g();
        try {
            return Double.valueOf(strG).doubleValue();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strG, "double"), e);
        }
    }

    @Override // com.google.firebase.remoteconfig.h
    public String c() {
        if (this.f10610b == 0) {
            return BuildConfig.FLAVOR;
        }
        f();
        return this.f10609a;
    }

    @Override // com.google.firebase.remoteconfig.h
    public boolean d() throws IllegalArgumentException {
        if (this.f10610b == 0) {
            return false;
        }
        String strG = g();
        if (d.f10591b.matcher(strG).matches()) {
            return true;
        }
        if (d.f10592c.matcher(strG).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strG, "boolean"));
    }

    @Override // com.google.firebase.remoteconfig.h
    public int e() {
        return this.f10610b;
    }

    private void f() {
        if (this.f10609a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    private String g() {
        return c().trim();
    }
}

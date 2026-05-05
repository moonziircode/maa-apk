package com.google.android.gms.f.m;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7293d;
    private hq<String> e;
    private String f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Integer j;

    public final gd a(hq<String> hqVar) {
        this.e = hqVar;
        return this;
    }

    public final gd a(Boolean bool) {
        this.g = bool;
        return this;
    }

    public final gd a(Integer num) {
        this.j = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }

    public final gd a(String str) {
        this.f7290a = str;
        return this;
    }

    public final ge a() {
        return new ge(this, null);
    }

    public final gd b(Boolean bool) {
        this.h = bool;
        return this;
    }

    public final gd b(String str) {
        this.f7291b = str;
        return this;
    }

    public final gd c(Boolean bool) {
        this.i = bool;
        return this;
    }

    public final gd c(String str) {
        this.f7292c = str;
        return this;
    }

    public final gd d(String str) {
        this.f7293d = str;
        return this;
    }

    public final gd e(String str) {
        this.f = str;
        return this;
    }
}

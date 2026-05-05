package com.google.android.gms.f.l;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class ju {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6840d;
    private be<String> e;
    private String f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Integer j;

    public final ju a(be<String> beVar) {
        this.e = beVar;
        return this;
    }

    public final ju a(Boolean bool) {
        this.g = bool;
        return this;
    }

    public final ju a(Integer num) {
        this.j = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }

    public final ju a(String str) {
        this.f6837a = str;
        return this;
    }

    public final jv a() {
        return new jv(this, null);
    }

    public final ju b(Boolean bool) {
        this.h = bool;
        return this;
    }

    public final ju b(String str) {
        this.f6838b = str;
        return this;
    }

    public final ju c(Boolean bool) {
        this.i = bool;
        return this;
    }

    public final ju c(String str) {
        this.f6839c = str;
        return this;
    }

    public final ju d(String str) {
        this.f6840d = str;
        return this;
    }

    public final ju e(String str) {
        this.f = str;
        return this;
    }
}

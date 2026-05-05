package com.google.android.gms.f.m;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f7265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private eq f7266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private el f7267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f7268d;
    private Integer e;
    private Integer f;
    private Integer g;

    public final ep a(el elVar) {
        this.f7267c = elVar;
        return this;
    }

    public final ep a(eq eqVar) {
        this.f7266b = eqVar;
        return this;
    }

    public final ep a(Integer num) {
        this.f7268d = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }

    public final ep a(Long l) {
        this.f7265a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final er a() {
        return new er(this, null);
    }

    public final ep b(Integer num) {
        this.e = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }

    public final ep c(Integer num) {
        this.f = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }

    public final ep d(Integer num) {
        this.g = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }
}

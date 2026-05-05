package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public final class ia {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f6791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ig f6792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f6793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f6794d;
    private Boolean e;

    public final ia a(ig igVar) {
        this.f6792b = igVar;
        return this;
    }

    public final ia a(Boolean bool) {
        this.f6793c = bool;
        return this;
    }

    public final ia a(Long l) {
        this.f6791a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final ib a() {
        return new ib(this, null);
    }

    public final ia b(Boolean bool) {
        this.f6794d = bool;
        return this;
    }

    public final ia c(Boolean bool) {
        this.e = bool;
        return this;
    }
}

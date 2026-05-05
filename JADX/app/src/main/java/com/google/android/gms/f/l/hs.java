package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public final class hs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f6774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f6775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f6776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f6777d;
    private Long e;
    private Long f;

    public final hs a(Long l) {
        this.f6774a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final ht a() {
        return new ht(this, null);
    }

    public final hs b(Long l) {
        this.f6775b = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hs c(Long l) {
        this.f6776c = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hs d(Long l) {
        this.f6777d = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hs e(Long l) {
        this.e = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hs f(Long l) {
        this.f = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }
}

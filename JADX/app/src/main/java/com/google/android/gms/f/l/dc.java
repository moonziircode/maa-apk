package com.google.android.gms.f.l;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private df f6449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f6450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ht f6451c;

    public final dc a(df dfVar) {
        this.f6449a = dfVar;
        return this;
    }

    public final dc a(ht htVar) {
        this.f6451c = htVar;
        return this;
    }

    public final dc a(Integer num) {
        this.f6450b = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }

    public final dg a() {
        return new dg(this, null);
    }
}

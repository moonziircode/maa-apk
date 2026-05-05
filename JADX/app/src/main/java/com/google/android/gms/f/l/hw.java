package com.google.android.gms.f.l;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class hw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private hx f6782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f6783b;

    public final hw a(hx hxVar) {
        this.f6782a = hxVar;
        return this;
    }

    public final hw a(Integer num) {
        this.f6783b = Integer.valueOf(num.intValue() & Reader.READ_DONE);
        return this;
    }

    public final hy a() {
        return new hy(this, null);
    }
}

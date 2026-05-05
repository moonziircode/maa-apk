package com.google.android.gms.f.l;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public final class kq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ik f6877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ju f6878b = new ju();

    private kq(ik ikVar) {
        this.f6877a = ikVar;
    }

    public static kq a(ik ikVar) {
        return new kq(ikVar);
    }

    public final kq a(ih ihVar) {
        this.f6877a.a(ihVar);
        return this;
    }

    public final kq a(ju juVar) {
        this.f6878b = juVar;
        return this;
    }

    public final String a() {
        jv jvVarA = this.f6877a.a().a();
        return (jvVarA == null || s.a(jvVarA.d())) ? "NA" : (String) com.google.android.gms.common.internal.q.a(jvVarA.d());
    }

    public final byte[] a(int i, boolean z) {
        this.f6878b.c(Boolean.valueOf(i == 0));
        this.f6878b.a(Boolean.valueOf(z));
        this.f6877a.a(this.f6878b.a());
        try {
            lc.a();
            if (i == 0) {
                return new com.google.firebase.b.b.a().a(gz.f6769a).a(true).a().a(this.f6877a.a()).getBytes("utf-8");
            }
            il ilVarA = this.f6877a.a();
            cu cuVar = new cu();
            gz.f6769a.a(cuVar);
            return cuVar.a().a(ilVarA);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}

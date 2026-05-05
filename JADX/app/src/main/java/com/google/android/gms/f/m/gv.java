package com.google.android.gms.f.m;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public final class gv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ex f7318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private gd f7319b = new gd();

    private gv(ex exVar) {
        this.f7318a = exVar;
    }

    public static gv a(ex exVar) {
        return new gv(exVar);
    }

    public final gv a(ev evVar) {
        this.f7318a.a(evVar);
        return this;
    }

    public final gv a(gd gdVar) {
        this.f7319b = gdVar;
        return this;
    }

    public final String a() {
        ge geVarA = this.f7318a.a().a();
        return (geVarA == null || fg.a(geVarA.d())) ? "NA" : (String) com.google.android.gms.common.internal.q.a(geVarA.d());
    }

    public final byte[] a(int i, boolean z) {
        this.f7319b.c(Boolean.valueOf(i == 0));
        this.f7319b.a(Boolean.valueOf(z));
        this.f7318a.a(this.f7319b.a());
        try {
            hj.a();
            if (i == 0) {
                return new com.google.firebase.b.b.a().a(dr.f7260a).a(true).a().a(this.f7318a.a()).getBytes("utf-8");
            }
            ey eyVarA = this.f7318a.a();
            p pVar = new p();
            dr.f7260a.a(pVar);
            return pVar.a().a(eyVarA);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}

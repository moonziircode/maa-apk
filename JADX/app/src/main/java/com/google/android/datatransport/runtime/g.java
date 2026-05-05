package com.google.android.datatransport.runtime;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.datatransport.b f4755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4756b;

    public g(com.google.android.datatransport.b bVar, byte[] bArr) {
        Objects.requireNonNull(bVar, "encoding is null");
        Objects.requireNonNull(bArr, "bytes is null");
        this.f4755a = bVar;
        this.f4756b = bArr;
    }

    public com.google.android.datatransport.b a() {
        return this.f4755a;
    }

    public byte[] b() {
        return this.f4756b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f4755a.equals(gVar.f4755a)) {
            return Arrays.equals(this.f4756b, gVar.f4756b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4755a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4756b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f4755a + ", bytes=[...]}";
    }
}

package com.bumptech.glide.load.b;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class d implements com.bumptech.glide.load.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.g f4065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.g f4066c;

    d(com.bumptech.glide.load.g gVar, com.bumptech.glide.load.g gVar2) {
        this.f4065b = gVar;
        this.f4066c = gVar2;
    }

    @Override // com.bumptech.glide.load.g
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f4065b.equals(dVar.f4065b) && this.f4066c.equals(dVar.f4066c);
    }

    @Override // com.bumptech.glide.load.g
    public int hashCode() {
        return (this.f4065b.hashCode() * 31) + this.f4066c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f4065b + ", signature=" + this.f4066c + '}';
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
        this.f4065b.a(messageDigest);
        this.f4066c.a(messageDigest);
    }
}

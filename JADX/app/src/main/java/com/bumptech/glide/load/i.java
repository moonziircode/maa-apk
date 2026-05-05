package com.bumptech.glide.load;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.b.a<h<?>, Object> f4416b = new com.bumptech.glide.h.b();

    public void a(i iVar) {
        this.f4416b.a((androidx.b.g<? extends h<?>, ? extends Object>) iVar.f4416b);
    }

    public <T> i a(h<T> hVar, T t) {
        this.f4416b.put(hVar, t);
        return this;
    }

    public <T> T a(h<T> hVar) {
        return this.f4416b.containsKey(hVar) ? (T) this.f4416b.get(hVar) : hVar.a();
    }

    @Override // com.bumptech.glide.load.g
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f4416b.equals(((i) obj).f4416b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.g
    public int hashCode() {
        return this.f4416b.hashCode();
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
        for (int i = 0; i < this.f4416b.size(); i++) {
            a(this.f4416b.b(i), this.f4416b.c(i), messageDigest);
        }
    }

    public String toString() {
        return "Options{values=" + this.f4416b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(h<T> hVar, Object obj, MessageDigest messageDigest) {
        hVar.a(obj, messageDigest);
    }
}

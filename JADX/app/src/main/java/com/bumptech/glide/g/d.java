package com.bumptech.glide.g;

import com.bumptech.glide.h.j;
import com.bumptech.glide.load.g;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3878b;

    public d(Object obj) {
        this.f3878b = j.a(obj);
    }

    public String toString() {
        return "ObjectKey{object=" + this.f3878b + '}';
    }

    @Override // com.bumptech.glide.load.g
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f3878b.equals(((d) obj).f3878b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.g
    public int hashCode() {
        return this.f3878b.hashCode();
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f3878b.toString().getBytes(f4411a));
    }
}

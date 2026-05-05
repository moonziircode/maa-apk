package com.google.firebase.g;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10101b;

    a(String str, String str2) {
        Objects.requireNonNull(str, "Null libraryName");
        this.f10100a = str;
        Objects.requireNonNull(str2, "Null version");
        this.f10101b = str2;
    }

    @Override // com.google.firebase.g.e
    public String a() {
        return this.f10100a;
    }

    @Override // com.google.firebase.g.e
    public String b() {
        return this.f10101b;
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f10100a + ", version=" + this.f10101b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f10100a.equals(eVar.a()) && this.f10101b.equals(eVar.b());
    }

    public int hashCode() {
        return ((this.f10100a.hashCode() ^ 1000003) * 1000003) ^ this.f10101b.hashCode();
    }
}

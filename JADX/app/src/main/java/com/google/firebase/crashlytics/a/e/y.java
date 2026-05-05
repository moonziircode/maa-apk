package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.ac;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class y extends ac.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f10014d;
    private final long e;
    private final boolean f;
    private final int g;
    private final String h;
    private final String i;

    y(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f10011a = i;
        Objects.requireNonNull(str, "Null model");
        this.f10012b = str;
        this.f10013c = i2;
        this.f10014d = j;
        this.e = j2;
        this.f = z;
        this.g = i3;
        Objects.requireNonNull(str2, "Null manufacturer");
        this.h = str2;
        Objects.requireNonNull(str3, "Null modelClass");
        this.i = str3;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public int a() {
        return this.f10011a;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public String b() {
        return this.f10012b;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public int c() {
        return this.f10013c;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public long d() {
        return this.f10014d;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public long e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public boolean f() {
        return this.f;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public int g() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public String h() {
        return this.h;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.b
    public String i() {
        return this.i;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f10011a + ", model=" + this.f10012b + ", availableProcessors=" + this.f10013c + ", totalRam=" + this.f10014d + ", diskSpace=" + this.e + ", isEmulator=" + this.f + ", state=" + this.g + ", manufacturer=" + this.h + ", modelClass=" + this.i + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ac.b)) {
            return false;
        }
        ac.b bVar = (ac.b) obj;
        return this.f10011a == bVar.a() && this.f10012b.equals(bVar.b()) && this.f10013c == bVar.c() && this.f10014d == bVar.d() && this.e == bVar.e() && this.f == bVar.f() && this.g == bVar.g() && this.h.equals(bVar.h()) && this.i.equals(bVar.i());
    }

    public int hashCode() {
        int iHashCode = (((((this.f10011a ^ 1000003) * 1000003) ^ this.f10012b.hashCode()) * 1000003) ^ this.f10013c) * 1000003;
        long j = this.f10014d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
    }
}

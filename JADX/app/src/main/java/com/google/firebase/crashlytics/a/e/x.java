package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.ac;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class x extends ac.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10010d;
    private final int e;
    private final String f;

    x(String str, String str2, String str3, String str4, int i, String str5) {
        Objects.requireNonNull(str, "Null appIdentifier");
        this.f10007a = str;
        Objects.requireNonNull(str2, "Null versionCode");
        this.f10008b = str2;
        Objects.requireNonNull(str3, "Null versionName");
        this.f10009c = str3;
        Objects.requireNonNull(str4, "Null installUuid");
        this.f10010d = str4;
        this.e = i;
        this.f = str5;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.a
    public String a() {
        return this.f10007a;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.a
    public String b() {
        return this.f10008b;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.a
    public String c() {
        return this.f10009c;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.a
    public String d() {
        return this.f10010d;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.a
    public int e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.a
    public String f() {
        return this.f;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f10007a + ", versionCode=" + this.f10008b + ", versionName=" + this.f10009c + ", installUuid=" + this.f10010d + ", deliveryMechanism=" + this.e + ", unityVersion=" + this.f + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ac.a)) {
            return false;
        }
        ac.a aVar = (ac.a) obj;
        if (this.f10007a.equals(aVar.a()) && this.f10008b.equals(aVar.b()) && this.f10009c.equals(aVar.c()) && this.f10010d.equals(aVar.d()) && this.e == aVar.e()) {
            String str = this.f;
            if (str == null) {
                if (aVar.f() == null) {
                    return true;
                }
            } else if (str.equals(aVar.f())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f10007a.hashCode() ^ 1000003) * 1000003) ^ this.f10008b.hashCode()) * 1000003) ^ this.f10009c.hashCode()) * 1000003) ^ this.f10010d.hashCode()) * 1000003) ^ this.e) * 1000003;
        String str = this.f;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }
}

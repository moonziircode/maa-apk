package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.ac;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class z extends ac.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10017c;

    z(String str, String str2, boolean z) {
        Objects.requireNonNull(str, "Null osRelease");
        this.f10015a = str;
        Objects.requireNonNull(str2, "Null osCodeName");
        this.f10016b = str2;
        this.f10017c = z;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.c
    public String a() {
        return this.f10015a;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.c
    public String b() {
        return this.f10016b;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac.c
    public boolean c() {
        return this.f10017c;
    }

    public String toString() {
        return "OsData{osRelease=" + this.f10015a + ", osCodeName=" + this.f10016b + ", isRooted=" + this.f10017c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ac.c)) {
            return false;
        }
        ac.c cVar = (ac.c) obj;
        return this.f10015a.equals(cVar.a()) && this.f10016b.equals(cVar.b()) && this.f10017c == cVar.c();
    }

    public int hashCode() {
        return ((((this.f10015a.hashCode() ^ 1000003) * 1000003) ^ this.f10016b.hashCode()) * 1000003) ^ (this.f10017c ? 1231 : 1237);
    }
}

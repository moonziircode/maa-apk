package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.ac;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class w extends ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ac.a f10004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ac.c f10005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ac.b f10006c;

    w(ac.a aVar, ac.c cVar, ac.b bVar) {
        Objects.requireNonNull(aVar, "Null appData");
        this.f10004a = aVar;
        Objects.requireNonNull(cVar, "Null osData");
        this.f10005b = cVar;
        Objects.requireNonNull(bVar, "Null deviceData");
        this.f10006c = bVar;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac
    public ac.a a() {
        return this.f10004a;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac
    public ac.c b() {
        return this.f10005b;
    }

    @Override // com.google.firebase.crashlytics.a.e.ac
    public ac.b c() {
        return this.f10006c;
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f10004a + ", osData=" + this.f10005b + ", deviceData=" + this.f10006c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return this.f10004a.equals(acVar.a()) && this.f10005b.equals(acVar.b()) && this.f10006c.equals(acVar.c());
    }

    public int hashCode() {
        return ((((this.f10004a.hashCode() ^ 1000003) * 1000003) ^ this.f10005b.hashCode()) * 1000003) ^ this.f10006c.hashCode();
    }
}

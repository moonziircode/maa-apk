package com.google.firebase.perf.metrics.a;

/* JADX INFO: loaded from: classes2.dex */
public class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10499a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.f.e f10500b;

    a(com.google.firebase.perf.f.e eVar) {
        this.f10500b = eVar;
    }

    @Override // com.google.firebase.perf.metrics.a.e
    public boolean a() {
        if (b()) {
            return true;
        }
        f10499a.c("ApplicationInfo is invalid");
        return false;
    }

    private boolean b() {
        com.google.firebase.perf.f.e eVar = this.f10500b;
        if (eVar == null) {
            f10499a.c("ApplicationInfo is null");
            return false;
        }
        if (!eVar.a()) {
            f10499a.c("GoogleAppId is null");
            return false;
        }
        if (!this.f10500b.b()) {
            f10499a.c("AppInstanceId is null");
            return false;
        }
        if (!this.f10500b.e()) {
            f10499a.c("ApplicationProcessState is null");
            return false;
        }
        if (!this.f10500b.c()) {
            return true;
        }
        if (!this.f10500b.d().a()) {
            f10499a.c("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.f10500b.d().b()) {
            return true;
        }
        f10499a.c("AndroidAppInfo.sdkVersion is null");
        return false;
    }
}

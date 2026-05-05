package com.google.firebase.perf.config;

import android.content.Context;
import com.google.firebase.perf.config.b;
import com.google.firebase.perf.e.j;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10374a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile a f10375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RemoteConfigManager f10376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.firebase.perf.e.c f10377d;
    private d e;

    private boolean a(float f) {
        return 0.0f <= f && f <= 1.0f;
    }

    private boolean a(long j) {
        return j >= 0;
    }

    private boolean b(long j) {
        return j > 0;
    }

    private boolean c(long j) {
        return j >= 0;
    }

    private boolean d(long j) {
        return j > 0;
    }

    public a(RemoteConfigManager remoteConfigManager, com.google.firebase.perf.e.c cVar, d dVar) {
        this.f10376c = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.f10377d = cVar == null ? new com.google.firebase.perf.e.c() : cVar;
        this.e = dVar == null ? d.a() : dVar;
    }

    public static synchronized a a() {
        if (f10375b == null) {
            f10375b = new a(null, null, null);
        }
        return f10375b;
    }

    public void a(Context context) {
        b(context.getApplicationContext());
    }

    public void b(Context context) {
        f10374a.a(j.a(context));
        this.e.a(context);
    }

    public void a(com.google.firebase.perf.e.c cVar) {
        this.f10377d = cVar;
    }

    public boolean b() {
        Boolean boolC = c();
        return (boolC == null || boolC.booleanValue()) && e();
    }

    public Boolean c() {
        if (d().booleanValue()) {
            return false;
        }
        b.C0229b c0229bA = b.C0229b.a();
        com.google.firebase.perf.e.d<Boolean> dVarJ = j(c0229bA);
        if (dVarJ.c()) {
            return dVarJ.b();
        }
        com.google.firebase.perf.e.d<Boolean> dVarA = a(c0229bA);
        if (dVarA.c()) {
            return dVarA.b();
        }
        return null;
    }

    public Boolean d() {
        b.a aVarA = b.a.a();
        com.google.firebase.perf.e.d<Boolean> dVarA = a(aVarA);
        if (dVarA.c()) {
            return dVarA.b();
        }
        return aVarA.b();
    }

    public boolean e() {
        return t() && !u();
    }

    private boolean t() {
        b.i iVarA = b.i.a();
        com.google.firebase.perf.e.d<Boolean> dVarF = f(iVarA);
        if (dVarF.c()) {
            if (this.f10376c.isLastFetchFailed()) {
                return false;
            }
            this.e.a(iVarA.R_(), dVarF.b().booleanValue());
            return dVarF.b().booleanValue();
        }
        com.google.firebase.perf.e.d<Boolean> dVarJ = j(iVarA);
        if (dVarJ.c()) {
            return dVarJ.b().booleanValue();
        }
        return iVarA.d().booleanValue();
    }

    private boolean u() {
        b.h hVarA = b.h.a();
        com.google.firebase.perf.e.d<String> dVarG = g(hVarA);
        if (dVarG.c()) {
            this.e.a(hVarA.R_(), dVarG.b());
            return a(dVarG.b());
        }
        com.google.firebase.perf.e.d<String> dVarK = k(hVarA);
        if (dVarK.c()) {
            return a(dVarK.b());
        }
        return a(hVarA.d());
    }

    private boolean a(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(";")) {
            if (str2.trim().equals(com.google.firebase.perf.a.f10344b)) {
                return true;
            }
        }
        return false;
    }

    public float f() {
        b.r rVarA = b.r.a();
        com.google.firebase.perf.e.d<Float> dVarD = d(rVarA);
        if (dVarD.c() && a(dVarD.b().floatValue())) {
            this.e.a(rVarA.R_(), dVarD.b().floatValue());
            return dVarD.b().floatValue();
        }
        com.google.firebase.perf.e.d<Float> dVarH = h(rVarA);
        if (dVarH.c() && a(dVarH.b().floatValue())) {
            return dVarH.b().floatValue();
        }
        return rVarA.d().floatValue();
    }

    public float g() {
        b.f fVarA = b.f.a();
        com.google.firebase.perf.e.d<Float> dVarD = d(fVarA);
        if (dVarD.c() && a(dVarD.b().floatValue())) {
            this.e.a(fVarA.R_(), dVarD.b().floatValue());
            return dVarD.b().floatValue();
        }
        com.google.firebase.perf.e.d<Float> dVarH = h(fVarA);
        if (dVarH.c() && a(dVarH.b().floatValue())) {
            return dVarH.b().floatValue();
        }
        return fVarA.d().floatValue();
    }

    public float h() {
        b.o oVarA = b.o.a();
        com.google.firebase.perf.e.d<Float> dVarB = b(oVarA);
        if (dVarB.c()) {
            float fFloatValue = dVarB.b().floatValue() / 100.0f;
            if (a(fFloatValue)) {
                return fFloatValue;
            }
        }
        com.google.firebase.perf.e.d<Float> dVarD = d(oVarA);
        if (dVarD.c() && a(dVarD.b().floatValue())) {
            this.e.a(oVarA.R_(), dVarD.b().floatValue());
            return dVarD.b().floatValue();
        }
        com.google.firebase.perf.e.d<Float> dVarH = h(oVarA);
        if (dVarH.c() && a(dVarH.b().floatValue())) {
            return dVarH.b().floatValue();
        }
        return oVarA.d().floatValue();
    }

    public long i() {
        b.k kVarA = b.k.a();
        com.google.firebase.perf.e.d<Long> dVarC = c(kVarA);
        if (dVarC.c() && c(dVarC.b().longValue())) {
            return dVarC.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarE = e(kVarA);
        if (dVarE.c() && c(dVarE.b().longValue())) {
            this.e.a(kVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(kVarA);
        if (dVarI.c() && c(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return kVarA.d().longValue();
    }

    public long j() {
        b.j jVarA = b.j.a();
        com.google.firebase.perf.e.d<Long> dVarC = c(jVarA);
        if (dVarC.c() && c(dVarC.b().longValue())) {
            return dVarC.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarE = e(jVarA);
        if (dVarE.c() && c(dVarE.b().longValue())) {
            this.e.a(jVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(jVarA);
        if (dVarI.c() && c(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return jVarA.d().longValue();
    }

    public long k() {
        b.n nVarA = b.n.a();
        com.google.firebase.perf.e.d<Long> dVarC = c(nVarA);
        if (dVarC.c() && c(dVarC.b().longValue())) {
            return dVarC.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarE = e(nVarA);
        if (dVarE.c() && c(dVarE.b().longValue())) {
            this.e.a(nVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(nVarA);
        if (dVarI.c() && c(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return nVarA.d().longValue();
    }

    public long l() {
        b.m mVarA = b.m.a();
        com.google.firebase.perf.e.d<Long> dVarC = c(mVarA);
        if (dVarC.c() && c(dVarC.b().longValue())) {
            return dVarC.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarE = e(mVarA);
        if (dVarE.c() && c(dVarE.b().longValue())) {
            this.e.a(mVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(mVarA);
        if (dVarI.c() && c(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return mVarA.d().longValue();
    }

    public long m() {
        b.l lVarA = b.l.a();
        com.google.firebase.perf.e.d<Long> dVarC = c(lVarA);
        if (dVarC.c() && d(dVarC.b().longValue())) {
            return dVarC.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarE = e(lVarA);
        if (dVarE.c() && d(dVarE.b().longValue())) {
            this.e.a(lVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(lVarA);
        if (dVarI.c() && d(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return lVarA.d().longValue();
    }

    public long n() {
        b.q qVarA = b.q.a();
        com.google.firebase.perf.e.d<Long> dVarE = e(qVarA);
        if (dVarE.c() && a(dVarE.b().longValue())) {
            this.e.a(qVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(qVarA);
        if (dVarI.c() && a(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return qVarA.d().longValue();
    }

    public long o() {
        b.p pVarA = b.p.a();
        com.google.firebase.perf.e.d<Long> dVarE = e(pVarA);
        if (dVarE.c() && a(dVarE.b().longValue())) {
            this.e.a(pVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(pVarA);
        if (dVarI.c() && a(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return pVarA.d().longValue();
    }

    public long p() {
        b.e eVarA = b.e.a();
        com.google.firebase.perf.e.d<Long> dVarE = e(eVarA);
        if (dVarE.c() && a(dVarE.b().longValue())) {
            this.e.a(eVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(eVarA);
        if (dVarI.c() && a(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return eVarA.d().longValue();
    }

    public long q() {
        b.d dVarA = b.d.a();
        com.google.firebase.perf.e.d<Long> dVarE = e(dVarA);
        if (dVarE.c() && a(dVarE.b().longValue())) {
            this.e.a(dVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(dVarA);
        if (dVarI.c() && a(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return dVarA.d().longValue();
    }

    public long r() {
        b.g gVarA = b.g.a();
        com.google.firebase.perf.e.d<Long> dVarE = e(gVarA);
        if (dVarE.c() && b(dVarE.b().longValue())) {
            this.e.a(gVarA.R_(), dVarE.b().longValue());
            return dVarE.b().longValue();
        }
        com.google.firebase.perf.e.d<Long> dVarI = i(gVarA);
        if (dVarI.c() && b(dVarI.b().longValue())) {
            return dVarI.b().longValue();
        }
        return gVarA.d().longValue();
    }

    public String s() {
        String strA;
        b.c cVarA = b.c.a();
        if (com.google.firebase.perf.a.f10343a.booleanValue()) {
            return cVarA.d();
        }
        String strE = cVarA.e();
        long jLongValue = strE != null ? ((Long) this.f10376c.getRemoteConfigValueOrDefault(strE, -1L)).longValue() : -1L;
        String strR_ = cVarA.R_();
        if (b.c.b(jLongValue) && (strA = b.c.a(jLongValue)) != null) {
            this.e.a(strR_, strA);
            return strA;
        }
        com.google.firebase.perf.e.d<String> dVarK = k(cVarA);
        if (dVarK.c()) {
            return dVarK.b();
        }
        return cVarA.d();
    }

    private com.google.firebase.perf.e.d<Boolean> a(c<Boolean> cVar) {
        return this.f10377d.b(cVar.c());
    }

    private com.google.firebase.perf.e.d<Float> b(c<Float> cVar) {
        return this.f10377d.c(cVar.c());
    }

    private com.google.firebase.perf.e.d<Long> c(c<Long> cVar) {
        return this.f10377d.d(cVar.c());
    }

    private com.google.firebase.perf.e.d<Float> d(c<Float> cVar) {
        return this.f10376c.getFloat(cVar.e());
    }

    private com.google.firebase.perf.e.d<Long> e(c<Long> cVar) {
        return this.f10376c.getLong(cVar.e());
    }

    private com.google.firebase.perf.e.d<Boolean> f(c<Boolean> cVar) {
        return this.f10376c.getBoolean(cVar.e());
    }

    private com.google.firebase.perf.e.d<String> g(c<String> cVar) {
        return this.f10376c.getString(cVar.e());
    }

    private com.google.firebase.perf.e.d<Float> h(c<Float> cVar) {
        return this.e.c(cVar.R_());
    }

    private com.google.firebase.perf.e.d<Long> i(c<Long> cVar) {
        return this.e.d(cVar.R_());
    }

    private com.google.firebase.perf.e.d<Boolean> j(c<Boolean> cVar) {
        return this.e.a(cVar.R_());
    }

    private com.google.firebase.perf.e.d<String> k(c<String> cVar) {
        return this.e.b(cVar.R_());
    }
}

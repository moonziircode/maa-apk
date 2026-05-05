package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class fg {
    private long A;
    private long B;
    private String C;
    private boolean D;
    private long E;
    private long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ey f7815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7818d;
    private String e;
    private String f;
    private long g;
    private long h;
    private long i;
    private String j;
    private long k;
    private String l;
    private long m;
    private long n;
    private boolean o;
    private long p;
    private boolean q;
    private String r;
    private Boolean s;
    private long t;
    private List<String> u;
    private String v;
    private long w;
    private long x;
    private long y;
    private long z;

    fg(ey eyVar, String str) {
        com.google.android.gms.common.internal.q.a(eyVar);
        com.google.android.gms.common.internal.q.a(str);
        this.f7815a = eyVar;
        this.f7816b = str;
        eyVar.z_().u_();
    }

    public final String A() {
        this.f7815a.z_().u_();
        return this.C;
    }

    public final String B() {
        this.f7815a.z_().u_();
        return this.e;
    }

    public final List<String> C() {
        this.f7815a.z_().u_();
        return this.u;
    }

    public final void D() {
        this.f7815a.z_().u_();
        this.D = false;
    }

    public final void E() {
        this.f7815a.z_().u_();
        long j = this.g + 1;
        if (j > 2147483647L) {
            this.f7815a.y_().i().a("Bundle index overflow. appId", dn.a(this.f7816b));
            j = 0;
        }
        this.D = true;
        this.g = j;
    }

    public final boolean F() {
        this.f7815a.z_().u_();
        return this.q;
    }

    public final boolean G() {
        this.f7815a.z_().u_();
        return this.o;
    }

    public final boolean H() {
        this.f7815a.z_().u_();
        return this.D;
    }

    public final long a() {
        this.f7815a.z_().u_();
        return this.p;
    }

    public final void a(long j) {
        this.f7815a.z_().u_();
        this.D |= this.p != j;
        this.p = j;
    }

    public final void a(Boolean bool) {
        this.f7815a.z_().u_();
        boolean z = this.D;
        Boolean bool2 = this.s;
        int i = kd.f8124a;
        this.D = z | (!((bool2 == null && bool == null) ? true : bool2 == null ? false : bool2.equals(bool)));
        this.s = bool;
    }

    public final void a(String str) {
        this.f7815a.z_().u_();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ kd.c(this.r, str);
        this.r = str;
    }

    public final void a(List<String> list) {
        this.f7815a.z_().u_();
        List<String> list2 = this.u;
        int i = kd.f8124a;
        if (list2 == null && list == null) {
            return;
        }
        if (list2 != null && list2.equals(list)) {
            return;
        }
        this.D = true;
        this.u = list != null ? new ArrayList(list) : null;
    }

    public final void a(boolean z) {
        this.f7815a.z_().u_();
        this.D |= this.q != z;
        this.q = z;
    }

    public final long b() {
        this.f7815a.z_().u_();
        return this.k;
    }

    public final void b(long j) {
        this.f7815a.z_().u_();
        this.D |= this.k != j;
        this.k = j;
    }

    public final void b(String str) {
        this.f7815a.z_().u_();
        this.D |= !kd.c(this.f7817c, str);
        this.f7817c = str;
    }

    public final void b(boolean z) {
        this.f7815a.z_().u_();
        this.D |= this.o != z;
        this.o = z;
    }

    public final long c() {
        this.f7815a.z_().u_();
        return this.E;
    }

    public final void c(long j) {
        this.f7815a.z_().u_();
        this.D |= this.E != j;
        this.E = j;
    }

    public final void c(String str) {
        this.f7815a.z_().u_();
        this.D |= !kd.c(this.l, str);
        this.l = str;
    }

    public final long d() {
        this.f7815a.z_().u_();
        return this.z;
    }

    public final void d(long j) {
        this.f7815a.z_().u_();
        this.D |= this.z != j;
        this.z = j;
    }

    public final void d(String str) {
        this.f7815a.z_().u_();
        this.D |= !kd.c(this.j, str);
        this.j = str;
    }

    public final long e() {
        this.f7815a.z_().u_();
        return this.A;
    }

    public final void e(long j) {
        this.f7815a.z_().u_();
        this.D |= this.A != j;
        this.A = j;
    }

    public final void e(String str) {
        this.f7815a.z_().u_();
        this.D |= !kd.c(this.f, str);
        this.f = str;
    }

    public final long f() {
        this.f7815a.z_().u_();
        return this.y;
    }

    public final void f(long j) {
        this.f7815a.z_().u_();
        this.D |= this.y != j;
        this.y = j;
    }

    public final void f(String str) {
        this.f7815a.z_().u_();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ kd.c(this.v, str);
        this.v = str;
    }

    public final long g() {
        this.f7815a.z_().u_();
        return this.x;
    }

    public final void g(long j) {
        this.f7815a.z_().u_();
        this.D |= this.x != j;
        this.x = j;
    }

    public final void g(String str) {
        this.f7815a.z_().u_();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ kd.c(this.f7818d, str);
        this.f7818d = str;
    }

    public final long h() {
        this.f7815a.z_().u_();
        return this.B;
    }

    public final void h(long j) {
        this.f7815a.z_().u_();
        this.D |= this.B != j;
        this.B = j;
    }

    public final void h(String str) {
        this.f7815a.z_().u_();
        this.D |= !kd.c(this.C, str);
        this.C = str;
    }

    public final long i() {
        this.f7815a.z_().u_();
        return this.w;
    }

    public final void i(long j) {
        this.f7815a.z_().u_();
        this.D |= this.w != j;
        this.w = j;
    }

    public final void i(String str) {
        this.f7815a.z_().u_();
        this.D |= !kd.c(this.e, str);
        this.e = str;
    }

    public final long j() {
        this.f7815a.z_().u_();
        return this.n;
    }

    public final void j(long j) {
        this.f7815a.z_().u_();
        this.D |= this.n != j;
        this.n = j;
    }

    public final long k() {
        this.f7815a.z_().u_();
        return this.t;
    }

    public final void k(long j) {
        this.f7815a.z_().u_();
        this.D |= this.t != j;
        this.t = j;
    }

    public final long l() {
        this.f7815a.z_().u_();
        return this.F;
    }

    public final void l(long j) {
        this.f7815a.z_().u_();
        this.D |= this.F != j;
        this.F = j;
    }

    public final long m() {
        this.f7815a.z_().u_();
        return this.m;
    }

    public final void m(long j) {
        this.f7815a.z_().u_();
        this.D |= this.m != j;
        this.m = j;
    }

    public final long n() {
        this.f7815a.z_().u_();
        return this.i;
    }

    public final void n(long j) {
        this.f7815a.z_().u_();
        this.D |= this.i != j;
        this.i = j;
    }

    public final long o() {
        this.f7815a.z_().u_();
        return this.g;
    }

    public final void o(long j) {
        com.google.android.gms.common.internal.q.b(j >= 0);
        this.f7815a.z_().u_();
        this.D = (this.g != j) | this.D;
        this.g = j;
    }

    public final long p() {
        this.f7815a.z_().u_();
        return this.h;
    }

    public final void p(long j) {
        this.f7815a.z_().u_();
        this.D |= this.h != j;
        this.h = j;
    }

    public final Boolean q() {
        this.f7815a.z_().u_();
        return this.s;
    }

    public final String r() {
        this.f7815a.z_().u_();
        return this.r;
    }

    public final String s() {
        this.f7815a.z_().u_();
        String str = this.C;
        h((String) null);
        return str;
    }

    public final String t() {
        this.f7815a.z_().u_();
        return this.f7816b;
    }

    public final String u() {
        this.f7815a.z_().u_();
        return this.f7817c;
    }

    public final String v() {
        this.f7815a.z_().u_();
        return this.l;
    }

    public final String w() {
        this.f7815a.z_().u_();
        return this.j;
    }

    public final String x() {
        this.f7815a.z_().u_();
        return this.f;
    }

    public final String y() {
        this.f7815a.z_().u_();
        return this.v;
    }

    public final String z() {
        this.f7815a.z_().u_();
        return this.f7818d;
    }
}

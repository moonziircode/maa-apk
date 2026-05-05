package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.a.a.a;
import com.karumi.dexter.BuildConfig;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
final class ec extends ft {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Pair<String, Long> f7743a = new Pair<>(BuildConfig.FLAVOR, 0L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ea f7744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dy f7745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dy f7746d;
    public final eb e;
    public final dy f;
    public final dw g;
    public final eb h;
    public final dw i;
    public final dy j;
    public boolean k;
    public final dw l;
    public final dw m;
    public final dy n;
    public final eb o;
    public final eb p;
    public final dy q;
    public final dx r;
    private SharedPreferences t;
    private String u;
    private boolean v;
    private long w;

    ec(ey eyVar) {
        super(eyVar);
        this.f = new dy(this, "session_timeout", 1800000L);
        this.g = new dw(this, "start_new_session", true);
        this.j = new dy(this, "last_pause_time", 0L);
        this.h = new eb(this, "non_personalized_ads", null);
        this.i = new dw(this, "allow_remote_dynamite", false);
        this.f7745c = new dy(this, "first_open_time", 0L);
        this.f7746d = new dy(this, "app_install_time", 0L);
        this.e = new eb(this, "app_instance_id", null);
        this.l = new dw(this, "app_backgrounded", false);
        this.m = new dw(this, "deep_link_retrieval_complete", false);
        this.n = new dy(this, "deep_link_retrieval_attempts", 0L);
        this.o = new eb(this, "firebase_feature_rollouts", null);
        this.p = new eb(this, "deferred_attribution_cache", null);
        this.q = new dy(this, "deferred_attribution_cache_timestamp", 0L);
        this.r = new dx(this, "default_event_parameters", null);
    }

    final h N_() {
        u_();
        return h.a(b().getString("consent_settings", "G1"));
    }

    final Pair<String, Boolean> a(String str) {
        u_();
        long jB = this.s.c().b();
        String str2 = this.u;
        if (str2 != null && jB < this.w) {
            return new Pair<>(str2, Boolean.valueOf(this.v));
        }
        this.w = jB + this.s.f().c(str, da.f7676a);
        com.google.android.gms.a.a.a.a(true);
        try {
            a.C0122a c0122aA = com.google.android.gms.a.a.a.a(this.s.O_());
            this.u = BuildConfig.FLAVOR;
            String strA = c0122aA.a();
            if (strA != null) {
                this.u = strA;
            }
            this.v = c0122aA.b();
        } catch (Exception e) {
            this.s.y_().J_().a("Unable to get advertising id", e);
            this.u = BuildConfig.FLAVOR;
        }
        com.google.android.gms.a.a.a.a(false);
        return new Pair<>(this.u, Boolean.valueOf(this.v));
    }

    final void a(Boolean bool) {
        u_();
        SharedPreferences.Editor editorEdit = b().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final void a(boolean z) {
        u_();
        this.s.y_().h().a("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = b().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    final boolean a(int i) {
        return h.a(i, b().getInt("consent_source", 100));
    }

    final boolean a(long j) {
        return j - this.f.a() > this.j.a();
    }

    protected final SharedPreferences b() {
        u_();
        m();
        com.google.android.gms.common.internal.q.a(this.t);
        return this.t;
    }

    final Boolean d() {
        u_();
        if (b().contains("measurement_enabled")) {
            return Boolean.valueOf(b().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.ft
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    protected final void e() {
        SharedPreferences sharedPreferences = this.s.O_().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.t = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.k = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.t.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.s.f();
        this.f7744b = new ea(this, "health_monitor", Math.max(0L, da.f7677b.a(null).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.ft
    protected final boolean f() {
        return true;
    }

    final boolean g() {
        SharedPreferences sharedPreferences = this.t;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}

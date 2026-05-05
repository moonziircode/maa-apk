package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class mp implements mo {
    public static final gp<Long> A;
    public static final gp<Long> B;
    public static final gp<Long> C;
    public static final gp<Long> D;
    public static final gp<Long> E;
    public static final gp<Long> F;
    public static final gp<Long> G;
    public static final gp<Long> H;
    public static final gp<Long> I;
    public static final gp<Long> J;
    public static final gp<String> K;
    public static final gp<Long> L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Long> f6175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Long> f6176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Long> f6177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gp<String> f6178d;
    public static final gp<String> e;
    public static final gp<String> f;
    public static final gp<Long> g;
    public static final gp<Long> h;
    public static final gp<Long> i;
    public static final gp<Long> j;
    public static final gp<Long> k;
    public static final gp<Long> l;
    public static final gp<Long> m;
    public static final gp<Long> n;
    public static final gp<Long> o;
    public static final gp<Long> p;
    public static final gp<Long> q;
    public static final gp<Long> r;
    public static final gp<String> s;
    public static final gp<Long> t;
    public static final gp<Long> u;
    public static final gp<Long> v;
    public static final gp<Long> w;
    public static final gp<Long> x;
    public static final gp<Long> y;
    public static final gp<Long> z;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6175a = gmVar.a("measurement.ad_id_cache_time", 10000L);
        f6176b = gmVar.a("measurement.max_bundles_per_iteration", 100L);
        f6177c = gmVar.a("measurement.config.cache_time", 86400000L);
        f6178d = gmVar.a("measurement.log_tag", "FA");
        e = gmVar.a("measurement.config.url_authority", "app-measurement.com");
        f = gmVar.a("measurement.config.url_scheme", "https");
        g = gmVar.a("measurement.upload.debug_upload_interval", 1000L);
        h = gmVar.a("measurement.lifetimevalue.max_currency_tracked", 4L);
        i = gmVar.a("measurement.store.max_stored_events_per_app", 100000L);
        j = gmVar.a("measurement.experiment.max_ids", 50L);
        k = gmVar.a("measurement.audience.filter_result_max_count", 200L);
        l = gmVar.a("measurement.alarm_manager.minimum_interval", 60000L);
        m = gmVar.a("measurement.upload.minimum_delay", 500L);
        n = gmVar.a("measurement.monitoring.sample_period_millis", 86400000L);
        o = gmVar.a("measurement.upload.realtime_upload_interval", 10000L);
        p = gmVar.a("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        q = gmVar.a("measurement.config.cache_time.service", 3600000L);
        r = gmVar.a("measurement.service_client.idle_disconnect_millis", 5000L);
        s = gmVar.a("measurement.log_tag.service", "FA-SVC");
        t = gmVar.a("measurement.upload.stale_data_deletion_interval", 86400000L);
        u = gmVar.a("measurement.sdk.attribution.cache.ttl", 604800000L);
        v = gmVar.a("measurement.upload.backoff_period", 43200000L);
        w = gmVar.a("measurement.upload.initial_upload_delay_time", 15000L);
        x = gmVar.a("measurement.upload.interval", 3600000L);
        y = gmVar.a("measurement.upload.max_bundle_size", 65536L);
        z = gmVar.a("measurement.upload.max_bundles", 100L);
        A = gmVar.a("measurement.upload.max_conversions_per_day", 500L);
        B = gmVar.a("measurement.upload.max_error_events_per_day", 1000L);
        C = gmVar.a("measurement.upload.max_events_per_bundle", 1000L);
        D = gmVar.a("measurement.upload.max_events_per_day", 100000L);
        E = gmVar.a("measurement.upload.max_public_events_per_day", 50000L);
        F = gmVar.a("measurement.upload.max_queue_time", 2419200000L);
        G = gmVar.a("measurement.upload.max_realtime_events_per_day", 10L);
        H = gmVar.a("measurement.upload.max_batch_size", 65536L);
        I = gmVar.a("measurement.upload.retry_count", 6L);
        J = gmVar.a("measurement.upload.retry_time", 1800000L);
        K = gmVar.a("measurement.upload.url", "https://app-measurement.com/a");
        L = gmVar.a("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.f.j.mo
    public final long A() {
        return F.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long B() {
        return G.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long C() {
        return H.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long D() {
        return I.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long E() {
        return J.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long F() {
        return L.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final String G() {
        return e.a();
    }

    @Override // com.google.android.gms.f.j.mo
    public final String H() {
        return f.a();
    }

    @Override // com.google.android.gms.f.j.mo
    public final String I() {
        return K.a();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long a() {
        return f6175a.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long b() {
        return f6176b.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long c() {
        return f6177c.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long d() {
        return g.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long e() {
        return h.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long f() {
        return i.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long g() {
        return j.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long h() {
        return k.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long i() {
        return l.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long j() {
        return m.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long k() {
        return n.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long l() {
        return o.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long m() {
        return p.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long n() {
        return r.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long o() {
        return t.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long p() {
        return u.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long q() {
        return v.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long r() {
        return w.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long s() {
        return x.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long t() {
        return y.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long u() {
        return z.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long v() {
        return A.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long w() {
        return B.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long x() {
        return C.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long y() {
        return D.a().longValue();
    }

    @Override // com.google.android.gms.f.j.mo
    public final long z() {
        return E.a().longValue();
    }
}

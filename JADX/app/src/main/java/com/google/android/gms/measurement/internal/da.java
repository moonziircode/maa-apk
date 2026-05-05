package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.f.j.mb;
import com.google.android.gms.f.j.me;
import com.google.android.gms.f.j.mh;
import com.google.android.gms.f.j.mk;
import com.google.android.gms.f.j.mn;
import com.google.android.gms.f.j.mq;
import com.google.android.gms.f.j.mt;
import com.google.android.gms.f.j.mw;
import com.google.android.gms.f.j.mz;
import com.google.android.gms.f.j.nd;
import com.google.android.gms.f.j.ng;
import com.google.android.gms.f.j.nj;
import com.google.android.gms.f.j.nm;
import com.google.android.gms.f.j.np;
import com.google.android.gms.f.j.ns;
import com.google.android.gms.f.j.nv;
import com.google.android.gms.f.j.ny;
import com.google.android.gms.f.j.ob;
import com.google.android.gms.f.j.of;
import com.google.android.gms.f.j.oi;
import com.google.android.gms.f.j.ol;
import com.google.android.gms.f.j.oo;
import com.google.android.gms.f.j.or;
import com.google.android.gms.f.j.ou;
import com.google.android.gms.f.j.ox;
import com.google.android.gms.f.j.pa;
import com.google.android.gms.f.j.pe;
import com.google.android.gms.f.j.ph;
import com.google.android.gms.f.j.pk;
import com.google.android.gms.f.j.pn;
import com.google.android.gms.f.j.pq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class da {
    public static final cz<Long> A;
    public static final cz<Integer> B;
    public static final cz<Long> C;
    public static final cz<Integer> D;
    public static final cz<Integer> E;
    public static final cz<Integer> F;
    public static final cz<Integer> G;
    public static final cz<Integer> H;
    public static final cz<Long> I;
    public static final cz<Boolean> J;
    public static final cz<String> K;
    public static final cz<Long> L;
    public static final cz<Integer> M;
    public static final cz<Double> N;
    public static final cz<Integer> O;
    public static final cz<Integer> P;
    public static final cz<Long> Q;
    public static final cz<Boolean> R;
    public static final cz<Boolean> S;
    public static final cz<Boolean> T;
    public static final cz<Boolean> U;
    public static final cz<Boolean> V;
    public static final cz<Boolean> W;
    public static final cz<Boolean> X;
    public static final cz<Boolean> Y;
    public static final cz<Boolean> Z;
    public static final cz<Boolean> aA;
    public static final cz<Boolean> aa;
    public static final cz<Boolean> ab;
    public static final cz<Boolean> ac;
    public static final cz<Boolean> ad;
    public static final cz<Boolean> ae;
    public static final cz<Boolean> af;
    public static final cz<Boolean> ag;
    public static final cz<Boolean> ah;
    public static final cz<Boolean> ai;
    public static final cz<Boolean> aj;
    public static final cz<Boolean> ak;
    public static final cz<Boolean> al;
    public static final cz<Boolean> am;
    public static final cz<Boolean> an;
    public static final cz<Integer> ao;
    public static final cz<Boolean> ap;
    public static final cz<Boolean> aq;
    public static final cz<Boolean> ar;
    public static final cz<Boolean> as;
    public static final cz<Boolean> at;
    public static final cz<Boolean> au;
    public static final cz<Boolean> av;
    public static final cz<Boolean> aw;
    public static final cz<Boolean> ax;
    public static final cz<Boolean> ay;
    public static final cz<Boolean> az;
    public static final cz<Integer> i;
    public static final cz<Integer> j;
    public static final cz<Integer> k;
    public static final cz<Integer> l;
    public static final cz<Integer> m;
    public static final cz<Integer> n;
    public static final cz<Integer> o;
    public static final cz<String> p;
    public static final cz<Long> q;
    public static final cz<Long> r;
    public static final cz<Long> s;
    public static final cz<Long> t;
    public static final cz<Long> u;
    public static final cz<Long> v;
    public static final cz<Long> w;
    public static final cz<Long> x;
    public static final cz<Long> y;
    public static final cz<Long> z;
    private static final List<cz<?>> aB = Collections.synchronizedList(new ArrayList());
    private static final Set<cz<?>> aC = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cz<Long> f7676a = a("measurement.ad_id_cache_time", 10000L, 10000L, new cw() { // from class: com.google.android.gms.measurement.internal.w
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return Long.valueOf(mn.b());
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cz<Long> f7677b = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new cw() { // from class: com.google.android.gms.measurement.internal.ai
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return Long.valueOf(mn.l());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cz<Long> f7678c = a("measurement.config.cache_time", 86400000L, 3600000L, new cw() { // from class: com.google.android.gms.measurement.internal.z
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return Long.valueOf(mn.d());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final cz<String> f7679d = a("measurement.config.url_scheme", "https", "https", new cw() { // from class: com.google.android.gms.measurement.internal.am
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return mn.J();
        }
    });
    public static final cz<String> e = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new cw() { // from class: com.google.android.gms.measurement.internal.ay
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return mn.I();
        }
    });
    public static final cz<Integer> f = a("measurement.upload.max_bundles", 100, 100, new cw() { // from class: com.google.android.gms.measurement.internal.bl
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return Integer.valueOf((int) mn.v());
        }
    });
    public static final cz<Integer> g = a("measurement.upload.max_batch_size", 65536, 65536, new cw() { // from class: com.google.android.gms.measurement.internal.bx
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return Integer.valueOf((int) mn.D());
        }
    });
    public static final cz<Integer> h = a("measurement.upload.max_bundle_size", 65536, 65536, new cw() { // from class: com.google.android.gms.measurement.internal.ck
        @Override // com.google.android.gms.measurement.internal.cw
        public final Object a() {
            cz<Long> czVar = da.f7676a;
            return Integer.valueOf((int) mn.u());
        }
    });

    static {
        Integer numValueOf = Integer.valueOf(com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS);
        i = a("measurement.upload.max_events_per_bundle", numValueOf, numValueOf, new cw() { // from class: com.google.android.gms.measurement.internal.cr
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.y());
            }
        });
        j = a("measurement.upload.max_events_per_day", 100000, 100000, new cw() { // from class: com.google.android.gms.measurement.internal.cs
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.z());
            }
        });
        k = a("measurement.upload.max_error_events_per_day", numValueOf, numValueOf, new cw() { // from class: com.google.android.gms.measurement.internal.at
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.x());
            }
        });
        Integer numValueOf2 = Integer.valueOf(SQLiteDatabase.SQLITE_MAX_LIKE_PATTERN_LENGTH);
        l = a("measurement.upload.max_public_events_per_day", numValueOf2, numValueOf2, new cw() { // from class: com.google.android.gms.measurement.internal.bf
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.A());
            }
        });
        Integer numValueOf3 = Integer.valueOf(ModuleDescriptor.MODULE_VERSION);
        m = a("measurement.upload.max_conversions_per_day", numValueOf3, numValueOf3, new cw() { // from class: com.google.android.gms.measurement.internal.bq
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.w());
            }
        });
        n = a("measurement.upload.max_realtime_events_per_day", 10, 10, new cw() { // from class: com.google.android.gms.measurement.internal.cb
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.C());
            }
        });
        o = a("measurement.store.max_stored_events_per_app", 100000, 100000, new cw() { // from class: com.google.android.gms.measurement.internal.cn
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.g());
            }
        });
        p = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new cw() { // from class: com.google.android.gms.measurement.internal.ct
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return mn.K();
            }
        });
        q = a("measurement.upload.backoff_period", 43200000L, 43200000L, new cw() { // from class: com.google.android.gms.measurement.internal.cu
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.r());
            }
        });
        r = a("measurement.upload.window_interval", 3600000L, 3600000L, new cw() { // from class: com.google.android.gms.measurement.internal.cv
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.G());
            }
        });
        s = a("measurement.upload.interval", 3600000L, 3600000L, new cw() { // from class: com.google.android.gms.measurement.internal.x
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.t());
            }
        });
        t = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new cw() { // from class: com.google.android.gms.measurement.internal.y
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.m());
            }
        });
        u = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new cw() { // from class: com.google.android.gms.measurement.internal.aa
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.e());
            }
        });
        v = a("measurement.upload.minimum_delay", 500L, 500L, new cw() { // from class: com.google.android.gms.measurement.internal.ac
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.k());
            }
        });
        w = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new cw() { // from class: com.google.android.gms.measurement.internal.ad
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.j());
            }
        });
        x = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new cw() { // from class: com.google.android.gms.measurement.internal.ae
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.p());
            }
        });
        y = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new cw() { // from class: com.google.android.gms.measurement.internal.af
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.n());
            }
        });
        z = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new cw() { // from class: com.google.android.gms.measurement.internal.ag
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.s());
            }
        });
        A = a("measurement.upload.retry_time", 1800000L, 1800000L, new cw() { // from class: com.google.android.gms.measurement.internal.ah
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.F());
            }
        });
        B = a("measurement.upload.retry_count", 6, 6, new cw() { // from class: com.google.android.gms.measurement.internal.aj
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.E());
            }
        });
        C = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new cw() { // from class: com.google.android.gms.measurement.internal.ak
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.B());
            }
        });
        D = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new cw() { // from class: com.google.android.gms.measurement.internal.al
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.f());
            }
        });
        E = a("measurement.audience.filter_result_max_count", 200, 200, new cw() { // from class: com.google.android.gms.measurement.internal.an
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.i());
            }
        });
        F = a("measurement.upload.max_public_user_properties", 25, 25, null);
        G = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
        H = a("measurement.upload.max_public_event_params", 25, 25, null);
        I = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new cw() { // from class: com.google.android.gms.measurement.internal.ao
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.o());
            }
        });
        J = a("measurement.test.boolean_flag", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.ap
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ol.g());
            }
        });
        K = a("measurement.test.string_flag", "---", "---", new cw() { // from class: com.google.android.gms.measurement.internal.aq
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return ol.f();
            }
        });
        L = a("measurement.test.long_flag", -1L, -1L, new cw() { // from class: com.google.android.gms.measurement.internal.ar
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(ol.d());
            }
        });
        M = a("measurement.test.int_flag", -2, -2, new cw() { // from class: com.google.android.gms.measurement.internal.as
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) ol.c());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        N = a("measurement.test.double_flag", dValueOf, dValueOf, new cw() { // from class: com.google.android.gms.measurement.internal.au
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Double.valueOf(ol.b());
            }
        });
        O = a("measurement.experiment.max_ids", 50, 50, new cw() { // from class: com.google.android.gms.measurement.internal.av
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.h());
            }
        });
        P = a("measurement.max_bundles_per_iteration", 100, 100, new cw() { // from class: com.google.android.gms.measurement.internal.aw
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mn.c());
            }
        });
        Q = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new cw() { // from class: com.google.android.gms.measurement.internal.ax
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Long.valueOf(mn.q());
            }
        });
        R = a("measurement.validation.internal_limits_internal_event_params", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.az
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(of.c());
            }
        });
        S = a("measurement.collection.firebase_global_collection_flag_enabled", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.ba
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(np.c());
            }
        });
        T = a("measurement.collection.redundant_engagement_removal_enabled", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bb
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(nm.c());
            }
        });
        U = a("measurement.collection.log_event_and_bundle_v2", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.bd
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(or.c());
            }
        });
        V = a("measurement.quality.checksum", false, false, null);
        W = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.be
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ng.e());
            }
        });
        X = a("measurement.audience.refresh_event_count_filters_timestamp", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bg
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ng.d());
            }
        });
        Y = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bh
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ng.f());
            }
        });
        Z = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.bi
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(pk.c());
            }
        });
        aa = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bj
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(nv.d());
            }
        });
        ab = a("measurement.sdk.collection.enable_extend_user_property_size", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.bk
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(nv.c());
            }
        });
        ac = a("measurement.upload.file_lock_state_check", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.bm
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(pq.c());
            }
        });
        ad = a("measurement.ga.ga_app_id", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bn
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ns.d());
            }
        });
        ae = a("measurement.lifecycle.app_in_background_parameter", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bo
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ny.d());
            }
        });
        af = a("measurement.integration.disable_firebase_instance_id", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bp
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ph.d());
            }
        });
        ag = a("measurement.lifecycle.app_backgrounded_engagement", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.br
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ny.c());
            }
        });
        ah = a("measurement.collection.service.update_with_analytics_fix", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bs
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(pn.c());
            }
        });
        ai = a("measurement.client.firebase_feature_rollout.v1.enable", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.bt
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mz.d());
            }
        });
        aj = a("measurement.client.sessions.check_on_reset_and_enable2", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.bu
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(nj.d());
            }
        });
        ak = a("measurement.scheduler.task_thread.cleanup_on_exit", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bv
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ox.c());
            }
        });
        al = a("measurement.upload.file_truncate_fix", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.bw
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mw.c());
            }
        });
        am = a("measurement.collection.synthetic_data_mitigation", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.by
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(pe.c());
            }
        });
        an = a("measurement.androidId.delete_feature", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.bz
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(me.c());
            }
        });
        ao = a("measurement.service.storage_consent_support_version", 203600, 203600, new cw() { // from class: com.google.android.gms.measurement.internal.ca
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Integer.valueOf((int) mq.b());
            }
        });
        ap = a("measurement.client.properties.non_null_origin", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.cc
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ob.c());
            }
        });
        aq = a("measurement.client.click_identifier_control.dev", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.ce
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mh.c());
            }
        });
        ar = a("measurement.service.click_identifier_control", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.cf
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mk.c());
            }
        });
        as = a("measurement.client.reject_blank_user_id", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.cg
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(ou.c());
            }
        });
        at = a("measurement.config.persist_last_modified", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.ch
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(oi.d());
            }
        });
        au = a("measurement.client.consent.suppress_1p_in_ga4f_install", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.ci
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(nd.d());
            }
        });
        av = a("measurement.module.pixie.ees", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.cj
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(oo.d());
            }
        });
        aw = a("measurement.euid.client.dev", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.cl
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mt.c());
            }
        });
        ax = a("measurement.euid.service", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.cm
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mt.d());
            }
        });
        ay = a("measurement.adid_zero.service", false, false, new cw() { // from class: com.google.android.gms.measurement.internal.co
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mb.d());
            }
        });
        az = a("measurement.adid_zero.remove_lair_if_adidzero_false", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.cp
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(mb.e());
            }
        });
        aA = a("measurement.service.refactor.package_side_screen", true, true, new cw() { // from class: com.google.android.gms.measurement.internal.cq
            @Override // com.google.android.gms.measurement.internal.cw
            public final Object a() {
                cz<Long> czVar = da.f7676a;
                return Boolean.valueOf(pa.d());
            }
        });
    }

    static <V> cz<V> a(String str, V v2, V v3, cw<V> cwVar) {
        cz<V> czVar = new cz<>(str, v2, v3, cwVar, null);
        aB.add(czVar);
        return czVar;
    }

    public static Map<String, String> a(Context context) {
        com.google.android.gms.f.j.fv fvVarA = com.google.android.gms.f.j.fv.a(context.getContentResolver(), com.google.android.gms.f.j.gf.a("com.google.android.gms.measurement"));
        return fvVarA == null ? Collections.emptyMap() : fvVarA.a();
    }
}

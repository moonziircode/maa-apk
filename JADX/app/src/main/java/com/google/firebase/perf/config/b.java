package com.google.firebase.perf.config;

import com.karumi.dexter.BuildConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class b {

    protected static final class a extends com.google.firebase.perf.config.c<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f10378a;

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "firebase_performance_collection_deactivated";
        }

        private a() {
        }

        protected static synchronized a a() {
            if (f10378a == null) {
                f10378a = new a();
            }
            return f10378a;
        }

        protected Boolean b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.config.b$b, reason: collision with other inner class name */
    protected static final class C0229b extends com.google.firebase.perf.config.c<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static C0229b f10379a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "isEnabled";
        }

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "firebase_performance_collection_enabled";
        }

        private C0229b() {
        }

        protected static synchronized C0229b a() {
            if (f10379a == null) {
                f10379a = new C0229b();
            }
            return f10379a;
        }
    }

    protected static final class i extends com.google.firebase.perf.config.c<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static i f10387a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SdkEnabled";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_enabled";
        }

        protected i() {
        }

        protected static synchronized i a() {
            if (f10387a == null) {
                f10387a = new i();
            }
            return f10387a;
        }

        protected Boolean d() {
            return true;
        }
    }

    protected static final class h extends com.google.firebase.perf.config.c<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static h f10386a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SdkDisabledVersions";
        }

        protected String d() {
            return BuildConfig.FLAVOR;
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_disabled_android_versions";
        }

        protected h() {
        }

        protected static synchronized h a() {
            if (f10386a == null) {
                f10386a = new h();
            }
            return f10386a;
        }
    }

    protected static final class r extends com.google.firebase.perf.config.c<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static r f10396a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.TraceSamplingRate";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_vc_trace_sampling_rate";
        }

        private r() {
        }

        protected static synchronized r a() {
            if (f10396a == null) {
                f10396a = new r();
            }
            return f10396a;
        }

        protected Float d() {
            return Float.valueOf(1.0f);
        }
    }

    protected static final class f extends com.google.firebase.perf.config.c<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static f f10384a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.NetworkRequestSamplingRate";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_vc_network_request_sampling_rate";
        }

        private f() {
        }

        protected static synchronized f a() {
            if (f10384a == null) {
                f10384a = new f();
            }
            return f10384a;
        }

        protected Float d() {
            return Float.valueOf(1.0f);
        }
    }

    protected static final class k extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static k f10389a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs";
        }

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "sessions_cpu_capture_frequency_fg_ms";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_session_gauge_cpu_capture_frequency_fg_ms";
        }

        private k() {
        }

        public static synchronized k a() {
            if (f10389a == null) {
                f10389a = new k();
            }
            return f10389a;
        }

        protected Long d() {
            return 100L;
        }
    }

    protected static final class j extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static j f10388a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
        }

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "sessions_cpu_capture_frequency_bg_ms";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
        }

        private j() {
        }

        public static synchronized j a() {
            if (f10388a == null) {
                f10388a = new j();
            }
            return f10388a;
        }

        protected Long d() {
            return 0L;
        }
    }

    protected static final class n extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static n f10392a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs";
        }

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "sessions_memory_capture_frequency_fg_ms";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_session_gauge_memory_capture_frequency_fg_ms";
        }

        private n() {
        }

        public static synchronized n a() {
            if (f10392a == null) {
                f10392a = new n();
            }
            return f10392a;
        }

        protected Long d() {
            return 100L;
        }
    }

    protected static final class m extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static m f10391a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
        }

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "sessions_memory_capture_frequency_bg_ms";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_session_gauge_memory_capture_frequency_bg_ms";
        }

        private m() {
        }

        public static synchronized m a() {
            if (f10391a == null) {
                f10391a = new m();
            }
            return f10391a;
        }

        protected Long d() {
            return 0L;
        }
    }

    protected static final class l extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static l f10390a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SessionsMaxDurationMinutes";
        }

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "sessions_max_length_minutes";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_session_max_duration_min";
        }

        private l() {
        }

        public static synchronized l a() {
            if (f10390a == null) {
                f10390a = new l();
            }
            return f10390a;
        }

        protected Long d() {
            return 240L;
        }
    }

    protected static final class q extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static q f10395a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.TraceEventCountForeground";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_rl_trace_event_count_fg";
        }

        private q() {
        }

        public static synchronized q a() {
            if (f10395a == null) {
                f10395a = new q();
            }
            return f10395a;
        }

        protected Long d() {
            return 300L;
        }
    }

    protected static final class p extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static p f10394a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.TraceEventCountBackground";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_rl_trace_event_count_bg";
        }

        private p() {
        }

        public static synchronized p a() {
            if (f10394a == null) {
                f10394a = new p();
            }
            return f10394a;
        }

        protected Long d() {
            return 30L;
        }
    }

    protected static final class e extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static e f10383a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.NetworkEventCountForeground";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_rl_network_event_count_fg";
        }

        private e() {
        }

        public static synchronized e a() {
            if (f10383a == null) {
                f10383a = new e();
            }
            return f10383a;
        }

        protected Long d() {
            return 700L;
        }
    }

    protected static final class d extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static d f10382a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.NetworkEventCountBackground";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_rl_network_event_count_bg";
        }

        private d() {
        }

        public static synchronized d a() {
            if (f10382a == null) {
                f10382a = new d();
            }
            return f10382a;
        }

        protected Long d() {
            return 70L;
        }
    }

    protected static final class g extends com.google.firebase.perf.config.c<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static g f10385a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.TimeLimitSec";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_rl_time_limit_sec";
        }

        private g() {
        }

        public static synchronized g a() {
            if (f10385a == null) {
                f10385a = new g();
            }
            return f10385a;
        }

        protected Long d() {
            return 600L;
        }
    }

    protected static final class o extends com.google.firebase.perf.config.c<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static o f10393a;

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.SessionSamplingRate";
        }

        @Override // com.google.firebase.perf.config.c
        protected String c() {
            return "sessions_sampling_percentage";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_vc_session_sampling_rate";
        }

        private o() {
        }

        public static synchronized o a() {
            if (f10393a == null) {
                f10393a = new o();
            }
            return f10393a;
        }

        protected Float d() {
            return Float.valueOf(0.01f);
        }
    }

    protected static final class c extends com.google.firebase.perf.config.c<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f10380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Map<Long, String> f10381b = Collections.unmodifiableMap(new HashMap<Long, String>() { // from class: com.google.firebase.perf.config.b.c.1
            {
                put(461L, "FIREPERF_AUTOPUSH");
                put(462L, "FIREPERF");
                put(675L, "FIREPERF_INTERNAL_LOW");
                put(676L, "FIREPERF_INTERNAL_HIGH");
            }
        });

        @Override // com.google.firebase.perf.config.c
        protected String R_() {
            return "com.google.firebase.perf.LogSourceName";
        }

        @Override // com.google.firebase.perf.config.c
        protected String e() {
            return "fpr_log_source";
        }

        private c() {
        }

        public static synchronized c a() {
            if (f10380a == null) {
                f10380a = new c();
            }
            return f10380a;
        }

        protected static String a(long j) {
            return f10381b.get(Long.valueOf(j));
        }

        protected static boolean b(long j) {
            return f10381b.containsKey(Long.valueOf(j));
        }

        protected String d() {
            return com.google.firebase.perf.a.f10345c;
        }
    }
}

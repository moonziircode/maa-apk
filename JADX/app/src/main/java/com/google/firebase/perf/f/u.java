package com.google.firebase.perf.f;

import com.google.b.aa;
import com.google.b.ak;
import com.google.b.al;
import com.google.b.ba;
import com.google.b.bv;
import com.google.b.y;
import com.karumi.dexter.BuildConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends y<u, a> implements v {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final u DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile ba<u> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private al<String, Long> counters_ = al.a();
    private al<String, String> customAttributes_ = al.a();
    private String name_ = BuildConfig.FLAVOR;
    private aa.j<u> subtraces_ = K();
    private aa.j<r> perfSessions_ = K();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ak<String, Long> f10480a = ak.a(bv.a.i, BuildConfig.FLAVOR, bv.a.f9033c, 0L);
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ak<String, String> f10481a = ak.a(bv.a.i, BuildConfig.FLAVOR, bv.a.i, BuildConfig.FLAVOR);
    }

    private u() {
    }

    public String a() {
        return this.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    public boolean b() {
        return (this.bitField0_ & 4) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j;
    }

    public long c() {
        return this.durationUs_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        this.bitField0_ |= 8;
        this.durationUs_ = j;
    }

    private al<String, Long> l() {
        return this.counters_;
    }

    private al<String, Long> m() {
        if (!this.counters_.d()) {
            this.counters_ = this.counters_.b();
        }
        return this.counters_;
    }

    public int d() {
        return l().size();
    }

    public Map<String, Long> e() {
        return Collections.unmodifiableMap(l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Long> n() {
        return m();
    }

    public List<u> f() {
        return this.subtraces_;
    }

    private void o() {
        aa.j<u> jVar = this.subtraces_;
        if (jVar.a()) {
            return;
        }
        this.subtraces_ = y.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(u uVar) {
        uVar.getClass();
        o();
        this.subtraces_.add(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Iterable<? extends u> iterable) {
        o();
        com.google.b.a.a(iterable, this.subtraces_);
    }

    private al<String, String> p() {
        return this.customAttributes_;
    }

    private al<String, String> q() {
        if (!this.customAttributes_.d()) {
            this.customAttributes_ = this.customAttributes_.b();
        }
        return this.customAttributes_;
    }

    public Map<String, String> g() {
        return Collections.unmodifiableMap(p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> r() {
        return q();
    }

    public List<r> h() {
        return this.perfSessions_;
    }

    private void s() {
        aa.j<r> jVar = this.perfSessions_;
        if (jVar.a()) {
            return;
        }
        this.perfSessions_ = y.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(r rVar) {
        rVar.getClass();
        s();
        this.perfSessions_.add(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Iterable<? extends r> iterable) {
        s();
        com.google.b.a.a(iterable, this.perfSessions_);
    }

    public static a i() {
        return DEFAULT_INSTANCE.E();
    }

    public static final class a extends y.a<u, a> implements v {
        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private a() {
            super(u.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            j();
            ((u) this.f9121a).a(str);
            return this;
        }

        public a a(long j) {
            j();
            ((u) this.f9121a).a(j);
            return this;
        }

        public a b(long j) {
            j();
            ((u) this.f9121a).b(j);
            return this;
        }

        public a a(String str, long j) {
            str.getClass();
            j();
            ((u) this.f9121a).n().put(str, Long.valueOf(j));
            return this;
        }

        public a a(Map<String, Long> map) {
            j();
            ((u) this.f9121a).n().putAll(map);
            return this;
        }

        public a a(u uVar) {
            j();
            ((u) this.f9121a).c(uVar);
            return this;
        }

        public a a(Iterable<? extends u> iterable) {
            j();
            ((u) this.f9121a).a(iterable);
            return this;
        }

        public a b(Map<String, String> map) {
            j();
            ((u) this.f9121a).r().putAll(map);
            return this;
        }

        public a a(r rVar) {
            j();
            ((u) this.f9121a).a(rVar);
            return this;
        }

        public a b(Iterable<? extends r> iterable) {
            j();
            ((u) this.f9121a).b(iterable);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.u$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10479a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10479a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10479a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10479a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10479a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10479a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10479a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10479a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.f10479a[gVar.ordinal()]) {
            case 1:
                return new u();
            case 2:
                return new a(anonymousClass1);
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", b.f10480a, "subtraces_", u.class, "customAttributes_", c.f10481a, "perfSessions_", r.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<u> bVar = PARSER;
                if (bVar == null) {
                    synchronized (u.class) {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new y.b<>(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        u uVar = new u();
        DEFAULT_INSTANCE = uVar;
        y.a((Class<u>) u.class, uVar);
    }

    public static u j() {
        return DEFAULT_INSTANCE;
    }
}

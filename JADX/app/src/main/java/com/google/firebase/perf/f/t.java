package com.google.firebase.perf.f;

import com.google.b.aa;

/* JADX INFO: loaded from: classes2.dex */
public enum t implements aa.c {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final aa.d<t> f10476c = new aa.d<t>() { // from class: com.google.firebase.perf.f.t.1
        @Override // com.google.b.aa.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t b(int i) {
            return t.a(i);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10477d;

    @Override // com.google.b.aa.c
    public final int a() {
        return this.f10477d;
    }

    public static t a(int i) {
        if (i == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static aa.e b() {
        return a.f10478a;
    }

    private static final class a implements aa.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final aa.e f10478a = new a();

        private a() {
        }

        @Override // com.google.b.aa.e
        public boolean a(int i) {
            return t.a(i) != null;
        }
    }

    t(int i) {
        this.f10477d = i;
    }
}

package com.google.firebase.perf.f;

import com.google.b.aa;

/* JADX INFO: loaded from: classes2.dex */
public enum g implements aa.c {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);

    private static final aa.d<g> e = new aa.d<g>() { // from class: com.google.firebase.perf.f.g.1
        @Override // com.google.b.aa.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g b(int i) {
            return g.a(i);
        }
    };
    private final int f;

    @Override // com.google.b.aa.c
    public final int a() {
        return this.f;
    }

    public static g a(int i) {
        if (i == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i == 1) {
            return FOREGROUND;
        }
        if (i == 2) {
            return BACKGROUND;
        }
        if (i != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    public static aa.e b() {
        return a.f10456a;
    }

    private static final class a implements aa.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final aa.e f10456a = new a();

        private a() {
        }

        @Override // com.google.b.aa.e
        public boolean a(int i) {
            return g.a(i) != null;
        }
    }

    g(int i) {
        this.f = i;
    }
}

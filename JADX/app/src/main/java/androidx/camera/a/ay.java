package androidx.camera.a;

import android.util.Rational;

/* JADX INFO: loaded from: classes.dex */
public final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rational f1181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1183d;

    ay(int i, Rational rational, int i2, int i3) {
        this.f1180a = i;
        this.f1181b = rational;
        this.f1182c = i2;
        this.f1183d = i3;
    }

    public Rational a() {
        return this.f1181b;
    }

    public int b() {
        return this.f1182c;
    }

    public int c() {
        return this.f1180a;
    }

    public int d() {
        return this.f1183d;
    }

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rational f1185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1186c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1184a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1187d = 0;

        public a(Rational rational, int i) {
            this.f1185b = rational;
            this.f1186c = i;
        }

        public a a(int i) {
            this.f1184a = i;
            return this;
        }

        public a b(int i) {
            this.f1187d = i;
            return this;
        }

        public ay a() {
            androidx.core.f.f.a(this.f1185b, "The crop aspect ratio must be set.");
            return new ay(this.f1184a, this.f1185b, this.f1186c, this.f1187d);
        }
    }
}

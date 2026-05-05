package com.bumptech.glide.load.d.a;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f4313a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f4314b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f4315c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f4316d = new c();
    public static final l e;
    public static final l f;
    public static final l g;
    public static final com.bumptech.glide.load.h<l> h;
    static final boolean i;

    public enum g {
        MEMORY,
        QUALITY
    }

    public abstract float a(int i2, int i3, int i4, int i5);

    public abstract g b(int i2, int i3, int i4, int i5);

    static {
        d dVar = new d();
        e = dVar;
        f = new f();
        g = dVar;
        h = com.bumptech.glide.load.h.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        i = Build.VERSION.SDK_INT >= 19;
    }

    private static class e extends l {
        e() {
        }

        @Override // com.bumptech.glide.load.d.a.l
        public float a(int i, int i2, int i3, int i4) {
            if (i) {
                return Math.min(i3 / i, i4 / i2);
            }
            if (Math.max(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }

        @Override // com.bumptech.glide.load.d.a.l
        public g b(int i, int i2, int i3, int i4) {
            if (i) {
                return g.QUALITY;
            }
            return g.MEMORY;
        }
    }

    private static class d extends l {
        d() {
        }

        @Override // com.bumptech.glide.load.d.a.l
        public float a(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }

        @Override // com.bumptech.glide.load.d.a.l
        public g b(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }
    }

    private static class a extends l {
        a() {
        }

        @Override // com.bumptech.glide.load.d.a.l
        public float a(int i, int i2, int i3, int i4) {
            if (Math.min(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }

        @Override // com.bumptech.glide.load.d.a.l
        public g b(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }
    }

    private static class b extends l {
        b() {
        }

        @Override // com.bumptech.glide.load.d.a.l
        public float a(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }

        @Override // com.bumptech.glide.load.d.a.l
        public g b(int i, int i2, int i3, int i4) {
            return g.MEMORY;
        }
    }

    private static class f extends l {
        @Override // com.bumptech.glide.load.d.a.l
        public float a(int i, int i2, int i3, int i4) {
            return 1.0f;
        }

        f() {
        }

        @Override // com.bumptech.glide.load.d.a.l
        public g b(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }
    }

    private static class c extends l {
        c() {
        }

        @Override // com.bumptech.glide.load.d.a.l
        public float a(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, f4315c.a(i, i2, i3, i4));
        }

        @Override // com.bumptech.glide.load.d.a.l
        public g b(int i, int i2, int i3, int i4) {
            if (a(i, i2, i3, i4) == 1.0f) {
                return g.QUALITY;
            }
            return f4315c.b(i, i2, i3, i4);
        }
    }
}

package androidx.constraintlayout.a.a;

import androidx.constraintlayout.a.h;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final f f1716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f1717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f1718c;
    androidx.constraintlayout.a.h f;
    private m g = new m(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1719d = 0;
    int e = -1;
    private b h = b.NONE;
    private a i = a.RELAXED;
    private int j = 0;

    public enum a {
        RELAXED,
        STRICT
    }

    public enum b {
        NONE,
        STRONG,
        WEAK
    }

    public enum c {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public m a() {
        return this.g;
    }

    public e(f fVar, c cVar) {
        this.f1716a = fVar;
        this.f1717b = cVar;
    }

    public androidx.constraintlayout.a.h b() {
        return this.f;
    }

    public void a(androidx.constraintlayout.a.c cVar) {
        androidx.constraintlayout.a.h hVar = this.f;
        if (hVar == null) {
            this.f = new androidx.constraintlayout.a.h(h.a.UNRESTRICTED, null);
        } else {
            hVar.b();
        }
    }

    public f c() {
        return this.f1716a;
    }

    public c d() {
        return this.f1717b;
    }

    public int e() {
        e eVar;
        if (this.f1716a.l() == 8) {
            return 0;
        }
        if (this.e > -1 && (eVar = this.f1718c) != null && eVar.f1716a.l() == 8) {
            return this.e;
        }
        return this.f1719d;
    }

    public b f() {
        return this.h;
    }

    public e g() {
        return this.f1718c;
    }

    public int h() {
        return this.j;
    }

    public void i() {
        this.f1718c = null;
        this.f1719d = 0;
        this.e = -1;
        this.h = b.STRONG;
        this.j = 0;
        this.i = a.RELAXED;
        this.g.b();
    }

    public boolean a(e eVar, int i, b bVar, int i2) {
        return a(eVar, i, -1, bVar, i2, false);
    }

    public boolean a(e eVar, int i, int i2, b bVar, int i3, boolean z) {
        if (eVar == null) {
            this.f1718c = null;
            this.f1719d = 0;
            this.e = -1;
            this.h = b.NONE;
            this.j = 2;
            return true;
        }
        if (!z && !a(eVar)) {
            return false;
        }
        this.f1718c = eVar;
        if (i > 0) {
            this.f1719d = i;
        } else {
            this.f1719d = 0;
        }
        this.e = i2;
        this.h = bVar;
        this.j = i3;
        return true;
    }

    public boolean j() {
        return this.f1718c != null;
    }

    public boolean a(e eVar) {
        if (eVar == null) {
            return false;
        }
        c cVarD = eVar.d();
        c cVar = this.f1717b;
        if (cVarD == cVar) {
            return cVar != c.BASELINE || (eVar.c().z() && c().z());
        }
        switch (AnonymousClass1.f1720a[this.f1717b.ordinal()]) {
            case 1:
                return (cVarD == c.BASELINE || cVarD == c.CENTER_X || cVarD == c.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = cVarD == c.LEFT || cVarD == c.RIGHT;
                if (eVar.c() instanceof i) {
                    return z || cVarD == c.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = cVarD == c.TOP || cVarD == c.BOTTOM;
                if (eVar.c() instanceof i) {
                    return z2 || cVarD == c.CENTER_Y;
                }
                return z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f1717b.name());
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.a.a.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1720a;

        static {
            int[] iArr = new int[c.values().length];
            f1720a = iArr;
            try {
                iArr[c.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1720a[c.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1720a[c.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1720a[c.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1720a[c.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1720a[c.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1720a[c.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1720a[c.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1720a[c.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public String toString() {
        return this.f1716a.m() + ":" + this.f1717b.toString();
    }
}

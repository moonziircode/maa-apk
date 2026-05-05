package com.google.c.f.a.a.a;

import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.a f9296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f9297b;

    public abstract String a() throws com.google.c.k, com.google.c.g;

    j(com.google.c.c.a aVar) {
        this.f9296a = aVar;
        this.f9297b = new s(aVar);
    }

    protected final com.google.c.c.a b() {
        return this.f9296a;
    }

    protected final s c() {
        return this.f9297b;
    }

    public static j a(com.google.c.c.a aVar) {
        if (aVar.a(1)) {
            return new g(aVar);
        }
        if (!aVar.a(2)) {
            return new k(aVar);
        }
        int iA = s.a(aVar, 1, 4);
        if (iA == 4) {
            return new a(aVar);
        }
        if (iA == 5) {
            return new b(aVar);
        }
        int iA2 = s.a(aVar, 1, 5);
        if (iA2 == 12) {
            return new c(aVar);
        }
        if (iA2 == 13) {
            return new d(aVar);
        }
        switch (s.a(aVar, 1, 7)) {
            case 56:
                return new e(aVar, "310", "11");
            case 57:
                return new e(aVar, "320", "11");
            case 58:
                return new e(aVar, "310", "13");
            case 59:
                return new e(aVar, "320", "13");
            case 60:
                return new e(aVar, "310", "15");
            case 61:
                return new e(aVar, "320", "15");
            case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                return new e(aVar, "310", "17");
            case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                return new e(aVar, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
        }
    }
}

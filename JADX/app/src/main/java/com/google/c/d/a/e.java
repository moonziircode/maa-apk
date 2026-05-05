package com.google.c.d.a;

import com.google.c.g;
import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e[] f9262a = h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9265d;
    private final int e;
    private final int f;
    private final b g;
    private final int h;

    private e(int i, int i2, int i3, int i4, int i5, b bVar) {
        this.f9263b = i;
        this.f9264c = i2;
        this.f9265d = i3;
        this.e = i4;
        this.f = i5;
        this.g = bVar;
        int iA = bVar.a();
        int iA2 = 0;
        for (a aVar : bVar.b()) {
            iA2 += aVar.a() * (aVar.b() + iA);
        }
        this.h = iA2;
    }

    public int a() {
        return this.f9263b;
    }

    public int b() {
        return this.f9264c;
    }

    public int c() {
        return this.f9265d;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }

    public int f() {
        return this.h;
    }

    b g() {
        return this.g;
    }

    public static e a(int i, int i2) throws g {
        if ((i & 1) != 0 || (i2 & 1) != 0) {
            throw g.a();
        }
        for (e eVar : f9262a) {
            if (eVar.f9264c == i && eVar.f9265d == i2) {
                return eVar;
            }
        }
        throw g.a();
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f9269b;

        private b(int i, a aVar) {
            this.f9268a = i;
            this.f9269b = new a[]{aVar};
        }

        private b(int i, a aVar, a aVar2) {
            this.f9268a = i;
            this.f9269b = new a[]{aVar, aVar2};
        }

        int a() {
            return this.f9268a;
        }

        a[] b() {
            return this.f9269b;
        }
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9267b;

        private a(int i, int i2) {
            this.f9266a = i;
            this.f9267b = i2;
        }

        int a() {
            return this.f9266a;
        }

        int b() {
            return this.f9267b;
        }
    }

    public String toString() {
        return String.valueOf(this.f9263b);
    }

    private static e[] h() {
        int i = 1;
        int i2 = 5;
        int i3 = 8;
        e eVar = new e(3, 14, 14, 12, 12, new b(10, new a(i, i3)));
        int i4 = 2;
        int i5 = 12;
        int i6 = 18;
        e eVar2 = new e(7, 22, 22, 20, 20, new b(20, new a(i, 30)));
        int i7 = 6;
        int i8 = 36;
        int i9 = 62;
        int i10 = 56;
        int i11 = 68;
        a aVar = new a(i, 5);
        a aVar2 = new a(i, 10);
        a aVar3 = new a(i, 16);
        return new e[]{new e(1, 10, 10, 8, 8, new b(i2, new a(i, 3))), new e(2, 12, 12, 10, 10, new b(7, new a(i, i2))), eVar, new e(4, 16, 16, 14, 14, new b(i5, new a(i, i5))), new e(5, 18, 18, 16, 16, new b(14, new a(i, i6))), new e(6, 20, 20, 18, 18, new b(i6, new a(i, 22))), eVar2, new e(8, 24, 24, 22, 22, new b(24, new a(i, i8))), new e(9, 26, 26, 24, 24, new b(28, new a(i, 44))), new e(10, 32, 32, 14, 14, new b(i8, new a(i, i9))), new e(11, 36, 36, 16, 16, new b(42, new a(i, 86))), new e(12, 40, 40, 18, 18, new b(48, new a(i, R.styleable.AppCompatTheme_viewInflaterClass))), new e(13, 44, 44, 20, 20, new b(i10, new a(i, 144))), new e(14, 48, 48, 22, 22, new b(i11, new a(i, 174))), new e(15, 52, 52, 24, 24, new b(42, new a(i4, R.styleable.AppCompatTheme_textAppearanceListItemSecondary))), new e(16, 64, 64, 14, 14, new b(i10, new a(i4, 140))), new e(17, 72, 72, 16, 16, new b(i8, new a(4, 92))), new e(18, 80, 80, 18, 18, new b(48, new a(4, R.styleable.AppCompatTheme_viewInflaterClass))), new e(19, 88, 88, 20, 20, new b(i10, new a(4, 144))), new e(20, 96, 96, 22, 22, new b(i11, new a(4, 174))), new e(21, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, 24, 24, new b(i10, new a(i7, 136))), new e(22, R.styleable.AppCompatTheme_windowFixedWidthMajor, R.styleable.AppCompatTheme_windowFixedWidthMajor, 18, 18, new b(i11, new a(i7, 175))), new e(23, 132, 132, 20, 20, new b(i9, new a(i3, 163))), new e(24, 144, 144, 22, 22, new b(i9, new a(i3, 156), new a(i4, 155))), new e(25, 8, 18, 6, 16, new b(7, aVar)), new e(26, 8, 32, 6, 14, new b(11, aVar2)), new e(27, 12, 26, 10, 24, new b(14, aVar3)), new e(28, 12, 36, 10, 16, new b(i6, new a(i, 22))), new e(29, 16, 36, 14, 16, new b(24, new a(i, 32))), new e(30, 16, 48, 14, 22, new b(28, new a(i, 49)))};
    }
}

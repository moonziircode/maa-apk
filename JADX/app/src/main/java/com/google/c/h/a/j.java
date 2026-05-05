package com.google.c.h.a;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9456a = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j[] f9457b = f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f9459d;
    private final b[] e;
    private final int f;

    private j(int i, int[] iArr, b... bVarArr) {
        this.f9458c = i;
        this.f9459d = iArr;
        this.e = bVarArr;
        int iA = bVarArr[0].a();
        int iA2 = 0;
        for (a aVar : bVarArr[0].d()) {
            iA2 += aVar.a() * (aVar.b() + iA);
        }
        this.f = iA2;
    }

    public int a() {
        return this.f9458c;
    }

    public int[] b() {
        return this.f9459d;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return (this.f9458c * 4) + 17;
    }

    public b a(f fVar) {
        return this.e[fVar.ordinal()];
    }

    public static j a(int i) throws com.google.c.g {
        if (i % 4 != 1) {
            throw com.google.c.g.a();
        }
        try {
            return b((i - 17) / 4);
        } catch (IllegalArgumentException unused) {
            throw com.google.c.g.a();
        }
    }

    public static j b(int i) {
        if (i <= 0 || i > 40) {
            throw new IllegalArgumentException();
        }
        return f9457b[i - 1];
    }

    static j c(int i) {
        int i2 = 0;
        int i3 = 0;
        int i4 = Reader.READ_DONE;
        while (true) {
            int[] iArr = f9456a;
            if (i2 >= iArr.length) {
                if (i4 <= 3) {
                    return b(i3);
                }
                return null;
            }
            int i5 = iArr[i2];
            if (i5 == i) {
                return b(i2 + 7);
            }
            int iA = g.a(i, i5);
            if (iA < i4) {
                i3 = i2 + 7;
                i4 = iA;
            }
            i2++;
        }
    }

    com.google.c.c.b e() {
        int iD = d();
        com.google.c.c.b bVar = new com.google.c.c.b(iD);
        bVar.a(0, 0, 9, 9);
        int i = iD - 8;
        bVar.a(i, 0, 8, 9);
        bVar.a(0, i, 9, 8);
        int length = this.f9459d.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f9459d[i2] - 2;
            for (int i4 = 0; i4 < length; i4++) {
                if ((i2 != 0 || (i4 != 0 && i4 != length - 1)) && (i2 != length - 1 || i4 != 0)) {
                    bVar.a(this.f9459d[i4] - 2, i3, 5, 5);
                }
            }
        }
        int i5 = iD - 17;
        bVar.a(6, 9, 1, i5);
        bVar.a(9, 6, i5, 1);
        if (this.f9458c > 6) {
            int i6 = iD - 11;
            bVar.a(i6, 0, 3, 6);
            bVar.a(0, i6, 6, 3);
        }
        return bVar;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f9463b;

        b(int i, a... aVarArr) {
            this.f9462a = i;
            this.f9463b = aVarArr;
        }

        public int a() {
            return this.f9462a;
        }

        public int b() {
            int iA = 0;
            for (a aVar : this.f9463b) {
                iA += aVar.a();
            }
            return iA;
        }

        public int c() {
            return this.f9462a * b();
        }

        public a[] d() {
            return this.f9463b;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9461b;

        a(int i, int i2) {
            this.f9460a = i;
            this.f9461b = i2;
        }

        public int a() {
            return this.f9460a;
        }

        public int b() {
            return this.f9461b;
        }
    }

    public String toString() {
        return String.valueOf(this.f9458c);
    }

    private static j[] f() {
        return new j[]{new j(1, new int[0], new b(7, new a(1, 19)), new b(10, new a(1, 16)), new b(13, new a(1, 13)), new b(17, new a(1, 9))), new j(2, new int[]{6, 18}, new b(10, new a(1, 34)), new b(16, new a(1, 28)), new b(22, new a(1, 22)), new b(28, new a(1, 16))), new j(3, new int[]{6, 22}, new b(15, new a(1, 55)), new b(26, new a(1, 44)), new b(18, new a(2, 17)), new b(22, new a(2, 13))), new j(4, new int[]{6, 26}, new b(20, new a(1, 80)), new b(18, new a(2, 32)), new b(26, new a(2, 24)), new b(16, new a(4, 9))), new j(5, new int[]{6, 30}, new b(26, new a(1, R.styleable.AppCompatTheme_textColorAlertDialogListItem)), new b(24, new a(2, 43)), new b(18, new a(2, 15), new a(2, 16)), new b(22, new a(2, 11), new a(2, 12))), new j(6, new int[]{6, 34}, new b(18, new a(2, 68)), new b(16, new a(4, 27)), new b(24, new a(4, 19)), new b(28, new a(4, 15))), new j(7, new int[]{6, 22, 38}, new b(20, new a(2, 78)), new b(18, new a(4, 31)), new b(18, new a(2, 14), new a(4, 15)), new b(26, new a(4, 13), new a(1, 14))), new j(8, new int[]{6, 24, 42}, new b(24, new a(2, 97)), new b(22, new a(2, 38), new a(2, 39)), new b(22, new a(4, 18), new a(2, 19)), new b(26, new a(4, 14), new a(2, 15))), new j(9, new int[]{6, 26, 46}, new b(30, new a(2, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(22, new a(3, 36), new a(2, 37)), new b(20, new a(4, 16), new a(4, 17)), new b(24, new a(4, 12), new a(4, 13))), new j(10, new int[]{6, 28, 50}, new b(18, new a(2, 68), new a(2, 69)), new b(26, new a(4, 43), new a(1, 44)), new b(24, new a(6, 19), new a(2, 20)), new b(28, new a(6, 15), new a(2, 16))), new j(11, new int[]{6, 30, 54}, new b(20, new a(4, 81)), new b(30, new a(1, 50), new a(4, 51)), new b(28, new a(4, 22), new a(4, 23)), new b(24, new a(3, 12), new a(8, 13))), new j(12, new int[]{6, 32, 58}, new b(24, new a(2, 92), new a(2, 93)), new b(22, new a(6, 36), new a(2, 37)), new b(26, new a(4, 20), new a(6, 21)), new b(28, new a(7, 14), new a(4, 15))), new j(13, new int[]{6, 34, 62}, new b(26, new a(4, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu)), new b(22, new a(8, 37), new a(1, 38)), new b(24, new a(8, 20), new a(4, 21)), new b(22, new a(12, 11), new a(4, 12))), new j(14, new int[]{6, 26, 46, 66}, new b(30, new a(3, R.styleable.AppCompatTheme_windowActionBar), new a(1, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(24, new a(4, 40), new a(5, 41)), new b(20, new a(11, 16), new a(5, 17)), new b(24, new a(11, 12), new a(5, 13))), new j(15, new int[]{6, 26, 48, 70}, new b(22, new a(5, 87), new a(1, 88)), new b(24, new a(5, 41), new a(5, 42)), new b(30, new a(5, 24), new a(7, 25)), new b(24, new a(11, 12), new a(7, 13))), new j(16, new int[]{6, 26, 50, 74}, new b(24, new a(5, 98), new a(1, 99)), new b(28, new a(7, 45), new a(3, 46)), new b(24, new a(15, 19), new a(2, 20)), new b(30, new a(3, 15), new a(13, 16))), new j(17, new int[]{6, 30, 54, 78}, new b(28, new a(1, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu), new a(5, R.styleable.AppCompatTheme_textColorAlertDialogListItem)), new b(28, new a(10, 46), new a(1, 47)), new b(28, new a(1, 22), new a(15, 23)), new b(28, new a(2, 14), new a(17, 15))), new j(18, new int[]{6, 30, 56, 82}, new b(30, new a(5, R.styleable.AppCompatTheme_windowFixedWidthMajor), new a(1, R.styleable.AppCompatTheme_windowFixedWidthMinor)), new b(26, new a(9, 43), new a(4, 44)), new b(28, new a(17, 22), new a(1, 23)), new b(28, new a(2, 14), new a(19, 15))), new j(19, new int[]{6, 30, 58, 86}, new b(28, new a(3, R.styleable.AppCompatTheme_tooltipFrameBackground), new a(4, R.styleable.AppCompatTheme_viewInflaterClass)), new b(26, new a(3, 44), new a(11, 45)), new b(26, new a(17, 21), new a(4, 22)), new b(26, new a(9, 13), new a(16, 14))), new j(20, new int[]{6, 34, 62, 90}, new b(28, new a(3, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu), new a(5, R.styleable.AppCompatTheme_textColorAlertDialogListItem)), new b(26, new a(3, 41), new a(13, 42)), new b(30, new a(15, 24), new a(5, 25)), new b(28, new a(15, 15), new a(10, 16))), new j(21, new int[]{6, 28, 50, 72, 94}, new b(28, new a(4, R.styleable.AppCompatTheme_windowActionBarOverlay), new a(4, R.styleable.AppCompatTheme_windowActionModeOverlay)), new b(26, new a(17, 42)), new b(28, new a(17, 22), new a(6, 23)), new b(30, new a(19, 16), new a(6, 17))), new j(22, new int[]{6, 26, 50, 74, 98}, new b(28, new a(2, R.styleable.AppCompatTheme_toolbarStyle), new a(7, R.styleable.AppCompatTheme_tooltipForegroundColor)), new b(28, new a(17, 46)), new b(30, new a(7, 24), new a(16, 25)), new b(24, new a(34, 13))), new j(23, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceListItemSecondary}, new b(30, new a(4, R.styleable.AppCompatTheme_windowFixedWidthMinor), new a(5, R.styleable.AppCompatTheme_windowMinWidthMajor)), new b(28, new a(4, 47), new a(14, 48)), new b(30, new a(11, 24), new a(14, 25)), new b(30, new a(16, 15), new a(14, 16))), new j(24, new int[]{6, 28, 54, 80, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle}, new b(30, new a(6, R.styleable.AppCompatTheme_windowActionModeOverlay), new a(4, R.styleable.AppCompatTheme_windowFixedHeightMajor)), new b(28, new a(6, 45), new a(14, 46)), new b(30, new a(11, 24), new a(16, 25)), new b(30, new a(30, 16), new a(2, 17))), new j(25, new int[]{6, 32, 58, 84, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, new b(26, new a(8, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle), new a(4, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu)), new b(28, new a(8, 47), new a(13, 48)), new b(30, new a(7, 24), new a(22, 25)), new b(30, new a(22, 15), new a(13, 16))), new j(26, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_viewInflaterClass}, new b(28, new a(10, R.styleable.AppCompatTheme_viewInflaterClass), new a(2, R.styleable.AppCompatTheme_windowActionBar)), new b(28, new a(19, 46), new a(4, 47)), new b(28, new a(28, 22), new a(6, 23)), new b(30, new a(33, 16), new a(4, 17))), new j(27, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowFixedHeightMajor}, new b(30, new a(8, R.styleable.AppCompatTheme_windowMinWidthMajor), new a(4, R.styleable.AppCompatTheme_windowMinWidthMinor)), new b(28, new a(22, 45), new a(3, 46)), new b(30, new a(8, 23), new a(26, 24)), new b(30, new a(12, 15), new a(28, 16))), new j(28, new int[]{6, 26, 50, 74, 98, R.styleable.AppCompatTheme_windowMinWidthMajor}, new b(30, new a(3, R.styleable.AppCompatTheme_windowActionModeOverlay), new a(10, R.styleable.AppCompatTheme_windowFixedHeightMajor)), new b(28, new a(3, 45), new a(23, 46)), new b(30, new a(4, 24), new a(31, 25)), new b(30, new a(11, 15), new a(31, 16))), new j(29, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, 126}, new b(30, new a(7, R.styleable.AppCompatTheme_windowActionBarOverlay), new a(7, R.styleable.AppCompatTheme_windowActionModeOverlay)), new b(28, new a(21, 45), new a(7, 46)), new b(30, new a(1, 23), new a(37, 24)), new b(30, new a(19, 15), new a(26, 16))), new j(30, new int[]{6, 26, 52, 78, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, 130}, new b(30, new a(5, R.styleable.AppCompatTheme_windowActionBar), new a(10, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(28, new a(19, 47), new a(10, 48)), new b(30, new a(15, 24), new a(25, 25)), new b(30, new a(23, 15), new a(25, 16))), new j(31, new int[]{6, 30, 56, 82, R.styleable.AppCompatTheme_textColorAlertDialogListItem, 134}, new b(30, new a(13, R.styleable.AppCompatTheme_windowActionBar), new a(3, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(28, new a(2, 46), new a(29, 47)), new b(30, new a(42, 24), new a(1, 25)), new b(30, new a(23, 15), new a(28, 16))), new j(32, new int[]{6, 34, 60, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, 138}, new b(30, new a(17, R.styleable.AppCompatTheme_windowActionBar)), new b(28, new a(10, 46), new a(23, 47)), new b(30, new a(10, 24), new a(35, 25)), new b(30, new a(19, 15), new a(35, 16))), new j(33, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_viewInflaterClass, 142}, new b(30, new a(17, R.styleable.AppCompatTheme_windowActionBar), new a(1, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(28, new a(14, 46), new a(21, 47)), new b(30, new a(29, 24), new a(19, 25)), new b(30, new a(11, 15), new a(46, 16))), new j(34, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowFixedHeightMajor, 146}, new b(30, new a(13, R.styleable.AppCompatTheme_windowActionBar), new a(6, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(28, new a(14, 46), new a(23, 47)), new b(30, new a(44, 24), new a(7, 25)), new b(30, new a(59, 16), new a(1, 17))), new j(35, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, 126, 150}, new b(30, new a(12, R.styleable.AppCompatTheme_windowFixedWidthMinor), new a(7, R.styleable.AppCompatTheme_windowMinWidthMajor)), new b(28, new a(12, 47), new a(26, 48)), new b(30, new a(39, 24), new a(14, 25)), new b(30, new a(22, 15), new a(41, 16))), new j(36, new int[]{6, 24, 50, 76, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, 128, 154}, new b(30, new a(6, R.styleable.AppCompatTheme_windowFixedWidthMinor), new a(14, R.styleable.AppCompatTheme_windowMinWidthMajor)), new b(28, new a(6, 47), new a(34, 48)), new b(30, new a(46, 24), new a(10, 25)), new b(30, new a(2, 15), new a(64, 16))), new j(37, new int[]{6, 28, 54, 80, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 132, 158}, new b(30, new a(17, R.styleable.AppCompatTheme_windowMinWidthMajor), new a(4, R.styleable.AppCompatTheme_windowMinWidthMinor)), new b(28, new a(29, 46), new a(14, 47)), new b(30, new a(49, 24), new a(10, 25)), new b(30, new a(24, 15), new a(46, 16))), new j(38, new int[]{6, 32, 58, 84, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 136, 162}, new b(30, new a(4, R.styleable.AppCompatTheme_windowMinWidthMajor), new a(18, R.styleable.AppCompatTheme_windowMinWidthMinor)), new b(28, new a(13, 46), new a(32, 47)), new b(30, new a(48, 24), new a(14, 25)), new b(30, new a(42, 15), new a(32, 16))), new j(39, new int[]{6, 26, 54, 82, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 138, 166}, new b(30, new a(20, R.styleable.AppCompatTheme_windowActionModeOverlay), new a(4, R.styleable.AppCompatTheme_windowFixedHeightMajor)), new b(28, new a(40, 47), new a(7, 48)), new b(30, new a(43, 24), new a(22, 25)), new b(30, new a(10, 15), new a(67, 16))), new j(40, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_viewInflaterClass, 142, 170}, new b(30, new a(19, R.styleable.AppCompatTheme_windowFixedHeightMajor), new a(6, R.styleable.AppCompatTheme_windowFixedHeightMinor)), new b(28, new a(18, 47), new a(31, 48)), new b(30, new a(34, 24), new a(34, 25)), new b(30, new a(20, 15), new a(61, 16)))};
    }
}

package com.google.c.f.a.a;

import com.google.c.e;
import com.google.c.f.a.a.a.j;
import com.google.c.f.a.f;
import com.google.c.g;
import com.google.c.k;
import com.google.c.o;
import com.google.c.q;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.c.f.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9326a = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f9327b = {4, 20, 52, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, 204};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f9328c = {0, 348, 1388, 2948, 3988};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f9329d = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    private static final int[][] e = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, R.styleable.AppCompatTheme_windowFixedHeightMajor, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, R.styleable.AppCompatTheme_windowActionModeOverlay, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, R.styleable.AppCompatTheme_textColorAlertDialogListItem}, new int[]{R.styleable.AppCompatTheme_tooltipFrameBackground, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, R.styleable.AppCompatTheme_windowMinWidthMinor, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_windowMinWidthMajor, 155}, new int[]{43, 129, 176, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_windowFixedHeightMinor, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{R.styleable.AppCompatTheme_textColorSearchUrl, R.styleable.AppCompatTheme_windowActionBarOverlay, 137, 200, 178, R.styleable.AppCompatTheme_tooltipForegroundColor, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, R.styleable.AppCompatTheme_windowActionBar}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{R.styleable.AppCompatTheme_windowFixedWidthMajor, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{R.styleable.AppCompatTheme_textAppearanceListItemSmall, 98, 83, 38, R.styleable.AppCompatTheme_viewInflaterClass, 131, 182, R.styleable.AppCompatTheme_windowNoTitle}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    private static final int[][] f = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    private final List<b> g = new ArrayList(11);
    private final List<c> h = new ArrayList();
    private final int[] i = new int[2];
    private boolean j;

    @Override // com.google.c.f.k
    public o a(int i, com.google.c.c.a aVar, Map<e, ?> map) throws k, g {
        this.g.clear();
        this.j = false;
        try {
            return a(a(i, aVar));
        } catch (k unused) {
            this.g.clear();
            this.j = true;
            return a(a(i, aVar));
        }
    }

    @Override // com.google.c.f.k, com.google.c.m
    public void a() {
        this.g.clear();
        this.h.clear();
    }

    List<b> a(int i, com.google.c.c.a aVar) throws k {
        boolean z = false;
        while (!z) {
            try {
                List<b> list = this.g;
                list.add(a(aVar, list, i));
            } catch (k e2) {
                if (this.g.isEmpty()) {
                    throw e2;
                }
                z = true;
            }
        }
        if (h()) {
            return this.g;
        }
        boolean z2 = !this.h.isEmpty();
        a(i);
        if (z2) {
            List<b> listA = a(false);
            if (listA != null) {
                return listA;
            }
            List<b> listA2 = a(true);
            if (listA2 != null) {
                return listA2;
            }
        }
        throw k.a();
    }

    private List<b> a(boolean z) {
        List<b> listA = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listA = a(new ArrayList(), 0);
        } catch (k unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listA;
    }

    private List<b> a(List<c> list, int i) throws k {
        while (i < this.h.size()) {
            c cVar = this.h.get(i);
            this.g.clear();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(it.next().a());
            }
            this.g.addAll(cVar.a());
            if (b(this.g)) {
                if (h()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return a(arrayList, i + 1);
                } catch (k unused) {
                    continue;
                }
            }
            i++;
        }
        throw k.a();
    }

    private static boolean b(List<b> list) {
        boolean z;
        for (int[] iArr : f) {
            if (list.size() <= iArr.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    }
                    if (list.get(i).c().a() != iArr[i]) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    private void a(int i) {
        boolean zA;
        int i2 = 0;
        boolean zA2 = false;
        while (true) {
            if (i2 >= this.h.size()) {
                zA = false;
                break;
            }
            c cVar = this.h.get(i2);
            if (cVar.b() > i) {
                zA = cVar.a(this.g);
                break;
            } else {
                zA2 = cVar.a(this.g);
                i2++;
            }
        }
        if (zA || zA2 || a((Iterable<b>) this.g, (Iterable<c>) this.h)) {
            return;
        }
        this.h.add(i2, new c(this.g, i, false));
        a((Collection<b>) this.g, (Collection<c>) this.h);
    }

    private static void a(Collection<b> collection, Collection<c> collection2) {
        Iterator<c> it = collection2.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.a().size() != collection.size()) {
                boolean z = true;
                Iterator<b> it2 = next.a().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (!collection.contains(it2.next())) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    private static boolean a(Iterable<b> iterable, Iterable<c> iterable2) {
        boolean z;
        boolean z2;
        Iterator<c> it = iterable2.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            c next = it.next();
            Iterator<b> it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                b next2 = it2.next();
                Iterator<b> it3 = next.a().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (next2.equals(it3.next())) {
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    break;
                }
            }
        } while (!z);
        return true;
    }

    static o a(List<b> list) throws k, g {
        String strA = j.a(a.a(list)).a();
        q[] qVarArrC = list.get(0).c().c();
        q[] qVarArrC2 = list.get(list.size() - 1).c().c();
        return new o(strA, null, new q[]{qVarArrC[0], qVarArrC[1], qVarArrC2[0], qVarArrC2[1]}, com.google.c.a.RSS_EXPANDED);
    }

    private boolean h() {
        b bVar = this.g.get(0);
        com.google.c.f.a.b bVarA = bVar.a();
        com.google.c.f.a.b bVarB = bVar.b();
        if (bVarB == null) {
            return false;
        }
        int iB = bVarB.b();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            b bVar2 = this.g.get(i2);
            iB += bVar2.a().b();
            i++;
            com.google.c.f.a.b bVarB2 = bVar2.b();
            if (bVarB2 != null) {
                iB += bVarB2.b();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (iB % 211) == bVarA.a();
    }

    private static int a(com.google.c.c.a aVar, int i) {
        if (aVar.a(i)) {
            return aVar.c(aVar.d(i));
        }
        return aVar.d(aVar.c(i));
    }

    b a(com.google.c.c.a aVar, List<b> list, int i) throws k {
        com.google.c.f.a.c cVarA;
        com.google.c.f.a.b bVarA;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int iA = -1;
        boolean z2 = true;
        do {
            b(aVar, list, iA);
            cVarA = a(aVar, i, z);
            if (cVarA == null) {
                iA = a(aVar, this.i[0]);
            } else {
                z2 = false;
            }
        } while (z2);
        com.google.c.f.a.b bVarA2 = a(aVar, cVarA, z, true);
        if (!list.isEmpty() && list.get(list.size() - 1).d()) {
            throw k.a();
        }
        try {
            bVarA = a(aVar, cVarA, z, false);
        } catch (k unused) {
            bVarA = null;
        }
        return new b(bVarA2, bVarA, cVarA);
    }

    private void b(com.google.c.c.a aVar, List<b> list, int i) throws k {
        int[] iArrB = b();
        iArrB[0] = 0;
        iArrB[1] = 0;
        iArrB[2] = 0;
        iArrB[3] = 0;
        int iA = aVar.a();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).c().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < iA) {
            z2 = !aVar.a(i);
            if (!z2) {
                break;
            } else {
                i++;
            }
        }
        boolean z3 = z2;
        int i2 = 0;
        int i3 = i;
        while (i < iA) {
            if (aVar.a(i) != z3) {
                iArrB[i2] = iArrB[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        b(iArrB);
                    }
                    if (a(iArrB)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        b(iArrB);
                    }
                    i3 += iArrB[0] + iArrB[1];
                    iArrB[0] = iArrB[2];
                    iArrB[1] = iArrB[3];
                    iArrB[2] = 0;
                    iArrB[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArrB[i2] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw k.a();
    }

    private static void b(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    private com.google.c.f.a.c a(com.google.c.c.a aVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.i[0] - 1;
            while (i5 >= 0 && !aVar.a(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.i;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.i;
            int i7 = iArr2[0];
            int iD = aVar.d(iArr2[1] + 1);
            i2 = iD;
            i3 = i7;
            i4 = iD - this.i[1];
        }
        int[] iArrB = b();
        System.arraycopy(iArrB, 0, iArrB, 1, iArrB.length - 1);
        iArrB[0] = i4;
        try {
            return new com.google.c.f.a.c(a(iArrB, f9329d), new int[]{i3, i2}, i3, i2, i);
        } catch (k unused) {
            return null;
        }
    }

    com.google.c.f.a.b a(com.google.c.c.a aVar, com.google.c.f.a.c cVar, boolean z, boolean z2) throws k {
        int[] iArrC = c();
        Arrays.fill(iArrC, 0);
        if (z2) {
            b(aVar, cVar.b()[0], iArrC);
        } else {
            a(aVar, cVar.b()[1], iArrC);
            int i = 0;
            for (int length = iArrC.length - 1; i < length; length--) {
                int i2 = iArrC[i];
                iArrC[i] = iArrC[length];
                iArrC[length] = i2;
                i++;
            }
        }
        float fA = com.google.c.c.a.a.a(iArrC) / 17.0f;
        float f2 = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(fA - f2) / f2 > 0.3f) {
            throw k.a();
        }
        int[] iArrF = f();
        int[] iArrG = g();
        float[] fArrD = d();
        float[] fArrE = e();
        for (int i3 = 0; i3 < iArrC.length; i3++) {
            float f3 = (iArrC[i3] * 1.0f) / fA;
            int i4 = (int) (0.5f + f3);
            if (i4 <= 0) {
                if (f3 < 0.3f) {
                    throw k.a();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f3 > 8.7f) {
                    throw k.a();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                iArrF[i5] = i4;
                fArrD[i5] = f3 - i4;
            } else {
                iArrG[i5] = i4;
                fArrE[i5] = f3 - i4;
            }
        }
        b(17);
        int iA = (((cVar.a() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = iArrF.length - 1; length2 >= 0; length2--) {
            if (a(cVar, z, z2)) {
                i6 += iArrF[length2] * e[iA][length2 * 2];
            }
            i7 += iArrF[length2];
        }
        int i8 = 0;
        for (int length3 = iArrG.length - 1; length3 >= 0; length3--) {
            if (a(cVar, z, z2)) {
                i8 += iArrG[length3] * e[iA][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw k.a();
        }
        int i10 = (13 - i7) / 2;
        int i11 = f9326a[i10];
        return new com.google.c.f.a.b((f.a(iArrF, i11, true) * f9327b[i10]) + f.a(iArrG, 9 - i11, false) + f9328c[i10], i9);
    }

    private static boolean a(com.google.c.f.a.c cVar, boolean z, boolean z2) {
        return (cVar.a() == 0 && z && z2) ? false : true;
    }

    private void b(int i) throws k {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iA = com.google.c.c.a.a.a(f());
        int iA2 = com.google.c.c.a.a.a(g());
        boolean z5 = true;
        if (iA > 13) {
            z = false;
            z2 = true;
        } else {
            z = iA < 4;
            z2 = false;
        }
        if (iA2 > 13) {
            z3 = false;
            z4 = true;
        } else {
            z3 = iA2 < 4;
            z4 = false;
        }
        int i2 = (iA + iA2) - i;
        boolean z6 = (iA & 1) == 1;
        boolean z7 = (iA2 & 1) == 0;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw k.a();
                }
                if (z6) {
                    if (z7) {
                        throw k.a();
                    }
                    z5 = z;
                    z2 = true;
                } else {
                    if (!z7) {
                        throw k.a();
                    }
                    z5 = z;
                    z4 = true;
                }
            } else if (z6) {
                if (!z7) {
                    throw k.a();
                }
                if (iA >= iA2) {
                    z5 = z;
                    z3 = true;
                    z2 = true;
                }
                z4 = true;
            } else {
                if (z7) {
                    throw k.a();
                }
                z5 = z;
            }
        } else if (z6) {
            if (z7) {
                throw k.a();
            }
        } else {
            if (!z7) {
                throw k.a();
            }
            z5 = z;
            z3 = true;
        }
        if (z5) {
            if (z2) {
                throw k.a();
            }
            a(f(), d());
        }
        if (z2) {
            b(f(), d());
        }
        if (z3) {
            if (z4) {
                throw k.a();
            }
            a(g(), d());
        }
        if (z4) {
            b(g(), e());
        }
    }
}

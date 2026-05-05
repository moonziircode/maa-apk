package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.g.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final /* synthetic */ boolean f4876c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f4877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long[] f4878b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.flexbox.a f4879d;
    private boolean[] e;
    private long[] f;

    int a(long j) {
        return (int) j;
    }

    int b(long j) {
        return (int) (j >> 32);
    }

    long b(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    d(com.google.android.flexbox.a aVar) {
        this.f4879d = aVar;
    }

    void a(a aVar, int i, int i2, int i3, int i4, List<c> list) {
        a(aVar, i, i2, i3, i4, -1, list);
    }

    void b(a aVar, int i, int i2, int i3, int i4, List<c> list) {
        a(aVar, i, i2, i3, 0, i4, list);
    }

    void c(a aVar, int i, int i2, int i3, int i4, List<c> list) {
        a(aVar, i2, i, i3, i4, -1, list);
    }

    void d(a aVar, int i, int i2, int i3, int i4, List<c> list) {
        a(aVar, i2, i, i3, 0, i4, list);
    }

    void a(a aVar, int i, int i2, int i3, int i4, int i5, List<c> list) {
        int i6;
        a aVar2;
        int i7;
        int i8;
        int i9;
        List<c> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        c cVar;
        int i17;
        int i18 = i;
        int i19 = i2;
        int i20 = i5;
        boolean zJ = this.f4879d.j();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List<c> arrayList = list == null ? new ArrayList() : list;
        aVar.f4880a = arrayList;
        boolean z = i20 == -1;
        int iA = a(zJ);
        int iB = b(zJ);
        int iC = c(zJ);
        int iD = d(zJ);
        c cVar2 = new c();
        int i21 = i4;
        cVar2.o = i21;
        int i22 = iB + iA;
        cVar2.e = i22;
        int iB2 = this.f4879d.b();
        boolean z2 = z;
        int i23 = 0;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        int i25 = Integer.MIN_VALUE;
        while (true) {
            if (i21 >= iB2) {
                i6 = iCombineMeasuredStates;
                aVar2 = aVar;
                break;
            }
            View viewA = this.f4879d.a(i21);
            if (viewA == null) {
                if (a(i21, iB2, cVar2)) {
                    a(arrayList, cVar2, i21, i23);
                }
            } else if (viewA.getVisibility() == 8) {
                cVar2.i++;
                cVar2.h++;
                if (a(i21, iB2, cVar2)) {
                    a(arrayList, cVar2, i21, i23);
                }
            } else {
                if (viewA instanceof CompoundButton) {
                    a((CompoundButton) viewA);
                }
                b bVar = (b) viewA.getLayoutParams();
                int i26 = iB2;
                if (bVar.e() == 4) {
                    cVar2.n.add(Integer.valueOf(i21));
                }
                int iA2 = a(bVar, zJ);
                if (bVar.k() != -1.0f && mode == 1073741824) {
                    iA2 = Math.round(size * bVar.k());
                }
                if (zJ) {
                    int iA_ = this.f4879d.a_(i18, i22 + c(bVar, true) + d(bVar, true), iA2);
                    i7 = size;
                    i8 = mode;
                    int iB3 = this.f4879d.b(i19, iC + iD + e(bVar, true) + f(bVar, true) + i23, b(bVar, true));
                    viewA.measure(iA_, iB3);
                    a(i21, iA_, iB3, viewA);
                    i9 = iA_;
                } else {
                    i7 = size;
                    i8 = mode;
                    int iA_2 = this.f4879d.a_(i19, iC + iD + e(bVar, false) + f(bVar, false) + i23, b(bVar, false));
                    int iB4 = this.f4879d.b(i18, c(bVar, false) + i22 + d(bVar, false), iA2);
                    viewA.measure(iA_2, iB4);
                    a(i21, iA_2, iB4, viewA);
                    i9 = iB4;
                }
                this.f4879d.a(i21, viewA);
                a(viewA, i21);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewA.getMeasuredState());
                int i27 = i23;
                int i28 = i22;
                c cVar3 = cVar2;
                int i29 = i21;
                list2 = arrayList;
                int i30 = i9;
                if (a(viewA, i8, i7, cVar2.e, d(bVar, zJ) + a(viewA, zJ) + c(bVar, zJ), bVar, i29, i24, arrayList.size())) {
                    if (cVar3.c() > 0) {
                        if (i29 > 0) {
                            i17 = i29 - 1;
                            cVar = cVar3;
                        } else {
                            cVar = cVar3;
                            i17 = 0;
                        }
                        a(list2, cVar, i17, i27);
                        i23 = cVar.g + i27;
                    } else {
                        i23 = i27;
                    }
                    if (zJ) {
                        if (bVar.b() == -1) {
                            com.google.android.flexbox.a aVar3 = this.f4879d;
                            i10 = i2;
                            i21 = i29;
                            view = viewA;
                            view.measure(i30, aVar3.b(i10, aVar3.E() + this.f4879d.G() + bVar.m() + bVar.o() + i23, bVar.b()));
                            a(view, i21);
                        } else {
                            i10 = i2;
                            view = viewA;
                            i21 = i29;
                        }
                    } else {
                        i10 = i2;
                        view = viewA;
                        i21 = i29;
                        if (bVar.a() == -1) {
                            com.google.android.flexbox.a aVar4 = this.f4879d;
                            view.measure(aVar4.a_(i10, aVar4.D() + this.f4879d.F() + bVar.l() + bVar.n() + i23, bVar.a()), i30);
                            a(view, i21);
                        }
                    }
                    cVar2 = new c();
                    cVar2.h = 1;
                    i11 = i28;
                    cVar2.e = i11;
                    cVar2.o = i21;
                    i12 = 0;
                    i13 = Integer.MIN_VALUE;
                } else {
                    i10 = i2;
                    view = viewA;
                    i21 = i29;
                    cVar2 = cVar3;
                    i11 = i28;
                    cVar2.h++;
                    i12 = i24 + 1;
                    i23 = i27;
                    i13 = i25;
                }
                cVar2.q |= bVar.c() != 0.0f;
                cVar2.r |= bVar.d() != 0.0f;
                int[] iArr = this.f4877a;
                if (iArr != null) {
                    iArr[i21] = list2.size();
                }
                cVar2.e += a(view, zJ) + c(bVar, zJ) + d(bVar, zJ);
                cVar2.j += bVar.c();
                cVar2.k += bVar.d();
                this.f4879d.a(view, i21, i12, cVar2);
                int iMax = Math.max(i13, b(view, zJ) + e(bVar, zJ) + f(bVar, zJ) + this.f4879d.a_(view));
                cVar2.g = Math.max(cVar2.g, iMax);
                if (zJ) {
                    if (this.f4879d.h() != 2) {
                        cVar2.l = Math.max(cVar2.l, view.getBaseline() + bVar.m());
                    } else {
                        cVar2.l = Math.max(cVar2.l, (view.getMeasuredHeight() - view.getBaseline()) + bVar.o());
                    }
                }
                i14 = i26;
                if (a(i21, i14, cVar2)) {
                    a(list2, cVar2, i21, i23);
                    i23 += cVar2.g;
                }
                i15 = i5;
                if (i15 != -1 && list2.size() > 0) {
                    if (list2.get(list2.size() - 1).p >= i15 && i21 >= i15 && !z2) {
                        i23 = -cVar2.a();
                        i16 = i3;
                        z2 = true;
                    }
                    if (i23 <= i16 && z2) {
                        aVar2 = aVar;
                        i6 = iCombineMeasuredStates;
                        break;
                    }
                    i24 = i12;
                    i25 = iMax;
                    i21++;
                    i18 = i;
                    iB2 = i14;
                    i19 = i10;
                    i22 = i11;
                    arrayList = list2;
                    mode = i8;
                    i20 = i15;
                    size = i7;
                }
                i16 = i3;
                if (i23 <= i16) {
                }
                i24 = i12;
                i25 = iMax;
                i21++;
                i18 = i;
                iB2 = i14;
                i19 = i10;
                i22 = i11;
                arrayList = list2;
                mode = i8;
                i20 = i15;
                size = i7;
            }
            i7 = size;
            i8 = mode;
            i10 = i19;
            i15 = i20;
            list2 = arrayList;
            i11 = i22;
            i14 = iB2;
            i21++;
            i18 = i;
            iB2 = i14;
            i19 = i10;
            i22 = i11;
            arrayList = list2;
            mode = i8;
            i20 = i15;
            size = i7;
        }
        aVar2.f4881b = i6;
    }

    private void a(CompoundButton compoundButton) {
        b bVar = (b) compoundButton.getLayoutParams();
        int iF = bVar.f();
        int iG = bVar.g();
        Drawable drawableB = androidx.core.widget.c.b(compoundButton);
        int minimumWidth = drawableB == null ? 0 : drawableB.getMinimumWidth();
        int minimumHeight = drawableB != null ? drawableB.getMinimumHeight() : 0;
        if (iF == -1) {
            iF = minimumWidth;
        }
        bVar.a(iF);
        if (iG == -1) {
            iG = minimumHeight;
        }
        bVar.b(iG);
    }

    private int a(boolean z) {
        if (z) {
            return this.f4879d.H();
        }
        return this.f4879d.E();
    }

    private int b(boolean z) {
        if (z) {
            return this.f4879d.I();
        }
        return this.f4879d.G();
    }

    private int c(boolean z) {
        if (z) {
            return this.f4879d.E();
        }
        return this.f4879d.H();
    }

    private int d(boolean z) {
        if (z) {
            return this.f4879d.G();
        }
        return this.f4879d.I();
    }

    private int a(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private int b(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int a(b bVar, boolean z) {
        if (z) {
            return bVar.a();
        }
        return bVar.b();
    }

    private int b(b bVar, boolean z) {
        if (z) {
            return bVar.b();
        }
        return bVar.a();
    }

    private int c(b bVar, boolean z) {
        if (z) {
            return bVar.l();
        }
        return bVar.m();
    }

    private int d(b bVar, boolean z) {
        if (z) {
            return bVar.n();
        }
        return bVar.o();
    }

    private int e(b bVar, boolean z) {
        if (z) {
            return bVar.m();
        }
        return bVar.l();
    }

    private int f(b bVar, boolean z) {
        if (z) {
            return bVar.o();
        }
        return bVar.n();
    }

    private boolean a(View view, int i, int i2, int i3, int i4, b bVar, int i5, int i6, int i7) {
        if (this.f4879d.h() == 0) {
            return false;
        }
        if (bVar.j()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int iL = this.f4879d.l();
        if (iL != -1 && iL <= i7 + 1) {
            return false;
        }
        int iA = this.f4879d.a(view, i5, i6);
        if (iA > 0) {
            i4 += iA;
        }
        return i2 < i3 + i4;
    }

    private boolean a(int i, int i2, c cVar) {
        return i == i2 - 1 && cVar.c() != 0;
    }

    private void a(List<c> list, c cVar, int i, int i2) {
        cVar.m = i2;
        this.f4879d.a(cVar);
        cVar.p = i;
        list.add(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.b r0 = (com.google.android.flexbox.b) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.f()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.f()
        L19:
            r3 = 1
            goto L27
        L1b:
            int r3 = r0.h()
            if (r1 <= r3) goto L26
            int r1 = r0.h()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.g()
            if (r2 >= r5) goto L32
            int r2 = r0.g()
            goto L3e
        L32:
            int r5 = r0.i()
            if (r2 <= r5) goto L3d
            int r2 = r0.i()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.a(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f4879d
            r0.a(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.d.a(android.view.View, int):void");
    }

    void a(int i, int i2) {
        a(i, i2, 0);
    }

    void a(int i, int i2, int i3) {
        int size;
        int iD;
        int iF;
        e(this.f4879d.b());
        if (i3 >= this.f4879d.b()) {
            return;
        }
        int iC = this.f4879d.c();
        int iC2 = this.f4879d.c();
        if (iC2 == 0 || iC2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int iK = this.f4879d.k();
            if (mode != 1073741824) {
                size = Math.min(iK, size);
            }
            iD = this.f4879d.D();
            iF = this.f4879d.F();
        } else if (iC2 == 2 || iC2 == 3) {
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.f4879d.k();
            }
            iD = this.f4879d.E();
            iF = this.f4879d.G();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + iC);
        }
        int i4 = iD + iF;
        int[] iArr = this.f4877a;
        int i5 = iArr != null ? iArr[i3] : 0;
        List<c> listM = this.f4879d.m();
        int size2 = listM.size();
        for (int i6 = i5; i6 < size2; i6++) {
            c cVar = listM.get(i6);
            if (cVar.e < size && cVar.q) {
                a(i, i2, cVar, size, i4, false);
            } else if (cVar.e > size && cVar.r) {
                b(i, i2, cVar, size, i4, false);
            }
        }
    }

    private void e(int i) {
        boolean[] zArr = this.e;
        if (zArr == null) {
            this.e = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.e = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void a(int i, int i2, c cVar, int i3, int i4, boolean z) {
        int i5;
        int iMax;
        double d2;
        int i6;
        double d3;
        float f = 0.0f;
        if (cVar.j <= 0.0f || i3 < cVar.e) {
            return;
        }
        int i7 = cVar.e;
        float f2 = (i3 - cVar.e) / cVar.j;
        cVar.e = i4 + cVar.f;
        if (!z) {
            cVar.g = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f3 = 0.0f;
        while (i8 < cVar.h) {
            int i10 = cVar.o + i8;
            View viewA = this.f4879d.a(i10);
            if (viewA == null || viewA.getVisibility() == 8) {
                i5 = i7;
            } else {
                b bVar = (b) viewA.getLayoutParams();
                int iC = this.f4879d.c();
                if (iC == 0 || iC == 1) {
                    int i11 = i7;
                    int measuredWidth = viewA.getMeasuredWidth();
                    long[] jArr = this.f;
                    if (jArr != null) {
                        measuredWidth = a(jArr[i10]);
                    }
                    int measuredHeight = viewA.getMeasuredHeight();
                    long[] jArr2 = this.f;
                    i5 = i11;
                    if (jArr2 != null) {
                        measuredHeight = b(jArr2[i10]);
                    }
                    if (!this.e[i10] && bVar.c() > 0.0f) {
                        float fC = measuredWidth + (bVar.c() * f2);
                        if (i8 == cVar.h - 1) {
                            fC += f3;
                            f3 = 0.0f;
                        }
                        int iRound = Math.round(fC);
                        if (iRound > bVar.h()) {
                            iRound = bVar.h();
                            this.e[i10] = true;
                            cVar.j -= bVar.c();
                            z2 = true;
                        } else {
                            f3 += fC - iRound;
                            double d4 = f3;
                            if (d4 > 1.0d) {
                                iRound++;
                                d2 = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound--;
                                d2 = d4 + 1.0d;
                            }
                            f3 = (float) d2;
                        }
                        int iB = b(i2, bVar, cVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewA.measure(iMakeMeasureSpec, iB);
                        int measuredWidth2 = viewA.getMeasuredWidth();
                        int measuredHeight2 = viewA.getMeasuredHeight();
                        a(i10, iMakeMeasureSpec, iB, viewA);
                        this.f4879d.a(i10, viewA);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i9, measuredHeight + bVar.m() + bVar.o() + this.f4879d.a_(viewA));
                    cVar.e += measuredWidth + bVar.l() + bVar.n();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewA.getMeasuredHeight();
                    long[] jArr3 = this.f;
                    if (jArr3 != null) {
                        measuredHeight3 = b(jArr3[i10]);
                    }
                    int measuredWidth3 = viewA.getMeasuredWidth();
                    long[] jArr4 = this.f;
                    if (jArr4 != null) {
                        measuredWidth3 = a(jArr4[i10]);
                    }
                    if (this.e[i10] || bVar.c() <= f) {
                        i6 = i7;
                    } else {
                        float fC2 = measuredHeight3 + (bVar.c() * f2);
                        if (i8 == cVar.h - 1) {
                            fC2 += f3;
                            f3 = 0.0f;
                        }
                        int iRound2 = Math.round(fC2);
                        if (iRound2 > bVar.i()) {
                            iRound2 = bVar.i();
                            this.e[i10] = true;
                            cVar.j -= bVar.c();
                            i6 = i7;
                            z2 = true;
                        } else {
                            f3 += fC2 - iRound2;
                            i6 = i7;
                            double d5 = f3;
                            if (d5 > 1.0d) {
                                iRound2++;
                                d3 = d5 - 1.0d;
                            } else if (d5 < -1.0d) {
                                iRound2--;
                                d3 = d5 + 1.0d;
                            }
                            f3 = (float) d3;
                        }
                        int iA = a(i, bVar, cVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewA.measure(iA, iMakeMeasureSpec2);
                        measuredWidth3 = viewA.getMeasuredWidth();
                        int measuredHeight4 = viewA.getMeasuredHeight();
                        a(i10, iA, iMakeMeasureSpec2, viewA);
                        this.f4879d.a(i10, viewA);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i9, measuredWidth3 + bVar.l() + bVar.n() + this.f4879d.a_(viewA));
                    cVar.e += measuredHeight3 + bVar.m() + bVar.o();
                    i5 = i6;
                }
                cVar.g = Math.max(cVar.g, iMax);
                i9 = iMax;
            }
            i8++;
            i7 = i5;
            f = 0.0f;
        }
        int i12 = i7;
        if (!z2 || i12 == cVar.e) {
            return;
        }
        a(i, i2, cVar, i3, i4, true);
    }

    private void b(int i, int i2, c cVar, int i3, int i4, boolean z) {
        int i5;
        int iMax;
        int i6 = cVar.e;
        float f = 0.0f;
        if (cVar.k <= 0.0f || i3 > cVar.e) {
            return;
        }
        float f2 = (cVar.e - i3) / cVar.k;
        cVar.e = i4 + cVar.f;
        if (!z) {
            cVar.g = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z2 = false;
        int i8 = 0;
        float f3 = 0.0f;
        while (i7 < cVar.h) {
            int i9 = cVar.o + i7;
            View viewA = this.f4879d.a(i9);
            if (viewA == null || viewA.getVisibility() == 8) {
                i5 = i7;
            } else {
                b bVar = (b) viewA.getLayoutParams();
                int iC = this.f4879d.c();
                if (iC == 0 || iC == 1) {
                    i5 = i7;
                    int measuredWidth = viewA.getMeasuredWidth();
                    long[] jArr = this.f;
                    if (jArr != null) {
                        measuredWidth = a(jArr[i9]);
                    }
                    int measuredHeight = viewA.getMeasuredHeight();
                    long[] jArr2 = this.f;
                    if (jArr2 != null) {
                        measuredHeight = b(jArr2[i9]);
                    }
                    if (!this.e[i9] && bVar.d() > 0.0f) {
                        float fD = measuredWidth - (bVar.d() * f2);
                        if (i5 == cVar.h - 1) {
                            fD += f3;
                            f3 = 0.0f;
                        }
                        int iRound = Math.round(fD);
                        if (iRound < bVar.f()) {
                            iRound = bVar.f();
                            this.e[i9] = true;
                            cVar.k -= bVar.d();
                            z2 = true;
                        } else {
                            f3 += fD - iRound;
                            double d2 = f3;
                            if (d2 > 1.0d) {
                                iRound++;
                                f3 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound--;
                                f3 += 1.0f;
                            }
                        }
                        int iB = b(i2, bVar, cVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewA.measure(iMakeMeasureSpec, iB);
                        int measuredWidth2 = viewA.getMeasuredWidth();
                        int measuredHeight2 = viewA.getMeasuredHeight();
                        a(i9, iMakeMeasureSpec, iB, viewA);
                        this.f4879d.a(i9, viewA);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, measuredHeight + bVar.m() + bVar.o() + this.f4879d.a_(viewA));
                    cVar.e += measuredWidth + bVar.l() + bVar.n();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewA.getMeasuredHeight();
                    long[] jArr3 = this.f;
                    if (jArr3 != null) {
                        measuredHeight3 = b(jArr3[i9]);
                    }
                    int measuredWidth3 = viewA.getMeasuredWidth();
                    long[] jArr4 = this.f;
                    if (jArr4 != null) {
                        measuredWidth3 = a(jArr4[i9]);
                    }
                    if (this.e[i9] || bVar.d() <= f) {
                        i5 = i7;
                    } else {
                        float fD2 = measuredHeight3 - (bVar.d() * f2);
                        if (i7 == cVar.h - 1) {
                            fD2 += f3;
                            f3 = 0.0f;
                        }
                        int iRound2 = Math.round(fD2);
                        if (iRound2 < bVar.g()) {
                            iRound2 = bVar.g();
                            this.e[i9] = true;
                            cVar.k -= bVar.d();
                            i5 = i7;
                            z2 = true;
                        } else {
                            f3 += fD2 - iRound2;
                            i5 = i7;
                            double d3 = f3;
                            if (d3 > 1.0d) {
                                iRound2++;
                                f3 -= 1.0f;
                            } else if (d3 < -1.0d) {
                                iRound2--;
                                f3 += 1.0f;
                            }
                        }
                        int iA = a(i, bVar, cVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewA.measure(iA, iMakeMeasureSpec2);
                        measuredWidth3 = viewA.getMeasuredWidth();
                        int measuredHeight4 = viewA.getMeasuredHeight();
                        a(i9, iA, iMakeMeasureSpec2, viewA);
                        this.f4879d.a(i9, viewA);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, measuredWidth3 + bVar.l() + bVar.n() + this.f4879d.a_(viewA));
                    cVar.e += measuredHeight3 + bVar.m() + bVar.o();
                }
                cVar.g = Math.max(cVar.g, iMax);
                i8 = iMax;
            }
            i7 = i5 + 1;
            f = 0.0f;
        }
        if (!z2 || i6 == cVar.e) {
            return;
        }
        b(i, i2, cVar, i3, i4, true);
    }

    private int a(int i, b bVar, int i2) {
        com.google.android.flexbox.a aVar = this.f4879d;
        int iA_ = aVar.a_(i, aVar.D() + this.f4879d.F() + bVar.l() + bVar.n() + i2, bVar.a());
        int size = View.MeasureSpec.getSize(iA_);
        if (size > bVar.h()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.h(), View.MeasureSpec.getMode(iA_));
        }
        return size < bVar.f() ? View.MeasureSpec.makeMeasureSpec(bVar.f(), View.MeasureSpec.getMode(iA_)) : iA_;
    }

    private int b(int i, b bVar, int i2) {
        com.google.android.flexbox.a aVar = this.f4879d;
        int iB = aVar.b(i, aVar.E() + this.f4879d.G() + bVar.m() + bVar.o() + i2, bVar.b());
        int size = View.MeasureSpec.getSize(iB);
        if (size > bVar.i()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.i(), View.MeasureSpec.getMode(iB));
        }
        return size < bVar.g() ? View.MeasureSpec.makeMeasureSpec(bVar.g(), View.MeasureSpec.getMode(iB)) : iB;
    }

    void a() {
        a(0);
    }

    void a(int i) {
        View viewA;
        if (i >= this.f4879d.b()) {
            return;
        }
        int iC = this.f4879d.c();
        if (this.f4879d.i() == 4) {
            int[] iArr = this.f4877a;
            List<c> listM = this.f4879d.m();
            int size = listM.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                c cVar = listM.get(i2);
                int i3 = cVar.h;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = cVar.o + i4;
                    if (i4 < this.f4879d.b() && (viewA = this.f4879d.a(i5)) != null && viewA.getVisibility() != 8) {
                        b bVar = (b) viewA.getLayoutParams();
                        if (bVar.e() == -1 || bVar.e() == 4) {
                            if (iC == 0 || iC == 1) {
                                a(viewA, cVar.g, i5);
                            } else if (iC == 2 || iC == 3) {
                                b(viewA, cVar.g, i5);
                            } else {
                                throw new IllegalArgumentException("Invalid flex direction: " + iC);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (c cVar2 : this.f4879d.m()) {
            for (Integer num : cVar2.n) {
                View viewA2 = this.f4879d.a(num.intValue());
                if (iC == 0 || iC == 1) {
                    a(viewA2, cVar2.g, num.intValue());
                } else if (iC == 2 || iC == 3) {
                    b(viewA2, cVar2.g, num.intValue());
                } else {
                    throw new IllegalArgumentException("Invalid flex direction: " + iC);
                }
            }
        }
    }

    private void a(View view, int i, int i2) {
        int measuredWidth;
        b bVar = (b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - bVar.m()) - bVar.o()) - this.f4879d.a_(view), bVar.g()), bVar.i());
        long[] jArr = this.f;
        if (jArr != null) {
            measuredWidth = a(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        a(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f4879d.a(i2, view);
    }

    private void b(View view, int i, int i2) {
        int measuredHeight;
        b bVar = (b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - bVar.l()) - bVar.n()) - this.f4879d.a_(view), bVar.f()), bVar.h());
        long[] jArr = this.f;
        if (jArr != null) {
            measuredHeight = b(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        a(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f4879d.a(i2, view);
    }

    void a(View view, c cVar, int i, int i2, int i3, int i4) {
        b bVar = (b) view.getLayoutParams();
        int i5 = this.f4879d.i();
        if (bVar.e() != -1) {
            i5 = bVar.e();
        }
        int i6 = cVar.g;
        if (i5 != 0) {
            if (i5 == 1) {
                if (this.f4879d.h() != 2) {
                    int i7 = i2 + i6;
                    view.layout(i, (i7 - view.getMeasuredHeight()) - bVar.o(), i3, i7 - bVar.o());
                    return;
                } else {
                    view.layout(i, (i2 - i6) + view.getMeasuredHeight() + bVar.m(), i3, (i4 - i6) + view.getMeasuredHeight() + bVar.m());
                    return;
                }
            }
            if (i5 == 2) {
                int measuredHeight = (((i6 - view.getMeasuredHeight()) + bVar.m()) - bVar.o()) / 2;
                if (this.f4879d.h() != 2) {
                    int i8 = i2 + measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                } else {
                    int i9 = i2 - measuredHeight;
                    view.layout(i, i9, i3, view.getMeasuredHeight() + i9);
                    return;
                }
            }
            if (i5 == 3) {
                if (this.f4879d.h() != 2) {
                    int iMax = Math.max(cVar.l - view.getBaseline(), bVar.m());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((cVar.l - view.getMeasuredHeight()) + view.getBaseline(), bVar.o());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (i5 != 4) {
                return;
            }
        }
        if (this.f4879d.h() != 2) {
            view.layout(i, i2 + bVar.m(), i3, i4 + bVar.m());
        } else {
            view.layout(i, i2 - bVar.o(), i3, i4 - bVar.o());
        }
    }

    void a(View view, c cVar, boolean z, int i, int i2, int i3, int i4) {
        b bVar = (b) view.getLayoutParams();
        int i5 = this.f4879d.i();
        if (bVar.e() != -1) {
            i5 = bVar.e();
        }
        int i6 = cVar.g;
        if (i5 != 0) {
            if (i5 == 1) {
                if (!z) {
                    view.layout(((i + i6) - view.getMeasuredWidth()) - bVar.n(), i2, ((i3 + i6) - view.getMeasuredWidth()) - bVar.n(), i4);
                    return;
                } else {
                    view.layout((i - i6) + view.getMeasuredWidth() + bVar.l(), i2, (i3 - i6) + view.getMeasuredWidth() + bVar.l(), i4);
                    return;
                }
            }
            if (i5 == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i6 - view.getMeasuredWidth()) + g.a(marginLayoutParams)) - g.b(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (i5 != 3 && i5 != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + bVar.l(), i2, i3 + bVar.l(), i4);
        } else {
            view.layout(i - bVar.n(), i2, i3 - bVar.n(), i4);
        }
    }

    void b(int i) {
        long[] jArr = this.f;
        if (jArr == null) {
            this.f = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.f = Arrays.copyOf(this.f, Math.max(jArr.length * 2, i));
        }
    }

    void c(int i) {
        long[] jArr = this.f4878b;
        if (jArr == null) {
            this.f4878b = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.f4878b = Arrays.copyOf(this.f4878b, Math.max(jArr.length * 2, i));
        }
    }

    private void a(int i, int i2, int i3, View view) {
        long[] jArr = this.f4878b;
        if (jArr != null) {
            jArr[i] = b(i2, i3);
        }
        long[] jArr2 = this.f;
        if (jArr2 != null) {
            jArr2[i] = b(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    void d(int i) {
        int[] iArr = this.f4877a;
        if (iArr == null) {
            this.f4877a = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.f4877a = Arrays.copyOf(this.f4877a, Math.max(iArr.length * 2, i));
        }
    }

    void a(List<c> list, int i) {
        boolean z = f4876c;
        if (!z && this.f4877a == null) {
            throw new AssertionError();
        }
        if (!z && this.f4878b == null) {
            throw new AssertionError();
        }
        int i2 = this.f4877a[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = this.f4877a;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.f4878b;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<c> f4880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4881b;

        a() {
        }

        void a() {
            this.f4880a = null;
            this.f4881b = 0;
        }
    }
}

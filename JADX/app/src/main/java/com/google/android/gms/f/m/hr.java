package com.google.android.gms.f.m;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class hr<E> extends hm<E> implements Set<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    private transient hq<E> f7348a;

    hr() {
    }

    static int a(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    @SafeVarargs
    public static <E> hr<E> a(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        Object[] objArr = new Object[8];
        objArr[0] = "common";
        objArr[1] = "vision-common";
        objArr[2] = "play-services-mlkit-barcode-scanning";
        objArr[3] = "barcode-scanning";
        objArr[4] = "play-services-mlkit-face-detection";
        objArr[5] = "face-detection";
        System.arraycopy(eArr, 0, objArr, 6, 2);
        return a(8, objArr);
    }

    @Override // com.google.android.gms.f.m.hm, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public abstract hx<E> iterator();

    boolean e() {
        throw null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof hr) && e() && ((hr) obj).e() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final hq<E> f() {
        hq<E> hqVar = this.f7348a;
        if (hqVar != null) {
            return hqVar;
        }
        hq<E> hqVarG = g();
        this.f7348a = hqVarG;
        return hqVarG;
    }

    hq<E> g() {
        throw null;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator<E> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            E next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    private static <E> hr<E> a(int i, Object... objArr) {
        if (i == 0) {
            return hv.f7354a;
        }
        if (i == 1) {
            return new hw(objArr[0]);
        }
        int iA = a(i);
        Object[] objArr2 = new Object[iA];
        int i2 = iA - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj = objArr[i5];
            ht.a(obj, i5);
            int iHashCode = obj.hashCode();
            int iA2 = hi.a(iHashCode);
            while (true) {
                int i6 = iA2 & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = obj;
                    objArr2[i6] = obj;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(obj)) {
                    break;
                }
                iA2++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            return new hw(objArr[0], i3);
        }
        if (a(i4) < iA / 2) {
            return a(i4, objArr);
        }
        if (i4 < 6) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new hv(objArr, i3, objArr2, i2, i4);
    }
}

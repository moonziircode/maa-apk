package com.google.b;

import com.google.b.ak;
import com.google.b.bv;
import com.google.b.bw;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class l implements bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9081a;

    public static l a(k kVar) {
        if (kVar.f9076a != null) {
            return kVar.f9076a;
        }
        return new l(kVar);
    }

    private l(k kVar) {
        k kVar2 = (k) aa.a(kVar, "output");
        this.f9081a = kVar2;
        kVar2.f9076a = this;
    }

    @Override // com.google.b.bw
    public bw.a a() {
        return bw.a.ASCENDING;
    }

    @Override // com.google.b.bw
    public void a(int i, int i2) throws IOException {
        this.f9081a.f(i, i2);
    }

    @Override // com.google.b.bw
    public void a(int i, long j) throws IOException {
        this.f9081a.a(i, j);
    }

    @Override // com.google.b.bw
    public void b(int i, long j) throws IOException {
        this.f9081a.e(i, j);
    }

    @Override // com.google.b.bw
    public void a(int i, float f) throws IOException {
        this.f9081a.a(i, f);
    }

    @Override // com.google.b.bw
    public void a(int i, double d2) throws IOException {
        this.f9081a.a(i, d2);
    }

    @Override // com.google.b.bw
    public void b(int i, int i2) throws IOException {
        this.f9081a.g(i, i2);
    }

    @Override // com.google.b.bw
    public void c(int i, long j) throws IOException {
        this.f9081a.b(i, j);
    }

    @Override // com.google.b.bw
    public void c(int i, int i2) throws IOException {
        this.f9081a.b(i, i2);
    }

    @Override // com.google.b.bw
    public void d(int i, long j) throws IOException {
        this.f9081a.d(i, j);
    }

    @Override // com.google.b.bw
    public void d(int i, int i2) throws IOException {
        this.f9081a.e(i, i2);
    }

    @Override // com.google.b.bw
    public void a(int i, boolean z) throws IOException {
        this.f9081a.a(i, z);
    }

    @Override // com.google.b.bw
    public void a(int i, String str) throws IOException {
        this.f9081a.a(i, str);
    }

    @Override // com.google.b.bw
    public void a(int i, h hVar) throws IOException {
        this.f9081a.a(i, hVar);
    }

    @Override // com.google.b.bw
    public void e(int i, int i2) throws IOException {
        this.f9081a.c(i, i2);
    }

    @Override // com.google.b.bw
    public void f(int i, int i2) throws IOException {
        this.f9081a.d(i, i2);
    }

    @Override // com.google.b.bw
    public void e(int i, long j) throws IOException {
        this.f9081a.c(i, j);
    }

    @Override // com.google.b.bw
    public void a(int i, Object obj, bi biVar) throws IOException {
        this.f9081a.a(i, (ar) obj, biVar);
    }

    @Override // com.google.b.bw
    public void b(int i, Object obj, bi biVar) throws IOException {
        this.f9081a.c(i, (ar) obj, biVar);
    }

    @Override // com.google.b.bw
    public void a(int i) throws IOException {
        this.f9081a.a(i, 3);
    }

    @Override // com.google.b.bw
    public void b(int i) throws IOException {
        this.f9081a.a(i, 4);
    }

    @Override // com.google.b.bw
    public final void a(int i, Object obj) throws IOException {
        if (obj instanceof h) {
            this.f9081a.b(i, (h) obj);
        } else {
            this.f9081a.a(i, (ar) obj);
        }
    }

    @Override // com.google.b.bw
    public void a(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iH = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iH += k.h(list.get(i3).intValue());
            }
            this.f9081a.b(iH);
            while (i2 < list.size()) {
                this.f9081a.a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void b(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iK = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iK += k.k(list.get(i3).intValue());
            }
            this.f9081a.b(iK);
            while (i2 < list.size()) {
                this.f9081a.d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void c(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += k.f(list.get(i3).longValue());
            }
            this.f9081a.b(iF);
            while (i2 < list.size()) {
                this.f9081a.a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void d(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iG = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iG += k.g(list.get(i3).longValue());
            }
            this.f9081a.b(iG);
            while (i2 < list.size()) {
                this.f9081a.b(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.b(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void e(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += k.i(list.get(i4).longValue());
            }
            this.f9081a.b(i3);
            while (i2 < list.size()) {
                this.f9081a.d(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.d(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void f(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += k.b(list.get(i3).floatValue());
            }
            this.f9081a.b(iB);
            while (i2 < list.size()) {
                this.f9081a.a(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.a(i, list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void g(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += k.b(list.get(i3).doubleValue());
            }
            this.f9081a.b(iB);
            while (i2 < list.size()) {
                this.f9081a.a(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.a(i, list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iM = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM += k.m(list.get(i3).intValue());
            }
            this.f9081a.b(iM);
            while (i2 < list.size()) {
                this.f9081a.f(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.g(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void i(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += k.b(list.get(i3).booleanValue());
            }
            this.f9081a.b(iB);
            while (i2 < list.size()) {
                this.f9081a.a(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.a(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void a(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof ag) {
            ag agVar = (ag) list;
            while (i2 < list.size()) {
                b(i, agVar.d(i2));
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.a(i, list.get(i2));
            i2++;
        }
    }

    private void b(int i, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f9081a.a(i, (String) obj);
        } else {
            this.f9081a.a(i, (h) obj);
        }
    }

    @Override // com.google.b.bw
    public void b(int i, List<h> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f9081a.a(i, list.get(i2));
        }
    }

    @Override // com.google.b.bw
    public void j(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += k.i(list.get(i4).intValue());
            }
            this.f9081a.b(i3);
            while (i2 < list.size()) {
                this.f9081a.b(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.c(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void k(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iL = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iL += k.l(list.get(i3).intValue());
            }
            this.f9081a.b(iL);
            while (i2 < list.size()) {
                this.f9081a.e(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.f(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iJ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iJ += k.j(list.get(i3).longValue());
            }
            this.f9081a.b(iJ);
            while (i2 < list.size()) {
                this.f9081a.e(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.e(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void m(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iJ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iJ += k.j(list.get(i3).intValue());
            }
            this.f9081a.b(iJ);
            while (i2 < list.size()) {
                this.f9081a.c(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.d(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void n(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f9081a.a(i, 2);
            int iH = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iH += k.h(list.get(i3).longValue());
            }
            this.f9081a.b(iH);
            while (i2 < list.size()) {
                this.f9081a.c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f9081a.c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.b.bw
    public void a(int i, List<?> list, bi biVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            a(i, list.get(i2), biVar);
        }
    }

    @Override // com.google.b.bw
    public void b(int i, List<?> list, bi biVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            b(i, list.get(i2), biVar);
        }
    }

    @Override // com.google.b.bw
    public <K, V> void a(int i, ak.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f9081a.a()) {
            b(i, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f9081a.a(i, 2);
            this.f9081a.b(ak.a(aVar, entry.getKey(), entry.getValue()));
            ak.a(this.f9081a, aVar, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: com.google.b.l$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9082a;

        static {
            int[] iArr = new int[bv.a.values().length];
            f9082a = iArr;
            try {
                iArr[bv.a.h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9082a[bv.a.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9082a[bv.a.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9082a[bv.a.o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9082a[bv.a.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9082a[bv.a.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9082a[bv.a.f.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9082a[bv.a.f9033c.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9082a[bv.a.p.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9082a[bv.a.r.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9082a[bv.a.f9034d.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9082a[bv.a.i.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private <K, V> void b(int i, ak.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (AnonymousClass1.f9082a[aVar.f8948a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    a(i, false, v, aVar);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    a(i, true, v2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                c(i, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                d(i, aVar, map);
                return;
            case 12:
                e(i, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f8948a);
        }
    }

    private <V> void a(int i, boolean z, V v, ak.a<Boolean, V> aVar) throws IOException {
        this.f9081a.a(i, 2);
        this.f9081a.b(ak.a(aVar, Boolean.valueOf(z), v));
        ak.a(this.f9081a, aVar, Boolean.valueOf(z), v);
    }

    private <V> void c(int i, ak.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = it.next().intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            V v = map.get(Integer.valueOf(i4));
            this.f9081a.a(i, 2);
            this.f9081a.b(ak.a(aVar, Integer.valueOf(i4), v));
            ak.a(this.f9081a, aVar, Integer.valueOf(i4), v);
        }
    }

    private <V> void d(int i, ak.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            V v = map.get(Long.valueOf(j));
            this.f9081a.a(i, 2);
            this.f9081a.b(ak.a(aVar, Long.valueOf(j), v));
            ak.a(this.f9081a, aVar, Long.valueOf(j), v);
        }
    }

    private <V> void e(int i, ak.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            V v = map.get(str);
            this.f9081a.a(i, 2);
            this.f9081a.b(ak.a(aVar, str, v));
            ak.a(this.f9081a, aVar, str, v);
        }
    }
}

package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ar implements ex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ap f5398a;

    private ar(ap apVar) {
        ap apVar2 = (ap) bl.a(apVar, "output");
        this.f5398a = apVar2;
        apVar2.f5386a = this;
    }

    public static ar a(ap apVar) {
        return apVar.f5386a != null ? apVar.f5386a : new ar(apVar);
    }

    @Override // com.google.android.gms.f.d.ex
    public final int a() {
        return bj.g.j;
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i) throws IOException {
        this.f5398a.a(i, 3);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, double d2) throws IOException {
        this.f5398a.a(i, d2);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, float f) throws IOException {
        this.f5398a.a(i, f);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, int i2) throws IOException {
        this.f5398a.e(i, i2);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, long j) throws IOException {
        this.f5398a.a(i, j);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, ad adVar) throws IOException {
        this.f5398a.a(i, adVar);
    }

    @Override // com.google.android.gms.f.d.ex
    public final <K, V> void a(int i, cl<K, V> clVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f5398a.a(i, 2);
            this.f5398a.b(ck.a(clVar, entry.getKey(), entry.getValue()));
            ck.a(this.f5398a, clVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, Object obj) throws IOException {
        if (obj instanceof ad) {
            this.f5398a.b(i, (ad) obj);
        } else {
            this.f5398a.b(i, (cs) obj);
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, Object obj, dk dkVar) throws IOException {
        this.f5398a.a(i, (cs) obj, dkVar);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, String str) throws IOException {
        this.f5398a.a(i, str);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof ca)) {
            while (i2 < list.size()) {
                this.f5398a.a(i, list.get(i2));
                i2++;
            }
            return;
        }
        ca caVar = (ca) list;
        while (i2 < list.size()) {
            Object objB = caVar.b(i2);
            if (objB instanceof String) {
                this.f5398a.a(i, (String) objB);
            } else {
                this.f5398a.a(i, (ad) objB);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, List<?> list, dk dkVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            a(i, list.get(i2), dkVar);
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.b(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += ap.f(list.get(i3).intValue());
        }
        this.f5398a.b(iF);
        while (i2 < list.size()) {
            this.f5398a.a(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void a(int i, boolean z) throws IOException {
        this.f5398a.a(i, z);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void b(int i) throws IOException {
        this.f5398a.a(i, 4);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void b(int i, int i2) throws IOException {
        this.f5398a.b(i, i2);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void b(int i, long j) throws IOException {
        this.f5398a.c(i, j);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void b(int i, Object obj, dk dkVar) throws IOException {
        ap apVar = this.f5398a;
        apVar.a(i, 3);
        dkVar.a((cs) obj, apVar.f5386a);
        apVar.a(i, 4);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void b(int i, List<ad> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f5398a.a(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void b(int i, List<?> list, dk dkVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            b(i, list.get(i2), dkVar);
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void b(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.e(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ap.i(list.get(i4).intValue());
        }
        this.f5398a.b(i3);
        while (i2 < list.size()) {
            this.f5398a.d(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void c(int i, int i2) throws IOException {
        this.f5398a.b(i, i2);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void c(int i, long j) throws IOException {
        this.f5398a.a(i, j);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void c(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.a(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += ap.d(list.get(i3).longValue());
        }
        this.f5398a.b(iD);
        while (i2 < list.size()) {
            this.f5398a.a(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void d(int i, int i2) throws IOException {
        this.f5398a.e(i, i2);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void d(int i, long j) throws IOException {
        this.f5398a.c(i, j);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void d(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.a(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += ap.e(list.get(i3).longValue());
        }
        this.f5398a.b(iE);
        while (i2 < list.size()) {
            this.f5398a.a(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void e(int i, int i2) throws IOException {
        this.f5398a.c(i, i2);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void e(int i, long j) throws IOException {
        this.f5398a.b(i, j);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void e(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.c(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iG = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iG += ap.g(list.get(i3).longValue());
        }
        this.f5398a.b(iG);
        while (i2 < list.size()) {
            this.f5398a.c(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void f(int i, int i2) throws IOException {
        this.f5398a.d(i, i2);
    }

    @Override // com.google.android.gms.f.d.ex
    public final void f(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.a(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += ap.b(list.get(i3).floatValue());
        }
        this.f5398a.b(iB);
        while (i2 < list.size()) {
            this.f5398a.a(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void g(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.a(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += ap.b(list.get(i3).doubleValue());
        }
        this.f5398a.b(iB);
        while (i2 < list.size()) {
            this.f5398a.a(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.b(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += ap.k(list.get(i3).intValue());
        }
        this.f5398a.b(iK);
        while (i2 < list.size()) {
            this.f5398a.a(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void i(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.a(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += ap.b(list.get(i3).booleanValue());
        }
        this.f5398a.b(iB);
        while (i2 < list.size()) {
            this.f5398a.a(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void j(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.c(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iG = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iG += ap.g(list.get(i3).intValue());
        }
        this.f5398a.b(iG);
        while (i2 < list.size()) {
            this.f5398a.b(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void k(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.e(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ap.j(list.get(i3).intValue());
        }
        this.f5398a.b(iJ);
        while (i2 < list.size()) {
            this.f5398a.d(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.c(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += ap.h(list.get(i3).longValue());
        }
        this.f5398a.b(iH);
        while (i2 < list.size()) {
            this.f5398a.c(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void m(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.d(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += ap.h(list.get(i3).intValue());
        }
        this.f5398a.b(iH);
        while (i2 < list.size()) {
            this.f5398a.c(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.f.d.ex
    public final void n(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5398a.b(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5398a.a(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += ap.f(list.get(i3).longValue());
        }
        this.f5398a.b(iF);
        while (i2 < list.size()) {
            this.f5398a.b(list.get(i2).longValue());
            i2++;
        }
    }
}

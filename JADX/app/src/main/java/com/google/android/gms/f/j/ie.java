package com.google.android.gms.f.j;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final id f6031a;

    private ie(id idVar) {
        jf.a(idVar, "output");
        this.f6031a = idVar;
        idVar.f6030a = this;
    }

    public static ie a(id idVar) {
        ie ieVar = idVar.f6030a;
        return ieVar != null ? ieVar : new ie(idVar);
    }

    public final void a(int i) throws IOException {
        this.f6031a.c(i, 4);
    }

    public final void a(int i, double d2) throws IOException {
        this.f6031a.a(i, Double.doubleToRawLongBits(d2));
    }

    public final void a(int i, float f) throws IOException {
        this.f6031a.a(i, Float.floatToRawIntBits(f));
    }

    public final void a(int i, int i2) throws IOException {
        this.f6031a.b(i, i2);
    }

    public final void a(int i, long j) throws IOException {
        this.f6031a.a(i, j);
    }

    public final void a(int i, hu huVar) throws IOException {
        this.f6031a.a(i, huVar);
    }

    public final void a(int i, Object obj, kq kqVar) throws IOException {
        id idVar = this.f6031a;
        idVar.c(i, 3);
        kqVar.a((kf) obj, idVar.f6030a);
        idVar.c(i, 4);
    }

    public final void a(int i, String str) throws IOException {
        this.f6031a.a(i, str);
    }

    public final void a(int i, List<hu> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f6031a.a(i, list.get(i2));
        }
    }

    public final void a(int i, boolean z) throws IOException {
        this.f6031a.a(i, z);
    }

    public final void b(int i) throws IOException {
        this.f6031a.c(i, 3);
    }

    public final void b(int i, int i2) throws IOException {
        this.f6031a.a(i, i2);
    }

    public final void b(int i, long j) throws IOException {
        this.f6031a.b(i, j);
    }

    public final void b(int i, Object obj, kq kqVar) throws IOException {
        kf kfVar = (kf) obj;
        ia iaVar = (ia) this.f6031a;
        iaVar.c((i << 3) | 2);
        hd hdVar = (hd) kfVar;
        int iAi = hdVar.ai();
        if (iAi == -1) {
            iAi = kqVar.a(hdVar);
            hdVar.c(iAi);
        }
        iaVar.c(iAi);
        kqVar.a(kfVar, iaVar.f6030a);
    }

    public final void b(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof jm)) {
            while (i2 < list.size()) {
                this.f6031a.a(i, list.get(i2));
                i2++;
            }
            return;
        }
        jm jmVar = (jm) list;
        while (i2 < list.size()) {
            Object objB = jmVar.b(i2);
            if (objB instanceof String) {
                this.f6031a.a(i, (String) objB);
            } else {
                this.f6031a.a(i, (hu) objB);
            }
            i2++;
        }
    }

    public final void c(int i, int i2) throws IOException {
        this.f6031a.b(i, i2);
    }

    public final void c(int i, long j) throws IOException {
        this.f6031a.a(i, j);
    }

    public final void d(int i, int i2) throws IOException {
        this.f6031a.a(i, i2);
    }

    public final void d(int i, long j) throws IOException {
        this.f6031a.b(i, (j >> 63) ^ (j + j));
    }

    public final void e(int i, int i2) throws IOException {
        this.f6031a.d(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void e(int i, long j) throws IOException {
        this.f6031a.b(i, j);
    }

    public final void f(int i, int i2) throws IOException {
        this.f6031a.d(i, i2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.a(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).booleanValue();
            i3++;
        }
        this.f6031a.c(i3);
        while (i2 < list.size()) {
            this.f6031a.a(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public final void c(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.b(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += id.d(list.get(i3).intValue());
        }
        this.f6031a.c(iD);
        while (i2 < list.size()) {
            this.f6031a.b(list.get(i2).intValue());
            i2++;
        }
    }

    public final void d(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.a(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        this.f6031a.c(i3);
        while (i2 < list.size()) {
            this.f6031a.a(list.get(i2).intValue());
            i2++;
        }
    }

    public final void e(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.a(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        this.f6031a.c(i3);
        while (i2 < list.size()) {
            this.f6031a.a(list.get(i2).longValue());
            i2++;
        }
    }

    public final void g(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.b(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += id.d(list.get(i3).intValue());
        }
        this.f6031a.c(iD);
        while (i2 < list.size()) {
            this.f6031a.b(list.get(i2).intValue());
            i2++;
        }
    }

    public final void h(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.b(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += id.c(list.get(i3).longValue());
        }
        this.f6031a.c(iC);
        while (i2 < list.size()) {
            this.f6031a.b(list.get(i2).longValue());
            i2++;
        }
    }

    public final void i(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.a(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        this.f6031a.c(i3);
        while (i2 < list.size()) {
            this.f6031a.a(list.get(i2).intValue());
            i2++;
        }
    }

    public final void j(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.a(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        this.f6031a.c(i3);
        while (i2 < list.size()) {
            this.f6031a.a(list.get(i2).longValue());
            i2++;
        }
    }

    public final void k(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                id idVar = this.f6031a;
                int iIntValue = list.get(i2).intValue();
                idVar.d(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = list.get(i3).intValue();
            iF += id.f((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.f6031a.c(iF);
        while (i2 < list.size()) {
            id idVar2 = this.f6031a;
            int iIntValue3 = list.get(i2).intValue();
            idVar2.c((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public final void l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                id idVar = this.f6031a;
                long jLongValue = list.get(i2).longValue();
                idVar.b(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = list.get(i3).longValue();
            iC += id.c((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.f6031a.c(iC);
        while (i2 < list.size()) {
            id idVar2 = this.f6031a;
            long jLongValue3 = list.get(i2).longValue();
            idVar2.b((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public final void m(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.d(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += id.f(list.get(i3).intValue());
        }
        this.f6031a.c(iF);
        while (i2 < list.size()) {
            this.f6031a.c(list.get(i2).intValue());
            i2++;
        }
    }

    public final void n(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.b(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += id.c(list.get(i3).longValue());
        }
        this.f6031a.c(iC);
        while (i2 < list.size()) {
            this.f6031a.b(list.get(i2).longValue());
            i2++;
        }
    }

    public final void b(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.a(i, Double.doubleToRawLongBits(list.get(i2).doubleValue()));
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).doubleValue();
            i3 += 8;
        }
        this.f6031a.c(i3);
        while (i2 < list.size()) {
            this.f6031a.a(Double.doubleToRawLongBits(list.get(i2).doubleValue()));
            i2++;
        }
    }

    public final void f(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6031a.a(i, Float.floatToRawIntBits(list.get(i2).floatValue()));
                i2++;
            }
            return;
        }
        this.f6031a.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).floatValue();
            i3 += 4;
        }
        this.f6031a.c(i3);
        while (i2 < list.size()) {
            this.f6031a.a(Float.floatToRawIntBits(list.get(i2).floatValue()));
            i2++;
        }
    }
}

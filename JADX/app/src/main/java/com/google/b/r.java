package com.google.b;

import com.google.b.bv;
import com.google.b.y;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class r extends q<y.e> {
    r() {
    }

    @Override // com.google.b.q
    boolean a(ar arVar) {
        return arVar instanceof y.c;
    }

    @Override // com.google.b.q
    u<y.e> a(Object obj) {
        return ((y.c) obj).extensions;
    }

    @Override // com.google.b.q
    u<y.e> b(Object obj) {
        return ((y.c) obj).a();
    }

    @Override // com.google.b.q
    void c(Object obj) {
        a(obj).d();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.b.q
    <UT, UB> UB a(bh bhVar, Object obj, p pVar, u<y.e> uVar, UB ub, bp<UT, UB> bpVar) throws IOException {
        Object objA;
        ArrayList arrayList;
        y.f fVar = (y.f) obj;
        int iA = fVar.a();
        if (fVar.f9130b.d() && fVar.f9130b.e()) {
            switch (AnonymousClass1.f9093a[fVar.c().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    bhVar.a(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    bhVar.b(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    bhVar.d(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    bhVar.c(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    bhVar.e(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    bhVar.f(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    bhVar.g(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    bhVar.h(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    bhVar.l(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    bhVar.n(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    bhVar.o(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    bhVar.p(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    bhVar.q(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    bhVar.m(arrayList);
                    ub = (UB) bk.a(iA, arrayList, fVar.f9130b.f(), ub, bpVar);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + fVar.f9130b.b());
            }
            uVar.a(fVar.f9130b, arrayList);
        } else {
            Object objValueOf = null;
            if (fVar.c() == bv.a.n) {
                int iH = bhVar.h();
                if (fVar.f9130b.f().b(iH) == null) {
                    return (UB) bk.a(iA, iH, ub, bpVar);
                }
                objValueOf = Integer.valueOf(iH);
            } else {
                switch (AnonymousClass1.f9093a[fVar.c().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(bhVar.d());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(bhVar.e());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(bhVar.g());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(bhVar.f());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(bhVar.h());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(bhVar.i());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(bhVar.j());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(bhVar.k());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(bhVar.o());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(bhVar.q());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(bhVar.r());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(bhVar.s());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(bhVar.t());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = bhVar.n();
                        break;
                    case 16:
                        objValueOf = bhVar.l();
                        break;
                    case 17:
                        objValueOf = bhVar.b(fVar.b().getClass(), pVar);
                        break;
                    case 18:
                        objValueOf = bhVar.a(fVar.b().getClass(), pVar);
                        break;
                }
            }
            if (fVar.d()) {
                uVar.b(fVar.f9130b, objValueOf);
            } else {
                int i = AnonymousClass1.f9093a[fVar.c().ordinal()];
                if ((i == 17 || i == 18) && (objA = uVar.a(fVar.f9130b)) != null) {
                    objValueOf = aa.a(objA, objValueOf);
                }
                uVar.a(fVar.f9130b, objValueOf);
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: com.google.b.r$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9093a;

        static {
            int[] iArr = new int[bv.a.values().length];
            f9093a = iArr;
            try {
                iArr[bv.a.f9031a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9093a[bv.a.f9032b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9093a[bv.a.f9033c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9093a[bv.a.f9034d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9093a[bv.a.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9093a[bv.a.f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9093a[bv.a.g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9093a[bv.a.h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9093a[bv.a.m.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9093a[bv.a.o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9093a[bv.a.p.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9093a[bv.a.q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9093a[bv.a.r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9093a[bv.a.n.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9093a[bv.a.l.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9093a[bv.a.i.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9093a[bv.a.j.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f9093a[bv.a.k.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.b.q
    int a(Map.Entry<?, ?> entry) {
        return ((y.e) entry.getKey()).a();
    }

    @Override // com.google.b.q
    void a(bw bwVar, Map.Entry<?, ?> entry) throws IOException {
        y.e eVar = (y.e) entry.getKey();
        if (eVar.d()) {
            switch (AnonymousClass1.f9093a[eVar.b().ordinal()]) {
                case 1:
                    bk.a(eVar.a(), (List<Double>) entry.getValue(), bwVar, eVar.e());
                    break;
                case 2:
                    bk.b(eVar.a(), (List<Float>) entry.getValue(), bwVar, eVar.e());
                    break;
                case 3:
                    bk.c(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 4:
                    bk.d(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 5:
                    bk.h(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 6:
                    bk.f(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 7:
                    bk.k(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 8:
                    bk.n(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 9:
                    bk.i(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 10:
                    bk.l(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 11:
                    bk.g(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 12:
                    bk.j(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 13:
                    bk.e(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 14:
                    bk.h(eVar.a(), (List) entry.getValue(), bwVar, eVar.e());
                    break;
                case 15:
                    bk.b(eVar.a(), (List<h>) entry.getValue(), bwVar);
                    break;
                case 16:
                    bk.a(eVar.a(), (List<String>) entry.getValue(), bwVar);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        bk.b(eVar.a(), (List<?>) entry.getValue(), bwVar, bd.a().a((Class) list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        bk.a(eVar.a(), (List<?>) entry.getValue(), bwVar, bd.a().a((Class) list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (AnonymousClass1.f9093a[eVar.b().ordinal()]) {
            case 1:
                bwVar.a(eVar.a(), ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                bwVar.a(eVar.a(), ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                bwVar.a(eVar.a(), ((Long) entry.getValue()).longValue());
                break;
            case 4:
                bwVar.c(eVar.a(), ((Long) entry.getValue()).longValue());
                break;
            case 5:
                bwVar.c(eVar.a(), ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                bwVar.d(eVar.a(), ((Long) entry.getValue()).longValue());
                break;
            case 7:
                bwVar.d(eVar.a(), ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                bwVar.a(eVar.a(), ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                bwVar.e(eVar.a(), ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                bwVar.a(eVar.a(), ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                bwVar.b(eVar.a(), ((Long) entry.getValue()).longValue());
                break;
            case 12:
                bwVar.f(eVar.a(), ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                bwVar.e(eVar.a(), ((Long) entry.getValue()).longValue());
                break;
            case 14:
                bwVar.c(eVar.a(), ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                bwVar.a(eVar.a(), (h) entry.getValue());
                break;
            case 16:
                bwVar.a(eVar.a(), (String) entry.getValue());
                break;
            case 17:
                bwVar.b(eVar.a(), entry.getValue(), bd.a().a((Class) entry.getValue().getClass()));
                break;
            case 18:
                bwVar.a(eVar.a(), entry.getValue(), bd.a().a((Class) entry.getValue().getClass()));
                break;
        }
    }

    @Override // com.google.b.q
    Object a(p pVar, ar arVar, int i) {
        return pVar.a(arVar, i);
    }

    @Override // com.google.b.q
    void a(bh bhVar, Object obj, p pVar, u<y.e> uVar) throws IOException {
        y.f fVar = (y.f) obj;
        uVar.a(fVar.f9130b, bhVar.a(fVar.b().getClass(), pVar));
    }

    @Override // com.google.b.q
    void a(h hVar, Object obj, p pVar, u<y.e> uVar) throws IOException {
        y.f fVar = (y.f) obj;
        ar arVarP = fVar.b().M().p();
        e eVarA = e.a(ByteBuffer.wrap(hVar.c()), true);
        bd.a().a(arVarP, eVarA, pVar);
        uVar.a(fVar.f9130b, arVarP);
        if (eVarA.a() != Integer.MAX_VALUE) {
            throw ab.e();
        }
    }
}

package com.google.b;

import com.google.b.ad;
import com.google.b.bv;
import com.google.b.u;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class av<T> implements bi<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ar f8960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bp<?, ?> f8961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q<?> f8963d;

    private av(bp<?, ?> bpVar, q<?> qVar, ar arVar) {
        this.f8961b = bpVar;
        this.f8962c = qVar.a(arVar);
        this.f8963d = qVar;
        this.f8960a = arVar;
    }

    static <T> av<T> a(bp<?, ?> bpVar, q<?> qVar, ar arVar) {
        return new av<>(bpVar, qVar, arVar);
    }

    @Override // com.google.b.bi
    public T a() {
        return (T) this.f8960a.M().p();
    }

    @Override // com.google.b.bi
    public boolean a(T t, T t2) {
        if (!this.f8961b.b(t).equals(this.f8961b.b(t2))) {
            return false;
        }
        if (this.f8962c) {
            return this.f8963d.a(t).equals(this.f8963d.a(t2));
        }
        return true;
    }

    @Override // com.google.b.bi
    public int a(T t) {
        int iHashCode = this.f8961b.b(t).hashCode();
        return this.f8962c ? (iHashCode * 53) + this.f8963d.a(t).hashCode() : iHashCode;
    }

    @Override // com.google.b.bi
    public void b(T t, T t2) {
        bk.a(this.f8961b, t, t2);
        if (this.f8962c) {
            bk.a(this.f8963d, t, t2);
        }
    }

    @Override // com.google.b.bi
    public void a(T t, bw bwVar) throws IOException {
        Iterator itG = this.f8963d.a(t).g();
        while (itG.hasNext()) {
            Map.Entry entry = (Map.Entry) itG.next();
            u.a aVar = (u.a) entry.getKey();
            if (aVar.c() != bv.b.MESSAGE || aVar.d() || aVar.e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof ad.a) {
                bwVar.a(aVar.a(), (Object) ((ad.a) entry).a().c());
            } else {
                bwVar.a(aVar.a(), entry.getValue());
            }
        }
        a(this.f8961b, t, bwVar);
    }

    private <UT, UB> void a(bp<UT, UB> bpVar, T t, bw bwVar) throws IOException {
        bpVar.b(bpVar.b(t), bwVar);
    }

    @Override // com.google.b.bi
    public void a(T t, bh bhVar, p pVar) throws IOException {
        a(this.f8961b, this.f8963d, t, bhVar, pVar);
    }

    private <UT, UB, ET extends u.a<ET>> void a(bp<UT, UB> bpVar, q<ET> qVar, T t, bh bhVar, p pVar) throws IOException {
        UB ubC = bpVar.c(t);
        u<ET> uVarB = qVar.b(t);
        while (bhVar.a() != Integer.MAX_VALUE) {
            try {
                if (!a(bhVar, pVar, qVar, uVarB, bpVar, ubC)) {
                    return;
                }
            } finally {
                bpVar.b(t, ubC);
            }
        }
    }

    @Override // com.google.b.bi
    public void c(T t) {
        this.f8961b.d(t);
        this.f8963d.c(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends u.a<ET>> boolean a(bh bhVar, p pVar, q<ET> qVar, u<ET> uVar, bp<UT, UB> bpVar, UB ub) throws IOException {
        int iB = bhVar.b();
        if (iB != bv.f9026a) {
            if (bv.a(iB) == 2) {
                Object objA = qVar.a(pVar, this.f8960a, bv.b(iB));
                if (objA != null) {
                    qVar.a(bhVar, objA, pVar, uVar);
                    return true;
                }
                return bpVar.a(ub, bhVar);
            }
            return bhVar.c();
        }
        int iO = 0;
        Object objA2 = null;
        h hVarN = null;
        while (bhVar.a() != Integer.MAX_VALUE) {
            int iB2 = bhVar.b();
            if (iB2 == bv.f9028c) {
                iO = bhVar.o();
                objA2 = qVar.a(pVar, this.f8960a, iO);
            } else if (iB2 == bv.f9029d) {
                if (objA2 != null) {
                    qVar.a(bhVar, objA2, pVar, uVar);
                } else {
                    hVarN = bhVar.n();
                }
            } else if (!bhVar.c()) {
                break;
            }
        }
        if (bhVar.b() != bv.f9027b) {
            throw ab.e();
        }
        if (hVarN != null) {
            if (objA2 != null) {
                qVar.a(hVarN, objA2, pVar, uVar);
            } else {
                bpVar.a(ub, iO, hVarN);
            }
        }
        return true;
    }

    @Override // com.google.b.bi
    public final boolean d(T t) {
        return this.f8963d.a(t).i();
    }

    @Override // com.google.b.bi
    public int b(T t) {
        int iA = a(this.f8961b, (Object) t) + 0;
        return this.f8962c ? iA + this.f8963d.a(t).k() : iA;
    }

    private <UT, UB> int a(bp<UT, UB> bpVar, T t) {
        return bpVar.e(bpVar.b(t));
    }
}

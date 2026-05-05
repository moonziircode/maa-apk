package com.google.android.gms.f.j;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ds f5838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    et f5839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final c f5840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final qb f5841d;

    public bc() {
        ds dsVar = new ds();
        this.f5838a = dsVar;
        this.f5839b = dsVar.f5936b.a();
        this.f5840c = new c();
        this.f5841d = new qb();
        dsVar.f5938d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.f.j.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f5811a.b();
            }
        });
        dsVar.f5938d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.f.j.ab
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new ix(this.f5812a.f5840c);
            }
        });
    }

    public final c a() {
        return this.f5840c;
    }

    public final void a(fi fiVar) throws bx {
        j jVar;
        try {
            this.f5839b = this.f5838a.f5936b.a();
            if (this.f5838a.a(this.f5839b, (fn[]) fiVar.c().toArray(new fn[0])) instanceof h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (fg fgVar : fiVar.a().d()) {
                List<fn> listC = fgVar.c();
                String strB = fgVar.b();
                Iterator<fn> it = listC.iterator();
                while (it.hasNext()) {
                    q qVarA = this.f5838a.a(this.f5839b, it.next());
                    if (!(qVarA instanceof n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    et etVar = this.f5839b;
                    if (etVar.b(strB)) {
                        q qVarA2 = etVar.a(strB);
                        if (!(qVarA2 instanceof j)) {
                            String strValueOf = String.valueOf(strB);
                            throw new IllegalStateException(strValueOf.length() != 0 ? "Invalid function name: ".concat(strValueOf) : new String("Invalid function name: "));
                        }
                        jVar = (j) qVarA2;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        String strValueOf2 = String.valueOf(strB);
                        throw new IllegalStateException(strValueOf2.length() != 0 ? "Rule function is undefined: ".concat(strValueOf2) : new String("Rule function is undefined: "));
                    }
                    jVar.a(this.f5839b, Collections.singletonList(qVarA));
                }
            }
        } catch (Throwable th) {
            throw new bx(th);
        }
    }

    public final void a(String str, Callable<? extends j> callable) {
        this.f5838a.f5938d.a(str, callable);
    }

    public final boolean a(b bVar) throws bx {
        try {
            this.f5840c.a(bVar);
            this.f5838a.f5937c.c("runtime.counter", new i(Double.valueOf(0.0d)));
            this.f5841d.a(this.f5839b.a(), this.f5840c);
            if (d()) {
                return true;
            }
            return c();
        } catch (Throwable th) {
            throw new bx(th);
        }
    }

    public final /* synthetic */ j b() throws Exception {
        return new px(this.f5841d);
    }

    public final boolean c() {
        return !this.f5840c.c().isEmpty();
    }

    public final boolean d() {
        return !this.f5840c.b().equals(this.f5840c.a());
    }
}

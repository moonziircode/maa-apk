package com.google.android.gms.f.j;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final y f5935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final et f5936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final et f5937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final hw f5938d;

    public ds() {
        y yVar = new y();
        this.f5935a = yVar;
        et etVar = new et(null, yVar);
        this.f5937c = etVar;
        this.f5936b = etVar.a();
        hw hwVar = new hw();
        this.f5938d = hwVar;
        etVar.c("require", new py(hwVar));
        hwVar.a("internal.platform", new Callable() { // from class: com.google.android.gms.f.j.cr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new qa();
            }
        });
        etVar.c("runtime.counter", new i(Double.valueOf(0.0d)));
    }

    public final q a(et etVar, fn... fnVarArr) {
        q qVarA = q.f;
        for (fn fnVar : fnVarArr) {
            qVarA = gv.a(fnVar);
            fu.a(this.f5937c);
            if ((qVarA instanceof r) || (qVarA instanceof p)) {
                qVarA = this.f5935a.a(etVar, qVarA);
            }
        }
        return qVarA;
    }
}

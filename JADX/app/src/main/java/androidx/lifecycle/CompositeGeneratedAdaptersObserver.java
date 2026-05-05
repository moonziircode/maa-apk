package androidx.lifecycle;

import androidx.lifecycle.i;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f[] f2633a;

    CompositeGeneratedAdaptersObserver(f[] fVarArr) {
        this.f2633a = fVarArr;
    }

    @Override // androidx.lifecycle.m
    public void a(p pVar, i.a aVar) {
        v vVar = new v();
        for (f fVar : this.f2633a) {
            fVar.a(pVar, aVar, false, vVar);
        }
        for (f fVar2 : this.f2633a) {
            fVar2.a(pVar, aVar, true, vVar);
        }
    }
}

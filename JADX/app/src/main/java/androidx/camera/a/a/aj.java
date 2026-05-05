package androidx.camera.a.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class aj implements androidx.camera.a.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f954a;

    public aj(int i) {
        this.f954a = i;
    }

    @Override // androidx.camera.a.k
    public List<androidx.camera.a.l> a(List<androidx.camera.a.l> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.a.l lVar : list) {
            androidx.core.f.f.a(lVar instanceof o, (Object) "The camera info doesn't contain internal implementation.");
            Integer numC = ((o) lVar).c();
            if (numC != null && numC.intValue() == this.f954a) {
                arrayList.add(lVar);
            }
        }
        return arrayList;
    }

    public int a() {
        return this.f954a;
    }
}

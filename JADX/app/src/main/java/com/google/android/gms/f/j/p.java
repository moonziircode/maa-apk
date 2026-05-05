package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final List<String> f6262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final List<q> f6263d;
    protected et e;

    private p(p pVar) {
        super(pVar.f6064a);
        ArrayList arrayList = new ArrayList(pVar.f6262c.size());
        this.f6262c = arrayList;
        arrayList.addAll(pVar.f6262c);
        ArrayList arrayList2 = new ArrayList(pVar.f6263d.size());
        this.f6263d = arrayList2;
        arrayList2.addAll(pVar.f6263d);
        this.e = pVar.e;
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        et etVarA = this.e.a();
        for (int i = 0; i < this.f6262c.size(); i++) {
            if (i < list.size()) {
                etVarA.a(this.f6262c.get(i), etVar.a(list.get(i)));
            } else {
                etVarA.a(this.f6262c.get(i), f);
            }
        }
        for (q qVar : this.f6263d) {
            q qVarA = etVarA.a(qVar);
            if (qVarA instanceof r) {
                qVarA = etVarA.a(qVar);
            }
            if (qVarA instanceof h) {
                return ((h) qVarA).a();
            }
        }
        return q.f;
    }

    @Override // com.google.android.gms.f.j.j, com.google.android.gms.f.j.q
    public final q c() {
        return new p(this);
    }

    public p(String str, List<q> list, List<q> list2, et etVar) {
        super(str);
        this.f6262c = new ArrayList();
        this.e = etVar;
        if (!list.isEmpty()) {
            Iterator<q> it = list.iterator();
            while (it.hasNext()) {
                this.f6262c.add(it.next().f());
            }
        }
        this.f6263d = new ArrayList(list2);
    }
}

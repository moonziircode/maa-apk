package com.google.android.gms.f.j;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class ac implements Comparator<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f5813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ et f5814b;

    ac(j jVar, et etVar) {
        this.f5813a = jVar;
        this.f5814b = etVar;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(q qVar, q qVar2) {
        q qVar3 = qVar;
        q qVar4 = qVar2;
        j jVar = this.f5813a;
        et etVar = this.f5814b;
        if (qVar3 instanceof v) {
            return !(qVar4 instanceof v) ? 1 : 0;
        }
        if (qVar4 instanceof v) {
            return -1;
        }
        return jVar == null ? qVar3.f().compareTo(qVar4.f()) : (int) fu.a(jVar.a(etVar, Arrays.asList(qVar3, qVar4)).e().doubleValue());
    }
}

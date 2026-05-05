package com.google.android.gms.f.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class lk extends li<lj, lj> {
    lk() {
    }

    @Override // com.google.android.gms.f.j.li
    final /* bridge */ /* synthetic */ int a(lj ljVar) {
        return ljVar.a();
    }

    @Override // com.google.android.gms.f.j.li
    final /* synthetic */ lj a() {
        return lj.d();
    }

    @Override // com.google.android.gms.f.j.li
    final /* synthetic */ lj a(lj ljVar, lj ljVar2) {
        lj ljVar3 = ljVar2;
        return ljVar3.equals(lj.c()) ? ljVar : lj.a(ljVar, ljVar3);
    }

    @Override // com.google.android.gms.f.j.li
    final /* synthetic */ void a(lj ljVar, int i, long j) {
        ljVar.a(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.f.j.li
    final /* bridge */ /* synthetic */ void a(lj ljVar, ie ieVar) throws IOException {
        ljVar.a(ieVar);
    }

    @Override // com.google.android.gms.f.j.li
    final /* bridge */ /* synthetic */ int b(lj ljVar) {
        return ljVar.b();
    }

    @Override // com.google.android.gms.f.j.li
    final /* bridge */ /* synthetic */ void b(Object obj, lj ljVar) {
        ((iw) obj).zzc = ljVar;
    }

    @Override // com.google.android.gms.f.j.li
    final /* bridge */ /* synthetic */ lj c(Object obj) {
        return ((iw) obj).zzc;
    }

    @Override // com.google.android.gms.f.j.li
    final void d(Object obj) {
        ((iw) obj).zzc.e();
    }
}

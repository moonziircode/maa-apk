package com.google.android.gms.f.d;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class ee extends ec<ed, ed> {
    ee() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(Object obj, ed edVar) {
        ((bj) obj).zzjp = edVar;
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ ed a() {
        return ed.b();
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ ed a(Object obj) {
        return ((bj) obj).zzjp;
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ void a(ed edVar, int i, long j) {
        edVar.a(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ void a(ed edVar, int i, ad adVar) {
        edVar.a((i << 3) | 2, adVar);
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ void a(ed edVar, ex exVar) throws IOException {
        edVar.b(exVar);
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ void a(Object obj, ed edVar) {
        a2(obj, edVar);
    }

    @Override // com.google.android.gms.f.d.ec
    final void b(Object obj) {
        ((bj) obj).zzjp.c();
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ void b(ed edVar, ex exVar) throws IOException {
        edVar.a(exVar);
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ void b(Object obj, ed edVar) {
        a2(obj, edVar);
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ int c(ed edVar) {
        return edVar.d();
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ ed c(ed edVar, ed edVar2) {
        ed edVar3 = edVar;
        ed edVar4 = edVar2;
        return edVar4.equals(ed.a()) ? edVar3 : ed.a(edVar3, edVar4);
    }

    @Override // com.google.android.gms.f.d.ec
    final /* synthetic */ int d(ed edVar) {
        return edVar.e();
    }
}

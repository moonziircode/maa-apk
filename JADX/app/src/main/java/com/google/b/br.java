package com.google.b;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class br extends bp<bq, bq> {
    @Override // com.google.b.bp
    boolean a(bh bhVar) {
        return false;
    }

    br() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bq a() {
        return bq.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void a(bq bqVar, int i, long j) {
        bqVar.a(bv.a(i, 0), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void a(bq bqVar, int i, int i2) {
        bqVar.a(bv.a(i, 5), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void b(bq bqVar, int i, long j) {
        bqVar.a(bv.a(i, 1), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void a(bq bqVar, int i, h hVar) {
        bqVar.a(bv.a(i, 2), hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void a(bq bqVar, int i, bq bqVar2) {
        bqVar.a(bv.a(i, 3), bqVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public bq a(bq bqVar) {
        bqVar.c();
        return bqVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void a(Object obj, bq bqVar) {
        ((y) obj).unknownFields = bqVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public bq b(Object obj) {
        return ((y) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public bq c(Object obj) {
        bq bqVarB = b(obj);
        if (bqVarB != bq.a()) {
            return bqVarB;
        }
        bq bqVarB2 = bq.b();
        a(obj, bqVarB2);
        return bqVarB2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void b(Object obj, bq bqVar) {
        a(obj, bqVar);
    }

    @Override // com.google.b.bp
    void d(Object obj) {
        b(obj).c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void a(bq bqVar, bw bwVar) throws IOException {
        bqVar.b(bwVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    public void b(bq bqVar, bw bwVar) throws IOException {
        bqVar.a(bwVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bq c(bq bqVar, bq bqVar2) {
        return bqVar2.equals(bq.a()) ? bqVar : bq.a(bqVar, bqVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int f(bq bqVar) {
        return bqVar.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.b.bp
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int e(bq bqVar) {
        return bqVar.e();
    }
}

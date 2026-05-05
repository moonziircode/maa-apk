package com.google.c;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f9428a;

    public h(i iVar) {
        super(iVar.e(), iVar.f());
        this.f9428a = iVar;
    }

    @Override // com.google.c.i
    public byte[] a(int i, byte[] bArr) {
        byte[] bArrA = this.f9428a.a(i, bArr);
        int iE = e();
        for (int i2 = 0; i2 < iE; i2++) {
            bArrA[i2] = (byte) (255 - (bArrA[i2] & 255));
        }
        return bArrA;
    }

    @Override // com.google.c.i
    public byte[] a() {
        byte[] bArrA = this.f9428a.a();
        int iE = e() * f();
        byte[] bArr = new byte[iE];
        for (int i = 0; i < iE; i++) {
            bArr[i] = (byte) (255 - (bArrA[i] & 255));
        }
        return bArr;
    }

    @Override // com.google.c.i
    public boolean b() {
        return this.f9428a.b();
    }

    @Override // com.google.c.i
    public i c() {
        return this.f9428a;
    }

    @Override // com.google.c.i
    public i d() {
        return new h(this.f9428a.d());
    }
}

package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public enum jx implements co {
    UNRECOGNIZED(0),
    CODE_128(1),
    CODE_39(2),
    CODE_93(3),
    CODABAR(4),
    DATA_MATRIX(5),
    EAN_13(6),
    EAN_8(7),
    ITF(8),
    QR_CODE(9),
    UPC_A(10),
    UPC_E(11),
    PDF417(12),
    AZTEC(13),
    DATABAR(14),
    TEZ_CODE(16);

    private final int q;

    jx(int i) {
        this.q = i;
    }

    @Override // com.google.android.gms.f.l.co
    public final int a() {
        return this.q;
    }
}

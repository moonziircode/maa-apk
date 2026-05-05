package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public enum hx implements co {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6);

    private final int j;

    hx(int i) {
        this.j = i;
    }

    @Override // com.google.android.gms.f.l.co
    public final int a() {
        return this.j;
    }
}

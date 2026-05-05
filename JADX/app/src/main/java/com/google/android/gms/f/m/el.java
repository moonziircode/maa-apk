package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
public enum el implements j {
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

    el(int i) {
        this.j = i;
    }

    @Override // com.google.android.gms.f.m.j
    public final int a() {
        return this.j;
    }
}

package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
public enum eq implements j {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);

    private final int g;

    eq(int i) {
        this.g = i;
    }

    @Override // com.google.android.gms.f.m.j
    public final int a() {
        return this.g;
    }
}

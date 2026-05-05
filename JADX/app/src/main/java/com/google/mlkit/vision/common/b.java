package com.google.mlkit.vision.common;

import android.media.Image;

/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f10926a;

    b(Image image) {
        this.f10926a = image;
    }

    final Image a() {
        return this.f10926a;
    }

    final Image.Plane[] b() {
        return this.f10926a.getPlanes();
    }
}

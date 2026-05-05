package com.google.android.material.q;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8693a;

    public i(float f) {
        this.f8693a = f;
    }

    @Override // com.google.android.material.q.c
    public float a(RectF rectF) {
        return this.f8693a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f8693a == ((i) obj).f8693a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8693a)});
    }
}

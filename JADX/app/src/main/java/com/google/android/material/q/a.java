package com.google.android.material.q;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8678a;

    public a(float f) {
        this.f8678a = f;
    }

    @Override // com.google.android.material.q.c
    public float a(RectF rectF) {
        return this.f8678a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f8678a == ((a) obj).f8678a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8678a)});
    }
}

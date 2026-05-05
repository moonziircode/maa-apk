package com.google.android.material.q;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f8679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f8680b;

    public b(float f, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f8679a;
            f += ((b) cVar).f8680b;
        }
        this.f8679a = cVar;
        this.f8680b = f;
    }

    @Override // com.google.android.material.q.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f8679a.a(rectF) + this.f8680b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8679a.equals(bVar.f8679a) && this.f8680b == bVar.f8680b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8679a, Float.valueOf(this.f8680b)});
    }
}

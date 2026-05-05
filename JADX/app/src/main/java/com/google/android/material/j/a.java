package com.google.android.material.j;

import android.content.Context;
import android.graphics.Color;
import com.google.android.material.a;
import com.google.android.material.n.b;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f8646d;

    public a(Context context) {
        this.f8643a = b.a(context, a.b.r, false);
        this.f8644b = com.google.android.material.g.a.a(context, a.b.q, 0);
        this.f8645c = com.google.android.material.g.a.a(context, a.b.o, 0);
        this.f8646d = context.getResources().getDisplayMetrics().density;
    }

    public int a(int i, float f) {
        return (this.f8643a && a(i)) ? b(i, f) : i;
    }

    public int b(int i, float f) {
        float fA = a(f);
        return androidx.core.graphics.a.b(com.google.android.material.g.a.a(androidx.core.graphics.a.b(i, 255), this.f8644b, fA), Color.alpha(i));
    }

    public float a(float f) {
        if (this.f8646d <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public boolean a() {
        return this.f8643a;
    }

    private boolean a(int i) {
        return androidx.core.graphics.a.b(i, 255) == this.f8645c;
    }
}

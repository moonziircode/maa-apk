package com.journeyapps.barcodescanner.a;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.o;

/* JADX INFO: loaded from: classes2.dex */
public class k extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11011a = "k";

    private static float a(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // com.journeyapps.barcodescanner.a.m
    protected float a(o oVar, o oVar2) {
        if (oVar.f11055a <= 0 || oVar.f11056b <= 0) {
            return 0.0f;
        }
        float fA = (1.0f / a((oVar.f11055a * 1.0f) / oVar2.f11055a)) / a((oVar.f11056b * 1.0f) / oVar2.f11056b);
        float fA2 = a(((oVar.f11055a * 1.0f) / oVar.f11056b) / ((oVar2.f11055a * 1.0f) / oVar2.f11056b));
        return fA * (((1.0f / fA2) / fA2) / fA2);
    }

    @Override // com.journeyapps.barcodescanner.a.m
    public Rect b(o oVar, o oVar2) {
        return new Rect(0, 0, oVar2.f11055a, oVar2.f11056b);
    }
}

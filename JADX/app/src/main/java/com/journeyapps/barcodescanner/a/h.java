package com.journeyapps.barcodescanner.a;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.o;

/* JADX INFO: loaded from: classes2.dex */
public class h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11005a = "h";

    @Override // com.journeyapps.barcodescanner.a.m
    protected float a(o oVar, o oVar2) {
        if (oVar.f11055a <= 0 || oVar.f11056b <= 0) {
            return 0.0f;
        }
        o oVarB = oVar.b(oVar2);
        float fPow = (oVarB.f11055a * 1.0f) / oVar.f11055a;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((oVarB.f11055a * 1.0f) / oVar2.f11055a) + ((oVarB.f11056b * 1.0f) / oVar2.f11056b);
        return fPow * ((1.0f / f) / f);
    }

    @Override // com.journeyapps.barcodescanner.a.m
    public Rect b(o oVar, o oVar2) {
        o oVarB = oVar.b(oVar2);
        Log.i(f11005a, "Preview: " + oVar + "; Scaled: " + oVarB + "; Want: " + oVar2);
        int i = (oVarB.f11055a - oVar2.f11055a) / 2;
        int i2 = (oVarB.f11056b - oVar2.f11056b) / 2;
        return new Rect(-i, -i2, oVarB.f11055a - i, oVarB.f11056b - i2);
    }
}

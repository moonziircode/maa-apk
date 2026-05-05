package com.journeyapps.barcodescanner.a;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.o;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11006a = "i";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f11007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11009d = false;
    private m e = new j();

    public i(int i, o oVar) {
        this.f11008c = i;
        this.f11007b = oVar;
    }

    public int a() {
        return this.f11008c;
    }

    public void a(m mVar) {
        this.e = mVar;
    }

    public o a(boolean z) {
        o oVar = this.f11007b;
        if (oVar == null) {
            return null;
        }
        return z ? oVar.a() : oVar;
    }

    public o a(List<o> list, boolean z) {
        return this.e.a(list, a(z));
    }

    public Rect a(o oVar) {
        return this.e.b(oVar, this.f11007b);
    }
}

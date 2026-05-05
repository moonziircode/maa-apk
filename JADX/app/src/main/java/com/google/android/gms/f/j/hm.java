package com.google.android.gms.f.j;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class hm implements Comparator<hu> {
    hm() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(hu huVar, hu huVar2) {
        hu huVar3 = huVar;
        hu huVar4 = huVar2;
        hk hkVar = new hk(huVar3);
        hk hkVar2 = new hk(huVar4);
        while (hkVar.hasNext() && hkVar2.hasNext()) {
            int iA = hl.a(hkVar.a() & 255, hkVar2.a() & 255);
            if (iA != 0) {
                return iA;
            }
        }
        return hl.a(huVar3.b(), huVar4.b());
    }
}

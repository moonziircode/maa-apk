package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ax extends aw<bj.e> {
    ax() {
    }

    @Override // com.google.android.gms.f.d.aw
    final int a(Map.Entry<?, ?> entry) {
        return ((bj.e) entry.getKey()).f5437a;
    }

    @Override // com.google.android.gms.f.d.aw
    final ba<bj.e> a(Object obj) {
        return ((bj.d) obj).zzjv;
    }

    @Override // com.google.android.gms.f.d.aw
    final void a(ex exVar, Map.Entry<?, ?> entry) throws IOException {
        bj.e eVar = (bj.e) entry.getKey();
        switch (ay.f5407a[eVar.f5438b.ordinal()]) {
            case 1:
                exVar.a(eVar.f5437a, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                exVar.a(eVar.f5437a, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                exVar.a(eVar.f5437a, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                exVar.c(eVar.f5437a, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                exVar.c(eVar.f5437a, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                exVar.d(eVar.f5437a, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                exVar.d(eVar.f5437a, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                exVar.a(eVar.f5437a, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                exVar.e(eVar.f5437a, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                exVar.a(eVar.f5437a, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                exVar.b(eVar.f5437a, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                exVar.f(eVar.f5437a, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                exVar.e(eVar.f5437a, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                exVar.c(eVar.f5437a, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                exVar.a(eVar.f5437a, (ad) entry.getValue());
                break;
            case 16:
                exVar.a(eVar.f5437a, (String) entry.getValue());
                break;
            case 17:
                exVar.b(eVar.f5437a, entry.getValue(), df.a().a((Class) entry.getValue().getClass()));
                break;
            case 18:
                exVar.a(eVar.f5437a, entry.getValue(), df.a().a((Class) entry.getValue().getClass()));
                break;
        }
    }

    @Override // com.google.android.gms.f.d.aw
    final void a(Object obj, ba<bj.e> baVar) {
        ((bj.d) obj).zzjv = baVar;
    }

    @Override // com.google.android.gms.f.d.aw
    final boolean a(cs csVar) {
        return csVar instanceof bj.d;
    }

    @Override // com.google.android.gms.f.d.aw
    final ba<bj.e> b(Object obj) {
        ba<bj.e> baVarA = a(obj);
        if (!baVarA.d()) {
            return baVarA;
        }
        ba<bj.e> baVar = (ba) baVarA.clone();
        a(obj, baVar);
        return baVar;
    }

    @Override // com.google.android.gms.f.d.aw
    final void c(Object obj) {
        a(obj).c();
    }
}

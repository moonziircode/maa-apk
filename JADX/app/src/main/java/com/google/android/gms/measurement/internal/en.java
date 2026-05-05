package com.google.android.gms.measurement.internal;

import com.google.android.gms.f.j.pt;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class en implements pt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ep f7763a;

    en(ep epVar) {
        this.f7763a = epVar;
    }

    @Override // com.google.android.gms.f.j.pt
    public final void a(int i, String str, List<String> list, boolean z, boolean z2) {
        int i2 = i - 1;
        dl dlVarG = i2 != 0 ? i2 != 1 ? i2 != 3 ? i2 != 4 ? this.f7763a.s.y_().g() : z ? this.f7763a.s.y_().k() : !z2 ? this.f7763a.s.y_().j() : this.f7763a.s.y_().i() : this.f7763a.s.y_().h() : z ? this.f7763a.s.y_().L_() : !z2 ? this.f7763a.s.y_().d() : this.f7763a.s.y_().K_() : this.f7763a.s.y_().J_();
        int size = list.size();
        if (size == 1) {
            dlVarG.a(str, list.get(0));
            return;
        }
        if (size == 2) {
            dlVarG.a(str, list.get(0), list.get(1));
        } else if (size != 3) {
            dlVarG.a(str);
        } else {
            dlVarG.a(str, list.get(0), list.get(1), list.get(2));
        }
    }
}

package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
class n {
    static int a(RecyclerView.u uVar, k kVar, View view, View view2, RecyclerView.i iVar, boolean z, boolean z2) {
        int iMax;
        if (iVar.y() == 0 || uVar.e() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMin = Math.min(iVar.d(view), iVar.d(view2));
        int iMax2 = Math.max(iVar.d(view), iVar.d(view2));
        if (z2) {
            iMax = Math.max(0, (uVar.e() - iMax2) - 1);
        } else {
            iMax = Math.max(0, iMin);
        }
        if (!z) {
            return iMax;
        }
        return Math.round((iMax * (Math.abs(kVar.b(view2) - kVar.a(view)) / (Math.abs(iVar.d(view) - iVar.d(view2)) + 1))) + (kVar.c() - kVar.a(view)));
    }

    static int a(RecyclerView.u uVar, k kVar, View view, View view2, RecyclerView.i iVar, boolean z) {
        if (iVar.y() == 0 || uVar.e() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(iVar.d(view) - iVar.d(view2)) + 1;
        }
        return Math.min(kVar.f(), kVar.b(view2) - kVar.a(view));
    }

    static int b(RecyclerView.u uVar, k kVar, View view, View view2, RecyclerView.i iVar, boolean z) {
        if (iVar.y() == 0 || uVar.e() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return uVar.e();
        }
        return (int) (((kVar.b(view2) - kVar.a(view)) / (Math.abs(iVar.d(view) - iVar.d(view2)) + 1)) * uVar.e());
    }
}

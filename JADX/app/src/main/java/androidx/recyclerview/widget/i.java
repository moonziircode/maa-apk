package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public class i extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f3226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f3227c;

    @Override // androidx.recyclerview.widget.p
    public int[] a(RecyclerView.i iVar, View view) {
        int[] iArr = new int[2];
        if (iVar.f()) {
            iArr[0] = a(iVar, view, e(iVar));
        } else {
            iArr[0] = 0;
        }
        if (iVar.g()) {
            iArr[1] = a(iVar, view, d(iVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.p
    public int a(RecyclerView.i iVar, int i, int i2) {
        int iK;
        View viewA;
        int iD;
        int i3;
        PointF pointFD;
        int iA;
        int iA2;
        if (!(iVar instanceof RecyclerView.t.b) || (iK = iVar.K()) == 0 || (viewA = a(iVar)) == null || (iD = iVar.d(viewA)) == -1 || (pointFD = ((RecyclerView.t.b) iVar).d(iK - 1)) == null) {
            return -1;
        }
        if (iVar.f()) {
            iA = a(iVar, e(iVar), i, 0);
            if (pointFD.x < 0.0f) {
                iA = -iA;
            }
        } else {
            iA = 0;
        }
        if (iVar.g()) {
            iA2 = a(iVar, d(iVar), 0, i2);
            if (pointFD.y < 0.0f) {
                iA2 = -iA2;
            }
        } else {
            iA2 = 0;
        }
        if (iVar.g()) {
            iA = iA2;
        }
        if (iA == 0) {
            return -1;
        }
        int i4 = iD + iA;
        int i5 = i4 >= 0 ? i4 : 0;
        return i5 >= iK ? i3 : i5;
    }

    @Override // androidx.recyclerview.widget.p
    public View a(RecyclerView.i iVar) {
        if (iVar.g()) {
            return a(iVar, d(iVar));
        }
        if (iVar.f()) {
            return a(iVar, e(iVar));
        }
        return null;
    }

    private int a(RecyclerView.i iVar, View view, k kVar) {
        return (kVar.a(view) + (kVar.e(view) / 2)) - (kVar.c() + (kVar.f() / 2));
    }

    private int a(RecyclerView.i iVar, k kVar, int i, int i2) {
        int[] iArrB = b(i, i2);
        float fB = b(iVar, kVar);
        if (fB <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrB[0]) > Math.abs(iArrB[1]) ? iArrB[0] : iArrB[1]) / fB);
    }

    private View a(RecyclerView.i iVar, k kVar) {
        int iY = iVar.y();
        View view = null;
        if (iY == 0) {
            return null;
        }
        int iC = kVar.c() + (kVar.f() / 2);
        int i = Reader.READ_DONE;
        for (int i2 = 0; i2 < iY; i2++) {
            View viewI = iVar.i(i2);
            int iAbs = Math.abs((kVar.a(viewI) + (kVar.e(viewI) / 2)) - iC);
            if (iAbs < i) {
                view = viewI;
                i = iAbs;
            }
        }
        return view;
    }

    private float b(RecyclerView.i iVar, k kVar) {
        int iY = iVar.y();
        if (iY == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i = Reader.READ_DONE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iY; i3++) {
            View viewI = iVar.i(i3);
            int iD = iVar.d(viewI);
            if (iD != -1) {
                if (iD < i) {
                    view = viewI;
                    i = iD;
                }
                if (iD > i2) {
                    view2 = viewI;
                    i2 = iD;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int iMax = Math.max(kVar.b(view), kVar.b(view2)) - Math.min(kVar.a(view), kVar.a(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i2 - i) + 1);
    }

    private k d(RecyclerView.i iVar) {
        k kVar = this.f3226b;
        if (kVar == null || kVar.f3229a != iVar) {
            this.f3226b = k.b(iVar);
        }
        return this.f3226b;
    }

    private k e(RecyclerView.i iVar) {
        k kVar = this.f3227c;
        if (kVar == null || kVar.f3229a != iVar) {
            this.f3227c = k.a(iVar);
        }
        return this.f3227c;
    }
}

package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f3232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f3233c;

    @Override // androidx.recyclerview.widget.p
    public int[] a(RecyclerView.i iVar, View view) {
        int[] iArr = new int[2];
        if (iVar.f()) {
            iArr[0] = a(iVar, view, g(iVar));
        } else {
            iArr[0] = 0;
        }
        if (iVar.g()) {
            iArr[1] = a(iVar, view, f(iVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.p
    public View a(RecyclerView.i iVar) {
        if (iVar.g()) {
            return a(iVar, f(iVar));
        }
        if (iVar.f()) {
            return a(iVar, g(iVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.p
    public int a(RecyclerView.i iVar, int i, int i2) {
        k kVarE;
        int iK = iVar.K();
        if (iK == 0 || (kVarE = e(iVar)) == null) {
            return -1;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Reader.READ_DONE;
        int iY = iVar.y();
        View view = null;
        View view2 = null;
        for (int i5 = 0; i5 < iY; i5++) {
            View viewI = iVar.i(i5);
            if (viewI != null) {
                int iA = a(iVar, viewI, kVarE);
                if (iA <= 0 && iA > i3) {
                    view2 = viewI;
                    i3 = iA;
                }
                if (iA >= 0 && iA < i4) {
                    view = viewI;
                    i4 = iA;
                }
            }
        }
        boolean zB = b(iVar, i, i2);
        if (zB && view != null) {
            return iVar.d(view);
        }
        if (!zB && view2 != null) {
            return iVar.d(view2);
        }
        if (zB) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iD = iVar.d(view) + (d(iVar) == zB ? -1 : 1);
        if (iD < 0 || iD >= iK) {
            return -1;
        }
        return iD;
    }

    private boolean b(RecyclerView.i iVar, int i, int i2) {
        return iVar.f() ? i > 0 : i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean d(RecyclerView.i iVar) {
        PointF pointFD;
        int iK = iVar.K();
        if (!(iVar instanceof RecyclerView.t.b) || (pointFD = ((RecyclerView.t.b) iVar).d(iK - 1)) == null) {
            return false;
        }
        return pointFD.x < 0.0f || pointFD.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.p
    protected h b(RecyclerView.i iVar) {
        if (iVar instanceof RecyclerView.t.b) {
            return new h(this.f3238a.getContext()) { // from class: androidx.recyclerview.widget.l.1
                @Override // androidx.recyclerview.widget.h, androidx.recyclerview.widget.RecyclerView.t
                protected void a(View view, RecyclerView.u uVar, RecyclerView.t.a aVar) {
                    l lVar = l.this;
                    int[] iArrA = lVar.a(lVar.f3238a.getLayoutManager(), view);
                    int i = iArrA[0];
                    int i2 = iArrA[1];
                    int iA = a(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iA > 0) {
                        aVar.a(i, i2, iA, this.f3223b);
                    }
                }

                @Override // androidx.recyclerview.widget.h
                protected float a(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.h
                protected int b(int i) {
                    return Math.min(100, super.b(i));
                }
            };
        }
        return null;
    }

    private int a(RecyclerView.i iVar, View view, k kVar) {
        return (kVar.a(view) + (kVar.e(view) / 2)) - (kVar.c() + (kVar.f() / 2));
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

    private k e(RecyclerView.i iVar) {
        if (iVar.g()) {
            return f(iVar);
        }
        if (iVar.f()) {
            return g(iVar);
        }
        return null;
    }

    private k f(RecyclerView.i iVar) {
        k kVar = this.f3232b;
        if (kVar == null || kVar.f3229a != iVar) {
            this.f3232b = k.b(iVar);
        }
        return this.f3232b;
    }

    private k g(RecyclerView.i iVar) {
        k kVar = this.f3233c;
        if (kVar == null || kVar.f3229a != iVar) {
            this.f3233c = k.a(iVar);
        }
        return this.f3233c;
    }
}

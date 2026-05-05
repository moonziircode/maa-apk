package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaPromoCodeListViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends cv {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final id.anteraja.maa.common.b.e q;
    private final ConstraintLayout r;
    private long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.nP, 3);
        sparseIntArray.put(b.f.ar, 4);
        sparseIntArray.put(b.f.eL, 5);
        sparseIntArray.put(b.f.fQ, 6);
        sparseIntArray.put(b.f.lu, 7);
        sparseIntArray.put(b.f.aO, 8);
        sparseIntArray.put(b.f.mH, 9);
        sparseIntArray.put(b.f.mi, 10);
        sparseIntArray.put(b.f.sj, 11);
        sparseIntArray.put(b.f.ls, 12);
    }

    public cw(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, o, p));
    }

    private cw(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (AppCompatImageView) objArr[4], (Button) objArr[1], (FontButton) objArr[8], (ConstraintLayout) objArr[5], (FrameLayout) objArr[6], (ProgressBar) objArr[12], (EditText) objArr[7], (RecyclerView) objArr[10], (SwipeRefreshLayout) objArr[9], (ConstraintLayout) objArr[3], (FontTextView) objArr[11]);
        this.s = -1L;
        this.f11317d.setTag(null);
        this.q = objArr[2] != null ? id.anteraja.maa.common.b.e.a((View) objArr[2]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.r = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.s = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.cv
    public void a(MaaPromoCodeListViewModel maaPromoCodeListViewModel) {
        this.n = maaPromoCodeListViewModel;
        synchronized (this) {
            this.s |= 2;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((androidx.lifecycle.w<Integer>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.s |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.s;
            this.s = 0L;
        }
        MaaPromoCodeListViewModel maaPromoCodeListViewModel = this.n;
        long j2 = j & 7;
        int iA = 0;
        if (j2 != 0) {
            androidx.lifecycle.w<Integer> wVarE = maaPromoCodeListViewModel != null ? maaPromoCodeListViewModel.e() : null;
            a(0, wVarE);
            iA = ViewDataBinding.a(wVarE != null ? wVarE.a() : null);
        }
        if (j2 != 0) {
            this.f11317d.setVisibility(iA);
        }
    }
}

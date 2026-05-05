package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class bh extends bg {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final ConstraintLayout q;
    private long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.jb, 2);
        sparseIntArray.put(b.f.nP, 3);
        sparseIntArray.put(b.f.ar, 4);
        sparseIntArray.put(b.f.gc, 5);
        sparseIntArray.put(b.f.eL, 6);
        sparseIntArray.put(b.f.eu, 7);
        sparseIntArray.put(b.f.fS, 8);
        sparseIntArray.put(b.f.mL, 9);
        sparseIntArray.put(b.f.mo, 10);
        sparseIntArray.put(b.f.sj, 11);
    }

    public bh(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, o, p));
    }

    private bh(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (AppCompatImageView) objArr[4], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[6], (SearchView) objArr[8], (FontTextView) objArr[5], (AppCompatImageView) objArr[1], objArr[2] != null ? id.anteraja.maa.common.b.e.a((View) objArr[2]) : null, (RecyclerView) objArr[10], (SwipeRefreshLayout) objArr[9], (ConstraintLayout) objArr[3], (FontTextView) objArr[11]);
        this.r = -1L;
        this.h.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.q = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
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
            this.r |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.r;
            this.r = 0L;
        }
        MaaTaskListViewModel maaTaskListViewModel = this.n;
        long j2 = j & 7;
        int iA = 0;
        if (j2 != 0) {
            androidx.lifecycle.w<Integer> wVarJ = maaTaskListViewModel != null ? maaTaskListViewModel.j() : null;
            a(0, wVarJ);
            iA = ViewDataBinding.a(wVarJ != null ? wVarJ.a() : null);
        }
        if (j2 != 0) {
            this.h.setVisibility(iA);
        }
    }
}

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
import id.anteraja.maa.agent.viewmodel.MaaSerahViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class dm extends dl {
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
        sparseIntArray.put(b.f.iJ, 5);
        sparseIntArray.put(b.f.dd, 6);
        sparseIntArray.put(b.f.dB, 7);
        sparseIntArray.put(b.f.eu, 8);
        sparseIntArray.put(b.f.fS, 9);
        sparseIntArray.put(b.f.mJ, 10);
        sparseIntArray.put(b.f.ml, 11);
        sparseIntArray.put(b.f.sj, 12);
    }

    public dm(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, o, p));
    }

    private dm(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (AppCompatImageView) objArr[4], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[8], (SearchView) objArr[9], (AppCompatImageView) objArr[5], (RecyclerView) objArr[11], (SwipeRefreshLayout) objArr[10], (ConstraintLayout) objArr[3], (FontTextView) objArr[12], (FontTextView) objArr[1]);
        this.s = -1L;
        this.q = objArr[2] != null ? id.anteraja.maa.common.b.e.a((View) objArr[2]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.r = constraintLayout;
        constraintLayout.setTag(null);
        this.m.setTag(null);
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

    @Override // id.anteraja.maa.agent.b.dl
    public void a(MaaSerahViewModel maaSerahViewModel) {
        this.n = maaSerahViewModel;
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
        return a((androidx.lifecycle.w<String>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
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
        MaaSerahViewModel maaSerahViewModel = this.n;
        long j2 = j & 7;
        String strA = null;
        if (j2 != 0) {
            androidx.lifecycle.w<String> wVarE = maaSerahViewModel != null ? maaSerahViewModel.e() : null;
            a(0, wVarE);
            if (wVarE != null) {
                strA = wVarE.a();
            }
        }
        if (j2 != 0) {
            androidx.databinding.a.c.a(this.m, strA);
        }
    }
}

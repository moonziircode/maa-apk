package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class cc extends cb {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final ConstraintLayout q;
    private long r;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.at, 2);
        sparseIntArray.put(b.f.au, 3);
        sparseIntArray.put(b.f.nP, 4);
        sparseIntArray.put(b.f.ar, 5);
        sparseIntArray.put(b.f.dC, 6);
        sparseIntArray.put(b.f.sj, 7);
        sparseIntArray.put(b.f.fS, 8);
        sparseIntArray.put(b.f.mF, 9);
        sparseIntArray.put(b.f.lR, 10);
        sparseIntArray.put(b.f.ls, 11);
    }

    public cc(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, o, p));
    }

    private cc(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[6], (SearchView) objArr[8], (FontTextView) objArr[1], (ProgressBar) objArr[11], (RecyclerView) objArr[10], (SwipeRefreshLayout) objArr[9], (ConstraintLayout) objArr[4], (FontTextView) objArr[7]);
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
            this.r = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.cb
    public void a(MaaAddressBookViewModel maaAddressBookViewModel) {
        this.n = maaAddressBookViewModel;
        synchronized (this) {
            this.r |= 1;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.r;
            this.r = 0L;
        }
        String f = null;
        MaaAddressBookViewModel maaAddressBookViewModel = this.n;
        long j2 = j & 3;
        if (j2 != 0 && maaAddressBookViewModel != null) {
            f = maaAddressBookViewModel.getF();
        }
        if (j2 != 0) {
            androidx.databinding.a.c.a(this.h, f);
        }
    }
}

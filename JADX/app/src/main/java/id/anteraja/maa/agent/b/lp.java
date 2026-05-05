package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.common.utils.ui.CustomTabLayout;

/* JADX INFO: loaded from: classes2.dex */
public class lp extends lo {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private final ConstraintLayout m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.eO, 1);
        sparseIntArray.put(b.f.nR, 2);
        sparseIntArray.put(b.f.ba, 3);
        sparseIntArray.put(b.f.bz, 4);
        sparseIntArray.put(b.f.bA, 5);
        sparseIntArray.put(b.f.nM, 6);
        sparseIntArray.put(b.f.uz, 7);
    }

    public lp(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 8, k, l));
    }

    private lp(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (TextView) objArr[3], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[5], (CoordinatorLayout) objArr[1], (CustomTabLayout) objArr[6], (TextView) objArr[2], (ViewPager2) objArr[7]);
        this.n = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.m = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.n = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.n != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.lo
    public void a(MaaTaskListViewModel maaTaskListViewModel) {
        this.j = maaTaskListViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.n = 0L;
        }
    }
}

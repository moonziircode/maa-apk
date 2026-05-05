package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class hs extends hr {
    private static final ViewDataBinding.b i = null;
    private static final SparseIntArray j;
    private final ConstraintLayout k;
    private long l;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i2, Object obj, int i3) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.put(b.f.sj, 1);
        sparseIntArray.put(b.f.fS, 2);
        sparseIntArray.put(b.f.mF, 3);
        sparseIntArray.put(b.f.lR, 4);
        sparseIntArray.put(b.f.ls, 5);
    }

    public hs(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 6, i, j));
    }

    private hs(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (SearchView) objArr[2], (ProgressBar) objArr[5], (RecyclerView) objArr[4], (SwipeRefreshLayout) objArr[3], (FontTextView) objArr[1]);
        this.l = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.k = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.l = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.hr
    public void a(MaaAddressBookViewModel maaAddressBookViewModel) {
        this.h = maaAddressBookViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.l = 0L;
        }
    }
}

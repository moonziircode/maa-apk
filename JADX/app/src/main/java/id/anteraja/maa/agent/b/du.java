package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class du extends dt {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private final id.anteraja.maa.common.b.e m;
    private final ConstraintLayout n;
    private long o;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.f11204io, 4);
        sparseIntArray.put(b.f.eA, 5);
        sparseIntArray.put(b.f.px, 6);
        sparseIntArray.put(b.f.py, 7);
        sparseIntArray.put(b.f.mK, 8);
        sparseIntArray.put(b.f.lZ, 9);
    }

    public du(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 10, k, l));
    }

    private du(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[5], (AppCompatImageView) objArr[4], (RecyclerView) objArr[9], (SwipeRefreshLayout) objArr[8], (ConstraintLayout) objArr[2], (FontTextView) objArr[6], (FontTextView) objArr[7]);
        this.o = -1L;
        this.m = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.n = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.o = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.o = 0L;
        }
    }
}

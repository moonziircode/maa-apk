package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ax extends aw {
    private static final ViewDataBinding.b j = null;
    private static final SparseIntArray k;
    private final id.anteraja.maa.common.b.e l;
    private final ConstraintLayout m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        k = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.dh, 4);
        sparseIntArray.put(b.f.fO, 5);
        sparseIntArray.put(b.f.mc, 6);
        sparseIntArray.put(b.f.sj, 7);
        sparseIntArray.put(b.f.ls, 8);
    }

    public ax(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, j, k));
    }

    private ax(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[4], (SearchView) objArr[5], (ProgressBar) objArr[8], (RecyclerView) objArr[6], (ConstraintLayout) objArr[2], (FontTextView) objArr[7]);
        this.n = -1L;
        this.l = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.m = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.n = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.n != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.n = 0L;
        }
    }
}

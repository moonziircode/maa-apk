package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class on extends om {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private long m;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.sw, 2);
        sparseIntArray.put(b.f.sz, 3);
        sparseIntArray.put(b.f.pH, 4);
        sparseIntArray.put(b.f.hZ, 5);
        sparseIntArray.put(b.f.dO, 6);
        sparseIntArray.put(b.f.jB, 7);
    }

    public on(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 8, k, l));
    }

    private on(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[0], (Guideline) objArr[5], (AppCompatImageView) objArr[7], (FontTextView) objArr[4], (FontTextView) objArr[2], (FontTextView) objArr[3]);
        this.m = -1L;
        this.e.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.m = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.m != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.m = 0L;
        }
    }
}

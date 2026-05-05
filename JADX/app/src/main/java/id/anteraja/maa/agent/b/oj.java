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
public class oj extends oi {
    private static final ViewDataBinding.b l = null;
    private static final SparseIntArray m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.sw, 2);
        sparseIntArray.put(b.f.sz, 3);
        sparseIntArray.put(b.f.pH, 4);
        sparseIntArray.put(b.f.hZ, 5);
        sparseIntArray.put(b.f.ik, 6);
        sparseIntArray.put(b.f.dO, 7);
        sparseIntArray.put(b.f.jB, 8);
    }

    public oj(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, l, m));
    }

    private oj(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[0], (Guideline) objArr[5], (Guideline) objArr[6], (AppCompatImageView) objArr[8], (FontTextView) objArr[4], (FontTextView) objArr[2], (FontTextView) objArr[3]);
        this.n = -1L;
        this.e.setTag(null);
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

package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class mz extends my {
    private static final ViewDataBinding.b u = null;
    private static final SparseIntArray v;
    private long w;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(b.f.dE, 1);
        sparseIntArray.put(b.f.of, 2);
        sparseIntArray.put(b.f.jf, 3);
        sparseIntArray.put(b.f.dq, 4);
        sparseIntArray.put(b.f.st, 5);
        sparseIntArray.put(b.f.sv, 6);
        sparseIntArray.put(b.f.pG, 7);
        sparseIntArray.put(b.f.pM, 8);
        sparseIntArray.put(b.f.op, 9);
        sparseIntArray.put(b.f.oq, 10);
        sparseIntArray.put(b.f.tG, 11);
        sparseIntArray.put(b.f.tJ, 12);
        sparseIntArray.put(b.f.oX, 13);
        sparseIntArray.put(b.f.oY, 14);
        sparseIntArray.put(b.f.rJ, 15);
        sparseIntArray.put(b.f.rK, 16);
        sparseIntArray.put(b.f.ky, 17);
    }

    public mz(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 18, u, v));
    }

    private mz(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (AppCompatImageView) objArr[3], (View) objArr[17], (FontTextView) objArr[2], (FontTextView) objArr[9], (FontTextView) objArr[10], (FontTextView) objArr[13], (FontTextView) objArr[14], (FontTextView) objArr[7], (FontTextView) objArr[8], (FontTextView) objArr[15], (FontTextView) objArr[16], (FontTextView) objArr[5], (FontTextView) objArr[6], (FontTextView) objArr[11], (FontTextView) objArr[12]);
        this.w = -1L;
        this.f11928d.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.w = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.w = 0L;
        }
    }
}

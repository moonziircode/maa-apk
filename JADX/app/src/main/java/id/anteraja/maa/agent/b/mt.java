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
public class mt extends ms {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final ConstraintLayout s;
    private long t;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.dr, 1);
        sparseIntArray.put(b.f.rX, 2);
        sparseIntArray.put(b.f.ql, 3);
        sparseIntArray.put(b.f.qe, 4);
        sparseIntArray.put(b.f.pG, 5);
        sparseIntArray.put(b.f.st, 6);
        sparseIntArray.put(b.f.oW, 7);
        sparseIntArray.put(b.f.hO, 8);
        sparseIntArray.put(b.f.pw, 9);
        sparseIntArray.put(b.f.ro, 10);
        sparseIntArray.put(b.f.pD, 11);
        sparseIntArray.put(b.f.aX, 12);
        sparseIntArray.put(b.f.aU, 13);
        sparseIntArray.put(b.f.kw, 14);
    }

    public mt(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 15, q, r));
    }

    private mt(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[13], (AppCompatImageView) objArr[12], (ConstraintLayout) objArr[1], (Guideline) objArr[8], (View) objArr[14], (FontTextView) objArr[7], (FontTextView) objArr[9], (FontTextView) objArr[11], (FontTextView) objArr[5], (FontTextView) objArr[4], (FontTextView) objArr[3], (FontTextView) objArr[10], (FontTextView) objArr[2], (FontTextView) objArr[6]);
        this.t = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.s = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.t = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.t != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.t = 0L;
        }
    }
}

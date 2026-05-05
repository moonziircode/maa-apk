package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class fs extends fr {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private long s;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.sn, 2);
        sparseIntArray.put(b.f.so, 3);
        sparseIntArray.put(b.f.rS, 4);
        sparseIntArray.put(b.f.pL, 5);
        sparseIntArray.put(b.f.tG, 6);
        sparseIntArray.put(b.f.on, 7);
        sparseIntArray.put(b.f.dg, 8);
        sparseIntArray.put(b.f.aV, 9);
        sparseIntArray.put(b.f.aU, 10);
        sparseIntArray.put(b.f.bI, 11);
        sparseIntArray.put(b.f.dT, 12);
        sparseIntArray.put(b.f.pC, 13);
    }

    public fs(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 14, q, r));
    }

    private fs(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[10], (FontTextView) objArr[9], (FontTextView) objArr[11], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[0], (FontTextView) objArr[7], (FontTextView) objArr[13], (FontTextView) objArr[5], (FontTextView) objArr[4], (FontTextView) objArr[2], (FontTextView) objArr[3], (FontTextView) objArr[6]);
        this.s = -1L;
        this.i.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.s = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.s = 0L;
        }
    }
}

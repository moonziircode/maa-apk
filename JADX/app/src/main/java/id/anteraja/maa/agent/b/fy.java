package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class fy extends fx {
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
        sparseIntArray.put(b.f.dd, 1);
        sparseIntArray.put(b.f.hB, 2);
        sparseIntArray.put(b.f.pR, 3);
        sparseIntArray.put(b.f.eQ, 4);
        sparseIntArray.put(b.f.tx, 5);
        sparseIntArray.put(b.f.pS, 6);
        sparseIntArray.put(b.f.eR, 7);
        sparseIntArray.put(b.f.ty, 8);
        sparseIntArray.put(b.f.pT, 9);
        sparseIntArray.put(b.f.eS, 10);
        sparseIntArray.put(b.f.tz, 11);
        sparseIntArray.put(b.f.pU, 12);
        sparseIntArray.put(b.f.eT, 13);
        sparseIntArray.put(b.f.tA, 14);
        sparseIntArray.put(b.f.uc, 15);
        sparseIntArray.put(b.f.pV, 16);
        sparseIntArray.put(b.f.tB, 17);
    }

    public fy(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 18, u, v));
    }

    private fy(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[1], (FontTextView) objArr[4], (FontTextView) objArr[7], (FontTextView) objArr[10], (FontTextView) objArr[13], (CardView) objArr[0], (Guideline) objArr[2], (FontTextView) objArr[3], (FontTextView) objArr[6], (FontTextView) objArr[9], (FontTextView) objArr[12], (FontTextView) objArr[16], (FontTextView) objArr[5], (FontTextView) objArr[8], (FontTextView) objArr[11], (FontTextView) objArr[14], (FontTextView) objArr[17], (View) objArr[15]);
        this.w = -1L;
        this.h.setTag(null);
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

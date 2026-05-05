package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ez extends ey {
    private static final ViewDataBinding.b r = null;
    private static final SparseIntArray s;
    private final ConstraintLayout t;
    private long u;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(b.f.nP, 1);
        sparseIntArray.put(b.f.ar, 2);
        sparseIntArray.put(b.f.iL, 3);
        sparseIntArray.put(b.f.dv, 4);
        sparseIntArray.put(b.f.ol, 5);
        sparseIntArray.put(b.f.ok, 6);
        sparseIntArray.put(b.f.dk, 7);
        sparseIntArray.put(b.f.rs, 8);
        sparseIntArray.put(b.f.qS, 9);
        sparseIntArray.put(b.f.md, 10);
        sparseIntArray.put(b.f.oZ, 11);
        sparseIntArray.put(b.f.pa, 12);
        sparseIntArray.put(b.f.kY, 13);
        sparseIntArray.put(b.f.qR, 14);
        sparseIntArray.put(b.f.lP, 15);
    }

    public ez(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 16, r, s));
    }

    private ez(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[2], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[4], (AppCompatImageView) objArr[3], (ProgressBar) objArr[13], (RecyclerView) objArr[15], (RecyclerView) objArr[10], (ConstraintLayout) objArr[1], (FontTextView) objArr[6], (FontTextView) objArr[5], (FontTextView) objArr[11], (FontTextView) objArr[12], (FontTextView) objArr[14], (FontTextView) objArr[9], (FontTextView) objArr[8]);
        this.u = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.t = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.u = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.u != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.u = 0L;
        }
    }
}

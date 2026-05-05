package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.poovam.pinedittextfield.SquarePinField;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class by extends bx {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final CoordinatorLayout p;
    private long q;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.lp, 1);
        sparseIntArray.put(b.f.jB, 2);
        sparseIntArray.put(b.f.gd, 3);
        sparseIntArray.put(b.f.ht, 4);
        sparseIntArray.put(b.f.hm, 5);
        sparseIntArray.put(b.f.jc, 6);
        sparseIntArray.put(b.f.hk, 7);
        sparseIntArray.put(b.f.hf, 8);
        sparseIntArray.put(b.f.hg, 9);
        sparseIntArray.put(b.f.hZ, 10);
        sparseIntArray.put(b.f.lm, 11);
    }

    public by(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, n, o));
    }

    private by(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontTextView) objArr[3], (FontTextView) objArr[8], (FontTextView) objArr[9], (FontTextView) objArr[7], (FontTextView) objArr[5], (FontTextView) objArr[4], (Guideline) objArr[10], (SquarePinField) objArr[6], (AppCompatImageView) objArr[2], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[1]);
        this.q = -1L;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.p = coordinatorLayout;
        coordinatorLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.q = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.q = 0L;
        }
    }
}

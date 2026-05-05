package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class nr extends nq {
    private static final ViewDataBinding.b m = null;
    private static final SparseIntArray n;
    private final ConstraintLayout o;
    private long p;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(b.f.dW, 1);
        sparseIntArray.put(b.f.of, 2);
        sparseIntArray.put(b.f.pG, 3);
        sparseIntArray.put(b.f.st, 4);
        sparseIntArray.put(b.f.oX, 5);
        sparseIntArray.put(b.f.hO, 6);
        sparseIntArray.put(b.f.rJ, 7);
        sparseIntArray.put(b.f.kD, 8);
        sparseIntArray.put(b.f.bs, 9);
        sparseIntArray.put(b.f.bp, 10);
    }

    public nr(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 11, m, n));
    }

    private nr(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontButton) objArr[10], (FontButton) objArr[9], (ConstraintLayout) objArr[1], (Guideline) objArr[6], (LinearLayout) objArr[8], (FontTextView) objArr[2], (FontTextView) objArr[5], (FontTextView) objArr[3], (FontTextView) objArr[7], (FontTextView) objArr[4]);
        this.p = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.o = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.p = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.p = 0L;
        }
    }
}

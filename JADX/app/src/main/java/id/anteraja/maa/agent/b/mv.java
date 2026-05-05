package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class mv extends mu {
    private static final ViewDataBinding.b m = null;
    private static final SparseIntArray n;
    private long o;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.eG, 2);
        sparseIntArray.put(b.f.sF, 3);
        sparseIntArray.put(b.f.da, 4);
        sparseIntArray.put(b.f.of, 5);
        sparseIntArray.put(b.f.hT, 6);
        sparseIntArray.put(b.f.qy, 7);
        sparseIntArray.put(b.f.rX, 8);
        sparseIntArray.put(b.f.rY, 9);
    }

    public mv(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 10, m, n));
    }

    private mv(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[2], (Guideline) objArr[6], (FontTextView) objArr[5], (FontTextView) objArr[7], (FontTextView) objArr[8], (FontTextView) objArr[9], (FontTextView) objArr[3]);
        this.o = -1L;
        this.e.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.o = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.o = 0L;
        }
    }
}

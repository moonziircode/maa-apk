package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class pa extends oz {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private long q;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.eG, 2);
        sparseIntArray.put(b.f.sF, 3);
        sparseIntArray.put(b.f.da, 4);
        sparseIntArray.put(b.f.of, 5);
        sparseIntArray.put(b.f.hT, 6);
        sparseIntArray.put(b.f.hU, 7);
        sparseIntArray.put(b.f.hV, 8);
        sparseIntArray.put(b.f.qy, 9);
        sparseIntArray.put(b.f.rX, 10);
        sparseIntArray.put(b.f.rY, 11);
    }

    public pa(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, o, p));
    }

    private pa(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[2], (Guideline) objArr[6], (Guideline) objArr[7], (Guideline) objArr[8], (FontTextView) objArr[5], (FontTextView) objArr[9], (FontTextView) objArr[10], (FontTextView) objArr[11], (FontTextView) objArr[3]);
        this.q = -1L;
        this.e.setTag(null);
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

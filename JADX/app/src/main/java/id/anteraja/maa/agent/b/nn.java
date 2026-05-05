package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class nn extends nm {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private final ConstraintLayout m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.dW, 1);
        sparseIntArray.put(b.f.of, 2);
        sparseIntArray.put(b.f.pG, 3);
        sparseIntArray.put(b.f.st, 4);
        sparseIntArray.put(b.f.oX, 5);
        sparseIntArray.put(b.f.hO, 6);
        sparseIntArray.put(b.f.rJ, 7);
        sparseIntArray.put(b.f.kw, 8);
    }

    public nn(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, k, l));
    }

    private nn(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[1], (Guideline) objArr[6], (View) objArr[8], (FontTextView) objArr[2], (FontTextView) objArr[5], (FontTextView) objArr[3], (FontTextView) objArr[7], (FontTextView) objArr[4]);
        this.n = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.m = constraintLayout;
        constraintLayout.setTag(null);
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

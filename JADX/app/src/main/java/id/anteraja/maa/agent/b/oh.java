package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class oh extends og {
    private static final ViewDataBinding.b p = null;
    private static final SparseIntArray q;
    private long r;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q = sparseIntArray;
        sparseIntArray.put(b.f.dn, 1);
        sparseIntArray.put(b.f.hl, 2);
        sparseIntArray.put(b.f.hB, 3);
        sparseIntArray.put(b.f.dK, 4);
        sparseIntArray.put(b.f.hC, 5);
        sparseIntArray.put(b.f.hV, 6);
        sparseIntArray.put(b.f.hW, 7);
        sparseIntArray.put(b.f.hc, 8);
        sparseIntArray.put(b.f.hd, 9);
        sparseIntArray.put(b.f.hu, 10);
        sparseIntArray.put(b.f.hj, 11);
        sparseIntArray.put(b.f.kw, 12);
    }

    public oh(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, p, q));
    }

    private oh(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[4], (FontTextView) objArr[8], (FontTextView) objArr[9], (FontTextView) objArr[11], (FontTextView) objArr[2], (FontTextView) objArr[10], (Guideline) objArr[3], (Guideline) objArr[5], (Guideline) objArr[6], (Guideline) objArr[7], (View) objArr[12]);
        this.r = -1L;
        this.f11965c.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.r = 0L;
        }
    }
}

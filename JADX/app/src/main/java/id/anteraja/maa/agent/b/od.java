package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class od extends oc {
    private static final ViewDataBinding.b l = null;
    private static final SparseIntArray m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.put(b.f.dn, 1);
        sparseIntArray.put(b.f.hl, 2);
        sparseIntArray.put(b.f.hB, 3);
        sparseIntArray.put(b.f.dK, 4);
        sparseIntArray.put(b.f.hD, 5);
        sparseIntArray.put(b.f.hq, 6);
        sparseIntArray.put(b.f.hb, 7);
        sparseIntArray.put(b.f.kw, 8);
    }

    public od(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, l, m));
    }

    private od(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[4], (FontTextView) objArr[7], (FontTextView) objArr[2], (FontTextView) objArr[6], (Guideline) objArr[3], (Guideline) objArr[5], (View) objArr[8]);
        this.n = -1L;
        this.f11961c.setTag(null);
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

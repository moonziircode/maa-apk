package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class pg extends pf {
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
        sparseIntArray.put(b.f.ui, 1);
        sparseIntArray.put(b.f.ub, 2);
        sparseIntArray.put(b.f.dD, 3);
        sparseIntArray.put(b.f.jV, 4);
        sparseIntArray.put(b.f.jT, 5);
        sparseIntArray.put(b.f.uh, 6);
        sparseIntArray.put(b.f.ua, 7);
        sparseIntArray.put(b.f.hB, 8);
        sparseIntArray.put(b.f.sF, 9);
        sparseIntArray.put(b.f.qA, 10);
        sparseIntArray.put(b.f.oG, 11);
    }

    public pg(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, o, p));
    }

    private pg(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[3], (Guideline) objArr[8], (ImageView) objArr[5], (ImageView) objArr[4], (FontTextView) objArr[11], (FontTextView) objArr[10], (FontTextView) objArr[9], (View) objArr[7], (View) objArr[2], (View) objArr[6], (View) objArr[1]);
        this.q = -1L;
        this.f12001c.setTag(null);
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

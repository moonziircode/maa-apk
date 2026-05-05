package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class gc extends gb {
    private static final ViewDataBinding.b i = null;
    private static final SparseIntArray j;
    private long k;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i2, Object obj, int i3) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.pQ, 2);
        sparseIntArray.put(b.f.hZ, 3);
        sparseIntArray.put(b.f.dO, 4);
        sparseIntArray.put(b.f.jt, 5);
    }

    public gc(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 6, i, j));
    }

    private gc(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[0], (Guideline) objArr[3], (AppCompatImageView) objArr[5], (FontTextView) objArr[2]);
        this.k = -1L;
        this.e.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.k = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.k = 0L;
        }
    }
}

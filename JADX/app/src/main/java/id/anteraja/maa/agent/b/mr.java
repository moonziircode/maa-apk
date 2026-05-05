package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class mr extends mq {
    private static final ViewDataBinding.b g = null;
    private static final SparseIntArray h;
    private long i;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        h = sparseIntArray;
        sparseIntArray.put(b.f.f11199a, 1);
        sparseIntArray.put(b.f.hA, 2);
        sparseIntArray.put(b.f.f11200b, 3);
    }

    public mr(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 4, g, h));
    }

    private mr(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontTextView) objArr[1], (FontTextView) objArr[3], (ConstraintLayout) objArr[0], (Guideline) objArr[2]);
        this.i = -1L;
        this.e.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.i = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.i = 0L;
        }
    }
}

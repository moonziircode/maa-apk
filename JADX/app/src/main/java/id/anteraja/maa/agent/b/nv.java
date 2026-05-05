package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class nv extends nu {
    private static final ViewDataBinding.b j = null;
    private static final SparseIntArray k;
    private long l;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        k = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.rO, 2);
        sparseIntArray.put(b.f.rP, 3);
        sparseIntArray.put(b.f.rv, 4);
        sparseIntArray.put(b.f.dO, 5);
        sparseIntArray.put(b.f.az, 6);
    }

    public nv(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 7, j, k));
    }

    private nv(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontTextView) objArr[6], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[0], (FontTextView) objArr[4], (FontTextView) objArr[2], (FontTextView) objArr[3]);
        this.l = -1L;
        this.f.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.l = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.l = 0L;
        }
    }
}

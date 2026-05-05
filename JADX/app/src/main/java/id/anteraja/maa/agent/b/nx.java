package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class nx extends nw {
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
        sparseIntArray.put(b.f.sb, 1);
        sparseIntArray.put(b.f.hA, 2);
        sparseIntArray.put(b.f.sa, 3);
    }

    public nx(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 4, g, h));
    }

    private nx(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (Guideline) objArr[2], (FontTextView) objArr[3], (FontTextView) objArr[1]);
        this.i = -1L;
        this.f11953c.setTag(null);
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

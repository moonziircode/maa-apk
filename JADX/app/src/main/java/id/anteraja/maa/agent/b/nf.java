package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends ne {
    private static final ViewDataBinding.b f = null;
    private static final SparseIntArray g;
    private long h;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g = sparseIntArray;
        sparseIntArray.put(b.f.lx, 1);
        sparseIntArray.put(b.f.uc, 2);
    }

    public nf(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 3, f, g));
    }

    private nf(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (RadioButton) objArr[1], (View) objArr[2]);
        this.h = -1L;
        this.f11935c.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.h = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.h != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.h = 0L;
        }
    }
}

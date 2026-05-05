package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ga extends fz {
    private static final ViewDataBinding.b e = null;
    private static final SparseIntArray f;
    private long g;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f = sparseIntArray;
        sparseIntArray.put(b.f.pb, 1);
    }

    public ga(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 2, e, f));
    }

    private ga(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (FontTextView) objArr[1]);
        this.g = -1L;
        this.f11444c.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.g = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.g = 0L;
        }
    }
}

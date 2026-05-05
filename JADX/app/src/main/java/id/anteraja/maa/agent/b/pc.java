package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class pc extends pb {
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
        sparseIntArray.put(b.f.eG, 1);
        sparseIntArray.put(b.f.sF, 2);
    }

    public pc(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 3, f, g));
    }

    private pc(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (FontTextView) objArr[2]);
        this.h = -1L;
        this.f11997c.setTag(null);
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

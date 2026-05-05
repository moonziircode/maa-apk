package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class pe extends pd {
    private static final ViewDataBinding.b i = null;
    private static final SparseIntArray j;
    private final ConstraintLayout k;
    private long l;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i2, Object obj, int i3) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.put(b.f.oh, 1);
        sparseIntArray.put(b.f.of, 2);
        sparseIntArray.put(b.f.sE, 3);
        sparseIntArray.put(b.f.sD, 4);
        sparseIntArray.put(b.f.qH, 5);
        sparseIntArray.put(b.f.qG, 6);
    }

    public pe(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 7, i, j));
    }

    private pe(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontTextView) objArr[2], (FontTextView) objArr[1], (FontTextView) objArr[6], (FontTextView) objArr[5], (FontTextView) objArr[4], (FontTextView) objArr[3]);
        this.l = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.k = constraintLayout;
        constraintLayout.setTag(null);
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

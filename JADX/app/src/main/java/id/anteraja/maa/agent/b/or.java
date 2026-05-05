package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class or extends oq {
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
        sparseIntArray.put(b.f.on, 1);
        sparseIntArray.put(b.f.pJ, 2);
        sparseIntArray.put(b.f.st, 3);
        sparseIntArray.put(b.f.tG, 4);
        sparseIntArray.put(b.f.hT, 5);
        sparseIntArray.put(b.f.oK, 6);
    }

    public or(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 7, j, k));
    }

    private or(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (Guideline) objArr[5], (FontTextView) objArr[1], (FontTextView) objArr[6], (FontTextView) objArr[2], (FontTextView) objArr[3], (FontTextView) objArr[4]);
        this.l = -1L;
        this.f11975c.setTag(null);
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

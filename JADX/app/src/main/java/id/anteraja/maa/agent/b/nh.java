package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class nh extends ng {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private long p;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.dq, 1);
        sparseIntArray.put(b.f.on, 2);
        sparseIntArray.put(b.f.qs, 3);
        sparseIntArray.put(b.f.ql, 4);
        sparseIntArray.put(b.f.qe, 5);
        sparseIntArray.put(b.f.hT, 6);
        sparseIntArray.put(b.f.oK, 7);
        sparseIntArray.put(b.f.st, 8);
        sparseIntArray.put(b.f.ro, 9);
        sparseIntArray.put(b.f.pD, 10);
    }

    public nh(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 11, n, o));
    }

    private nh(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[0], (Guideline) objArr[6], (FontTextView) objArr[2], (FontTextView) objArr[7], (FontTextView) objArr[10], (FontTextView) objArr[5], (FontTextView) objArr[4], (FontTextView) objArr[3], (FontTextView) objArr[9], (FontTextView) objArr[8]);
        this.p = -1L;
        this.f11938d.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.p = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.p = 0L;
        }
    }
}

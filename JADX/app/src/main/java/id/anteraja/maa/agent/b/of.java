package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class of extends oe {
    private static final ViewDataBinding.b r = null;
    private static final SparseIntArray s;
    private final ConstraintLayout t;
    private long u;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(b.f.kW, 1);
        sparseIntArray.put(b.f.tD, 2);
        sparseIntArray.put(b.f.kK, 3);
        sparseIntArray.put(b.f.cd, 4);
        sparseIntArray.put(b.f.dq, 5);
        sparseIntArray.put(b.f.hC, 6);
        sparseIntArray.put(b.f.hD, 7);
        sparseIntArray.put(b.f.of, 8);
        sparseIntArray.put(b.f.pG, 9);
        sparseIntArray.put(b.f.st, 10);
        sparseIntArray.put(b.f.oW, 11);
        sparseIntArray.put(b.f.ee, 12);
        sparseIntArray.put(b.f.pw, 13);
        sparseIntArray.put(b.f.bp, 14);
        sparseIntArray.put(b.f.kw, 15);
    }

    public of(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 16, r, s));
    }

    private of(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontEditText) objArr[14], (CheckBox) objArr[4], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[12], (Guideline) objArr[6], (Guideline) objArr[7], (View) objArr[15], (LinearLayout) objArr[3], (LinearLayout) objArr[1], (FontTextView) objArr[8], (FontTextView) objArr[11], (FontTextView) objArr[13], (FontTextView) objArr[9], (FontTextView) objArr[10], (FontTextView) objArr[2]);
        this.u = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.t = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.u = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.u != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.u = 0L;
        }
    }
}

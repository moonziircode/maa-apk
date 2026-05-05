package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class mp extends mo {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final ConstraintLayout q;
    private long r;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.kW, 1);
        sparseIntArray.put(b.f.tD, 2);
        sparseIntArray.put(b.f.kK, 3);
        sparseIntArray.put(b.f.cd, 4);
        sparseIntArray.put(b.f.dq, 5);
        sparseIntArray.put(b.f.of, 6);
        sparseIntArray.put(b.f.pG, 7);
        sparseIntArray.put(b.f.st, 8);
        sparseIntArray.put(b.f.oW, 9);
        sparseIntArray.put(b.f.pw, 10);
        sparseIntArray.put(b.f.bp, 11);
        sparseIntArray.put(b.f.kw, 12);
    }

    public mp(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, o, p));
    }

    private mp(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontEditText) objArr[11], (CheckBox) objArr[4], (ConstraintLayout) objArr[5], (View) objArr[12], (LinearLayout) objArr[3], (LinearLayout) objArr[1], (FontTextView) objArr[6], (FontTextView) objArr[9], (FontTextView) objArr[10], (FontTextView) objArr[7], (FontTextView) objArr[8], (FontTextView) objArr[2]);
        this.r = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.q = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.r = 0L;
        }
    }
}

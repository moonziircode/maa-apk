package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class fw extends fv {
    private static final ViewDataBinding.b m = null;
    private static final SparseIntArray n;
    private final ConstraintLayout o;
    private long p;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(b.f.uq, 1);
        sparseIntArray.put(b.f.tc, 2);
        sparseIntArray.put(b.f.fd, 3);
        sparseIntArray.put(b.f.fe, 4);
        sparseIntArray.put(b.f.lh, 5);
        sparseIntArray.put(b.f.uI, 6);
        sparseIntArray.put(b.f.cY, 7);
        sparseIntArray.put(b.f.pp, 8);
        sparseIntArray.put(b.f.pC, 9);
        sparseIntArray.put(b.f.bQ, 10);
    }

    public fw(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 11, m, n));
    }

    private fw(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontTextView) objArr[10], (ConstraintLayout) objArr[7], (LinearLayout) objArr[3], (NumberPicker) objArr[4], (NumberPicker) objArr[5], (FontTextView) objArr[8], (FontTextView) objArr[9], (FontTextView) objArr[2], (View) objArr[1], (NumberPicker) objArr[6]);
        this.p = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.o = constraintLayout;
        constraintLayout.setTag(null);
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

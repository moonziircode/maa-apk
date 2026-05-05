package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaWheelView;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class mf extends me {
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
        sparseIntArray.put(b.f.dB, 1);
        sparseIntArray.put(b.f.sF, 2);
        sparseIntArray.put(b.f.eo, 3);
        sparseIntArray.put(b.f.uG, 4);
        sparseIntArray.put(b.f.lb, 5);
        sparseIntArray.put(b.f.eU, 6);
    }

    public mf(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 7, j, k));
    }

    private mf(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[3], (FontButton) objArr[6], (MaaWheelView) objArr[5], (FontTextView) objArr[2], (LinearLayout) objArr[4]);
        this.l = -1L;
        this.f11907c.setTag(null);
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

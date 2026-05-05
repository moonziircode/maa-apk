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
public class mh extends mg {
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
        sparseIntArray.put(b.f.dB, 1);
        sparseIntArray.put(b.f.sF, 2);
        sparseIntArray.put(b.f.eo, 3);
        sparseIntArray.put(b.f.qJ, 4);
        sparseIntArray.put(b.f.oc, 5);
        sparseIntArray.put(b.f.uF, 6);
        sparseIntArray.put(b.f.la, 7);
        sparseIntArray.put(b.f.uH, 8);
        sparseIntArray.put(b.f.lc, 9);
        sparseIntArray.put(b.f.eU, 10);
    }

    public mh(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 11, n, o));
    }

    private mh(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[3], (FontButton) objArr[10], (MaaWheelView) objArr[7], (MaaWheelView) objArr[9], (FontTextView) objArr[5], (FontTextView) objArr[4], (FontTextView) objArr[2], (LinearLayout) objArr[6], (LinearLayout) objArr[8]);
        this.p = -1L;
        this.f11909c.setTag(null);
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

package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class op extends oo {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private long m;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.un, 1);
        sparseIntArray.put(b.f.jU, 2);
        sparseIntArray.put(b.f.uo, 3);
        sparseIntArray.put(b.f.sG, 4);
        sparseIntArray.put(b.f.oI, 5);
        sparseIntArray.put(b.f.um, 6);
    }

    public op(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 7, k, l));
    }

    private op(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ImageView) objArr[2], (FontTextView) objArr[5], (FontTextView) objArr[4], (View) objArr[6], (View) objArr[1], (View) objArr[3]);
        this.m = -1L;
        this.f11973c.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.m = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.m != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.oo
    public void a(MaaHistoryTracking maaHistoryTracking) {
        this.j = maaHistoryTracking;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.m = 0L;
        }
    }
}

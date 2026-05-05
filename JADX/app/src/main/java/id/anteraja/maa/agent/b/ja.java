package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ja extends iz {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final id.anteraja.maa.common.b.e q;
    private final ConstraintLayout r;
    private long s;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.ec, 4);
        sparseIntArray.put(b.f.eF, 5);
        sparseIntArray.put(b.f.oQ, 6);
        sparseIntArray.put(b.f.tG, 7);
        sparseIntArray.put(b.f.kx, 8);
        sparseIntArray.put(b.f.eB, 9);
        sparseIntArray.put(b.f.lS, 10);
        sparseIntArray.put(b.f.ky, 11);
        sparseIntArray.put(b.f.mx, 12);
    }

    public ja(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, o, p));
    }

    private ja(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[9], (ConstraintLayout) objArr[5], (View) objArr[8], (View) objArr[11], (RecyclerView) objArr[10], (FontTextView) objArr[12], (ConstraintLayout) objArr[2], (FontTextView) objArr[6], (FontTextView) objArr[7]);
        this.s = -1L;
        this.q = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.r = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.s = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.iz
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.n = maaCreateOrderViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.s = 0L;
        }
    }
}

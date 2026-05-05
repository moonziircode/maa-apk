package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class gx extends gw {
    private static final ViewDataBinding.b l = null;
    private static final SparseIntArray m;
    private final id.anteraja.maa.common.b.e n;
    private final ConstraintLayout o;
    private long p;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.dh, 4);
        sparseIntArray.put(b.f.hv, 5);
        sparseIntArray.put(b.f.ax, 6);
        sparseIntArray.put(b.f.mc, 7);
        sparseIntArray.put(b.f.aM, 8);
        sparseIntArray.put(b.f.ls, 9);
    }

    public gx(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 10, l, m));
    }

    private gx(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontTextView) objArr[6], (FontButton) objArr[8], (ConstraintLayout) objArr[4], (FontTextView) objArr[5], (ProgressBar) objArr[9], (RecyclerView) objArr[7], (ConstraintLayout) objArr[2]);
        this.p = -1L;
        this.n = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.o = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.p = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.p != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.gw
    public void a(ClaimBulkyViewModel claimBulkyViewModel) {
        this.k = claimBulkyViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.p = 0L;
        }
    }
}

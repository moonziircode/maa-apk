package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class hw extends hv {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private final id.anteraja.maa.common.b.e m;
    private final ConstraintLayout n;
    private long o;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.dm, 4);
        sparseIntArray.put(b.f.ls, 5);
        sparseIntArray.put(b.f.lT, 6);
        sparseIntArray.put(b.f.dz, 7);
        sparseIntArray.put(b.f.aM, 8);
        sparseIntArray.put(b.f.mx, 9);
    }

    public hw(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 10, k, l));
    }

    private hw(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontButton) objArr[8], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[7], (ProgressBar) objArr[5], (RecyclerView) objArr[6], (FontTextView) objArr[9], (ConstraintLayout) objArr[2]);
        this.o = -1L;
        this.m = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.n = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.o = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.o = 0L;
        }
    }
}

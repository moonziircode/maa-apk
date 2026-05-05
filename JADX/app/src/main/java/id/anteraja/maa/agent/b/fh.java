package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public class fh extends fg {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final id.anteraja.maa.common.b.e p;
    private final ConstraintLayout q;
    private long r;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.f11204io, 4);
        sparseIntArray.put(b.f.eA, 5);
        sparseIntArray.put(b.f.in, 6);
        sparseIntArray.put(b.f.cu, 7);
        sparseIntArray.put(b.f.cQ, 8);
        sparseIntArray.put(b.f.cR, 9);
        sparseIntArray.put(b.f.cS, 10);
        sparseIntArray.put(b.f.cT, 11);
        sparseIntArray.put(b.f.lZ, 12);
    }

    public fh(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, n, o));
    }

    private fh(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ChipGroup) objArr[7], (Chip) objArr[8], (Chip) objArr[9], (Chip) objArr[10], (Chip) objArr[11], (ConstraintLayout) objArr[5], (HorizontalScrollView) objArr[6], (AppCompatImageView) objArr[4], (RecyclerView) objArr[12], (ConstraintLayout) objArr[2]);
        this.r = -1L;
        this.p = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.q = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 2L;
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

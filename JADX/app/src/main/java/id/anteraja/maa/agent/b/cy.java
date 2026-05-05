package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class cy extends cx {
    private static final ViewDataBinding.b u = null;
    private static final SparseIntArray v;
    private final id.anteraja.maa.common.b.e w;
    private long x;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ey, 3);
        sparseIntArray.put(b.f.kT, 4);
        sparseIntArray.put(b.f.iO, 5);
        sparseIntArray.put(b.f.iP, 6);
        sparseIntArray.put(b.f.iQ, 7);
        sparseIntArray.put(b.f.iR, 8);
        sparseIntArray.put(b.f.iS, 9);
        sparseIntArray.put(b.f.kx, 10);
        sparseIntArray.put(b.f.od, 11);
        sparseIntArray.put(b.f.bi, 12);
        sparseIntArray.put(b.f.bj, 13);
        sparseIntArray.put(b.f.bk, 14);
        sparseIntArray.put(b.f.bl, 15);
        sparseIntArray.put(b.f.dz, 16);
        sparseIntArray.put(b.f.bg, 17);
        sparseIntArray.put(b.f.bP, 18);
    }

    public cy(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 19, u, v));
    }

    private cy(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontButton) objArr[17], (FontButton) objArr[12], (FontButton) objArr[13], (FontButton) objArr[14], (FontButton) objArr[15], (FontButton) objArr[18], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[3], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[6], (AppCompatImageView) objArr[7], (AppCompatImageView) objArr[8], (AppCompatImageView) objArr[9], (View) objArr[10], (LinearLayout) objArr[4], (ConstraintLayout) objArr[2], (FontTextView) objArr[11]);
        this.x = -1L;
        this.j.setTag(null);
        this.w = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.x = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.x = 0L;
        }
    }
}

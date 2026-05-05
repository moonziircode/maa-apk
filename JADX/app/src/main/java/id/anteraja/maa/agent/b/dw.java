package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class dw extends dv {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final id.anteraja.maa.common.b.e s;
    private final ConstraintLayout t;
    private long u;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.f11204io, 4);
        sparseIntArray.put(b.f.eA, 5);
        sparseIntArray.put(b.f.px, 6);
        sparseIntArray.put(b.f.lA, 7);
        sparseIntArray.put(b.f.lz, 8);
        sparseIntArray.put(b.f.lD, 9);
        sparseIntArray.put(b.f.lC, 10);
        sparseIntArray.put(b.f.db, 11);
        sparseIntArray.put(b.f.oi, 12);
        sparseIntArray.put(b.f.fz, 13);
        sparseIntArray.put(b.f.dz, 14);
        sparseIntArray.put(b.f.bc, 15);
    }

    public dw(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 16, q, r));
    }

    private dw(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontButton) objArr[15], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[5], (FontEditText) objArr[13], (AppCompatImageView) objArr[4], (RadioButton) objArr[8], (RadioGroup) objArr[7], (RadioButton) objArr[10], (RadioButton) objArr[9], (ConstraintLayout) objArr[2], (FontTextView) objArr[12], (FontTextView) objArr[6]);
        this.u = -1L;
        this.s = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.t = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.u = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.u != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.u = 0L;
        }
    }
}

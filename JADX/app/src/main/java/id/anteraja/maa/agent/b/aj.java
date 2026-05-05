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
public class aj extends ai {
    private static final ViewDataBinding.b C = null;
    private static final SparseIntArray D;
    private final id.anteraja.maa.common.b.e E;
    private final ConstraintLayout F;
    private long G;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.dp, 4);
        sparseIntArray.put(b.f.dB, 5);
        sparseIntArray.put(b.f.sF, 6);
        sparseIntArray.put(b.f.eo, 7);
        sparseIntArray.put(b.f.qJ, 8);
        sparseIntArray.put(b.f.oc, 9);
        sparseIntArray.put(b.f.cY, 10);
        sparseIntArray.put(b.f.kF, 11);
        sparseIntArray.put(b.f.jm, 12);
        sparseIntArray.put(b.f.oC, 13);
        sparseIntArray.put(b.f.kP, 14);
        sparseIntArray.put(b.f.jC, 15);
        sparseIntArray.put(b.f.qD, 16);
        sparseIntArray.put(b.f.kx, 17);
        sparseIntArray.put(b.f.dr, 18);
        sparseIntArray.put(b.f.of, 19);
        sparseIntArray.put(b.f.pG, 20);
        sparseIntArray.put(b.f.st, 21);
        sparseIntArray.put(b.f.oW, 22);
        sparseIntArray.put(b.f.ky, 23);
        sparseIntArray.put(b.f.uc, 24);
        sparseIntArray.put(b.f.dz, 25);
        sparseIntArray.put(b.f.bs, 26);
        sparseIntArray.put(b.f.bB, 27);
    }

    public aj(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 28, C, D));
    }

    private aj(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontButton) objArr[26], (FontButton) objArr[27], (LinearLayout) objArr[10], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[18], (LinearLayout) objArr[25], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[7], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[15], (View) objArr[17], (View) objArr[23], (LinearLayout) objArr[11], (LinearLayout) objArr[14], (ConstraintLayout) objArr[2], (FontTextView) objArr[9], (FontTextView) objArr[19], (FontTextView) objArr[13], (FontTextView) objArr[22], (FontTextView) objArr[20], (FontTextView) objArr[16], (FontTextView) objArr[8], (FontTextView) objArr[21], (FontTextView) objArr[6], (View) objArr[24]);
        this.G = -1L;
        this.E = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.G = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.G != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.G = 0L;
        }
    }
}

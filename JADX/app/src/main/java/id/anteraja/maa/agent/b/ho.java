package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ho extends hn {
    private static final SparseIntArray A;
    private static final ViewDataBinding.b z = null;
    private long B;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(b.f.uq, 1);
        sparseIntArray.put(b.f.tc, 2);
        sparseIntArray.put(b.f.eo, 3);
        sparseIntArray.put(b.f.bx, 4);
        sparseIntArray.put(b.f.sD, 5);
        sparseIntArray.put(b.f.ct, 6);
        sparseIntArray.put(b.f.cK, 7);
        sparseIntArray.put(b.f.cL, 8);
        sparseIntArray.put(b.f.cM, 9);
        sparseIntArray.put(b.f.sB, 10);
        sparseIntArray.put(b.f.cs, 11);
        sparseIntArray.put(b.f.cC, 12);
        sparseIntArray.put(b.f.cz, 13);
        sparseIntArray.put(b.f.pj, 14);
        sparseIntArray.put(b.f.cn, 15);
        sparseIntArray.put(b.f.cE, 16);
        sparseIntArray.put(b.f.cF, 17);
        sparseIntArray.put(b.f.cG, 18);
        sparseIntArray.put(b.f.cH, 19);
        sparseIntArray.put(b.f.oE, 20);
        sparseIntArray.put(b.f.cl, 21);
        sparseIntArray.put(b.f.aM, 22);
    }

    public ho(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 23, z, A));
    }

    private ho(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontButton) objArr[22], (FontTextView) objArr[4], (ChipGroup) objArr[21], (ChipGroup) objArr[15], (ChipGroup) objArr[11], (ChipGroup) objArr[6], (Chip) objArr[13], (Chip) objArr[12], (Chip) objArr[16], (Chip) objArr[17], (Chip) objArr[18], (Chip) objArr[19], (Chip) objArr[7], (Chip) objArr[8], (Chip) objArr[9], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[3], (FontTextView) objArr[20], (FontTextView) objArr[14], (FontTextView) objArr[10], (FontTextView) objArr[5], (FontTextView) objArr[2], (View) objArr[1]);
        this.B = -1L;
        this.r.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.B = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.B = 0L;
        }
    }
}

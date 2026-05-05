package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class fo extends fn {
    private static final ViewDataBinding.b r = null;
    private static final SparseIntArray s;
    private long t;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(b.f.uq, 1);
        sparseIntArray.put(b.f.eo, 2);
        sparseIntArray.put(b.f.tc, 3);
        sparseIntArray.put(b.f.bx, 4);
        sparseIntArray.put(b.f.tw, 5);
        sparseIntArray.put(b.f.cs, 6);
        sparseIntArray.put(b.f.cz, 7);
        sparseIntArray.put(b.f.cC, 8);
        sparseIntArray.put(b.f.st, 9);
        sparseIntArray.put(b.f.cr, 10);
        sparseIntArray.put(b.f.sU, 11);
        sparseIntArray.put(b.f.ne, 12);
        sparseIntArray.put(b.f.fC, 13);
        sparseIntArray.put(b.f.aM, 14);
    }

    public fo(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 15, r, s));
    }

    private fo(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontTextView) objArr[14], (FontTextView) objArr[4], (ChipGroup) objArr[10], (ChipGroup) objArr[6], (Chip) objArr[7], (Chip) objArr[8], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[2], (TextInputEditText) objArr[13], (TextInputLayout) objArr[12], (FontTextView) objArr[9], (FontTextView) objArr[11], (FontTextView) objArr[3], (FontTextView) objArr[5], (View) objArr[1]);
        this.t = -1L;
        this.i.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.t = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.t != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.t = 0L;
        }
    }
}

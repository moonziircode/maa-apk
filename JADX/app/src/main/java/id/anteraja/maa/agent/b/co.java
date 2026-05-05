package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class co extends cn {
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
        sparseIntArray.put(b.f.ed, 4);
        sparseIntArray.put(b.f.gW, 5);
        sparseIntArray.put(b.f.mz, 6);
        sparseIntArray.put(b.f.hB, 7);
        sparseIntArray.put(b.f.hD, 8);
        sparseIntArray.put(b.f.ni, 9);
        sparseIntArray.put(b.f.cb, 10);
        sparseIntArray.put(b.f.nj, 11);
        sparseIntArray.put(b.f.fV, 12);
        sparseIntArray.put(b.f.bf, 13);
    }

    public co(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 14, o, p));
    }

    private co(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontEditText) objArr[13], (MaterialAutoCompleteTextView) objArr[10], (ConstraintLayout) objArr[4], (TextInputEditText) objArr[12], (FontTextView) objArr[5], (Guideline) objArr[7], (Guideline) objArr[8], (SignaturePad) objArr[6], (TextInputLayout) objArr[9], (TextInputLayout) objArr[11], (ConstraintLayout) objArr[2]);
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
            this.s = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.s = 0L;
        }
    }
}

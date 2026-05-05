package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public class cq extends cp {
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
        sparseIntArray.put(b.f.ef, 4);
        sparseIntArray.put(b.f.nm, 5);
        sparseIntArray.put(b.f.fH, 6);
        sparseIntArray.put(b.f.uf, 7);
        sparseIntArray.put(b.f.dz, 8);
        sparseIntArray.put(b.f.bo, 9);
        sparseIntArray.put(b.f.bz, 10);
    }

    public cq(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 11, l, m));
    }

    private cq(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontButton) objArr[9], (FontButton) objArr[10], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[4], (TextInputEditText) objArr[6], (TextInputLayout) objArr[5], (ConstraintLayout) objArr[2], (View) objArr[7]);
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
            this.p = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.p = 0L;
        }
    }
}

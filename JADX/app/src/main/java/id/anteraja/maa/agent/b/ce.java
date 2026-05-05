package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ce extends cd {
    private static final ViewDataBinding.b w = null;
    private static final SparseIntArray x;
    private long A;
    private final id.anteraja.maa.common.b.e y;
    private final ConstraintLayout z;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.dp, 4);
        sparseIntArray.put(b.f.dB, 5);
        sparseIntArray.put(b.f.sF, 6);
        sparseIntArray.put(b.f.ez, 7);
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
        sparseIntArray.put(b.f.mg, 18);
        sparseIntArray.put(b.f.uc, 19);
        sparseIntArray.put(b.f.dz, 20);
        sparseIntArray.put(b.f.aM, 21);
    }

    public ce(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 22, w, x));
    }

    private ce(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontButton) objArr[21], (LinearLayout) objArr[10], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[20], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[7], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[15], (View) objArr[17], (LinearLayout) objArr[11], (LinearLayout) objArr[14], (RecyclerView) objArr[18], (ConstraintLayout) objArr[2], (FontTextView) objArr[9], (FontTextView) objArr[13], (FontTextView) objArr[16], (FontTextView) objArr[8], (FontTextView) objArr[6], (View) objArr[19]);
        this.A = -1L;
        this.y = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.A = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.A = 0L;
        }
    }
}

package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ci extends ch {
    private static final ViewDataBinding.b t = null;
    private static final SparseIntArray u;
    private final id.anteraja.maa.common.b.e v;
    private final ConstraintLayout w;
    private long x;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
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
    }

    public ci(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 19, t, u));
    }

    private ci(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (LinearLayout) objArr[10], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[7], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[15], (View) objArr[17], (LinearLayout) objArr[11], (LinearLayout) objArr[14], (RecyclerView) objArr[18], (ConstraintLayout) objArr[2], (FontTextView) objArr[9], (FontTextView) objArr[13], (FontTextView) objArr[16], (FontTextView) objArr[8], (FontTextView) objArr[6]);
        this.x = -1L;
        this.v = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.w = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.x = 1L;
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

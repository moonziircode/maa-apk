package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ca extends bz {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final id.anteraja.maa.common.b.e p;
    private long q;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.ey, 4);
        sparseIntArray.put(b.f.dW, 5);
        sparseIntArray.put(b.f.pt, 6);
        sparseIntArray.put(b.f.dl, 7);
        sparseIntArray.put(b.f.tL, 8);
        sparseIntArray.put(b.f.sk, 9);
        sparseIntArray.put(b.f.rF, 10);
        sparseIntArray.put(b.f.js, 11);
    }

    public ca(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, n, o));
    }

    private ca(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[4], (ImageView) objArr[11], (ConstraintLayout) objArr[2], (FontTextView) objArr[6], (FontTextView) objArr[10], (FontTextView) objArr[9], (FontTextView) objArr[8]);
        this.q = -1L;
        this.e.setTag(null);
        this.p = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.q = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.q = 0L;
        }
    }
}

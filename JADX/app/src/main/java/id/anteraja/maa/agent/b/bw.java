package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class bw extends bv {
    private static final ViewDataBinding.b m = null;
    private static final SparseIntArray n;
    private long o;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(b.f.ar, 1);
        sparseIntArray.put(b.f.jP, 2);
        sparseIntArray.put(b.f.fS, 3);
        sparseIntArray.put(b.f.jD, 4);
        sparseIntArray.put(b.f.lt, 5);
        sparseIntArray.put(b.f.aS, 6);
        sparseIntArray.put(b.f.dN, 7);
        sparseIntArray.put(b.f.qB, 8);
        sparseIntArray.put(b.f.bn, 9);
    }

    public bw(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 10, m, n));
    }

    private bw(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[1], (FontButton) objArr[6], (AppCompatButton) objArr[9], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[0], (FontEditText) objArr[3], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[2], (ProgressBar) objArr[5], (FontTextView) objArr[8]);
        this.o = -1L;
        this.g.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.o = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.o = 0L;
        }
    }
}

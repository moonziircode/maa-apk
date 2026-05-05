package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ar extends aq {
    private static final ViewDataBinding.b j = null;
    private static final SparseIntArray k;
    private final id.anteraja.maa.common.b.e l;
    private long m;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        k = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.dP, 4);
        sparseIntArray.put(b.f.kQ, 5);
        sparseIntArray.put(b.f.kf, 6);
        sparseIntArray.put(b.f.km, 7);
    }

    public ar(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 8, j, k));
    }

    private ar(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[0], (FontTextView) objArr[6], (FontTextView) objArr[7], (LinearLayout) objArr[5], (ConstraintLayout) objArr[2]);
        this.m = -1L;
        this.e.setTag(null);
        this.l = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.m = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.m != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.m = 0L;
        }
    }
}

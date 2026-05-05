package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;

/* JADX INFO: loaded from: classes2.dex */
public class bs extends br {
    private static final ViewDataBinding.b m = null;
    private static final SparseIntArray n;
    private final id.anteraja.maa.common.b.e o;
    private final ConstraintLayout p;
    private long q;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.iU, 4);
        sparseIntArray.put(b.f.ey, 5);
        sparseIntArray.put(b.f.fb, 6);
        sparseIntArray.put(b.f.et, 7);
        sparseIntArray.put(b.f.fS, 8);
        sparseIntArray.put(b.f.dy, 9);
        sparseIntArray.put(b.f.me, 10);
        sparseIntArray.put(b.f.jX, 11);
    }

    public bs(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, m, n));
    }

    private bs(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[9], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[5], (CardView) objArr[6], (FontEditText) objArr[8], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[11], (RecyclerView) objArr[10], (ConstraintLayout) objArr[2]);
        this.q = -1L;
        this.o = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.p = constraintLayout;
        constraintLayout.setTag(null);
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

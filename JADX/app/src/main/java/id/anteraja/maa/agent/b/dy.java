package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class dy extends dx {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final id.anteraja.maa.common.b.e p;
    private final ConstraintLayout q;
    private long r;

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
        sparseIntArray.put(b.f.sl, 5);
        sparseIntArray.put(b.f.sn, 6);
        sparseIntArray.put(b.f.ry, 7);
        sparseIntArray.put(b.f.kw, 8);
        sparseIntArray.put(b.f.lX, 9);
        sparseIntArray.put(b.f.uj, 10);
        sparseIntArray.put(b.f.dz, 11);
        sparseIntArray.put(b.f.aM, 12);
    }

    public dy(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, n, o));
    }

    private dy(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontButton) objArr[12], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[4], (View) objArr[8], (RecyclerView) objArr[9], (ConstraintLayout) objArr[2], (FontTextView) objArr[7], (FontTextView) objArr[5], (FontTextView) objArr[6], (View) objArr[10]);
        this.r = -1L;
        this.p = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.q = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.r = 0L;
        }
    }
}

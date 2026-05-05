package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public class av extends au {
    private static final ViewDataBinding.b h = null;
    private static final SparseIntArray i;
    private final id.anteraja.maa.common.b.e j;
    private long k;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i2, Object obj, int i3) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        i = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.lo, 4);
        sparseIntArray.put(b.f.ma, 5);
    }

    public av(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 6, h, i));
    }

    private av(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[4], (RecyclerView) objArr[5], (ConstraintLayout) objArr[2]);
        this.k = -1L;
        this.f11252d.setTag(null);
        this.j = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.k = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.k = 0L;
        }
    }
}

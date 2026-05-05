package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class pk extends pj {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private final ConstraintLayout m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.oh, 1);
        sparseIntArray.put(b.f.of, 2);
        sparseIntArray.put(b.f.oo, 3);
        sparseIntArray.put(b.f.on, 4);
        sparseIntArray.put(b.f.oV, 5);
        sparseIntArray.put(b.f.oU, 6);
        sparseIntArray.put(b.f.pl, 7);
        sparseIntArray.put(b.f.jH, 8);
    }

    public pk(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, k, l));
    }

    private pk(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[8], (FontTextView) objArr[2], (FontTextView) objArr[1], (FontTextView) objArr[4], (FontTextView) objArr[3], (FontTextView) objArr[6], (FontTextView) objArr[5], (FontTextView) objArr[7]);
        this.n = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.m = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.n = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.n != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.n = 0L;
        }
    }
}

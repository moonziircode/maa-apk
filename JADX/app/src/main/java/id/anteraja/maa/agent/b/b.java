package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final ConstraintLayout p;
    private long q;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.oh, 1);
        sparseIntArray.put(b.f.on, 2);
        sparseIntArray.put(b.f.sD, 3);
        sparseIntArray.put(b.f.oo, 4);
        sparseIntArray.put(b.f.oU, 5);
        sparseIntArray.put(b.f.pl, 6);
        sparseIntArray.put(b.f.uc, 7);
        sparseIntArray.put(b.f.tn, 8);
        sparseIntArray.put(b.f.tk, 9);
        sparseIntArray.put(b.f.rq, 10);
        sparseIntArray.put(b.f.jH, 11);
    }

    public b(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, n, o));
    }

    private b(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[11], (FontTextView) objArr[1], (FontTextView) objArr[2], (FontTextView) objArr[4], (FontTextView) objArr[5], (FontTextView) objArr[6], (FontTextView) objArr[10], (FontTextView) objArr[3], (FontTextView) objArr[9], (FontTextView) objArr[8], (View) objArr[7]);
        this.q = -1L;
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

package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class mx extends mw {
    private static final ViewDataBinding.b j = null;
    private static final SparseIntArray k;
    private long l;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        k = sparseIntArray;
        sparseIntArray.put(b.f.iT, 1);
        sparseIntArray.put(b.f.eP, 2);
        sparseIntArray.put(b.f.tu, 3);
        sparseIntArray.put(b.f.pj, 4);
        sparseIntArray.put(b.f.ra, 5);
        sparseIntArray.put(b.f.rJ, 6);
    }

    public mx(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 7, j, k));
    }

    private mx(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[2], (AppCompatImageView) objArr[1], (FontTextView) objArr[4], (FontTextView) objArr[5], (FontTextView) objArr[6], (FontTextView) objArr[3]);
        this.l = -1L;
        this.f11925c.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.l = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.l = 0L;
        }
    }
}

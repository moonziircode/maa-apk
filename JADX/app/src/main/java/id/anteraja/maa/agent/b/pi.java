package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class pi extends ph {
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
        sparseIntArray.put(b.f.un, 1);
        sparseIntArray.put(b.f.jU, 2);
        sparseIntArray.put(b.f.uo, 3);
        sparseIntArray.put(b.f.sG, 4);
        sparseIntArray.put(b.f.oI, 5);
        sparseIntArray.put(b.f.um, 6);
    }

    public pi(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 7, j, k));
    }

    private pi(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ImageView) objArr[2], (FontTextView) objArr[5], (FontTextView) objArr[4], (View) objArr[6], (View) objArr[1], (View) objArr[3]);
        this.l = -1L;
        this.f12003c.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.l = 2L;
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

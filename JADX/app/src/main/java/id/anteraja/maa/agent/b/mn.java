package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;

/* JADX INFO: loaded from: classes2.dex */
public class mn extends mm {
    private static final ViewDataBinding.b f = null;
    private static final SparseIntArray g;
    private long h;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g = sparseIntArray;
        sparseIntArray.put(b.f.pb, 1);
    }

    public mn(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 2, f, g));
    }

    private mn(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (FontTextView) objArr[1]);
        this.h = -1L;
        this.f11915c.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.h = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.h != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.mm
    public void a(District district) {
        this.e = district;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.h = 0L;
        }
    }
}

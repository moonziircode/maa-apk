package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ia extends hz {
    private static final ViewDataBinding.b r = null;
    private static final SparseIntArray s;
    private final id.anteraja.maa.common.b.e t;
    private final ConstraintLayout u;
    private long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(b.f.nP, 3);
        sparseIntArray.put(b.f.ar, 4);
        sparseIntArray.put(b.f.f11204io, 5);
        sparseIntArray.put(b.f.ey, 6);
        sparseIntArray.put(b.f.sn, 7);
        sparseIntArray.put(b.f.ry, 8);
        sparseIntArray.put(b.f.kw, 9);
        sparseIntArray.put(b.f.lX, 10);
        sparseIntArray.put(b.f.uj, 11);
        sparseIntArray.put(b.f.dz, 12);
        sparseIntArray.put(b.f.ee, 13);
        sparseIntArray.put(b.f.tk, 14);
        sparseIntArray.put(b.f.aM, 15);
    }

    public ia(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 16, r, s));
    }

    private ia(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (AppCompatImageView) objArr[4], (FontButton) objArr[15], (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[13], (ConstraintLayout) objArr[6], (AppCompatImageView) objArr[5], (View) objArr[9], (RecyclerView) objArr[10], (ConstraintLayout) objArr[3], (FontTextView) objArr[1], (FontTextView) objArr[8], (FontTextView) objArr[7], (FontTextView) objArr[14], (View) objArr[11]);
        this.v = -1L;
        this.t = objArr[2] != null ? id.anteraja.maa.common.b.e.a((View) objArr[2]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.u = constraintLayout;
        constraintLayout.setTag(null);
        this.l.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.v = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.v != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.hz
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.q = maaCreateOrderViewModel;
        synchronized (this) {
            this.v |= 2;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((androidx.lifecycle.w<String>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.v |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.q;
        long j2 = j & 7;
        String strA = null;
        if (j2 != 0) {
            androidx.lifecycle.w<String> wVarAh = maaCreateOrderViewModel != null ? maaCreateOrderViewModel.ah() : null;
            a(0, wVarAh);
            if (wVarAh != null) {
                strA = wVarAh.a();
            }
        }
        if (j2 != 0) {
            androidx.databinding.a.c.a(this.l, strA);
        }
    }
}

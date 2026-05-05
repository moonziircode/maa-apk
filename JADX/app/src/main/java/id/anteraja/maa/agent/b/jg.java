package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class jg extends jf {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final id.anteraja.maa.common.b.e q;
    private final ConstraintLayout r;
    private long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.nP, 4);
        sparseIntArray.put(b.f.ar, 5);
        sparseIntArray.put(b.f.de, 6);
        sparseIntArray.put(b.f.dd, 7);
        sparseIntArray.put(b.f.ru, 8);
        sparseIntArray.put(b.f.mG, 9);
        sparseIntArray.put(b.f.mf, 10);
        sparseIntArray.put(b.f.dz, 11);
        sparseIntArray.put(b.f.tq, 12);
    }

    public jg(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, o, p));
    }

    private jg(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (AppCompatImageView) objArr[5], (FontButton) objArr[2], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[11], (FontTextView) objArr[1], (RecyclerView) objArr[10], (SwipeRefreshLayout) objArr[9], (ConstraintLayout) objArr[4], (FontTextView) objArr[8], (FontTextView) objArr[12]);
        this.s = -1L;
        this.f11671d.setTag(null);
        this.h.setTag(null);
        this.q = objArr[3] != null ? id.anteraja.maa.common.b.e.a((View) objArr[3]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.r = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.s = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<Boolean>) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return b((androidx.lifecycle.w<String>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.s |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.s |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.s;
            this.s = 0L;
        }
        MaaPaymentRevampViewModel maaPaymentRevampViewModel = this.n;
        boolean zA = false;
        String strA = null;
        if ((15 & j) != 0) {
            if ((j & 13) != 0) {
                androidx.lifecycle.w<Boolean> wVarI = maaPaymentRevampViewModel != null ? maaPaymentRevampViewModel.i() : null;
                a(0, wVarI);
                zA = ViewDataBinding.a(wVarI != null ? wVarI.a() : null);
            }
            if ((j & 14) != 0) {
                androidx.lifecycle.w<String> wVarG = maaPaymentRevampViewModel != null ? maaPaymentRevampViewModel.g() : null;
                a(1, wVarG);
                if (wVarG != null) {
                    strA = wVarG.a();
                }
            }
        }
        if ((j & 13) != 0) {
            this.f11671d.setEnabled(zA);
        }
        if ((j & 14) != 0) {
            androidx.databinding.a.c.a(this.h, strA);
        }
    }
}

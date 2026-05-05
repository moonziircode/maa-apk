package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class je extends jd {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final id.anteraja.maa.common.b.e s;
    private final ConstraintLayout t;
    private long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.nP, 4);
        sparseIntArray.put(b.f.ar, 5);
        sparseIntArray.put(b.f.de, 6);
        sparseIntArray.put(b.f.dd, 7);
        sparseIntArray.put(b.f.eZ, 8);
        sparseIntArray.put(b.f.tp, 9);
        sparseIntArray.put(b.f.oS, 10);
        sparseIntArray.put(b.f.ru, 11);
        sparseIntArray.put(b.f.mG, 12);
        sparseIntArray.put(b.f.mf, 13);
        sparseIntArray.put(b.f.dz, 14);
    }

    public je(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 15, q, r));
    }

    private je(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (AppCompatImageView) objArr[5], (FontButton) objArr[2], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[14], (CardView) objArr[8], (FontTextView) objArr[1], (RecyclerView) objArr[13], (SwipeRefreshLayout) objArr[12], (ConstraintLayout) objArr[4], (FontTextView) objArr[10], (FontTextView) objArr[11], (FontTextView) objArr[9]);
        this.u = -1L;
        this.f11669d.setTag(null);
        this.i.setTag(null);
        this.s = objArr[3] != null ? id.anteraja.maa.common.b.e.a((View) objArr[3]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.t = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.u = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.u != 0;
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
            this.u |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.u;
            this.u = 0L;
        }
        MaaPaymentRevampViewModel maaPaymentRevampViewModel = this.p;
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
            this.f11669d.setEnabled(zA);
        }
        if ((j & 14) != 0) {
            androidx.databinding.a.c.a(this.i, strA);
        }
    }
}

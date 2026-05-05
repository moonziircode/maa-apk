package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class jk extends jj {
    private static final ViewDataBinding.b p = null;
    private static final SparseIntArray q;
    private final id.anteraja.maa.common.b.e r;
    private final ConstraintLayout s;
    private long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q = sparseIntArray;
        sparseIntArray.put(b.f.nP, 3);
        sparseIntArray.put(b.f.ar, 4);
        sparseIntArray.put(b.f.dB, 5);
        sparseIntArray.put(b.f.de, 6);
        sparseIntArray.put(b.f.dd, 7);
        sparseIntArray.put(b.f.tp, 8);
        sparseIntArray.put(b.f.uD, 9);
        sparseIntArray.put(b.f.iY, 10);
        sparseIntArray.put(b.f.hw, 11);
        sparseIntArray.put(b.f.dz, 12);
        sparseIntArray.put(b.f.aC, 13);
    }

    public jk(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 14, p, q));
    }

    private jk(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (AppCompatImageView) objArr[4], (FontButton) objArr[13], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[12], (FontTextView) objArr[5], (FontTextView) objArr[11], (FontTextView) objArr[1], (AppCompatImageView) objArr[10], (ConstraintLayout) objArr[3], (FontTextView) objArr[8], (WebView) objArr[9]);
        this.t = -1L;
        this.j.setTag(null);
        this.r = objArr[2] != null ? id.anteraja.maa.common.b.e.a((View) objArr[2]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.s = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.t = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.t != 0;
        }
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
            this.t |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.t;
            this.t = 0L;
        }
        MaaPaymentRevampViewModel maaPaymentRevampViewModel = this.o;
        long j2 = j & 7;
        String strA = null;
        if (j2 != 0) {
            androidx.lifecycle.w<String> wVarG = maaPaymentRevampViewModel != null ? maaPaymentRevampViewModel.g() : null;
            a(0, wVarG);
            if (wVarG != null) {
                strA = wVarG.a();
            }
        }
        if (j2 != 0) {
            androidx.databinding.a.c.a(this.j, strA);
        }
    }
}

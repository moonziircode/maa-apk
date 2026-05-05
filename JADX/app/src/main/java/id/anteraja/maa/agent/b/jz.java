package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.PaymentViewModel;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class jz extends jy {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final ConstraintLayout q;
    private long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.aA, 2);
        sparseIntArray.put(b.f.nR, 3);
        sparseIntArray.put(b.f.jZ, 4);
        sparseIntArray.put(b.f.iv, 5);
        sparseIntArray.put(b.f.ka, 6);
        sparseIntArray.put(b.f.nc, 7);
        sparseIntArray.put(b.f.nt, 8);
        sparseIntArray.put(b.f.fM, 9);
        sparseIntArray.put(b.f.bF, 10);
        sparseIntArray.put(b.f.kX, 11);
    }

    public jz(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, o, p));
    }

    private jz(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (ImageView) objArr[2], (FontTextView) objArr[10], (FontEditText) objArr[1], (FontEditText) objArr[9], (AppCompatImageView) objArr[5], (FontTextView) objArr[4], (FontTextView) objArr[6], (ProgressBar) objArr[11], (TextInputLayout) objArr[7], (TextInputLayout) objArr[8], (FontTextView) objArr[3]);
        this.r = -1L;
        this.e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.q = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.jy
    public void a(PaymentViewModel paymentViewModel) {
        this.n = paymentViewModel;
        synchronized (this) {
            this.r |= 2;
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
            this.r |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.r;
            this.r = 0L;
        }
        PaymentViewModel paymentViewModel = this.n;
        long j2 = j & 7;
        String strA = null;
        if (j2 != 0) {
            androidx.lifecycle.w<String> wVarF = paymentViewModel != null ? paymentViewModel.f() : null;
            a(0, wVarF);
            if (wVarF != null) {
                strA = wVarF.a();
            }
        }
        if (j2 != 0) {
            androidx.databinding.a.c.a(this.e, strA);
        }
    }
}

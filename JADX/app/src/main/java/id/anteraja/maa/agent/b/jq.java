package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public class jq extends jp {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final id.anteraja.maa.common.b.e p;
    private final ConstraintLayout q;
    private long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.dB, 3);
        sparseIntArray.put(b.f.ar, 4);
        sparseIntArray.put(b.f.iu, 5);
        sparseIntArray.put(b.f.dd, 6);
        sparseIntArray.put(b.f.eL, 7);
        sparseIntArray.put(b.f.iX, 8);
        sparseIntArray.put(b.f.ls, 9);
        sparseIntArray.put(b.f.ug, 10);
        sparseIntArray.put(b.f.dz, 11);
    }

    public jq(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, n, o));
    }

    private jq(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (AppCompatImageView) objArr[4], (FontButton) objArr[1], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[7], (AppCompatImageView) objArr[5], (ImageView) objArr[8], (ProgressBar) objArr[9], (View) objArr[10]);
        this.r = -1L;
        this.f11683d.setTag(null);
        this.p = objArr[2] != null ? id.anteraja.maa.common.b.e.a((View) objArr[2]) : null;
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

    @Override // id.anteraja.maa.agent.b.jp
    public void a(MaaRemarksViewModel maaRemarksViewModel) {
        this.m = maaRemarksViewModel;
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
        return a((androidx.lifecycle.w<Boolean>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<Boolean> wVar, int i) {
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
        MaaRemarksViewModel maaRemarksViewModel = this.m;
        long j2 = j & 7;
        if (j2 != 0) {
            wVarL = maaRemarksViewModel != null ? maaRemarksViewModel.l() : null;
            a(0, wVarL);
            if (wVarL != null) {
                wVarL.a();
            }
        }
        if (j2 != 0) {
            id.anteraja.maa.common.utils.binding.a.b(this.f11683d, wVarL);
        }
    }
}

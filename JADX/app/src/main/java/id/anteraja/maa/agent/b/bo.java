package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaHistoryDropoffInfoViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class bo extends bn {
    private static final ViewDataBinding.b K = null;
    private static final SparseIntArray L;
    private final id.anteraja.maa.common.b.e M;
    private final ConstraintLayout N;
    private long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(b.f.nP, 6);
        sparseIntArray.put(b.f.ar, 7);
        sparseIntArray.put(b.f.ec, 8);
        sparseIntArray.put(b.f.eG, 9);
        sparseIntArray.put(b.f.eF, 10);
        sparseIntArray.put(b.f.qJ, 11);
        sparseIntArray.put(b.f.kx, 12);
        sparseIntArray.put(b.f.eo, 13);
        sparseIntArray.put(b.f.qL, 14);
        sparseIntArray.put(b.f.ky, 15);
        sparseIntArray.put(b.f.dE, 16);
        sparseIntArray.put(b.f.of, 17);
        sparseIntArray.put(b.f.jg, 18);
        sparseIntArray.put(b.f.jh, 19);
        sparseIntArray.put(b.f.dq, 20);
        sparseIntArray.put(b.f.st, 21);
        sparseIntArray.put(b.f.pG, 22);
        sparseIntArray.put(b.f.op, 23);
        sparseIntArray.put(b.f.tG, 24);
        sparseIntArray.put(b.f.oX, 25);
        sparseIntArray.put(b.f.re, 26);
        sparseIntArray.put(b.f.pD, 27);
        sparseIntArray.put(b.f.ro, 28);
        sparseIntArray.put(b.f.tk, 29);
        sparseIntArray.put(b.f.eq, 30);
        sparseIntArray.put(b.f.kz, 31);
        sparseIntArray.put(b.f.fi, 32);
        sparseIntArray.put(b.f.rZ, 33);
        sparseIntArray.put(b.f.sc, 34);
    }

    public bo(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 35, K, L));
    }

    private bo(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (AppCompatImageView) objArr[7], (ConstraintLayout) objArr[20], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[13], (ConstraintLayout) objArr[30], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[9], (ConstraintLayout) objArr[32], (AppCompatImageView) objArr[18], (AppCompatImageView) objArr[19], (View) objArr[12], (View) objArr[15], (View) objArr[31], (ConstraintLayout) objArr[6], (FontTextView) objArr[3], (FontTextView) objArr[17], (FontTextView) objArr[23], (FontTextView) objArr[25], (FontTextView) objArr[27], (FontTextView) objArr[22], (FontTextView) objArr[11], (FontTextView) objArr[14], (FontTextView) objArr[26], (FontTextView) objArr[28], (FontTextView) objArr[2], (FontTextView) objArr[4], (FontTextView) objArr[33], (FontTextView) objArr[34], (FontTextView) objArr[21], (FontTextView) objArr[1], (FontTextView) objArr[29], (FontTextView) objArr[24]);
        this.O = -1L;
        this.M = objArr[5] != null ? id.anteraja.maa.common.b.e.a((View) objArr[5]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        this.r.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.G.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.O = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.O != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.bn
    public void a(MaaHistoryDropoffInfoViewModel maaHistoryDropoffInfoViewModel) {
        this.J = maaHistoryDropoffInfoViewModel;
        synchronized (this) {
            this.O |= 16;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 2) {
            return c((androidx.lifecycle.w) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return d((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.O |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.O |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.O |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.O |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.bo.b():void");
    }
}

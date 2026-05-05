package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaPrinterSettingViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.printer.MaaPrinterDevice;

/* JADX INFO: loaded from: classes2.dex */
public class cu extends ct {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final id.anteraja.maa.common.b.e s;
    private final ConstraintLayout t;
    private long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.nP, 6);
        sparseIntArray.put(b.f.ar, 7);
        sparseIntArray.put(b.f.iL, 8);
        sparseIntArray.put(b.f.ei, 9);
        sparseIntArray.put(b.f.f4do, 10);
        sparseIntArray.put(b.f.rs, 11);
        sparseIntArray.put(b.f.md, 12);
        sparseIntArray.put(b.f.oZ, 13);
        sparseIntArray.put(b.f.lP, 14);
    }

    public cu(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 15, q, r));
    }

    private cu(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (AppCompatImageView) objArr[7], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[9], (AppCompatImageView) objArr[1], (AppCompatImageView) objArr[8], (ProgressBar) objArr[4], (RecyclerView) objArr[14], (RecyclerView) objArr[12], (ConstraintLayout) objArr[6], (FontTextView) objArr[2], (FontTextView) objArr[13], (FontTextView) objArr[3], (FontTextView) objArr[11]);
        this.u = -1L;
        this.f.setTag(null);
        this.h.setTag(null);
        this.s = objArr[5] != null ? id.anteraja.maa.common.b.e.a((View) objArr[5]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.t = constraintLayout;
        constraintLayout.setTag(null);
        this.l.setTag(null);
        this.n.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.u = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.u != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ct
    public void a(MaaPrinterSettingViewModel maaPrinterSettingViewModel) {
        this.p = maaPrinterSettingViewModel;
        synchronized (this) {
            this.u |= 16;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<Integer>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<MaaPrinterDevice>) obj, i2);
        }
        if (i == 2) {
            return c((androidx.lifecycle.w) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return d((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<MaaPrinterDevice> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.cu.b():void");
    }
}

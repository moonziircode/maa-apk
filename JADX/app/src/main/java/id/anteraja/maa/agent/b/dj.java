package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaSakuajaCashflowViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class dj extends di {
    private static final ViewDataBinding.b v = null;
    private static final SparseIntArray w;
    private final id.anteraja.maa.common.b.e x;
    private final ConstraintLayout y;
    private long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(b.f.nP, 6);
        sparseIntArray.put(b.f.ar, 7);
        sparseIntArray.put(b.f.dd, 8);
        sparseIntArray.put(b.f.dK, 9);
        sparseIntArray.put(b.f.ud, 10);
        sparseIntArray.put(b.f.kv, 11);
        sparseIntArray.put(b.f.kt, 12);
        sparseIntArray.put(b.f.bE, 13);
        sparseIntArray.put(b.f.aF, 14);
        sparseIntArray.put(b.f.uc, 15);
        sparseIntArray.put(b.f.sj, 16);
        sparseIntArray.put(b.f.mC, 17);
        sparseIntArray.put(b.f.lO, 18);
        sparseIntArray.put(b.f.ls, 19);
    }

    public dj(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 20, v, w));
    }

    private dj(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (AppCompatImageView) objArr[7], (FontButton) objArr[14], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[1], (FontButton) objArr[13], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[9], (FontTextView) objArr[4], (FontTextView) objArr[3], (FontTextView) objArr[12], (FontTextView) objArr[11], (ProgressBar) objArr[19], (RecyclerView) objArr[18], (SwipeRefreshLayout) objArr[17], (ConstraintLayout) objArr[6], (FontTextView) objArr[16], (View) objArr[15], (View) objArr[10]);
        this.z = -1L;
        this.e.setTag(null);
        this.f.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.x = objArr[5] != null ? id.anteraja.maa.common.b.e.a((View) objArr[5]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.z = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.z != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.di
    public void a(MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel) {
        this.u = maaSakuajaCashflowViewModel;
        synchronized (this) {
            this.z |= 16;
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
            return b((androidx.lifecycle.w<Integer>) obj, i2);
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
            this.z |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.z |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.dj.b():void");
    }
}

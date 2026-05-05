package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaBuktiSetorCashViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class u extends t {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final id.anteraja.maa.common.b.e p;
    private final ConstraintLayout q;
    private long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.nP, 6);
        sparseIntArray.put(b.f.ar, 7);
        sparseIntArray.put(b.f.ey, 8);
        sparseIntArray.put(b.f.uc, 9);
        sparseIntArray.put(b.f.hi, 10);
        sparseIntArray.put(b.f.jj, 11);
    }

    public u(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, n, o));
    }

    private u(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (AppCompatImageView) objArr[7], (ConstraintLayout) objArr[8], (FontTextView) objArr[2], (FontTextView) objArr[10], (FontTextView) objArr[1], (FontTextView) objArr[3], (FontTextView) objArr[4], (ImageView) objArr[11], (ConstraintLayout) objArr[6], (View) objArr[9]);
        this.r = -1L;
        this.e.setTag(null);
        this.g.setTag(null);
        this.h.setTag(null);
        this.i.setTag(null);
        this.p = objArr[5] != null ? id.anteraja.maa.common.b.e.a((View) objArr[5]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.q = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.t
    public void a(MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel) {
        this.m = maaBuktiSetorCashViewModel;
        synchronized (this) {
            this.r |= 16;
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
            this.r |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.r |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.r |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.r |= 8;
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
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.u.b():void");
    }
}

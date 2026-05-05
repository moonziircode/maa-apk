package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaLoginViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class bu extends bt {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final CoordinatorLayout s;
    private androidx.databinding.f t;
    private androidx.databinding.f u;
    private long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.ln, 5);
        sparseIntArray.put(b.f.jB, 6);
        sparseIntArray.put(b.f.gd, 7);
        sparseIntArray.put(b.f.kh, 8);
        sparseIntArray.put(b.f.kk, 9);
        sparseIntArray.put(b.f.hZ, 10);
        sparseIntArray.put(b.f.lm, 11);
        sparseIntArray.put(b.f.bd, 12);
        sparseIntArray.put(b.f.be, 13);
    }

    public bu(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 14, q, r));
    }

    private bu(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (FontTextView) objArr[12], (FontTextView) objArr[13], (TextInputEditText) objArr[2], (TextInputEditText) objArr[4], (FontTextView) objArr[7], (Guideline) objArr[10], (AppCompatImageView) objArr[6], (FontTextView) objArr[8], (FontTextView) objArr[9], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[5], (TextInputLayout) objArr[1], (TextInputLayout) objArr[3]);
        this.t = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.bu.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(bu.this.e);
                MaaLoginViewModel maaLoginViewModel = bu.this.p;
                if (maaLoginViewModel != null) {
                    androidx.lifecycle.w<String> wVarF = maaLoginViewModel.f();
                    if (wVarF != null) {
                        wVarF.b(strA);
                    }
                }
            }
        };
        this.u = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.bu.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(bu.this.f);
                MaaLoginViewModel maaLoginViewModel = bu.this.p;
                if (maaLoginViewModel != null) {
                    androidx.lifecycle.w<String> wVarG = maaLoginViewModel.g();
                    if (wVarG != null) {
                        wVarG.b(strA);
                    }
                }
            }
        };
        this.v = -1L;
        this.e.setTag(null);
        this.f.setTag(null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.s = coordinatorLayout;
        coordinatorLayout.setTag(null);
        this.n.setTag(null);
        this.o.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.v = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.v != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.bt
    public void a(MaaLoginViewModel maaLoginViewModel) {
        this.p = maaLoginViewModel;
        synchronized (this) {
            this.v |= 16;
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
            this.v |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.v |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.v |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.v |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.bu.b():void");
    }
}

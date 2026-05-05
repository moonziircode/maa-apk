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
public class o extends n {
    private static final ViewDataBinding.b p = null;
    private static final SparseIntArray q;
    private final CoordinatorLayout r;
    private androidx.databinding.f s;
    private androidx.databinding.f t;
    private long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q = sparseIntArray;
        sparseIntArray.put(b.f.ln, 5);
        sparseIntArray.put(b.f.jB, 6);
        sparseIntArray.put(b.f.gd, 7);
        sparseIntArray.put(b.f.be, 8);
        sparseIntArray.put(b.f.hZ, 9);
        sparseIntArray.put(b.f.lm, 10);
        sparseIntArray.put(b.f.bd, 11);
        sparseIntArray.put(b.f.aT, 12);
    }

    public o(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, p, q));
    }

    private o(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (FontTextView) objArr[12], (FontTextView) objArr[11], (FontTextView) objArr[8], (TextInputEditText) objArr[2], (TextInputEditText) objArr[4], (FontTextView) objArr[7], (Guideline) objArr[9], (AppCompatImageView) objArr[6], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[5], (TextInputLayout) objArr[1], (TextInputLayout) objArr[3]);
        this.s = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.o.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(o.this.f);
                MaaLoginViewModel maaLoginViewModel = o.this.o;
                if (maaLoginViewModel != null) {
                    androidx.lifecycle.w<String> wVarF = maaLoginViewModel.f();
                    if (wVarF != null) {
                        wVarF.b(strA);
                    }
                }
            }
        };
        this.t = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.o.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(o.this.g);
                MaaLoginViewModel maaLoginViewModel = o.this.o;
                if (maaLoginViewModel != null) {
                    androidx.lifecycle.w<String> wVarG = maaLoginViewModel.g();
                    if (wVarG != null) {
                        wVarG.b(strA);
                    }
                }
            }
        };
        this.u = -1L;
        this.f.setTag(null);
        this.g.setTag(null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.r = coordinatorLayout;
        coordinatorLayout.setTag(null);
        this.m.setTag(null);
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

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 8;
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
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.o.b():void");
    }
}

package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public class y extends x {
    private static final ViewDataBinding.b r = null;
    private static final SparseIntArray s;
    private androidx.databinding.f t;
    private androidx.databinding.f u;
    private androidx.databinding.f v;
    private long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(b.f.aA, 7);
        sparseIntArray.put(b.f.di, 8);
        sparseIntArray.put(b.f.tc, 9);
        sparseIntArray.put(b.f.sO, 10);
        sparseIntArray.put(b.f.eO, 11);
        sparseIntArray.put(b.f.dz, 12);
        sparseIntArray.put(b.f.aM, 13);
    }

    public y(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 14, r, s));
    }

    private y(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 6, (ImageView) objArr[7], (FontButton) objArr[13], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[0], (CoordinatorLayout) objArr[11], (TextInputEditText) objArr[6], (TextInputEditText) objArr[4], (TextInputEditText) objArr[2], (TextInputLayout) objArr[5], (TextInputLayout) objArr[3], (TextInputLayout) objArr[1], (TextView) objArr[10], (TextView) objArr[9]);
        this.t = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.y.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(y.this.i);
                MaaChangePasswordViewModel maaChangePasswordViewModel = y.this.q;
                if (maaChangePasswordViewModel != null) {
                    androidx.lifecycle.w<String> wVarF = maaChangePasswordViewModel.f();
                    if (wVarF != null) {
                        wVarF.b(strA);
                    }
                }
            }
        };
        this.u = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.y.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(y.this.j);
                MaaChangePasswordViewModel maaChangePasswordViewModel = y.this.q;
                if (maaChangePasswordViewModel != null) {
                    androidx.lifecycle.w<String> wVarE = maaChangePasswordViewModel.e();
                    if (wVarE != null) {
                        wVarE.b(strA);
                    }
                }
            }
        };
        this.v = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.y.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(y.this.k);
                MaaChangePasswordViewModel maaChangePasswordViewModel = y.this.q;
                if (maaChangePasswordViewModel != null) {
                    androidx.lifecycle.w<String> wVarC = maaChangePasswordViewModel.c();
                    if (wVarC != null) {
                        wVarC.b(strA);
                    }
                }
            }
        };
        this.w = -1L;
        this.g.setTag(null);
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.w = 128L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.w != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.x
    public void a(MaaChangePasswordViewModel maaChangePasswordViewModel) {
        this.q = maaChangePasswordViewModel;
        synchronized (this) {
            this.w |= 64;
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
        if (i == 3) {
            return d((androidx.lifecycle.w) obj, i2);
        }
        if (i == 4) {
            return e((androidx.lifecycle.w) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return f((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.w |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.w |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.w |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.w |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.w |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.w |= 32;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d3  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.y.b():void");
    }
}

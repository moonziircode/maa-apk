package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class bj extends bi {
    private static final ViewDataBinding.b w = null;
    private static final SparseIntArray x;
    private androidx.databinding.f A;
    private androidx.databinding.f B;
    private androidx.databinding.f C;
    private long D;
    private final CoordinatorLayout y;
    private androidx.databinding.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(b.f.ln, 8);
        sparseIntArray.put(b.f.hZ, 9);
        sparseIntArray.put(b.f.lm, 10);
        sparseIntArray.put(b.f.jB, 11);
        sparseIntArray.put(b.f.gd, 12);
        sparseIntArray.put(b.f.ge, 13);
        sparseIntArray.put(b.f.kh, 14);
        sparseIntArray.put(b.f.np, 15);
        sparseIntArray.put(b.f.rd, 16);
        sparseIntArray.put(b.f.qM, 17);
        sparseIntArray.put(b.f.oB, 18);
        sparseIntArray.put(b.f.aM, 19);
    }

    public bj(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 20, w, x));
    }

    private bj(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 7, (Button) objArr[19], (TextInputEditText) objArr[7], (TextInputEditText) objArr[5], (TextInputEditText) objArr[1], (TextInputEditText) objArr[3], (FontTextView) objArr[12], (FontTextView) objArr[13], (Guideline) objArr[9], (AppCompatImageView) objArr[11], (FontTextView) objArr[14], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[8], (TextInputLayout) objArr[6], (TextInputLayout) objArr[4], (TextInputLayout) objArr[15], (TextInputLayout) objArr[2], (FontTextView) objArr[18], (FontTextView) objArr[17], (FontTextView) objArr[16]);
        this.z = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.bj.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(bj.this.f11267d);
                MaaChangePasswordViewModel maaChangePasswordViewModel = bj.this.v;
                if (maaChangePasswordViewModel != null) {
                    androidx.lifecycle.w<String> wVarF = maaChangePasswordViewModel.f();
                    if (wVarF != null) {
                        wVarF.b(strA);
                    }
                }
            }
        };
        this.A = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.bj.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(bj.this.e);
                MaaChangePasswordViewModel maaChangePasswordViewModel = bj.this.v;
                if (maaChangePasswordViewModel != null) {
                    androidx.lifecycle.w<String> wVarE = maaChangePasswordViewModel.e();
                    if (wVarE != null) {
                        wVarE.b(strA);
                    }
                }
            }
        };
        this.B = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.bj.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(bj.this.f);
                MaaChangePasswordViewModel maaChangePasswordViewModel = bj.this.v;
                if (maaChangePasswordViewModel != null) {
                    androidx.lifecycle.w<String> wVarB = maaChangePasswordViewModel.b();
                    if (wVarB != null) {
                        wVarB.b(strA);
                    }
                }
            }
        };
        this.C = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.bj.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(bj.this.g);
                MaaChangePasswordViewModel maaChangePasswordViewModel = bj.this.v;
                if (maaChangePasswordViewModel != null) {
                    androidx.lifecycle.w<String> wVarC = maaChangePasswordViewModel.c();
                    if (wVarC != null) {
                        wVarC.b(strA);
                    }
                }
            }
        };
        this.D = -1L;
        this.f11267d.setTag(null);
        this.e.setTag(null);
        this.f.setTag(null);
        this.g.setTag(null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.y = coordinatorLayout;
        coordinatorLayout.setTag(null);
        this.o.setTag(null);
        this.p.setTag(null);
        this.r.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.D = 256L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.D != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.bi
    public void a(MaaChangePasswordViewModel maaChangePasswordViewModel) {
        this.v = maaChangePasswordViewModel;
        synchronized (this) {
            this.D |= 128;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return a((androidx.lifecycle.w<String>) obj, i2);
            case 1:
                return b((androidx.lifecycle.w<String>) obj, i2);
            case 2:
                return c((androidx.lifecycle.w) obj, i2);
            case 3:
                return d((androidx.lifecycle.w) obj, i2);
            case 4:
                return e((androidx.lifecycle.w) obj, i2);
            case 5:
                return f((androidx.lifecycle.w) obj, i2);
            case 6:
                return g((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.D |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.D |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.D |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.D |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.D |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.D |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.D |= 64;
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
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.bj.b():void");
    }
}

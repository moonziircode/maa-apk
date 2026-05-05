package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaSetorCashViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class dq extends dp {
    private static final ViewDataBinding.b y = null;
    private static final SparseIntArray z;
    private final id.anteraja.maa.common.b.e A;
    private final ConstraintLayout B;
    private androidx.databinding.f C;
    private androidx.databinding.f D;
    private androidx.databinding.f E;
    private long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(b.f.nP, 12);
        sparseIntArray.put(b.f.ar, 13);
        sparseIntArray.put(b.f.ey, 14);
        sparseIntArray.put(b.f.aD, 15);
        sparseIntArray.put(b.f.hh, 16);
        sparseIntArray.put(b.f.hB, 17);
        sparseIntArray.put(b.f.bH, 18);
        sparseIntArray.put(b.f.bL, 19);
        sparseIntArray.put(b.f.hn, 20);
        sparseIntArray.put(b.f.dz, 21);
        sparseIntArray.put(b.f.aM, 22);
    }

    public dq(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 23, y, z));
    }

    private dq(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 10, (AppCompatImageView) objArr[13], (ImageView) objArr[15], (FontButton) objArr[22], (FontButton) objArr[18], (ImageView) objArr[19], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[14], (TextInputEditText) objArr[6], (TextInputEditText) objArr[2], (TextInputEditText) objArr[8], (TextInputEditText) objArr[4], (FontTextView) objArr[16], (FontTextView) objArr[20], (FontTextView) objArr[9], (Guideline) objArr[17], (TextInputLayout) objArr[5], (TextInputLayout) objArr[1], (TextInputLayout) objArr[7], (TextInputLayout) objArr[3], (ConstraintLayout) objArr[12]);
        this.C = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.dq.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(dq.this.k);
                MaaSetorCashViewModel maaSetorCashViewModel = dq.this.x;
                if (maaSetorCashViewModel != null) {
                    androidx.lifecycle.w<String> wVarI = maaSetorCashViewModel.i();
                    if (wVarI != null) {
                        wVarI.b(strA);
                    }
                }
            }
        };
        this.D = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.dq.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(dq.this.l);
                MaaSetorCashViewModel maaSetorCashViewModel = dq.this.x;
                if (maaSetorCashViewModel != null) {
                    androidx.lifecycle.w<String> wVarN = maaSetorCashViewModel.n();
                    if (wVarN != null) {
                        wVarN.b(strA);
                    }
                }
            }
        };
        this.E = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.dq.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(dq.this.n);
                MaaSetorCashViewModel maaSetorCashViewModel = dq.this.x;
                if (maaSetorCashViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaSetorCashViewModel.j();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.F = -1L;
        this.i.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.q.setTag(null);
        this.A = objArr[11] != null ? id.anteraja.maa.common.b.e.a((View) objArr[11]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.F = 2048L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.F != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.dp
    public void a(MaaSetorCashViewModel maaSetorCashViewModel) {
        this.x = maaSetorCashViewModel;
        synchronized (this) {
            this.F |= 1024;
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
            case 7:
                return h((androidx.lifecycle.w) obj, i2);
            case 8:
                return i((androidx.lifecycle.w) obj, i2);
            case 9:
                return j((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.F |= 512;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0146  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.dq.b():void");
    }
}

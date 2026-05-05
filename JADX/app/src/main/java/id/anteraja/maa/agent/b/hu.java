package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class hu extends ht {
    private static final ViewDataBinding.b I = null;
    private static final SparseIntArray J;
    private final id.anteraja.maa.common.b.e K;
    private final ConstraintLayout L;
    private androidx.databinding.f M;
    private androidx.databinding.f N;
    private androidx.databinding.f O;
    private androidx.databinding.f P;
    private androidx.databinding.f Q;
    private androidx.databinding.f R;
    private androidx.databinding.f S;
    private long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(b.f.nP, 14);
        sparseIntArray.put(b.f.ar, 15);
        sparseIntArray.put(b.f.ey, 16);
        sparseIntArray.put(b.f.mP, 17);
        sparseIntArray.put(b.f.dd, 18);
        sparseIntArray.put(b.f.gl, 19);
        sparseIntArray.put(b.f.he, 20);
        sparseIntArray.put(b.f.ib, 21);
        sparseIntArray.put(b.f.ie, 22);
        sparseIntArray.put(b.f.ii, 23);
        sparseIntArray.put(b.f.gi, 24);
        sparseIntArray.put(b.f.qx, 25);
        sparseIntArray.put(b.f.nB, 26);
        sparseIntArray.put(b.f.qw, 27);
        sparseIntArray.put(b.f.nA, 28);
        sparseIntArray.put(b.f.hX, 29);
        sparseIntArray.put(b.f.dz, 30);
        sparseIntArray.put(b.f.aM, 31);
        sparseIntArray.put(b.f.or, 32);
    }

    public hu(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 33, I, J));
    }

    private hu(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 12, (AppCompatImageView) objArr[15], (FontButton) objArr[31], (ConstraintLayout) objArr[18], (ConstraintLayout) objArr[30], (ConstraintLayout) objArr[16], (TextInputEditText) objArr[4], (TextInputEditText) objArr[2], (TextInputEditText) objArr[10], (TextInputEditText) objArr[6], (TextInputEditText) objArr[12], (TextInputEditText) objArr[11], (TextInputEditText) objArr[8], (FontTextView) objArr[24], (FontTextView) objArr[19], (FontTextView) objArr[20], (Guideline) objArr[29], (Guideline) objArr[21], (Guideline) objArr[22], (Guideline) objArr[23], (ScrollView) objArr[17], (TextInputLayout) objArr[3], (TextInputLayout) objArr[1], (TextInputLayout) objArr[9], (TextInputLayout) objArr[5], (TextInputLayout) objArr[28], (TextInputLayout) objArr[26], (TextInputLayout) objArr[7], (ConstraintLayout) objArr[14], (FontTextView) objArr[32], (FontTextView) objArr[27], (FontTextView) objArr[25]);
        this.M = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hu.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hu.this.h);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hu.this.H;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaCreateOrderViewModel.J();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.N = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hu.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hu.this.i);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hu.this.H;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarY = maaCreateOrderViewModel.y();
                    if (wVarY != null) {
                        wVarY.b(strA);
                    }
                }
            }
        };
        this.O = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hu.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hu.this.j);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hu.this.H;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarN = maaCreateOrderViewModel.N();
                    if (wVarN != null) {
                        wVarN.b(strA);
                    }
                }
            }
        };
        this.P = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hu.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hu.this.k);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hu.this.H;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaCreateOrderViewModel.O();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.Q = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hu.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hu.this.l);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hu.this.H;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarL = maaCreateOrderViewModel.L();
                    if (wVarL != null) {
                        wVarL.b(strA);
                    }
                }
            }
        };
        this.R = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hu.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hu.this.m);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hu.this.H;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarK = maaCreateOrderViewModel.K();
                    if (wVarK != null) {
                        wVarK.b(strA);
                    }
                }
            }
        };
        this.S = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hu.7
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hu.this.n);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hu.this.H;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarM = maaCreateOrderViewModel.M();
                    if (wVarM != null) {
                        wVarM.b(strA);
                    }
                }
            }
        };
        this.T = -1L;
        this.h.setTag(null);
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.K = objArr[13] != null ? id.anteraja.maa.common.b.e.a((View) objArr[13]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.L = constraintLayout;
        constraintLayout.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.C.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.T = 8192L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.T != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ht
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.H = maaCreateOrderViewModel;
        synchronized (this) {
            this.T |= 4096;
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
            case 10:
                return k((androidx.lifecycle.w) obj, i2);
            case 11:
                return l((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 2048;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0159  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.hu.b():void");
    }
}

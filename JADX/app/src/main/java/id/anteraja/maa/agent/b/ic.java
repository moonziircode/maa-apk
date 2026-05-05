package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ic extends ib {
    private static final ViewDataBinding.b A = null;
    private static final SparseIntArray B;
    private final ConstraintLayout C;
    private androidx.databinding.f D;
    private androidx.databinding.f E;
    private androidx.databinding.f F;
    private androidx.databinding.f G;
    private androidx.databinding.f H;
    private androidx.databinding.f I;
    private androidx.databinding.f J;
    private long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(b.f.at, 14);
        sparseIntArray.put(b.f.au, 15);
        sparseIntArray.put(b.f.nP, 16);
        sparseIntArray.put(b.f.ar, 17);
        sparseIntArray.put(b.f.en, 18);
        sparseIntArray.put(b.f.dM, 19);
        sparseIntArray.put(b.f.iW, 20);
        sparseIntArray.put(b.f.hZ, 21);
        sparseIntArray.put(b.f.dz, 22);
        sparseIntArray.put(b.f.aM, 23);
    }

    public ic(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 24, A, B));
    }

    private ic(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 13, (AppCompatImageView) objArr[17], (AppCompatImageView) objArr[14], (AppCompatImageView) objArr[15], (FontButton) objArr[23], (ConstraintLayout) objArr[22], (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[18], (TextInputEditText) objArr[7], (TextInputEditText) objArr[9], (TextInputEditText) objArr[11], (TextInputEditText) objArr[3], (TextInputEditText) objArr[5], (FontTextView) objArr[12], (Guideline) objArr[21], (ImageView) objArr[20], (SwitchMaterial) objArr[13], (TextInputLayout) objArr[6], (TextInputLayout) objArr[8], (TextInputLayout) objArr[10], (TextInputLayout) objArr[2], (TextInputLayout) objArr[4], (ConstraintLayout) objArr[16], (FontTextView) objArr[1]);
        this.D = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ic.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ic.this.j);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ic.this.z;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarW = maaCreateOrderViewModel.w();
                    if (wVarW != null) {
                        wVarW.b(strA);
                    }
                }
            }
        };
        this.E = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ic.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ic.this.k);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ic.this.z;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarY = maaCreateOrderViewModel.y();
                    if (wVarY != null) {
                        wVarY.b(strA);
                    }
                }
            }
        };
        this.F = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ic.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ic.this.l);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ic.this.z;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarA = maaCreateOrderViewModel.A();
                    if (wVarA != null) {
                        wVarA.b(strA);
                    }
                }
            }
        };
        this.G = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ic.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ic.this.m);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ic.this.z;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarU = maaCreateOrderViewModel.u();
                    if (wVarU != null) {
                        wVarU.b(strA);
                    }
                }
            }
        };
        this.H = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ic.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ic.this.n);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ic.this.z;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarV = maaCreateOrderViewModel.v();
                    if (wVarV != null) {
                        wVarV.b(strA);
                    }
                }
            }
        };
        this.I = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ic.6
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = ic.this.r.isChecked();
                MaaCreateOrderViewModel maaCreateOrderViewModel = ic.this.z;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarAm = maaCreateOrderViewModel.am();
                    if (wVarAm != null) {
                        wVarAm.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.J = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ic.7
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ic.this.y);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ic.this.z;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarB = maaCreateOrderViewModel.B();
                    if (wVarB != null) {
                        wVarB.b(strA);
                    }
                }
            }
        };
        this.K = -1L;
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.o.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        this.r.setTag(null);
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.y.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.K = 16384L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.K != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ib
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.z = maaCreateOrderViewModel;
        synchronized (this) {
            this.K |= 8192;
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
            case 12:
                return m((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 4096;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0132  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ic.b():void");
    }
}

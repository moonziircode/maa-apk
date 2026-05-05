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
public class km extends kl {
    private static final ViewDataBinding.b G = null;
    private static final SparseIntArray H;
    private final id.anteraja.maa.common.b.e I;
    private final ConstraintLayout J;
    private androidx.databinding.f K;
    private androidx.databinding.f L;
    private androidx.databinding.f M;
    private androidx.databinding.f N;
    private androidx.databinding.f O;
    private androidx.databinding.f P;
    private androidx.databinding.f Q;
    private androidx.databinding.f R;
    private long S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(b.f.nP, 21);
        sparseIntArray.put(b.f.ar, 22);
        sparseIntArray.put(b.f.jO, 23);
        sparseIntArray.put(b.f.ey, 24);
        sparseIntArray.put(b.f.dG, 25);
        sparseIntArray.put(b.f.dM, 26);
        sparseIntArray.put(b.f.iW, 27);
        sparseIntArray.put(b.f.hZ, 28);
        sparseIntArray.put(b.f.dz, 29);
        sparseIntArray.put(b.f.aM, 30);
    }

    public km(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 31, G, H));
    }

    private km(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 20, (AppCompatImageView) objArr[22], (FontButton) objArr[30], (ConstraintLayout) objArr[29], (ConstraintLayout) objArr[25], (ConstraintLayout) objArr[26], (ConstraintLayout) objArr[24], (TextInputEditText) objArr[3], (TextInputEditText) objArr[5], (TextInputEditText) objArr[11], (TextInputEditText) objArr[13], (TextInputEditText) objArr[17], (TextInputEditText) objArr[15], (TextInputEditText) objArr[7], (TextInputEditText) objArr[9], (FontTextView) objArr[18], (Guideline) objArr[28], (ImageView) objArr[27], (AppCompatImageView) objArr[23], (SwitchMaterial) objArr[19], (TextInputLayout) objArr[2], (TextInputLayout) objArr[4], (TextInputLayout) objArr[10], (TextInputLayout) objArr[12], (TextInputLayout) objArr[16], (TextInputLayout) objArr[14], (TextInputLayout) objArr[6], (TextInputLayout) objArr[8], (ConstraintLayout) objArr[21], (FontTextView) objArr[1]);
        this.K = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(km.this.k);
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarL = maaCreateOrderViewModel.l();
                    if (wVarL != null) {
                        wVarL.b(strA);
                    }
                }
            }
        };
        this.L = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(km.this.l);
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarM = maaCreateOrderViewModel.m();
                    if (wVarM != null) {
                        wVarM.b(strA);
                    }
                }
            }
        };
        this.M = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(km.this.m);
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarQ = maaCreateOrderViewModel.q();
                    if (wVarQ != null) {
                        wVarQ.b(strA);
                    }
                }
            }
        };
        this.N = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(km.this.n);
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaCreateOrderViewModel.o();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.O = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(km.this.o);
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaCreateOrderViewModel.j();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.P = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(km.this.p);
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarK = maaCreateOrderViewModel.k();
                    if (wVarK != null) {
                        wVarK.b(strA);
                    }
                }
            }
        };
        this.Q = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.7
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = km.this.u.isChecked();
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarAm = maaCreateOrderViewModel.am();
                    if (wVarAm != null) {
                        wVarAm.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.R = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.km.8
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(km.this.E);
                MaaCreateOrderViewModel maaCreateOrderViewModel = km.this.F;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarP = maaCreateOrderViewModel.p();
                    if (wVarP != null) {
                        wVarP.b(strA);
                    }
                }
            }
        };
        this.S = -1L;
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.o.setTag(null);
        this.p.setTag(null);
        this.q.setTag(null);
        this.I = objArr[20] != null ? id.anteraja.maa.common.b.e.a((View) objArr[20]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.E.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.S = 2097152L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.S != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.kl
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.F = maaCreateOrderViewModel;
        synchronized (this) {
            this.S |= 1048576;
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
            case 13:
                return n((androidx.lifecycle.w) obj, i2);
            case 14:
                return o((androidx.lifecycle.w) obj, i2);
            case 15:
                return p((androidx.lifecycle.w) obj, i2);
            case 16:
                return q((androidx.lifecycle.w) obj, i2);
            case 17:
                return r((androidx.lifecycle.w) obj, i2);
            case 18:
                return s((androidx.lifecycle.w) obj, i2);
            case 19:
                return t((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 4096;
        }
        return true;
    }

    private boolean n(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 8192;
        }
        return true;
    }

    private boolean o(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 16384;
        }
        return true;
    }

    private boolean p(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 32768;
        }
        return true;
    }

    private boolean q(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 65536;
        }
        return true;
    }

    private boolean r(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 131072;
        }
        return true;
    }

    private boolean s(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 262144;
        }
        return true;
    }

    private boolean t(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.S |= 524288;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0153  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 1156
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.km.b():void");
    }
}

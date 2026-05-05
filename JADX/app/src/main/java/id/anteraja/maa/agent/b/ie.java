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
public class ie extends id {
    private static final ViewDataBinding.b B = null;
    private static final SparseIntArray C;
    private final id.anteraja.maa.common.b.e D;
    private final ConstraintLayout E;
    private androidx.databinding.f F;
    private androidx.databinding.f G;
    private androidx.databinding.f H;
    private androidx.databinding.f I;
    private androidx.databinding.f J;
    private androidx.databinding.f K;
    private androidx.databinding.f L;
    private androidx.databinding.f M;
    private long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(b.f.nP, 17);
        sparseIntArray.put(b.f.ar, 18);
        sparseIntArray.put(b.f.ey, 19);
        sparseIntArray.put(b.f.dG, 20);
        sparseIntArray.put(b.f.dM, 21);
        sparseIntArray.put(b.f.iW, 22);
        sparseIntArray.put(b.f.hZ, 23);
        sparseIntArray.put(b.f.dz, 24);
        sparseIntArray.put(b.f.aM, 25);
    }

    public ie(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 26, B, C));
    }

    private ie(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 16, (AppCompatImageView) objArr[18], (FontButton) objArr[25], (ConstraintLayout) objArr[24], (ConstraintLayout) objArr[20], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[19], (TextInputEditText) objArr[7], (TextInputEditText) objArr[9], (TextInputEditText) objArr[13], (TextInputEditText) objArr[11], (TextInputEditText) objArr[3], (TextInputEditText) objArr[5], (FontTextView) objArr[14], (Guideline) objArr[23], (ImageView) objArr[22], (SwitchMaterial) objArr[15], (TextInputLayout) objArr[6], (TextInputLayout) objArr[8], (TextInputLayout) objArr[12], (TextInputLayout) objArr[10], (TextInputLayout) objArr[2], (TextInputLayout) objArr[4], (ConstraintLayout) objArr[17], (FontTextView) objArr[1]);
        this.F = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ie.this.i);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarL = maaCreateOrderViewModel.l();
                    if (wVarL != null) {
                        wVarL.b(strA);
                    }
                }
            }
        };
        this.G = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ie.this.j);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarM = maaCreateOrderViewModel.m();
                    if (wVarM != null) {
                        wVarM.b(strA);
                    }
                }
            }
        };
        this.H = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ie.this.k);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarQ = maaCreateOrderViewModel.q();
                    if (wVarQ != null) {
                        wVarQ.b(strA);
                    }
                }
            }
        };
        this.I = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ie.this.l);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaCreateOrderViewModel.o();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.J = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ie.this.m);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaCreateOrderViewModel.j();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.K = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ie.this.n);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarK = maaCreateOrderViewModel.k();
                    if (wVarK != null) {
                        wVarK.b(strA);
                    }
                }
            }
        };
        this.L = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.7
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = ie.this.r.isChecked();
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarAm = maaCreateOrderViewModel.am();
                    if (wVarAm != null) {
                        wVarAm.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.M = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ie.8
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ie.this.z);
                MaaCreateOrderViewModel maaCreateOrderViewModel = ie.this.A;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarP = maaCreateOrderViewModel.p();
                    if (wVarP != null) {
                        wVarP.b(strA);
                    }
                }
            }
        };
        this.N = -1L;
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.o.setTag(null);
        this.D = objArr[16] != null ? id.anteraja.maa.common.b.e.a((View) objArr[16]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        this.r.setTag(null);
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.z.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.N = 131072L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.N != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.id
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.A = maaCreateOrderViewModel;
        synchronized (this) {
            this.N |= 65536;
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
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 4096;
        }
        return true;
    }

    private boolean n(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 8192;
        }
        return true;
    }

    private boolean o(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 16384;
        }
        return true;
    }

    private boolean p(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.N |= 32768;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0150  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 927
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ie.b():void");
    }
}

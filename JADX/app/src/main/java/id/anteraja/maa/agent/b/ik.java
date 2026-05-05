package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ik extends ij {
    private static final ViewDataBinding.b aj = null;
    private static final SparseIntArray ak;
    private final ConstraintLayout al;
    private final ScrollView am;
    private androidx.databinding.f an;
    private androidx.databinding.f ao;
    private androidx.databinding.f ap;
    private androidx.databinding.f aq;
    private androidx.databinding.f ar;
    private androidx.databinding.f as;
    private androidx.databinding.f at;
    private androidx.databinding.f au;
    private androidx.databinding.f av;
    private androidx.databinding.f aw;
    private androidx.databinding.f ax;
    private long ay;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ak = sparseIntArray;
        sparseIntArray.put(b.f.en, 39);
        sparseIntArray.put(b.f.ia, 40);
        sparseIntArray.put(b.f.ib, 41);
        sparseIntArray.put(b.f.ie, 42);
        sparseIntArray.put(b.f.pX, 43);
        sparseIntArray.put(b.f.qq, 44);
        sparseIntArray.put(b.f.qm, 45);
        sparseIntArray.put(b.f.qf, 46);
        sparseIntArray.put(b.f.gh, 47);
        sparseIntArray.put(b.f.jY, 48);
        sparseIntArray.put(b.f.pZ, 49);
        sparseIntArray.put(b.f.nn, 50);
        sparseIntArray.put(b.f.fI, 51);
        sparseIntArray.put(b.f.qd, 52);
        sparseIntArray.put(b.f.qc, 53);
        sparseIntArray.put(b.f.jp, 54);
        sparseIntArray.put(b.f.qx, 55);
        sparseIntArray.put(b.f.nB, 56);
        sparseIntArray.put(b.f.qw, 57);
        sparseIntArray.put(b.f.nA, 58);
        sparseIntArray.put(b.f.qj, 59);
    }

    public ik(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 60, aj, ak));
    }

    private ik(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 36, (AppCompatCheckBox) objArr[23], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[39], (TextInputEditText) objArr[12], (TextInputEditText) objArr[14], (TextInputEditText) objArr[29], (TextInputEditText) objArr[25], (TextInputEditText) objArr[51], (TextInputEditText) objArr[16], (TextInputEditText) objArr[22], (TextInputEditText) objArr[19], (TextInputEditText) objArr[31], (TextInputEditText) objArr[30], (TextInputEditText) objArr[27], (FontTextView) objArr[47], (Guideline) objArr[40], (Guideline) objArr[41], (Guideline) objArr[42], (AppCompatImageView) objArr[54], (AppCompatImageView) objArr[48], (TextInputLayout) objArr[11], (TextInputLayout) objArr[13], (TextInputLayout) objArr[28], (TextInputLayout) objArr[24], (TextInputLayout) objArr[50], (TextInputLayout) objArr[15], (TextInputLayout) objArr[21], (TextInputLayout) objArr[18], (TextInputLayout) objArr[58], (TextInputLayout) objArr[56], (TextInputLayout) objArr[26], (FontTextView) objArr[8], (FontTextView) objArr[20], (FontTextView) objArr[6], (FontTextView) objArr[35], (FontTextView) objArr[17], (FontTextView) objArr[33], (FontTextView) objArr[43], (FontTextView) objArr[49], (FontTextView) objArr[53], (FontTextView) objArr[5], (FontTextView) objArr[52], (FontTextView) objArr[34], (FontTextView) objArr[46], (FontTextView) objArr[32], (FontTextView) objArr[59], (FontTextView) objArr[36], (FontTextView) objArr[45], (FontTextView) objArr[44], (FontTextView) objArr[57], (FontTextView) objArr[55], (FontTextView) objArr[38], (FontTextView) objArr[37], (FontTextView) objArr[10], (FontTextView) objArr[9], (FontTextView) objArr[2], (FontTextView) objArr[3], (FontTextView) objArr[4]);
        this.an = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.1
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = ik.this.f11614c.isChecked();
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarK = maaDropoffViewAndEditViewModel.K();
                    if (wVarK != null) {
                        wVarK.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.ao = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.f);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarU = maaDropoffViewAndEditViewModel.u();
                    if (wVarU != null) {
                        wVarU.b(strA);
                    }
                }
            }
        };
        this.ap = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.g);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarV = maaDropoffViewAndEditViewModel.v();
                    if (wVarV != null) {
                        wVarV.b(strA);
                    }
                }
            }
        };
        this.aq = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.h);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarH = maaDropoffViewAndEditViewModel.H();
                    if (wVarH != null) {
                        wVarH.b(strA);
                    }
                }
            }
        };
        this.ar = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.7
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.i);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarI = maaDropoffViewAndEditViewModel.I();
                    if (wVarI != null) {
                        wVarI.b(strA);
                    }
                }
            }
        };
        this.as = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.8
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.k);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarW = maaDropoffViewAndEditViewModel.w();
                    if (wVarW != null) {
                        wVarW.b(strA);
                    }
                }
            }
        };
        this.at = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.9
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.l);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarM = maaDropoffViewAndEditViewModel.M();
                    if (wVarM != null) {
                        wVarM.b(strA);
                    }
                }
            }
        };
        this.au = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.10
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.m);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarD = maaDropoffViewAndEditViewModel.D();
                    if (wVarD != null) {
                        wVarD.b(strA);
                    }
                }
            }
        };
        this.av = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.11
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.n);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarP = maaDropoffViewAndEditViewModel.P();
                    if (wVarP != null) {
                        wVarP.b(strA);
                    }
                }
            }
        };
        this.aw = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.o);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaDropoffViewAndEditViewModel.O();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.ax = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ik.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ik.this.p);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ik.this.ai;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarG = maaDropoffViewAndEditViewModel.G();
                    if (wVarG != null) {
                        wVarG.b(strA);
                    }
                }
            }
        };
        this.ay = -1L;
        this.f11614c.setTag(null);
        this.f11615d.setTag(null);
        this.f.setTag(null);
        this.g.setTag(null);
        this.h.setTag(null);
        this.i.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.o.setTag(null);
        this.p.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.al = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[7];
        this.am = scrollView;
        scrollView.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.Q.setTag(null);
        this.S.setTag(null);
        this.U.setTag(null);
        this.W.setTag(null);
        this.ab.setTag(null);
        this.ac.setTag(null);
        this.ad.setTag(null);
        this.ae.setTag(null);
        this.af.setTag(null);
        this.ag.setTag(null);
        this.ah.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.ay = 137438953472L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.ay != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ij
    public void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        this.ai = maaDropoffViewAndEditViewModel;
        synchronized (this) {
            this.ay |= 68719476736L;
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
            case 20:
                return u((androidx.lifecycle.w) obj, i2);
            case 21:
                return v((androidx.lifecycle.w) obj, i2);
            case 22:
                return w((androidx.lifecycle.w) obj, i2);
            case 23:
                return x((androidx.lifecycle.w) obj, i2);
            case 24:
                return y((androidx.lifecycle.w) obj, i2);
            case 25:
                return z((androidx.lifecycle.w) obj, i2);
            case 26:
                return A((androidx.lifecycle.w) obj, i2);
            case 27:
                return B((androidx.lifecycle.w) obj, i2);
            case 28:
                return C((androidx.lifecycle.w) obj, i2);
            case 29:
                return D((androidx.lifecycle.w) obj, i2);
            case 30:
                return E((androidx.lifecycle.w) obj, i2);
            case 31:
                return F((androidx.lifecycle.w) obj, i2);
            case 32:
                return G((androidx.lifecycle.w) obj, i2);
            case 33:
                return H((androidx.lifecycle.w) obj, i2);
            case 34:
                return I((androidx.lifecycle.w) obj, i2);
            case 35:
                return J((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<MaaDropoffItem> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 4096;
        }
        return true;
    }

    private boolean n(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 8192;
        }
        return true;
    }

    private boolean o(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 16384;
        }
        return true;
    }

    private boolean p(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 32768;
        }
        return true;
    }

    private boolean q(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 65536;
        }
        return true;
    }

    private boolean r(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 131072;
        }
        return true;
    }

    private boolean s(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 262144;
        }
        return true;
    }

    private boolean t(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 524288;
        }
        return true;
    }

    private boolean u(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 1048576;
        }
        return true;
    }

    private boolean v(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 2097152;
        }
        return true;
    }

    private boolean w(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 4194304;
        }
        return true;
    }

    private boolean x(androidx.lifecycle.w<SenderRecipient> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 8388608;
        }
        return true;
    }

    private boolean y(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 16777216;
        }
        return true;
    }

    private boolean z(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 33554432;
        }
        return true;
    }

    private boolean A(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 67108864;
        }
        return true;
    }

    private boolean B(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 134217728;
        }
        return true;
    }

    private boolean C(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 268435456;
        }
        return true;
    }

    private boolean D(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 536870912;
        }
        return true;
    }

    private boolean E(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 1073741824;
        }
        return true;
    }

    private boolean F(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 2147483648L;
        }
        return true;
    }

    private boolean G(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 4294967296L;
        }
        return true;
    }

    private boolean H(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 8589934592L;
        }
        return true;
    }

    private boolean I(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 17179869184L;
        }
        return true;
    }

    private boolean J(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ay |= 34359738368L;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0176  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 2385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ik.b():void");
    }
}

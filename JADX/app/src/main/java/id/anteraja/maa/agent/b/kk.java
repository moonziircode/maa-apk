package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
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
public class kk extends kj {
    private static final ViewDataBinding.b P = null;
    private static final SparseIntArray Q;
    private final id.anteraja.maa.common.b.e R;
    private final ConstraintLayout S;
    private androidx.databinding.f T;
    private androidx.databinding.f U;
    private androidx.databinding.f V;
    private androidx.databinding.f W;
    private androidx.databinding.f X;
    private androidx.databinding.f Y;
    private androidx.databinding.f Z;
    private androidx.databinding.f aa;
    private androidx.databinding.f ab;
    private androidx.databinding.f ac;
    private androidx.databinding.f ad;
    private androidx.databinding.f ae;
    private long af;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(b.f.nP, 25);
        sparseIntArray.put(b.f.ar, 26);
        sparseIntArray.put(b.f.ey, 27);
        sparseIntArray.put(b.f.ic, 28);
        sparseIntArray.put(b.f.f5if, 29);
        sparseIntArray.put(b.f.ih, 30);
        sparseIntArray.put(b.f.ii, 31);
        sparseIntArray.put(b.f.gh, 32);
        sparseIntArray.put(b.f.jY, 33);
        sparseIntArray.put(b.f.gi, 34);
        sparseIntArray.put(b.f.jp, 35);
        sparseIntArray.put(b.f.nB, 36);
        sparseIntArray.put(b.f.nA, 37);
        sparseIntArray.put(b.f.ns, 38);
        sparseIntArray.put(b.f.dz, 39);
    }

    public kk(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 40, P, Q));
    }

    private kk(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 26, (AppCompatImageView) objArr[26], (FontButton) objArr[23], (CheckBox) objArr[9], (CheckBox) objArr[10], (ConstraintLayout) objArr[39], (ConstraintLayout) objArr[27], (TextInputEditText) objArr[8], (TextInputEditText) objArr[4], (TextInputEditText) objArr[17], (TextInputEditText) objArr[13], (TextInputEditText) objArr[2], (TextInputEditText) objArr[22], (TextInputEditText) objArr[21], (TextInputEditText) objArr[6], (TextInputEditText) objArr[19], (TextInputEditText) objArr[18], (TextInputEditText) objArr[15], (FontTextView) objArr[32], (FontTextView) objArr[34], (Guideline) objArr[28], (Guideline) objArr[29], (Guideline) objArr[30], (Guideline) objArr[31], (AppCompatImageView) objArr[35], (AppCompatImageView) objArr[33], (TextInputLayout) objArr[7], (TextInputLayout) objArr[3], (TextInputLayout) objArr[16], (TextInputLayout) objArr[12], (TextInputLayout) objArr[1], (TextInputLayout) objArr[38], (TextInputLayout) objArr[20], (TextInputLayout) objArr[5], (TextInputLayout) objArr[37], (TextInputLayout) objArr[36], (TextInputLayout) objArr[14], (ConstraintLayout) objArr[25], (TextView) objArr[11]);
        this.T = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.1
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = kk.this.e.isChecked();
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarP = maaCreateOrderViewModel.P();
                    if (wVarP != null) {
                        wVarP.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.U = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.5
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = kk.this.f.isChecked();
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarS = maaCreateOrderViewModel.S();
                    if (wVarS != null) {
                        wVarS.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.V = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.i);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaCreateOrderViewModel.J();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.W = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.7
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.j);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarE = maaCreateOrderViewModel.E();
                    if (wVarE != null) {
                        wVarE.b(strA);
                    }
                }
            }
        };
        this.X = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.8
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.k);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarN = maaCreateOrderViewModel.N();
                    if (wVarN != null) {
                        wVarN.b(strA);
                    }
                }
            }
        };
        this.Y = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.9
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.l);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaCreateOrderViewModel.O();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.Z = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.10
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.m);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarD = maaCreateOrderViewModel.D();
                    if (wVarD != null) {
                        wVarD.b(strA);
                    }
                }
            }
        };
        this.aa = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.11
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.n);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarX = maaCreateOrderViewModel.X();
                    if (wVarX != null) {
                        wVarX.b(strA);
                    }
                }
            }
        };
        this.ab = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.12
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.o);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarW = maaCreateOrderViewModel.W();
                    if (wVarW != null) {
                        wVarW.b(strA);
                    }
                }
            }
        };
        this.ac = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.q);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarL = maaCreateOrderViewModel.L();
                    if (wVarL != null) {
                        wVarL.b(strA);
                    }
                }
            }
        };
        this.ad = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.r);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarK = maaCreateOrderViewModel.K();
                    if (wVarK != null) {
                        wVarK.b(strA);
                    }
                }
            }
        };
        this.ae = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.kk.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(kk.this.s);
                MaaCreateOrderViewModel maaCreateOrderViewModel = kk.this.O;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarM = maaCreateOrderViewModel.M();
                    if (wVarM != null) {
                        wVarM.b(strA);
                    }
                }
            }
        };
        this.af = -1L;
        this.f11741d.setTag(null);
        this.e.setTag(null);
        this.f.setTag(null);
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.o.setTag(null);
        this.p.setTag(null);
        this.q.setTag(null);
        this.r.setTag(null);
        this.s.setTag(null);
        this.R = objArr[24] != null ? id.anteraja.maa.common.b.e.a((View) objArr[24]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.S = constraintLayout;
        constraintLayout.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        this.N.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.af = 134217728L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.af != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.kj
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.O = maaCreateOrderViewModel;
        synchronized (this) {
            this.af |= 67108864;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return a((androidx.lifecycle.w<Boolean>) obj, i2);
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
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 4096;
        }
        return true;
    }

    private boolean n(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 8192;
        }
        return true;
    }

    private boolean o(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 16384;
        }
        return true;
    }

    private boolean p(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 32768;
        }
        return true;
    }

    private boolean q(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 65536;
        }
        return true;
    }

    private boolean r(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 131072;
        }
        return true;
    }

    private boolean s(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 262144;
        }
        return true;
    }

    private boolean t(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 524288;
        }
        return true;
    }

    private boolean u(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 1048576;
        }
        return true;
    }

    private boolean v(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 2097152;
        }
        return true;
    }

    private boolean w(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 4194304;
        }
        return true;
    }

    private boolean x(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 8388608;
        }
        return true;
    }

    private boolean y(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 16777216;
        }
        return true;
    }

    private boolean z(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.af |= 33554432;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0160  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 1564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.kk.b():void");
    }
}

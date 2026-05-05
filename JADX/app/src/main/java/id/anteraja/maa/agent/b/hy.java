package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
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
public class hy extends hx {
    private static final ViewDataBinding.b N = null;
    private static final SparseIntArray O;
    private final id.anteraja.maa.common.b.e P;
    private final ConstraintLayout Q;
    private androidx.databinding.f R;
    private androidx.databinding.f S;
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
    private long ad;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(b.f.nP, 24);
        sparseIntArray.put(b.f.ar, 25);
        sparseIntArray.put(b.f.ey, 26);
        sparseIntArray.put(b.f.ib, 27);
        sparseIntArray.put(b.f.ie, 28);
        sparseIntArray.put(b.f.ii, 29);
        sparseIntArray.put(b.f.gh, 30);
        sparseIntArray.put(b.f.jY, 31);
        sparseIntArray.put(b.f.gi, 32);
        sparseIntArray.put(b.f.jp, 33);
        sparseIntArray.put(b.f.nB, 34);
        sparseIntArray.put(b.f.nA, 35);
        sparseIntArray.put(b.f.ns, 36);
        sparseIntArray.put(b.f.dz, 37);
    }

    public hy(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 38, N, O));
    }

    private hy(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 24, (AppCompatImageView) objArr[25], (FontButton) objArr[22], (CheckBox) objArr[9], (CheckBox) objArr[10], (ConstraintLayout) objArr[37], (ConstraintLayout) objArr[26], (TextInputEditText) objArr[8], (TextInputEditText) objArr[4], (TextInputEditText) objArr[16], (TextInputEditText) objArr[12], (TextInputEditText) objArr[2], (TextInputEditText) objArr[21], (TextInputEditText) objArr[20], (TextInputEditText) objArr[6], (TextInputEditText) objArr[18], (TextInputEditText) objArr[17], (TextInputEditText) objArr[14], (FontTextView) objArr[30], (FontTextView) objArr[32], (Guideline) objArr[27], (Guideline) objArr[28], (Guideline) objArr[29], (AppCompatImageView) objArr[33], (AppCompatImageView) objArr[31], (TextInputLayout) objArr[7], (TextInputLayout) objArr[3], (TextInputLayout) objArr[15], (TextInputLayout) objArr[11], (TextInputLayout) objArr[1], (TextInputLayout) objArr[36], (TextInputLayout) objArr[19], (TextInputLayout) objArr[5], (TextInputLayout) objArr[35], (TextInputLayout) objArr[34], (TextInputLayout) objArr[13], (ConstraintLayout) objArr[24]);
        this.R = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.1
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = hy.this.e.isChecked();
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarP = maaCreateOrderViewModel.P();
                    if (wVarP != null) {
                        wVarP.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.S = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.5
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = hy.this.f.isChecked();
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarS = maaCreateOrderViewModel.S();
                    if (wVarS != null) {
                        wVarS.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.T = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.i);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaCreateOrderViewModel.J();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.U = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.7
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.j);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarE = maaCreateOrderViewModel.E();
                    if (wVarE != null) {
                        wVarE.b(strA);
                    }
                }
            }
        };
        this.V = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.8
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.k);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarN = maaCreateOrderViewModel.N();
                    if (wVarN != null) {
                        wVarN.b(strA);
                    }
                }
            }
        };
        this.W = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.9
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.l);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaCreateOrderViewModel.O();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.X = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.10
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.m);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarD = maaCreateOrderViewModel.D();
                    if (wVarD != null) {
                        wVarD.b(strA);
                    }
                }
            }
        };
        this.Y = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.11
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.n);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarX = maaCreateOrderViewModel.X();
                    if (wVarX != null) {
                        wVarX.b(strA);
                    }
                }
            }
        };
        this.Z = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.12
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.o);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarW = maaCreateOrderViewModel.W();
                    if (wVarW != null) {
                        wVarW.b(strA);
                    }
                }
            }
        };
        this.aa = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.q);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarL = maaCreateOrderViewModel.L();
                    if (wVarL != null) {
                        wVarL.b(strA);
                    }
                }
            }
        };
        this.ab = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.r);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarK = maaCreateOrderViewModel.K();
                    if (wVarK != null) {
                        wVarK.b(strA);
                    }
                }
            }
        };
        this.ac = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.hy.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(hy.this.s);
                MaaCreateOrderViewModel maaCreateOrderViewModel = hy.this.M;
                if (maaCreateOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarM = maaCreateOrderViewModel.M();
                    if (wVarM != null) {
                        wVarM.b(strA);
                    }
                }
            }
        };
        this.ad = -1L;
        this.f11569d.setTag(null);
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
        this.P = objArr[23] != null ? id.anteraja.maa.common.b.e.a((View) objArr[23]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Q = constraintLayout;
        constraintLayout.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.K.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.ad = 33554432L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.ad != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.hx
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        this.M = maaCreateOrderViewModel;
        synchronized (this) {
            this.ad |= 16777216;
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
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 4096;
        }
        return true;
    }

    private boolean n(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 8192;
        }
        return true;
    }

    private boolean o(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 16384;
        }
        return true;
    }

    private boolean p(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 32768;
        }
        return true;
    }

    private boolean q(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 65536;
        }
        return true;
    }

    private boolean r(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 131072;
        }
        return true;
    }

    private boolean s(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 262144;
        }
        return true;
    }

    private boolean t(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 524288;
        }
        return true;
    }

    private boolean u(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 1048576;
        }
        return true;
    }

    private boolean v(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 2097152;
        }
        return true;
    }

    private boolean w(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 4194304;
        }
        return true;
    }

    private boolean x(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ad |= 8388608;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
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
            Method dump skipped, instruction units count: 1428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.hy.b():void");
    }
}

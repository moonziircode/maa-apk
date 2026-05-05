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
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class is extends ir {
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

    public is(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 38, N, O));
    }

    private is(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 24, (AppCompatImageView) objArr[25], (FontButton) objArr[22], (CheckBox) objArr[9], (CheckBox) objArr[10], (ConstraintLayout) objArr[37], (ConstraintLayout) objArr[26], (TextInputEditText) objArr[8], (TextInputEditText) objArr[4], (TextInputEditText) objArr[18], (TextInputEditText) objArr[12], (TextInputEditText) objArr[2], (TextInputEditText) objArr[21], (TextInputEditText) objArr[20], (TextInputEditText) objArr[6], (TextInputEditText) objArr[14], (TextInputEditText) objArr[13], (TextInputEditText) objArr[16], (FontTextView) objArr[30], (FontTextView) objArr[32], (Guideline) objArr[27], (Guideline) objArr[28], (Guideline) objArr[29], (AppCompatImageView) objArr[33], (AppCompatImageView) objArr[31], (TextInputLayout) objArr[7], (TextInputLayout) objArr[3], (TextInputLayout) objArr[17], (TextInputLayout) objArr[11], (TextInputLayout) objArr[1], (TextInputLayout) objArr[36], (TextInputLayout) objArr[19], (TextInputLayout) objArr[5], (TextInputLayout) objArr[35], (TextInputLayout) objArr[34], (TextInputLayout) objArr[15], (ConstraintLayout) objArr[24]);
        this.R = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.1
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = is.this.e.isChecked();
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarX = maaEditOrderViewModel.x();
                    if (wVarX != null) {
                        wVarX.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.S = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.5
            @Override // androidx.databinding.f
            public void a() {
                boolean zIsChecked = is.this.f.isChecked();
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<Boolean> wVarY = maaEditOrderViewModel.y();
                    if (wVarY != null) {
                        wVarY.b(Boolean.valueOf(zIsChecked));
                    }
                }
            }
        };
        this.T = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.i);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarR = maaEditOrderViewModel.r();
                    if (wVarR != null) {
                        wVarR.b(strA);
                    }
                }
            }
        };
        this.U = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.7
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.j);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarP = maaEditOrderViewModel.p();
                    if (wVarP != null) {
                        wVarP.b(strA);
                    }
                }
            }
        };
        this.V = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.8
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.k);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarV = maaEditOrderViewModel.v();
                    if (wVarV != null) {
                        wVarV.b(strA);
                    }
                }
            }
        };
        this.W = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.9
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.l);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarW = maaEditOrderViewModel.w();
                    if (wVarW != null) {
                        wVarW.b(strA);
                    }
                }
            }
        };
        this.X = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.10
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.m);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaEditOrderViewModel.o();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.Y = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.11
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.n);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarH = maaEditOrderViewModel.H();
                    if (wVarH != null) {
                        wVarH.b(strA);
                    }
                }
            }
        };
        this.Z = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.12
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.o);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarE = maaEditOrderViewModel.E();
                    if (wVarE != null) {
                        wVarE.b(strA);
                    }
                }
            }
        };
        this.aa = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.q);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarT = maaEditOrderViewModel.t();
                    if (wVarT != null) {
                        wVarT.b(strA);
                    }
                }
            }
        };
        this.ab = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.r);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarS = maaEditOrderViewModel.s();
                    if (wVarS != null) {
                        wVarS.b(strA);
                    }
                }
            }
        };
        this.ac = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.is.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(is.this.s);
                MaaEditOrderViewModel maaEditOrderViewModel = is.this.M;
                if (maaEditOrderViewModel != null) {
                    androidx.lifecycle.w<String> wVarU = maaEditOrderViewModel.u();
                    if (wVarU != null) {
                        wVarU.b(strA);
                    }
                }
            }
        };
        this.ad = -1L;
        this.f11634d.setTag(null);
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

    @Override // id.anteraja.maa.agent.b.ir
    public void a(MaaEditOrderViewModel maaEditOrderViewModel) {
        this.M = maaEditOrderViewModel;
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
    /* JADX WARN: Removed duplicated region for block: B:194:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0335  */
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
            Method dump skipped, instruction units count: 1423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.is.b():void");
    }
}
